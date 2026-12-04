package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class h0 extends AbstractC0797p {
    final /* synthetic */ AbstractC0797p.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h0(AbstractC0797p.a aVar, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        super(dVarArr, z, i);
        this.d = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0797p
    protected final void b(com.google.android.gms.common.api.a.b bVar, C0767k c0767k) throws RemoteException {
        this.d.a.a(bVar, c0767k);
    }
}
