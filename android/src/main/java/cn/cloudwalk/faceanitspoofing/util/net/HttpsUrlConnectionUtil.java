package cn.cloudwalk.faceanitspoofing.util.net;


import android.text.TextUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import cn.cloudwalk.util.LoggerUtil;


/**
 * Https请求工具类
 */
public class HttpsUrlConnectionUtil {
    public static String post(String sUrl, String params) {
        return post(sUrl, params, "");
    }

    public static String post(String sUrl, String params, String contentType) {
        HttpsURLConnection conn = null;
        BufferedReader in = null;
        String result = "";
        OutputStream os = null;
        try {
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, new TrustManager[]{new HttpsTrustManager()}, new SecureRandom());
            SSLSocketFactory ssf = sslContext.getSocketFactory();

            URL myURL = new URL(sUrl);

            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {
                @Override
                public boolean verify(String arg0, SSLSession arg1) {
                    return true;
                }
            });
            conn = (HttpsURLConnection) myURL.openConnection();

            conn.setSSLSocketFactory(ssf);
            conn.setDoOutput(true);
            conn.setDoInput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Charset", "UTF-8");
            conn.setRequestProperty("Content-Type", TextUtils.isEmpty(contentType) ? "application/x-www-form-urlencoded" : contentType);

            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            os = conn.getOutputStream();
            os.write(params.getBytes());
            os.close();

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                in = new BufferedReader(
                        new InputStreamReader(conn.getInputStream(), "UTF-8"));
                String retData;
                while ((retData = in.readLine()) != null) {
                    result += retData;
                }
            } else {
                LoggerUtil.i("https", "return error" + responseCode);
            }
        } catch (MalformedURLException ignored) {
        } catch (IOException ignored) {
        } catch (Exception ignored) {
        } finally {
            if (null != in) {
                try {
                    in.close();
                } catch (IOException ignored) {
                }
            }
            if (null != os) {
                try {
                    os.close();
                } catch (IOException ignored) {
                }
            }
            if (null != conn) {
                conn.disconnect();
            }
        }

        return result;
    }

    private static class HttpsTrustManager implements X509TrustManager {

        @Override
        public void checkClientTrusted(
                X509Certificate[] x509Certificates, String s)
                throws CertificateException {
        }

        @Override
        public void checkServerTrusted(
                X509Certificate[] x509Certificates, String s)
                throws CertificateException {
        }

        @Override
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[]{};
        }
    }
}