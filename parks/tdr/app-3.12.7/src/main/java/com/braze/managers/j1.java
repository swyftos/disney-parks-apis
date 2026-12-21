package com.braze.managers;

import android.app.AlarmManager;
import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.storage.b3;
import com.braze.storage.h3;
import com.braze.storage.k1;
import com.braze.storage.m2;
import com.braze.storage.n3;
import com.braze.storage.s2;
import com.braze.storage.v2;
import com.braze.storage.w1;
import com.braze.storage.w2;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j1 implements r0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f24113A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final k0 f24114B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final j f24115C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final com.braze.storage.p f24116D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final com.braze.requests.i f24117E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final com.braze.requests.framework.g f24118F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final com.braze.triggers.managers.f f24119G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f24121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f24122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f24123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f24124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f24125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f24127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v2 f24128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.braze.storage.t0 f24129j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.requests.util.a f24130k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n3 f24131l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.braze.storage.v0 f24132m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.braze.events.d f24133n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b3 f24134o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g0 f24135p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.braze.events.a f24136q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.braze.dispatch.f f24137r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w f24138s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h0 f24139t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y0 f24140u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s2 f24141v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m2 f24142w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final w2 f24143x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final r f24144y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final BrazeGeofenceManager f24145z;

    public j1(Context applicationContext, com.braze.configuration.e offlineUserStorageProvider, BrazeConfigurationProvider configurationProvider, com.braze.events.e externalEventPublisher, o0 deviceIdProvider, q0 registrationDataProvider, v0 pushDeliveryManager, boolean z10, boolean z11, n0 deviceDataProvider, boolean z12) {
        com.braze.storage.v0 v0Var;
        Context context;
        com.braze.storage.v0 v0Var2;
        C4448t.f(applicationContext, "applicationContext");
        C4448t.f(offlineUserStorageProvider, "offlineUserStorageProvider");
        C4448t.f(configurationProvider, "configurationProvider");
        C4448t.f(externalEventPublisher, "externalEventPublisher");
        C4448t.f(deviceIdProvider, "deviceIdProvider");
        C4448t.f(registrationDataProvider, "registrationDataProvider");
        C4448t.f(pushDeliveryManager, "pushDeliveryManager");
        C4448t.f(deviceDataProvider, "deviceDataProvider");
        this.f24120a = applicationContext;
        this.f24121b = configurationProvider;
        this.f24122c = deviceIdProvider;
        this.f24123d = pushDeliveryManager;
        this.f24124e = deviceDataProvider;
        this.f24125f = z12;
        String strA = offlineUserStorageProvider.a();
        this.f24126g = strA;
        String str = configurationProvider.getBrazeApiKey().f24275a;
        this.f24127h = str;
        v2 v2Var = new v2(applicationContext);
        this.f24128i = v2Var;
        com.braze.storage.t0 t0Var = new com.braze.storage.t0(applicationContext);
        this.f24129j = t0Var;
        com.braze.requests.util.a aVar = new com.braze.requests.util.a(applicationContext);
        this.f24130k = aVar;
        com.braze.events.d dVar = new com.braze.events.d(v2Var, t0Var, true);
        this.f24133n = dVar;
        b3 b3Var = new b3(applicationContext, str, dVar);
        this.f24134o = b3Var;
        this.f24135p = new g0(applicationContext, strA, str, b3Var, dVar, new com.braze.communication.dust.i(), new com.braze.requests.util.b(b3Var.j(), b3Var.k(), b3Var.k(), b3Var.l()));
        new h1(b3Var, dVar, applicationContext);
        k1 k1Var = new k1(new h3(applicationContext, strA, str), dVar);
        com.braze.dispatch.f fVar = new com.braze.dispatch.f(applicationContext, dVar, new com.braze.dispatch.a(applicationContext));
        this.f24137r = fVar;
        Object systemService = applicationContext.getSystemService("alarm");
        C4448t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        w wVar = new w(applicationContext, k1Var, dVar, externalEventPublisher, (AlarmManager) systemService, configurationProvider.getSessionTimeoutSeconds(), configurationProvider.isSessionStartBasedTimeoutEnabled());
        this.f24138s = wVar;
        h0 h0Var = new h0(new w1(new com.braze.storage.j(applicationContext, strA, str), dVar));
        this.f24139t = h0Var;
        y0 y0Var = new y0(applicationContext, str, strA, dVar, b3Var);
        this.f24140u = y0Var;
        this.f24141v = new s2(applicationContext, strA, str);
        s sVar = new s(applicationContext, dVar, b3Var);
        m2 m2Var = new m2(applicationContext, str, strA);
        this.f24142w = m2Var;
        w2 w2Var = new w2(applicationContext, strA, str);
        this.f24143x = w2Var;
        r rVar = new r(applicationContext, strA, str, wVar, dVar, configurationProvider, b3Var, h0Var, sVar, v2Var, y0Var, pushDeliveryManager, m2Var, t0Var);
        this.f24144y = rVar;
        BrazeGeofenceManager brazeGeofenceManager = new BrazeGeofenceManager(applicationContext, str, rVar, configurationProvider, b3Var, dVar);
        this.f24145z = brazeGeofenceManager;
        p pVar = new p(applicationContext, rVar, configurationProvider);
        this.f24113A = pVar;
        k0 k0Var = new k0(applicationContext, str, strA, dVar, externalEventPublisher, b3Var, rVar);
        this.f24114B = k0Var;
        j jVar = new j(applicationContext, str, strA, dVar, externalEventPublisher, b3Var, rVar);
        this.f24115C = jVar;
        com.braze.storage.p pVar2 = new com.braze.storage.p(applicationContext, strA, str, rVar, "41.0.0");
        this.f24116D = pVar2;
        int i10 = com.braze.communication.c.f23740a;
        com.braze.requests.v vVar = new com.braze.requests.v(new com.braze.communication.e(new com.braze.communication.b(com.braze.communication.c.f23740a)), dVar, externalEventPublisher, b3Var, pVar2, rVar, aVar);
        this.f24117E = new com.braze.requests.i(dVar, rVar);
        com.braze.requests.framework.g gVar = new com.braze.requests.framework.g(new com.braze.dispatch.h(this), vVar, z10, z12);
        this.f24118F = gVar;
        com.braze.triggers.managers.f fVar2 = new com.braze.triggers.managers.f(applicationContext, rVar, dVar, externalEventPublisher, configurationProvider, strA, str, gVar);
        this.f24119G = fVar2;
        if (C4448t.a(strA, "")) {
            v0Var = null;
            context = applicationContext;
            n3 n3Var = new n3(context, registrationDataProvider, v2Var, t0Var, null, null);
            C4448t.f(n3Var, "<set-?>");
            this.f24131l = n3Var;
            com.braze.storage.v0 v0Var3 = new com.braze.storage.v0(context, null, null);
            C4448t.f(v0Var3, "<set-?>");
            this.f24132m = v0Var3;
        } else {
            v0Var = null;
            context = applicationContext;
            n3 n3Var2 = new n3(context, registrationDataProvider, v2Var, t0Var, strA, str);
            C4448t.f(n3Var2, "<set-?>");
            this.f24131l = n3Var2;
            com.braze.storage.v0 v0Var4 = new com.braze.storage.v0(context, strA, str);
            C4448t.f(v0Var4, "<set-?>");
            this.f24132m = v0Var4;
        }
        synchronized (fVar) {
            try {
                fVar.f23828l = z11;
                fVar.b();
                if (z11) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        n3 n3VarD = d();
        com.braze.storage.v0 v0Var5 = this.f24132m;
        if (v0Var5 != null) {
            v0Var2 = v0Var5;
        } else {
            C4448t.w("deviceCache");
            v0Var2 = v0Var;
        }
        this.f24136q = new com.braze.events.a(context, pVar, dVar, rVar, n3VarD, v0Var2, fVar2, fVar2.f24952h, h0Var, brazeGeofenceManager, externalEventPublisher, configurationProvider, pVar2, w2Var, b3Var, k0Var, pushDeliveryManager, jVar);
    }

    public final String a() {
        return this.f24127h;
    }

    public final Context b() {
        return this.f24120a;
    }

    public final String c() {
        return this.f24126g;
    }

    public final n3 d() {
        n3 n3Var = this.f24131l;
        if (n3Var != null) {
            return n3Var;
        }
        C4448t.w("userCache");
        return null;
    }
}
