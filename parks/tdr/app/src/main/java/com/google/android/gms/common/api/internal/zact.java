package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.signin.internal.zac;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zact extends zac implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {
    private static final com.google.android.gms.common.api.a.AbstractC0051a m = U4.e.c;
    private final Context f;
    private final Handler g;
    private final com.google.android.gms.common.api.a.AbstractC0051a h;
    private final Set i;
    private final C0810d j;
    private U4.f k;
    private g0 l;

    public zact(Context context, Handler handler, C0810d c0810d) {
        com.google.android.gms.common.api.a.AbstractC0051a abstractC0051a = m;
        this.f = context;
        this.g = handler;
        this.j = (C0810d) C0819m.m(c0810d, "ClientSettings must not be null");
        this.i = c0810d.e();
        this.h = abstractC0051a;
    }

    static /* bridge */ /* synthetic */ void t4(zact zactVar, com.google.android.gms.signin.internal.d dVar) {
        com.google.android.gms.common.b bVarH = dVar.h();
        if (bVarH.a0()) {
            com.google.android.gms.common.internal.J j = (com.google.android.gms.common.internal.J) C0819m.l(dVar.X());
            com.google.android.gms.common.b bVarH2 = j.h();
            if (!bVarH2.a0()) {
                String strValueOf = String.valueOf(bVarH2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zactVar.l.c(bVarH2);
                zactVar.k.a();
                return;
            }
            zactVar.l.b(j.X(), zactVar.i);
        } else {
            zactVar.l.c(bVarH);
        }
        zactVar.k.a();
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void A0(com.google.android.gms.signin.internal.d dVar) {
        this.g.post(new f0(this, dVar));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0785d
    public final void G(Bundle bundle) {
        this.k.m(this);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0785d
    public final void S(int i) {
        this.l.d(i);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0792k
    public final void V(com.google.android.gms.common.b bVar) {
        this.l.c(bVar);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [U4.f, com.google.android.gms.common.api.a$f] */
    public final void u4(g0 g0Var) {
        U4.f fVar = this.k;
        if (fVar != null) {
            fVar.a();
        }
        this.j.i(Integer.valueOf(System.identityHashCode(this)));
        com.google.android.gms.common.api.a.AbstractC0051a abstractC0051a = this.h;
        Context context = this.f;
        Handler handler = this.g;
        C0810d c0810d = this.j;
        this.k = abstractC0051a.a(context, handler.getLooper(), c0810d, c0810d.f(), this, this);
        this.l = g0Var;
        Set set = this.i;
        if (set == null || set.isEmpty()) {
            this.g.post(new e0(this));
        } else {
            this.k.i();
        }
    }

    public final void v4() {
        U4.f fVar = this.k;
        if (fVar != null) {
            fVar.a();
        }
    }
}
