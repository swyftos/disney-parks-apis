package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2571a0 extends AbstractC2582l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C2583m.a f26443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2571a0(C2583m.a aVar, C2578h c2578h, com.google.android.gms.common.d[] dVarArr, boolean z10, int i10) {
        super(c2578h, dVarArr, z10, i10);
        this.f26443e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2582l
    protected final void d(com.google.android.gms.common.api.a.b bVar, C2003k<Void> c2003k) throws RemoteException {
        this.f26443e.f26503a.b(bVar, c2003k);
    }
}
