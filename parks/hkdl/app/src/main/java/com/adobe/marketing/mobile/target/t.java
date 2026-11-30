package com.adobe.marketing.mobile.target;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Base64;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import ed.a0;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Instrumented
class t {
    private final a0 a;
    private final id.u b;
    private final rd.a c;
    private final Context d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;
    protected String i;
    private Boolean j = Boolean.FALSE;
    private String k;
    protected id.m<id.h> l;

    t(a0 a0Var, id.u uVar, rd.a aVar, Context context) {
        this.a = a0Var;
        this.b = uVar;
        this.c = aVar;
        this.d = context;
    }

    public static /* synthetic */ void a(t tVar, ed.o oVar) {
        tVar.getClass();
        if (oVar == null) {
            ed.t.b("Target", "TargetPreviewManager", "Target Preview unable to open connect to fetch webview", new Object[0]);
            tVar.j = Boolean.FALSE;
            return;
        }
        if (oVar.c() == 200) {
            String strA = td.k.a(oVar.getInputStream());
            if (!td.m.a(strA)) {
                tVar.h = strA;
                ed.t.a("Target", "TargetPreviewManager", "Successfully fetched webview for preview mode, response body %s", strA);
                tVar.c();
            }
        } else {
            ed.t.b("Target", "TargetPreviewManager", String.format("Failed to fetch preview webview with connection status %s, response body %s", Integer.valueOf(oVar.c()), oVar.d()), new Object[0]);
        }
        oVar.close();
        tVar.j = Boolean.FALSE;
    }

    private void b() {
        if (this.l != null) {
            ed.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Floating button already exists", new Object[0]);
            return;
        }
        AssetManager assets = this.d.getAssets();
        if (assets == null) {
            ed.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Unable to instantiate the floating button for target preview, cannot find button image", new Object[0]);
            return;
        }
        try {
            id.m<id.h> mVarA = this.b.a(new id.h(new md.d.a().d(BitmapFactoryInstrumentation.decodeStream(new ByteArrayInputStream(Base64.decode(td.k.a(assets.open("encoded_button_image.txt")), 0)))).a(), new q(this)), new td.d());
            this.l = mVarA;
            mVarA.show();
        } catch (Exception e) {
            ed.t.a("Target", "TargetPreviewManager", "createAndShowFloatingButton - Unable to instantiate the floating button for target preview %s", e.getMessage());
        }
    }

    private void c() {
        try {
            this.b.a(new id.j(new od.g.a().e(this.h).c("#FFFFFFF").b(1.0f).d(), new r(this)), new td.d()).show();
        } catch (Exception e) {
            ed.t.a("Target", "TargetPreviewManager", "createAndShowMessage - Unable to instantiate the full screen message for target preview %s", e.getMessage());
        }
    }

    private String h() {
        return new td.o().f(true).g(this.g).a("ui").a("admin").a(this.k).a("preview").c(NotificationUtils.KEY_TOKEN, this.f).e();
    }

    private boolean l(Map<String, String> map) {
        try {
            String str = map.get("at_preview_endpoint");
            if (td.m.a(str)) {
                ed.t.a("Target", "TargetPreviewManager", "setupTargetPreviewParameters - Using the Default endpoint", new Object[0]);
                this.g = "hal.testandtarget.omniture.com";
            } else {
                this.g = URLDecoder.decode(str, "UTF-8");
            }
        } catch (UnsupportedEncodingException e) {
            ed.t.a("Target", "TargetPreviewManager", "Decode error while extracting preview endpoint, Error %s", e);
        }
        try {
            String str2 = map.get("at_preview_token");
            if (!td.m.a(str2)) {
                this.f = URLDecoder.decode(str2, "UTF-8");
                return true;
            }
        } catch (UnsupportedEncodingException e2) {
            ed.t.a("Target", "TargetPreviewManager", "Decode error while extracting preview token, Error %s", e2);
        }
        return false;
    }

    protected void d(String str, String str2) {
        if (this.a == null) {
            ed.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, NetworkServices is not available.", new Object[0]);
            return;
        }
        if (this.b == null) {
            ed.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UIService is not available.", new Object[0]);
            return;
        }
        if (this.c == null) {
            ed.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, UriOpening is not available.", new Object[0]);
            return;
        }
        this.k = str;
        if (td.m.a(str2)) {
            ed.t.f("Target", "TargetPreviewManager", "enterPreviewModeWithDeepLinkParams - Unable to enter preview mode with empty/invalid url", new Object[0]);
            return;
        }
        try {
            Map<String, String> mapA = z.a(URI.create(str2).getRawQuery());
            if (z.d(mapA)) {
                ed.t.f("Target", "TargetPreviewManager", String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode. Cannot retrieve preview token from provided deeplink : %s", str2), new Object[0]);
            } else if (l(mapA)) {
                b();
                e();
            }
        } catch (IllegalArgumentException e) {
            ed.t.f("Target", "TargetPreviewManager", String.format("enterPreviewModeWithDeepLinkParams - Unable to enter preview mode, Invalid deep link provided, %s. Error (%s)", str2, e.getMessage()), new Object[0]);
        }
    }

    protected void e() {
        if (this.j.booleanValue()) {
            ed.t.a("Target", "TargetPreviewManager", "fetchWebView - TargetPreview was already initialized. Fetching webView in progress.", new Object[0]);
            return;
        }
        this.j = Boolean.TRUE;
        String strH = h();
        ed.t.a("Target", "TargetPreviewManager", "fetchWebView - Sending preview request to url %s", strH);
        HashMap map = new HashMap();
        map.put("Accept", "text/html");
        map.put("Content-Type", "application/x-www-form-urlencoded");
        this.a.a(new ed.x(strH, ed.r.GET, null, map, 2, 2), new ed.w() { // from class: com.adobe.marketing.mobile.target.s
            @Override // ed.w
            public final void a(ed.o oVar) {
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

    protected void i(id.m<id.j> mVar, String str) {
        mVar.dismiss();
        try {
            URI uriCreate = URI.create(str);
            if (!"adbinapp".equals(uriCreate.getScheme())) {
                ed.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Provided deeplink scheme is not equal to the target scheme", new Object[0]);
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
                    ed.t.f("Target", "TargetPreviewManager", String.format("previewConfirmedWithUrl - Target Preview URL does not have preview query parameter : URL : %s", rawQuery), new Object[0]);
                    return;
                }
                String str2 = mapA.get("at_preview_params");
                try {
                    if (!td.m.a(str2)) {
                        this.e = URLDecoder.decode(str2, "UTF-8");
                    }
                } catch (UnsupportedEncodingException e) {
                    ed.t.b("Target", "TargetPreviewManager", "Unable to URL decode the preview parameters, Error %s", e);
                }
                if (td.m.a(this.i)) {
                    ed.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Empty Preview restart url", new Object[0]);
                } else {
                    if (this.c.a(this.i)) {
                        return;
                    }
                    ed.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Failed to load given preview restart url %s", this.i);
                }
            }
        } catch (Exception unused) {
            ed.t.a("Target", "TargetPreviewManager", "previewConfirmedWithUrl - Invalid URL obtained from Target Preview Message %s", str);
        }
    }

    protected void j() {
        this.f = null;
        this.h = null;
        this.g = null;
        this.i = null;
        this.e = null;
        id.m<id.h> mVar = this.l;
        if (mVar != null) {
            mVar.dismiss();
            this.l = null;
        }
    }

    protected void k(String str) {
        this.i = str;
    }
}
