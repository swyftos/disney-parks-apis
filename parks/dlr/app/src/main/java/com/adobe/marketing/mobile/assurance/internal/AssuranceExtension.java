package com.adobe.marketing.mobile.assurance.internal;

import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.adobe.marketing.mobile.Event;
import com.adobe.marketing.mobile.Extension;
import com.adobe.marketing.mobile.ExtensionApi;
import com.adobe.marketing.mobile.ExtensionEventListener;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.SharedStateResolution;
import com.adobe.marketing.mobile.SharedStateResult;
import com.adobe.marketing.mobile.SharedStateStatus;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public final class AssuranceExtension extends Extension {
    private static final long e = TimeUnit.SECONDS.toMillis(5);
    private static boolean f = true;
    private final d0 b;
    private final y c;
    private final e d;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (AssuranceExtension.f) {
                AssuranceExtension.this.r();
            }
        }
    }

    class b extends HashMap<String, Object> {
        final /* synthetic */ String a;
        final /* synthetic */ SharedStateResult b;

        b(String str, SharedStateResult sharedStateResult) {
            this.a = str;
            this.b = sharedStateResult;
            put(str, sharedStateResult.b());
        }
    }

    AssuranceExtension(ExtensionApi extensionApi) {
        this(extensionApi, new d0(extensionApi), new e(MobileCore.g()), (List<q>) Collections.unmodifiableList(Arrays.asList(new t(), new v(), new r(), new s())));
    }

    private boolean l() {
        return this.c.f();
    }

    private void p(Event event, Map<String, Object> map) {
        SharedStateResult sharedStateResultG;
        String str;
        Map<String, Object> mapO = event.o();
        if (e0.h(mapO)) {
            ld.t.f("Assurance", "AssuranceExtension", "EventData for shared state change event is null. Ignoring event", new Object[0]);
            return;
        }
        try {
            String strE = ae.b.e(mapO, "stateowner");
            if ("Shared state change (XDM)".equals(event.q())) {
                sharedStateResultG = a().h(strE, event, false, SharedStateResolution.ANY);
                str = "xdm.state.data";
            } else {
                sharedStateResultG = a().g(strE, event, false, SharedStateResolution.ANY);
                str = "state.data";
            }
            if (sharedStateResultG != null && sharedStateResultG.a() == SharedStateStatus.SET) {
                map.put("metadata", new b(str, sharedStateResultG));
                this.c.e(new k("generic", map));
            }
        } catch (ae.c e2) {
            ld.t.f("Assurance", "AssuranceExtension", "Unable to extract state owner from shared state change event: " + e2.getLocalizedMessage(), new Object[0]);
        }
    }

    private void q() {
        String strF = this.b.f();
        if (ae.m.a(strF)) {
            return;
        }
        this.b.k(strF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        ld.t.a("Assurance", "AssuranceExtension", "Timeout - Assurance did not receive deeplink to start Assurance session within 5 seconds. Shutting down Assurance extension", new Object[0]);
        this.c.g(true);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String b() {
        return "Assurance";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String e() {
        return "com.adobe.assurance";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected String f() {
        return "3.0.7";
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void g() {
        super.g();
        a().j("com.adobe.eventType._wildcard_", "com.adobe.eventSource._wildcard_", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.assurance.internal.l
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.n(event);
            }
        });
        a().j("com.adobe.eventType.assurance", "com.adobe.eventSource.requestContent", new ExtensionEventListener() { // from class: com.adobe.marketing.mobile.assurance.internal.m
            @Override // com.adobe.marketing.mobile.ExtensionEventListener
            public final void a(Event event) {
                this.a.m(event);
            }
        });
        a().j("com.adobe.eventType.places", "com.adobe.eventSource.requestContent", new o(this));
        a().j("com.adobe.eventType.places", "com.adobe.eventSource.responseContent", new p(this));
        q();
        if (l()) {
            return;
        }
        new Timer().schedule(new a(), e);
        ld.t.a("Assurance", "AssuranceExtension", String.format("Assurance extension version %s is successfully registered", "3.0.7"), new Object[0]);
    }

    @Override // com.adobe.marketing.mobile.Extension
    protected void h() {
        super.h();
    }

    @Override // com.adobe.marketing.mobile.Extension
    public boolean i(Event event) {
        return true;
    }

    void m(Event event) {
        Map<String, Object> mapO = event.o();
        if (ae.b.l(mapO, "quickConnect", false)) {
            s();
            return;
        }
        String strQ = ae.b.q(mapO, "startSessionURL", "");
        if (ae.m.a(strQ)) {
            ld.t.f("Assurance", "AssuranceExtension", "Unable to process start session event. Could find start session URL or quick connect flag in the event", new Object[0]);
        } else {
            t(strQ);
        }
    }

    void n(Event event) {
        this.b.i(event);
        HashMap map = new HashMap();
        map.put("ACPExtensionEventName", event.q());
        map.put("ACPExtensionEventType", event.w().toLowerCase());
        map.put("ACPExtensionEventSource", event.t().toLowerCase());
        map.put("ACPExtensionEventUniqueIdentifier", event.x());
        map.put("ACPExtensionEventData", event.o());
        String strR = event.r();
        if (!ae.m.a(strR)) {
            map.put("ACPExtensionEventParentIdentifier", strR);
        }
        if ("com.adobe.eventSource.sharedState".equalsIgnoreCase(event.t())) {
            p(event, map);
        } else {
            this.c.e(new k("generic", map));
        }
    }

    void o(j jVar, String str) {
        x xVarD = this.c.d();
        if (xVarD != null) {
            xVarD.o(jVar, str);
        }
    }

    void s() {
        f = false;
        Application applicationB = ld.k0.f().a().b();
        if (applicationB == null || !e0.g(applicationB)) {
            ld.t.f("Assurance", "AssuranceExtension", "startSession() API is available only on debug builds.", new Object[0]);
            return;
        }
        if (this.c.d() != null) {
            ld.t.a("Assurance", "AssuranceExtension", "Unable to start Assurance session. Session already exists", new Object[0]);
            return;
        }
        d.appState.e(new com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.QuickConnect(g.PROD)));
        Intent intent = new Intent(applicationB, (Class<?>) AssuranceActivity.class);
        intent.addFlags(65536);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        applicationB.startActivity(intent);
    }

    void t(String str) {
        f = false;
        y yVar = this.c;
        if (yVar == null) {
            ld.t.f("Assurance", "AssuranceExtension", "Unable to start Assurance session. Make sure Assurance Extension is registered before startSession() is called.", new Object[0]);
            return;
        }
        if (yVar.d() != null) {
            ld.t.a("Assurance", "AssuranceExtension", "Unable to start Assurance session. Session already exists", new Object[0]);
            return;
        }
        if (ae.m.a(str)) {
            ld.t.f("Assurance", "AssuranceExtension", "Unable to start Assurance session. Obtained null or empty deeplink url", new Object[0]);
            return;
        }
        Uri uri = Uri.parse(str);
        String strD = e0.d(uri);
        if (ae.m.a(strD)) {
            ld.t.f("Assurance", "AssuranceExtension", String.format("Unable to start Assurance session. The assurance sessionId obtained deeplink is invalid. Deeplink : %s", str), new Object[0]);
            return;
        }
        g gVarA = e0.a(uri.getQueryParameter("env"));
        Application applicationG = MobileCore.g();
        if (applicationG == null) {
            ld.t.f("Assurance", "AssuranceExtension", "Unable to start Assurance session. Host application is null", new Object[0]);
            return;
        }
        d.appState.e(new com.adobe.marketing.mobile.assurance.internal.a.b.Authorizing(new com.adobe.marketing.mobile.assurance.internal.a.AbstractC0019a.PinConnect(strD, gVarA)));
        Intent intent = new Intent(applicationG, (Class<?>) AssuranceActivity.class);
        intent.addFlags(65536);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        applicationG.startActivity(intent);
    }

    AssuranceExtension(ExtensionApi extensionApi, d0 d0Var, e eVar, List<q> list) {
        this(extensionApi, d0Var, eVar, new y(MobileCore.g(), d0Var, list, eVar));
    }

    AssuranceExtension(ExtensionApi extensionApi, d0 d0Var, e eVar, y yVar) {
        super(extensionApi);
        this.b = d0Var;
        this.d = eVar;
        this.c = yVar;
    }
}
