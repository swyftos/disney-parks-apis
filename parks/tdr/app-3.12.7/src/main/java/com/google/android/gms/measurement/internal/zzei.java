package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbm;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzei extends zzbm implements zzek {
    zzei(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void D1(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(20, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void E2(Bundle bundle, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, bundle);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(19, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List F3(String str, String str2, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        Parcel parcelS = S(16, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(C3120d.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List G2(String str, String str2, String str3, boolean z10) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        com.google.android.gms.internal.measurement.O.d(parcelG, z10);
        Parcel parcelS = S(15, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(p4.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List H1(String str, String str2, boolean z10, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        com.google.android.gms.internal.measurement.O.d(parcelG, z10);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        Parcel parcelS = S(14, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(p4.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void L1(p4 p4Var, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, p4Var);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(2, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void P1(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(18, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final byte[] S2(C3212v c3212v, String str) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c3212v);
        parcelG.writeString(str);
        Parcel parcelS = S(9, parcelG);
        byte[] bArrCreateByteArray = parcelS.createByteArray();
        parcelS.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final String W2(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        Parcel parcelS = S(11, parcelG);
        String string = parcelS.readString();
        parcelS.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void b1(C3212v c3212v, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c3212v);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(1, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List c3(String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelS = S(17, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(C3120d.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void c4(C3120d c3120d, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c3120d);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(12, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void d1(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(4, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void m1(long j10, String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeLong(j10);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        V(10, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void w2(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(6, parcelG);
    }
}
