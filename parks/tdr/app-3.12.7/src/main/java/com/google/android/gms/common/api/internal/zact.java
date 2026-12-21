package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.signin.internal.zac;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zact extends zac implements com.google.android.gms.common.api.c.a, com.google.android.gms.common.api.c.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0285a f26561m = T4.e.f11311c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f26562f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f26563g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.AbstractC0285a f26564h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Set f26565i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C2599d f26566j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private T4.f f26567k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private g0 f26568l;

    public zact(Context context, Handler handler, C2599d c2599d) {
        com.google.android.gms.common.api.a.AbstractC0285a abstractC0285a = f26561m;
        this.f26562f = context;
        this.f26563g = handler;
        this.f26566j = (C2599d) C2608m.m(c2599d, "ClientSettings must not be null");
        this.f26565i = c2599d.e();
        this.f26564h = abstractC0285a;
    }

    static /* bridge */ /* synthetic */ void t4(zact zactVar, com.google.android.gms.signin.internal.d dVar) {
        com.google.android.gms.common.b bVarH = dVar.h();
        if (bVarH.a0()) {
            com.google.android.gms.common.internal.J j10 = (com.google.android.gms.common.internal.J) C2608m.l(dVar.X());
            com.google.android.gms.common.b bVarH2 = j10.h();
            if (!bVarH2.a0()) {
                String strValueOf = String.valueOf(bVarH2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zactVar.f26568l.c(bVarH2);
                zactVar.f26567k.a();
                return;
            }
            zactVar.f26568l.b(j10.X(), zactVar.f26565i);
        } else {
            zactVar.f26568l.c(bVarH);
        }
        zactVar.f26567k.a();
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    public final void A0(com.google.android.gms.signin.internal.d dVar) {
        this.f26563g.post(new f0(this, dVar));
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2574d
    public final void G(Bundle bundle) {
        this.f26567k.m(this);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2574d
    public final void S(int i10) {
        this.f26568l.d(i10);
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2581k
    public final void V(com.google.android.gms.common.b bVar) {
        this.f26568l.c(bVar);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [T4.f, com.google.android.gms.common.api.a$f] */
    public final void u4(g0 g0Var) {
        T4.f fVar = this.f26567k;
        if (fVar != null) {
            fVar.a();
        }
        this.f26566j.i(Integer.valueOf(System.identityHashCode(this)));
        com.google.android.gms.common.api.a.AbstractC0285a abstractC0285a = this.f26564h;
        Context context = this.f26562f;
        Handler handler = this.f26563g;
        C2599d c2599d = this.f26566j;
        this.f26567k = abstractC0285a.a(context, handler.getLooper(), c2599d, c2599d.f(), this, this);
        this.f26568l = g0Var;
        Set set = this.f26565i;
        if (set == null || set.isEmpty()) {
            this.f26563g.post(new e0(this));
        } else {
            this.f26567k.i();
        }
    }

    public final void v4() {
        T4.f fVar = this.f26567k;
        if (fVar != null) {
            fVar.a();
        }
    }
}
