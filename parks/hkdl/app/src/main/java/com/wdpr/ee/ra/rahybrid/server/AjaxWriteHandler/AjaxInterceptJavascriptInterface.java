package com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler;

import android.content.Context;
import android.webkit.JavascriptInterface;
import bq0.c;
import com.wdpr.ee.ra.rahybrid.CustomWebViewClient;
import com.wdpr.ee.ra.rahybrid.util.WriteHandlingUtil;
import java.io.IOException;
import org.jsoup.nodes.f;
import yp0.a;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class AjaxInterceptJavascriptInterface {
    public static final String HEAD = "head";
    public static final String INTERCEPTHEADER_HTML = "interceptheader.html";
    private static String interceptHeader;
    private CustomWebViewClient mWebViewClient;

    public AjaxInterceptJavascriptInterface(CustomWebViewClient customWebViewClient) {
        this.mWebViewClient = customWebViewClient;
    }

    public static String enableIntercept(Context context, byte[] bArr) throws IOException {
        if (interceptHeader == null) {
            interceptHeader = new String(WriteHandlingUtil.consumeInputStream(context.getAssets().open(INTERCEPTHEADER_HTML)));
        }
        f fVarA = a.a(new String(bArr));
        fVarA.S0().k(true);
        c cVarS0 = fVarA.s0(HEAD);
        if (cVarS0.size() > 0) {
            cVarS0.get(0).G0(interceptHeader);
        }
        return fVarA.toString();
    }

    @JavascriptInterface
    public void customAjax(String str, String str2) {
        this.mWebViewClient.addAjaxRequest(str, str2);
    }
}
