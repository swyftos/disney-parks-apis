package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W extends L {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC2597b f26628g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(AbstractC2597b abstractC2597b, int i10, Bundle bundle) {
        super(abstractC2597b, i10, null);
        this.f26628g = abstractC2597b;
    }

    @Override // com.google.android.gms.common.internal.L
    protected final void f(com.google.android.gms.common.b bVar) {
        if (this.f26628g.t() && AbstractC2597b.h0(this.f26628g)) {
            AbstractC2597b.d0(this.f26628g, 16);
        } else {
            this.f26628g.f26653p.a(bVar);
            this.f26628g.L(bVar);
        }
    }

    @Override // com.google.android.gms.common.internal.L
    protected final boolean g() {
        this.f26628g.f26653p.a(com.google.android.gms.common.b.f26569e);
        return true;
    }
}
