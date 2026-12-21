package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzak extends zzap implements zzam {
    zzak(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle K2(int i10, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(9);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C2972b.c(parcelG, bundle);
        Parcel parcelS = S(12, parcelG);
        Bundle bundle2 = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle V1(int i10, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        C2972b.c(parcelG, bundle);
        Parcel parcelS = S(11, parcelG);
        Bundle bundle2 = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle e1(int i10, String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelS = S(4, parcelG);
        Bundle bundle = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int e4(int i10, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C2972b.c(parcelG, bundle);
        Parcel parcelS = S(10, parcelG);
        int i11 = parcelS.readInt();
        parcelS.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle h4(int i10, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C2972b.c(parcelG, bundle);
        C2972b.c(parcelG, bundle2);
        Parcel parcelS = S(901, parcelG);
        Bundle bundle3 = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int j0(int i10, String str, String str2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Parcel parcelS = S(5, parcelG);
        int i11 = parcelS.readInt();
        parcelS.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int n2(int i10, String str, String str2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Parcel parcelS = S(1, parcelG);
        int i11 = parcelS.readInt();
        parcelS.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle y3(int i10, String str, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        Parcel parcelS = S(3, parcelG);
        Bundle bundle = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle z1(int i10, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        C2972b.c(parcelG, bundle);
        Parcel parcelS = S(8, parcelG);
        Bundle bundle2 = (Bundle) C2972b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }
}
