package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzam;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class t implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzam f29451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f29452b;

    t(p pVar) {
        this.f29452b = pVar;
        this.f29451a = pVar.f29440a;
    }

    @Override // com.google.android.gms.maps.model.q
    public final n a(int i10, int i11, int i12) {
        try {
            return this.f29451a.y1(i10, i11, i12);
        } catch (RemoteException unused) {
            return null;
        }
    }
}
