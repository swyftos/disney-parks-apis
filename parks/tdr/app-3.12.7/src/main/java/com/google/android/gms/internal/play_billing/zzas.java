package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzas extends zzap implements zzau {
    zzas(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.play_billing.zzau
    public final void a2(String str, String str2, zzaw zzawVar) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        int i10 = C2972b.f29073a;
        parcelG.writeStrongBinder(zzawVar);
        V(1, parcelG);
    }
}
