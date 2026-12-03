package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzam;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class t implements q {
    private final zzam a;
    final /* synthetic */ p b;

    t(p pVar) {
        this.b = pVar;
        this.a = pVar.a;
    }

    @Override // com.google.android.gms.maps.model.q
    public final n a(int i, int i2, int i3) {
        try {
            return this.a.z1(i, i2, i3);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
