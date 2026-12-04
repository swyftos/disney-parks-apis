package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class L extends T {
    public final int d;
    public final Bundle e;
    final /* synthetic */ AbstractC0808b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected L(AbstractC0808b abstractC0808b, int i, Bundle bundle) {
        super(abstractC0808b, Boolean.TRUE);
        this.f = abstractC0808b;
        this.d = i;
        this.e = bundle;
    }

    @Override // com.google.android.gms.common.internal.T
    protected final /* bridge */ /* synthetic */ void a(Object obj) {
        if (this.d != 0) {
            this.f.i0(1, null);
            Bundle bundle = this.e;
            f(new com.google.android.gms.common.b(this.d, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (g()) {
                return;
            }
            this.f.i0(1, null);
            f(new com.google.android.gms.common.b(8, null));
        }
    }

    protected abstract void f(com.google.android.gms.common.b bVar);

    protected abstract boolean g();

    @Override // com.google.android.gms.common.internal.T
    protected final void b() {
    }
}
