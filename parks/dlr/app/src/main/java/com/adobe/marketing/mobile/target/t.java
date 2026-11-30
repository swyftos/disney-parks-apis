package com.adobe.marketing.mobile.target;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Base64;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import ld.a0;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Instrumented
class t {
    private final a0 a;
    private final pd.u b;
    private final yd.a c;
    private final Context d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;
    protected String i;
    private Boolean j = Boolean.FALSE;
    private String k;
    protected pd.m<pd.h> l;

    t(a0 a0Var, pd.u uVar, yd.a aVar, Context context) {
        this.a = a0Var;
        this.b = uVar;
        this.c = aVar;
        this.d = context;
    }

    public static /* synthetic */ void a(t tVar, ld.o oVar) {
        tVar.getClass();
        if (oVar == null) {
            ld.t.b("Target", "TargetPreviewManager", "Target Preview unable to open connect to fetch webview", new Object[0]);
            tVar.j = Boolean.FALSE;
            return;
        }
        if (oVar.getResponseCode() == 200) {
            String strA = ae.k.a(oVar.getInputStream());
            if (!ae.m.a(strA)) {
                tVar.h = strA;
                ld.t.a("Target", "TargetPreviewManager", "Successfully fetched webview for preview mode, response body %s", strA);
                tVar.c();
            }
        } else {
            ld.t.b("Target", "TargetPreviewManager", String.format("Failed to fetch preview webview with connection status %s, response body %s", Integer.valueOf(oVar.getResponseCode()), oVar.c()), new Object[0]);
        }
        oVar.close();
        tVar.j = Boolean.FALSE;
    }

    private void b() {
        if (this.l != null) {
            ld.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Floating button already exists", new Object[0]);
            return;
        }
        AssetManager assets = this.d.getAssets();
        if (assets == null) {
            ld.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Unable to instantiate the floating button for target preview, cannot find button image", new Object[0]);
            return;
        }
        try {
            pd.m<pd.h> mVarA = this.b.a(new pd.h(new td.d.a().d(BitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(Base64.decode(ae.k.a(assets.open("encoded_button_image.txt")), 0)))).a(), new q(this)), new ae.d());
            this.l = mVarA;
            mVarA.show();
        } catch (Exception e) {
            ld.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Unable to instantiate the floating button for target preview %s", e.getMessage());
        }
    }

    private void c() {
        try {
            this.b.a(new pd.j(new vd.g.a().e(this.h).c("#FFFFFFF").b(1.0f).d(), new r(this)), new ae.d()).show();
        } catch (Exception e) {
            ld.t.a("Target", "TargetPreviewManager", "createAndShowMessage - Unable to instantiate the full screen message for target preview %s", e.getMessage());
        }
    }

    private String h() {
        return new ae.o().f(true).g(this.g).a("ui").a("admin").a(this.k).a("preview").c(NotificationUtils.KEY_TOKEN, this.f).e();
    }

    private boolean l(Map<String, String> map) {
        try {
            String str = map.get("at_preview_endpoint");
            if (ae.m.a(str)) {
                ld.t.a("Target", "TargetPreviewManager", "setupTargetPreviewParameters - Using the Default endpoint", new Object[0]);
                this.g = "hal.testandtarget.omniture.com";
            } else {
                this.g = URLDecoder.decode(str, "UTF-8");
            }
        } catch (UnsupportedEncodingException e) {
            ld.t.a("Target", "TargetPreviewManager", "Decode error while extracting preview endpoint, Error %s", e);
        }
        try {
            String str2 = map.get("at_preview_token");
            if (!ae.m.a(str2)) {
                this.f = URLDecoder.decode(str2, "UTF-8");
                return true;
            }
        } catch (UnsupportedEncodingException e2) {
            ld.t.a("Target", "TargetPreviewManager", "Decode error while extracting preview token, Error %s", e2);
        }
        return false;
    }

    protected void d(String str, String str2) {
        if (this.a == null) {
            ld.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, NetworkServices is not available.", new Object[0]);
            return;
        }
        if (this.b == null) {
            ld.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UIService is not available.", new Object[0]);
            return;
        }
        if (this.c == null) {
            ld.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UriOpening is not available.", new Object[0]);
            return;
        }
        this.k = str;
        if (ae.m.a(str2)) {
            ld.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode with empty/invalid url", new Object[0]);
            return;
        }
        try {
            Map<String, String> mapA = z.a(URI.create(str2).getRawQuery());
            if (z.d(mapA)) {
                ld.t.f("Target", "TargetPreviewManager", String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode. Cannot retrieve preview token from provided deeplink : %s", str2), new Object[0]);
            } else if (l(mapA)) {
                b();
                e();
            }
        } catch (IllegalArgumentException e) {
            ld.t.f("Target", "TargetPreviewManager", String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, Invalid deep link provided, %s. Error (%s)", str2, e.getMessage()), new Object[0]);
        }
    }

    protected void e() {
        if (this.j.booleanValue()) {
            ld.t.a("Target", "TargetPreviewManager", "fetchWebView - TargetPreview was already initialized. Fetching webView in progress.", new Object[0]);
            return;
        }
        this.j = Boolean.TRUE;
        String strH = h();
        ld.t.a("Target", "TargetPreviewManager", "fetchWebView - Sending preview request to url %s", strH);
        HashMap map = new HashMap();
        map.put("Accept", "text/html");
        map.put("Content-Type", "application/x-www-form-urlencoded");
        this.a.a(new ld.x(strH, ld.r.GET, null, map, 2, 2), new ld.w() { // from class: com.adobe.marketing.mobile.target.s
            @Override // ld.w
            public final void a(ld.o oVar) {
                t.a(this.a, oVar);
            }
        });
    }

    protected String f() {
        return this.e;
    }

    protected String g() {
        return this.f;
    }

    protected void i(pd.m<pd.j> mVar, String str) {
        mVar.dismiss();
        try {
            URI uriCreate = URI.create(str);
            if (!"adbinapp".equals(uriCreate.getScheme())) {
                ld.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Provided deeplink scheme is not equal to the target scheme", new Object[0]);
                return;
            }
            String host = uriCreate.getHost();
            if ("cancel".equals(host)) {
                j();
                return;
            }
            if ("confirm".equals(host)) {
                String rawQuery = uriCreate.getRawQuery();
                Map<String, String> mapA = z.a(rawQuery);
                if (z.d(mapA)) {
                    ld.t.f("Target", "TargetPreviewManager", String.format("previewConfirmedWithUrl - Target Preview URL does not have preview query parameter : URL : %s", rawQuery), new Object[0]);
                    return;
                }
                String str2 = mapA.get("at_preview_params");
                try {
                    if (!ae.m.a(str2)) {
                        this.e = URLDecoder.decode(str2, "UTF-8");
                    }
                } catch (UnsupportedEncodingException e) {
                    ld.t.b("Target", "TargetPreviewManager", "Unable to URL decode the preview parameters, Error %s", e);
                }
                if (ae.m.a(this.i)) {
                    ld.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Empty Preview restart url", new Object[0]);
                } else {
                    if (this.c.a(this.i)) {
                        return;
                    }
                    ld.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Failed to load given preview restart url %s", this.i);
                }
            }
        } catch (Exception unused) {
            ld.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Invalid URL obtained from Target Preview Message %s", str);
        }
    }

    protected void j() {
        this.f = null;
        this.h = null;
        this.g = null;
        this.i = null;
        this.e = null;
        pd.m<pd.h> mVar = this.l;
        if (mVar != null) {
            mVar.dismiss();
            this.l = null;
        }
    }

    protected void k(String str) {
        this.i = str;
    }
}
