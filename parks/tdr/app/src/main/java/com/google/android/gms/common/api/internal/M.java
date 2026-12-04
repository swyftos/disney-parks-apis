package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class M implements AbstractC0808b.c, g0 {
    private final com.google.android.gms.common.api.a.f a;
    private final C0783b b;
    private IAccountAccessor c = null;
    private Set d = null;
    private boolean e = false;
    final /* synthetic */ C0786e f;

    public M(C0786e c0786e, com.google.android.gms.common.api.a.f fVar, C0783b c0783b) {
        this.f = c0786e;
        this.a = fVar;
        this.b = c0783b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        IAccountAccessor iAccountAccessor;
        if (!this.e || (iAccountAccessor = this.c) == null) {
            return;
        }
        this.a.k(iAccountAccessor, this.d);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0808b.c
    public final void a(com.google.android.gms.common.b bVar) {
        this.f.n.post(new L(this, bVar));
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void b(IAccountAccessor iAccountAccessor, Set set) {
        if (iAccountAccessor == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new com.google.android.gms.common.b(4));
        } else {
            this.c = iAccountAccessor;
            this.d = set;
            i();
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void c(com.google.android.gms.common.b bVar) {
        I i = (I) this.f.j.get(this.b);
        if (i != null) {
            i.H(bVar);
        }
    }

    @Override // com.google.android.gms.common.api.internal.g0
    public final void d(int i) {
        I i2 = (I) this.f.j.get(this.b);
        if (i2 != null) {
            if (i2.n) {
                i2.H(new com.google.android.gms.common.b(17));
            } else {
                i2.S(i);
            }
        }
    }
}
