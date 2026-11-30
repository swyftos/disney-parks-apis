package com.disney.wdpro.hybrid_framework.bridge;

import android.graphics.Bitmap;
import android.net.http.SslCertificate;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.baidu.mapapi.SDKInitializer;
import com.disney.wdpro.hybrid_framework.model.OrderPartyEligibilityResponse;
import com.disney.wdpro.payment_ui_lib.PaymentUtil;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebViewClient;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class BridgeWebViewClient extends NBSWebViewClient {
    public static final String MAIL_TYPE = "mailto:";
    private static final String REQUEST_CONTENT_TYPE_KEY = "Content-type";
    private static final String REQUEST_CONTENT_TYPE_VALUE = "application/x-www-form-urlencoded";
    private static final String REQUEST_COOKIE = "Cookie";
    private static final String REQUEST_COOKIE_PREFIX = "PHPSESSID=";
    private static final String REQUEST_MIMETYPE = "text/html";
    private static final String REQUEST_PARAM_VID_PREFIX = "vid=";
    private static final String REQUEST_POST = "POST";
    private static final String REQUEST_USER_AGENT = "User-Agent";
    public static final String SMS_TYPE = "smsto:";
    public static final String TEL_TYPE = "tel:";
    private static final String WEB_VIEW_LOAD_FAIL_TRACK = "com.shdr.hybridbridge.tracking.loadFail";
    private static final String WEB_VIEW_REQUEST_FAIL_TRACK = "com.shdr.hybridbridge.tracking.requestFail";
    private BridgeWebView.BridgeWebViewListener bridgeWebViewListener;
    private String cookie;
    private boolean loadError;
    private PaymentWebViewListener paymentWebViewListener;
    private String postHeaderData;
    private BridgeWebView webView;

    public interface PaymentWebViewListener {
        void onPaymentReturnUrlPageStarted(Boolean bool);
    }

    public BridgeWebViewClient(BridgeWebView bridgeWebView) {
        this.webView = bridgeWebView;
    }

    private Certificate getX509Certificate(SslCertificate sslCertificate) throws CertificateException {
        byte[] byteArray = SslCertificate.saveState(sslCertificate).getByteArray("x509-certificate");
        if (byteArray == null) {
            return null;
        }
        return CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(byteArray));
    }

    private boolean isPaymentWebView(WebView webView) {
        return (webView instanceof BridgeWebView) && ((BridgeWebView) webView).isPaymentWebView();
    }

    private Object parseStringToObject(String str) {
        try {
            Object objFromJson = new Gson().fromJson(str, OrderPartyEligibilityResponse.class);
            if (objFromJson instanceof OrderPartyEligibilityResponse) {
                return objFromJson;
            }
            return null;
        } catch (JsonSyntaxException | IllegalStateException e) {
            ExceptionHandler.normal(e).handleException();
            return null;
        }
    }

    private void redirectToErrorPage(WebView webView, String str) {
        BridgeWebView.BridgeWebViewListener bridgeWebViewListener;
        this.loadError = true;
        if (webView == null || (bridgeWebViewListener = this.bridgeWebViewListener) == null) {
            return;
        }
        bridgeWebViewListener.onWebPageLoadError(str);
    }

    private void reportError(String str, String str2, int i, String str3) {
        HashMap map = new HashMap();
        map.put("load_url", str2);
        map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
        map.put("error_description", str3);
        NBSAppAgent.reportError(str, map);
    }

    public String formatHttpErrorDetail(String str, int i, String str2) {
        return "WebView HTTP Error for URL: (" + str + ")   Status Code: " + i + " Description: " + str2;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        if (isPaymentWebView(webView) && str.startsWith(PaymentUtil.PAYMENT_RETURN_URL)) {
            this.paymentWebViewListener.onPaymentReturnUrlPageStarted(Boolean.TRUE);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) throws Throwable {
        super.onPageFinished(webView, str);
        if (this.loadError) {
            return;
        }
        webView.getSettings().setBlockNetworkLoads(false);
        BridgeUtil.loadJS(webView, BridgeWebView.jsName);
        if (this.webView.getStartupMessage() != null) {
            Iterator<Message> it = this.webView.getStartupMessage().iterator();
            while (it.hasNext()) {
                this.webView.dispatchMessage(it.next());
            }
            this.webView.setStartupMessage(null);
        }
        BridgeWebView.BridgeWebViewListener bridgeWebViewListener = this.bridgeWebViewListener;
        if (bridgeWebViewListener != null) {
            bridgeWebViewListener.onWebPageFinished();
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (!isPaymentWebView(webView)) {
            super.onPageStarted(webView, str, bitmap);
            BridgeWebView.BridgeWebViewListener bridgeWebViewListener = this.bridgeWebViewListener;
            if (bridgeWebViewListener != null) {
                this.loadError = false;
                bridgeWebViewListener.onWebPageStarted();
                return;
            }
            return;
        }
        if (str.contains(PaymentUtil.PAYMENT_RETURN_URL)) {
            this.paymentWebViewListener.onPaymentReturnUrlPageStarted(Boolean.TRUE);
        } else {
            if (str.contains(PaymentUtil.PAYMENT_FAILED_URL)) {
                this.paymentWebViewListener.onPaymentReturnUrlPageStarted(Boolean.FALSE);
                return;
            }
            super.onPageStarted(webView, str, bitmap);
            this.loadError = false;
            this.bridgeWebViewListener.onWebPageStarted();
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        redirectToErrorPage(webView, str2);
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String url = webView.getUrl();
        String string = webResourceRequest.getUrl().toString();
        redirectToErrorPage(webView, string);
        reportError(WEB_VIEW_REQUEST_FAIL_TRACK, url, -1, formatHttpErrorDetail(string, -1, webResourceError.getDescription().toString()));
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String url = webView.getUrl();
        String string = webResourceRequest.getUrl().toString();
        int statusCode = webResourceResponse.getStatusCode();
        reportError(WEB_VIEW_LOAD_FAIL_TRACK, url, statusCode, formatHttpErrorDetail(string, statusCode, webResourceResponse.getReasonPhrase()));
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.networkbench.agent.impl.instrumentation.NBSWebViewClient, android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url = TextUtils.isEmpty(webView.getUrl()) ? "unknown URL" : webView.getUrl();
        int primaryError = sslError.getPrimaryError();
        reportError(WEB_VIEW_LOAD_FAIL_TRACK, url, primaryError, formatHttpErrorDetail(sslError.getUrl(), primaryError, "SSL Error Code: " + sslError));
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    public void setBridgeWebViewListener(BridgeWebView.BridgeWebViewListener bridgeWebViewListener) {
        this.bridgeWebViewListener = bridgeWebViewListener;
    }

    public void setPaymentWebViewListener(PaymentWebViewListener paymentWebViewListener) {
        this.paymentWebViewListener = paymentWebViewListener;
    }

    public void setPostHeaderData(String str, String str2) {
        this.postHeaderData = str;
        this.cookie = str2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00aa  */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0092: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:10:0x0092 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) throws Throwable {
        DataOutputStream dataOutputStream;
        Exception e;
        Closeable closeable;
        if (!TextUtils.isEmpty(this.postHeaderData)) {
            Closeable closeable2 = null;
            try {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("User-Agent", this.webView.getUserAgent());
                    httpURLConnection.setRequestProperty("Cookie", REQUEST_COOKIE_PREFIX + this.cookie);
                    httpURLConnection.setRequestProperty(REQUEST_CONTENT_TYPE_KEY, REQUEST_CONTENT_TYPE_VALUE);
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        dataOutputStream.writeBytes(REQUEST_PARAM_VID_PREFIX + this.postHeaderData);
                        dataOutputStream.flush();
                        this.postHeaderData = null;
                        WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", httpURLConnection.getContentEncoding(), httpURLConnection.getInputStream());
                        Utils.close(dataOutputStream);
                        return webResourceResponse;
                    } catch (Exception e2) {
                        e = e2;
                        ExceptionHandler.normal(e).handleException();
                        if (dataOutputStream != null) {
                            Utils.close(dataOutputStream);
                        }
                        return super.shouldInterceptRequest(webView, str);
                    }
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    if (closeable2 != null) {
                        Utils.close(closeable2);
                    }
                    throw th;
                }
            } catch (Exception e3) {
                dataOutputStream = null;
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                if (closeable2 != null) {
                    Utils.close(closeable2);
                }
                throw th;
            }
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            str = URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        if (str.startsWith(BridgeUtil.DISNEY_RETURN_DATA)) {
            this.webView.handlerReturnData(str);
            return true;
        }
        if (str.startsWith(BridgeUtil.DISNEY_OVERRIDE_SCHEMA)) {
            this.webView.flushMessageQueue();
            return true;
        }
        if (str.startsWith(TEL_TYPE)) {
            BridgeWebView.BridgeWebViewListener bridgeWebViewListener = this.bridgeWebViewListener;
            if (bridgeWebViewListener != null) {
                bridgeWebViewListener.onPhoneCall(str);
            }
            return true;
        }
        if (!str.startsWith(MAIL_TYPE) && !str.startsWith(SMS_TYPE)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        BridgeWebView.BridgeWebViewListener bridgeWebViewListener2 = this.bridgeWebViewListener;
        if (bridgeWebViewListener2 != null) {
            bridgeWebViewListener2.onMessageSend(str);
        }
        return true;
    }
}
