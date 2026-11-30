package com.braze.managers;

import android.app.AlarmManager;
import android.content.Context;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.storage.f1;
import com.braze.storage.h1;
import com.braze.storage.j1;
import com.braze.storage.k1;
import com.braze.storage.p1;
import com.braze.storage.q1;
import com.braze.storage.r1;
import com.braze.storage.u1;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class e1 implements m0 {
    public final f0 A;
    public final i B;
    public final com.braze.storage.l C;
    public final com.braze.requests.h D;
    public final com.braze.requests.framework.g E;
    public final com.braze.triggers.managers.f F;
    public final Context a;
    public final BrazeConfigurationProvider b;
    public final j0 c;
    public final q0 d;
    public final i0 e;
    public final boolean f;
    public final String g;
    public final String h;
    public final j1 i;
    public final com.braze.storage.q0 j;
    public final u1 k;
    public final com.braze.storage.s0 l;
    public final com.braze.events.d m;
    public final p1 n;
    public final b0 o;
    public final com.braze.events.a p;
    public final com.braze.dispatch.f q;
    public final v r;
    public final c0 s;
    public final t0 t;
    public final h1 u;
    public final f1 v;
    public final k1 w;
    public final q x;
    public final BrazeGeofenceManager y;
    public final o z;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public e1(Context context, com.braze.configuration.e eVar, BrazeConfigurationProvider brazeConfigurationProvider, com.braze.events.e eVar2, j0 j0Var, l0 l0Var, q0 q0Var, boolean z, boolean z2, i0 i0Var, boolean z3) throws NoWhenBranchMatchedException {
        com.braze.storage.s0 s0Var;
        Context context2;
        com.braze.storage.s0 s0Var2;
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(eVar, "offlineUserStorageProvider");
        Intrinsics.checkNotNullParameter(brazeConfigurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter(eVar2, "externalEventPublisher");
        Intrinsics.checkNotNullParameter(j0Var, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(l0Var, "registrationDataProvider");
        Intrinsics.checkNotNullParameter(q0Var, "pushDeliveryManager");
        Intrinsics.checkNotNullParameter(i0Var, "deviceDataProvider");
        this.a = context;
        this.b = brazeConfigurationProvider;
        this.c = j0Var;
        this.d = q0Var;
        this.e = i0Var;
        this.f = z3;
        String strA = eVar.a();
        this.g = strA;
        String str = brazeConfigurationProvider.getBrazeApiKey().a;
        this.h = str;
        j1 j1Var = new j1(context);
        this.i = j1Var;
        com.braze.storage.q0 q0Var2 = new com.braze.storage.q0(context);
        this.j = q0Var2;
        com.braze.requests.util.a aVar = new com.braze.requests.util.a(context);
        com.braze.events.d dVar = new com.braze.events.d(j1Var, q0Var2, true);
        this.m = dVar;
        p1 p1Var = new p1(context, str, dVar);
        this.n = p1Var;
        this.o = new b0(p1Var, dVar, context, strA, str);
        new c1(p1Var, dVar, context);
        com.braze.storage.t0 t0Var = new com.braze.storage.t0(new r1(context, strA, str), dVar);
        com.braze.dispatch.f fVar = new com.braze.dispatch.f(context, dVar, new com.braze.dispatch.a(context));
        this.q = fVar;
        Object systemService = context.getSystemService("alarm");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        v vVar = new v(context, t0Var, dVar, eVar2, (AlarmManager) systemService, brazeConfigurationProvider.getSessionTimeoutSeconds(), brazeConfigurationProvider.isSessionStartBasedTimeoutEnabled());
        this.r = vVar;
        c0 c0Var = new c0(new com.braze.storage.x0(new q1(context, strA, str), dVar));
        this.s = c0Var;
        t0 t0Var2 = new t0(context, str, strA, dVar, p1Var);
        this.t = t0Var2;
        this.u = new h1(context, strA, str);
        r rVar = new r(context, dVar, p1Var);
        f1 f1Var = new f1(context, str, strA);
        this.v = f1Var;
        k1 k1Var = new k1(context, strA, str);
        this.w = k1Var;
        q qVar = new q(context, strA, str, vVar, dVar, brazeConfigurationProvider, p1Var, c0Var, rVar, j1Var, t0Var2, q0Var, f1Var, q0Var2);
        this.x = qVar;
        BrazeGeofenceManager brazeGeofenceManager = new BrazeGeofenceManager(context, str, qVar, brazeConfigurationProvider, p1Var, dVar);
        this.y = brazeGeofenceManager;
        o oVar = new o(context, qVar, brazeConfigurationProvider);
        this.z = oVar;
        f0 f0Var = new f0(context, str, strA, dVar, eVar2, p1Var, qVar);
        this.A = f0Var;
        i iVar = new i(context, str, strA, dVar, eVar2, p1Var, qVar);
        this.B = iVar;
        com.braze.storage.l lVar = new com.braze.storage.l(context, strA, str, qVar, "40.0.2");
        this.C = lVar;
        int i = com.braze.communication.c.a;
        com.braze.requests.u uVar = new com.braze.requests.u(new com.braze.communication.e(new com.braze.communication.b(com.braze.communication.c.a)), dVar, eVar2, p1Var, lVar, qVar, aVar);
        this.D = new com.braze.requests.h(dVar, qVar);
        com.braze.requests.framework.g gVar = new com.braze.requests.framework.g(new com.braze.dispatch.h(this), uVar, z, z3);
        this.E = gVar;
        com.braze.triggers.managers.f fVar2 = new com.braze.triggers.managers.f(context, qVar, dVar, eVar2, brazeConfigurationProvider, strA, str, gVar);
        this.F = fVar2;
        if (Intrinsics.areEqual(strA, ResidentOffersDataFactory.EMPTY_STRING)) {
            s0Var = null;
            context2 = context;
            u1 u1Var = new u1(context2, l0Var, j1Var, q0Var2, null, null);
            Intrinsics.checkNotNullParameter(u1Var, "<set-?>");
            this.k = u1Var;
            com.braze.storage.s0 s0Var3 = new com.braze.storage.s0(context2, null, null);
            Intrinsics.checkNotNullParameter(s0Var3, "<set-?>");
            this.l = s0Var3;
        } else {
            s0Var = null;
            context2 = context;
            u1 u1Var2 = new u1(context2, l0Var, j1Var, q0Var2, strA, str);
            Intrinsics.checkNotNullParameter(u1Var2, "<set-?>");
            this.k = u1Var2;
            com.braze.storage.s0 s0Var4 = new com.braze.storage.s0(context2, strA, str);
            Intrinsics.checkNotNullParameter(s0Var4, "<set-?>");
            this.l = s0Var4;
        }
        synchronized (fVar) {
            try {
                fVar.l = z2;
                fVar.b();
                if (z2) {
                    fVar.f();
                } else {
                    fVar.c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        u1 u1VarD = d();
        com.braze.storage.s0 s0Var5 = this.l;
        if (s0Var5 != null) {
            s0Var2 = s0Var5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("deviceCache");
            s0Var2 = s0Var;
        }
        this.p = new com.braze.events.a(context2, oVar, dVar, qVar, u1VarD, s0Var2, fVar2, fVar2.h, c0Var, brazeGeofenceManager, eVar2, brazeConfigurationProvider, lVar, k1Var, p1Var, f0Var, q0Var, iVar);
    }

    public final String a() {
        return this.h;
    }

    public final Context b() {
        return this.a;
    }

    public final String c() {
        return this.g;
    }

    public final u1 d() {
        u1 u1Var = this.k;
        if (u1Var != null) {
            return u1Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userCache");
        return null;
    }
}
