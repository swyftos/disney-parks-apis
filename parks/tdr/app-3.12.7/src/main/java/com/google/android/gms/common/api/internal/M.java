package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M implements AbstractC2597b.c, g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.api.a.f f26413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2572b f26414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IAccountAccessor f26415c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f26416d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f26417e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ C2575e f26418f;

    public M(C2575e c2575e, com.google.android.gms.common.api.a.f fVar, C2572b c2572b) {
        this.f26418f = c2575e;
        this.f26413a = fVar;
        this.f26414b = c2572b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        IAccountAccessor iAccountAccessor;
        if (!this.f26417e || (iAccountAccessor = this.f26415c) == null) {
            return;
        }
        this.f26413a.k(iAccountAccessor, this.f26416d);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2597b.c
    public final void a(com.google.android.gms.common.b bVar) {
        this.f26418f.f26471n.post(new L(this, bVar));
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(IAccountAccessor iAccountAccessor, Set set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new com.google.android.gms.common.b(4));
        } else {
            this.f26415c = iAccountAccessor;
            this.f26416d = set;
            i();
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(com.google.android.gms.common.b bVar) {
        I i10 = (I) this.f26418f.f26467j.get(this.f26414b);
        if (i10 != null) {
            i10.H(bVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void d(int i10) {
        I i11 = (I) this.f26418f.f26467j.get(this.f26414b);
        if (i11 != null) {
            if (i11.f26403n) {
                i11.H(new com.google.android.gms.common.b(17));
            } else {
                i11.S(i10);
            }
        }
    }
}
