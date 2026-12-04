package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzak extends zzap implements zzam {
    zzak(IBinder iBinder) {
        super(iBinder, "com.android.vending.billing.IInAppBillingService");
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle A1(int i, String str, String str2, String str3, String str4, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        C1183b.c(parcelG, bundle);
        Parcel parcelS = S(8, parcelG);
        Bundle bundle2 = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle I2(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(9);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C1183b.c(parcelG, bundle);
        Parcel parcelS = S(12, parcelG);
        Bundle bundle2 = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle V1(int i, String str, String str2, String str3, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        C1183b.c(parcelG, bundle);
        Parcel parcelS = S(11, parcelG);
        Bundle bundle2 = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int f4(int i, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C1183b.c(parcelG, bundle);
        Parcel parcelS = S(10, parcelG);
        int i2 = parcelS.readInt();
        parcelS.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle g1(int i, String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelS = S(4, parcelG);
        Bundle bundle = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int i0(int i, String str, String str2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Parcel parcelS = S(5, parcelG);
        int i2 = parcelS.readInt();
        parcelS.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle i4(int i, String str, String str2, Bundle bundle, Bundle bundle2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        C1183b.c(parcelG, bundle);
        C1183b.c(parcelG, bundle2);
        Parcel parcelS = S(901, parcelG);
        Bundle bundle3 = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final int l2(int i, String str, String str2) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(i);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Parcel parcelS = S(1, parcelG);
        int i2 = parcelS.readInt();
        parcelS.recycle();
        return i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzam
    public final Bundle y3(int i, String str, String str2, String str3, String str4) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeInt(3);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        parcelG.writeString(null);
        Parcel parcelS = S(3, parcelG);
        Bundle bundle = (Bundle) C1183b.a(parcelS, Bundle.CREATOR);
        parcelS.recycle();
        return bundle;
    }
}
