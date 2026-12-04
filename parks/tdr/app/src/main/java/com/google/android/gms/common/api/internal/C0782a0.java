package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0782a0 extends AbstractC0793l {
    final /* synthetic */ C0794m.a e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0782a0(C0794m.a aVar, C0789h c0789h, com.google.android.gms.common.d[] dVarArr, boolean z, int i) {
        super(c0789h, dVarArr, z, i);
        this.e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC0793l
    protected final void d(com.google.android.gms.common.api.a.b bVar, C0767k<Void> c0767k) throws RemoteException {
        this.e.a.a(bVar, c0767k);
    }
}
