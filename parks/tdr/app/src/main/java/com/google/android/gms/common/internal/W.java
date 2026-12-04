package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W extends L {
    final /* synthetic */ AbstractC0808b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(AbstractC0808b abstractC0808b, int i, Bundle bundle) {
        super(abstractC0808b, i, null);
        this.g = abstractC0808b;
    }

    @Override // com.google.android.gms.common.internal.L
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.g.t() && AbstractC0808b.h0(this.g)) {
            AbstractC0808b.d0(this.g, 16);
        } else {
            this.g.p.a(bVar);
            this.g.L(bVar);
        }
    }

    @Override // com.google.android.gms.common.internal.L
    protected final boolean g() {
        this.g.p.a(com.google.android.gms.common.b.e);
        return true;
    }
}
