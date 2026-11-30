package com.disney.wdpro.hybrid_framework.bridge;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.media3.common.MimeTypes;
import com.disney.wdpro.hybrid_framework.hybridactions.utils.ProgressAlertAction;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSWebLoadInstrument;
import com.sensorsdata.analytics.android.sdk.jsbridge.JSHookAop;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class BridgeUtil {
    public static final String CALLBACK_ID_FORMAT = "JAVA_CB_%s";
    public static final String DISNEY_FETCH_QUEUE = "disneybridge://return/_fetchQueue/";
    public static final String DISNEY_OVERRIDE_SCHEMA = "disneybridge://";
    public static final String DISNEY_RETURN_DATA = "disneybridge://return/";
    public static final String EMPTY_STR = "";
    public static final String JAVASCRIPT_STR = "javascript:";
    public static final String JS_FETCH_QUEUE_FROM_JAVA = "javascript:DisneyJSBridge._fetchQueue();";
    public static final String JS_HANDLE_MESSAGE_FROM_JAVA = "javascript:DisneyJSBridge._handleMessageFromNative('%s');";
    public static final String SPLIT_MARK = "/";
    public static final String UNDERLINE_STR = "_";

    public static String getDataFromReturnUrl(String str) {
        if (str.startsWith(DISNEY_FETCH_QUEUE)) {
            return str.replace(DISNEY_FETCH_QUEUE, "");
        }
        String[] strArrSplit = str.replace(DISNEY_RETURN_DATA, "").split("/");
        if (strArrSplit.length < 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]);
        }
        return sb.toString();
    }

    public static String getFunctionFromReturnUrl(String str) {
        String[] strArrSplit = str.replace(DISNEY_RETURN_DATA, "").split("/");
        if (strArrSplit.length >= 1) {
            return strArrSplit[0];
        }
        return null;
    }

    public static void loadJS(WebView webView, String str) throws Throwable {
        String str2 = JAVASCRIPT_STR + read(webView.getContext(), str);
        JSHookAop.loadUrl(webView, str2);
        NBSWebLoadInstrument.loadUrl((View) webView, str2);
    }

    public static String parseFunctionName(String str) {
        return str.replace("javascript:DisneyJSBridge.", "").replaceAll("\\(.*\\);", "");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String read(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        String line;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                    StringBuilder sb = new StringBuilder();
                    do {
                        line = bufferedReader.readLine();
                        if (line != null && !line.matches("^\\s*\\/\\/.*")) {
                            sb.append(line);
                        }
                    } while (line != null);
                    bufferedReader.close();
                    inputStreamOpen.close();
                    String string = sb.toString();
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                    return string;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static void webViewLoadJs(WebView webView, String str) {
        String str2 = JAVASCRIPT_STR + (("var newscript = document.createElement(\"script\");newscript.src=\"" + str + "\";") + "document.scripts[0].parentNode.insertBefore(newscript,document.scripts[0]);");
        JSHookAop.loadUrl(webView, str2);
        if (webView == null) {
            webView.loadUrl(str2);
        } else {
            NBSWebLoadInstrument.loadUrl((View) webView, str2);
        }
    }

    public String getMimeType(String str) {
        if (!str.contains(".")) {
            return "text/plain";
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf <= -1) {
            return "text/plain";
        }
        int iIndexOf = str.indexOf("?");
        int i = iLastIndexOf + 1;
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        String strSubstring = str.substring(i, iIndexOf);
        strSubstring.getClass();
        switch (strSubstring) {
            case "js":
                return "text/javascript";
            case "css":
                return "text/css";
            case "gif":
                return "image/gif";
            case "jpg":
                return "image/jpg";
            case "png":
                return MimeTypes.IMAGE_PNG;
            case "html":
                return ProgressAlertAction.MINI_TYPE;
            default:
                return "text/plain";
        }
    }
}
