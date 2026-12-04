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
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j1 implements r0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final p f14635A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final k0 f14636B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final j f14637C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final com.braze.storage.p f14638D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final com.braze.requests.i f14639E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final com.braze.requests.framework.g f14640F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final com.braze.triggers.managers.f f14641G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BrazeConfigurationProvider f14643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o0 f14644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f14645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n0 f14646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f14648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f14649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v2 f14650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.braze.storage.t0 f14651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.braze.requests.util.a f14652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n3 f14653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.braze.storage.v0 f14654m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.braze.events.d f14655n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b3 f14656o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final g0 f14657p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.braze.events.a f14658q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.braze.dispatch.f f14659r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final w f14660s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final h0 f14661t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y0 f14662u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s2 f14663v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m2 f14664w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final w2 f14665x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final r f14666y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final BrazeGeofenceManager f14667z;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public j1(Context context, com.braze.configuration.e eVar, BrazeConfigurationProvider brazeConfigurationProvider, com.braze.events.e eVar2, o0 o0Var, q0 q0Var, v0 v0Var, boolean z4, boolean z5, n0 n0Var, boolean z6) throws NoWhenBranchMatchedException {
        com.braze.storage.v0 v0Var2;
        Context context2;
        com.braze.storage.v0 v0Var3;
        kotlin.jvm.internal.t.f(context, "applicationContext");
        kotlin.jvm.internal.t.f(eVar, "offlineUserStorageProvider");
        kotlin.jvm.internal.t.f(brazeConfigurationProvider, "configurationProvider");
        kotlin.jvm.internal.t.f(eVar2, "externalEventPublisher");
        kotlin.jvm.internal.t.f(o0Var, "deviceIdProvider");
        kotlin.jvm.internal.t.f(q0Var, "registrationDataProvider");
        kotlin.jvm.internal.t.f(v0Var, "pushDeliveryManager");
        kotlin.jvm.internal.t.f(n0Var, "deviceDataProvider");
        this.f14642a = context;
        this.f14643b = brazeConfigurationProvider;
        this.f14644c = o0Var;
        this.f14645d = v0Var;
        this.f14646e = n0Var;
        this.f14647f = z6;
        String strA = eVar.a();
        this.f14648g = strA;
        String str = brazeConfigurationProvider.getBrazeApiKey().f14797a;
        this.f14649h = str;
        v2 v2Var = new v2(context);
        this.f14650i = v2Var;
        com.braze.storage.t0 t0Var = new com.braze.storage.t0(context);
        this.f14651j = t0Var;
        com.braze.requests.util.a aVar = new com.braze.requests.util.a(context);
        this.f14652k = aVar;
        com.braze.events.d dVar = new com.braze.events.d(v2Var, t0Var, true);
        this.f14655n = dVar;
        b3 b3Var = new b3(context, str, dVar);
        this.f14656o = b3Var;
        this.f14657p = new g0(context, strA, str, b3Var, dVar, new com.braze.communication.dust.i(), new com.braze.requests.util.b(b3Var.j(), b3Var.k(), b3Var.k(), b3Var.l()));
        new h1(b3Var, dVar, context);
        k1 k1Var = new k1(new h3(context, strA, str), dVar);
        com.braze.dispatch.f fVar = new com.braze.dispatch.f(context, dVar, new com.braze.dispatch.a(context));
        this.f14659r = fVar;
        Object systemService = context.getSystemService("alarm");
        kotlin.jvm.internal.t.d(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        w wVar = new w(context, k1Var, dVar, eVar2, (AlarmManager) systemService, brazeConfigurationProvider.getSessionTimeoutSeconds(), brazeConfigurationProvider.isSessionStartBasedTimeoutEnabled());
        this.f14660s = wVar;
        h0 h0Var = new h0(new w1(new com.braze.storage.j(context, strA, str), dVar));
        this.f14661t = h0Var;
        y0 y0Var = new y0(context, str, strA, dVar, b3Var);
        this.f14662u = y0Var;
        this.f14663v = new s2(context, strA, str);
        s sVar = new s(context, dVar, b3Var);
        m2 m2Var = new m2(context, str, strA);
        this.f14664w = m2Var;
        w2 w2Var = new w2(context, strA, str);
        this.f14665x = w2Var;
        r rVar = new r(context, strA, str, wVar, dVar, brazeConfigurationProvider, b3Var, h0Var, sVar, v2Var, y0Var, v0Var, m2Var, t0Var);
        this.f14666y = rVar;
        BrazeGeofenceManager brazeGeofenceManager = new BrazeGeofenceManager(context, str, rVar, brazeConfigurationProvider, b3Var, dVar);
        this.f14667z = brazeGeofenceManager;
        p pVar = new p(context, rVar, brazeConfigurationProvider);
        this.f14635A = pVar;
        k0 k0Var = new k0(context, str, strA, dVar, eVar2, b3Var, rVar);
        this.f14636B = k0Var;
        j jVar = new j(context, str, strA, dVar, eVar2, b3Var, rVar);
        this.f14637C = jVar;
        com.braze.storage.p pVar2 = new com.braze.storage.p(context, strA, str, rVar, "41.0.0");
        this.f14638D = pVar2;
        int i5 = com.braze.communication.c.f14262a;
        com.braze.requests.v vVar = new com.braze.requests.v(new com.braze.communication.e(new com.braze.communication.b(com.braze.communication.c.f14262a)), dVar, eVar2, b3Var, pVar2, rVar, aVar);
        this.f14639E = new com.braze.requests.i(dVar, rVar);
        com.braze.requests.framework.g gVar = new com.braze.requests.framework.g(new com.braze.dispatch.h(this), vVar, z4, z6);
        this.f14640F = gVar;
        com.braze.triggers.managers.f fVar2 = new com.braze.triggers.managers.f(context, rVar, dVar, eVar2, brazeConfigurationProvider, strA, str, gVar);
        this.f14641G = fVar2;
        if (kotlin.jvm.internal.t.a(strA, "")) {
            v0Var2 = null;
            context2 = context;
            n3 n3Var = new n3(context2, q0Var, v2Var, t0Var, null, null);
            kotlin.jvm.internal.t.f(n3Var, "<set-?>");
            this.f14653l = n3Var;
            com.braze.storage.v0 v0Var4 = new com.braze.storage.v0(context2, null, null);
            kotlin.jvm.internal.t.f(v0Var4, "<set-?>");
            this.f14654m = v0Var4;
        } else {
            v0Var2 = null;
            context2 = context;
            n3 n3Var2 = new n3(context2, q0Var, v2Var, t0Var, strA, str);
            kotlin.jvm.internal.t.f(n3Var2, "<set-?>");
            this.f14653l = n3Var2;
            com.braze.storage.v0 v0Var5 = new com.braze.storage.v0(context2, strA, str);
            kotlin.jvm.internal.t.f(v0Var5, "<set-?>");
            this.f14654m = v0Var5;
        }
        synchronized (fVar) {
            try {
                fVar.f14350l = z5;
                fVar.b();
                if (z5) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        n3 n3VarD = d();
        com.braze.storage.v0 v0Var6 = this.f14654m;
        if (v0Var6 != null) {
            v0Var3 = v0Var6;
        } else {
            kotlin.jvm.internal.t.w("deviceCache");
            v0Var3 = v0Var2;
        }
        this.f14658q = new com.braze.events.a(context2, pVar, dVar, rVar, n3VarD, v0Var3, fVar2, fVar2.f15474h, h0Var, brazeGeofenceManager, eVar2, brazeConfigurationProvider, pVar2, w2Var, b3Var, k0Var, v0Var, jVar);
    }

    public final String a() {
        return this.f14649h;
    }

    public final Context b() {
        return this.f14642a;
    }

    public final String c() {
        return this.f14648g;
    }

    public final n3 d() {
        n3 n3Var = this.f14653l;
        if (n3Var != null) {
            return n3Var;
        }
        kotlin.jvm.internal.t.w("userCache");
        return null;
    }
}
