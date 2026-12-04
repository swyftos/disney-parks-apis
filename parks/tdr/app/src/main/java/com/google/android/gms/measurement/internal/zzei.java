package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbm;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzei extends zzbm implements zzek {
    zzei(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void C2(Bundle bundle, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, bundle);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(19, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void E1(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(20, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List E2(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        com.google.android.gms.internal.measurement.O.d(parcelG, z);
        Parcel parcelS = S(15, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(p4.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List G3(String str, String str2, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        Parcel parcelS = S(16, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(C1331d.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List I1(String str, String str2, boolean z, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        com.google.android.gms.internal.measurement.O.d(parcelG, z);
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
    public final byte[] R2(C1423v c1423v, String str) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c1423v);
        parcelG.writeString(str);
        Parcel parcelS = S(9, parcelG);
        byte[] bArrCreateByteArray = parcelS.createByteArray();
        parcelS.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final String V2(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        Parcel parcelS = S(11, parcelG);
        String string = parcelS.readString();
        parcelS.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void c1(C1423v c1423v, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c1423v);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(1, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final List d3(String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeString(null);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        Parcel parcelS = S(17, parcelG);
        ArrayList arrayListCreateTypedArrayList = parcelS.createTypedArrayList(C1331d.CREATOR);
        parcelS.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void d4(C1331d c1331d, y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, c1331d);
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(12, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void f1(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(4, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void n1(long j, String str, String str2, String str3) throws RemoteException {
        Parcel parcelG = G();
        parcelG.writeLong(j);
        parcelG.writeString(str);
        parcelG.writeString(str2);
        parcelG.writeString(str3);
        V(10, parcelG);
    }

    @Override // com.google.android.gms.measurement.internal.zzek
    public final void u2(y4 y4Var) throws RemoteException {
        Parcel parcelG = G();
        com.google.android.gms.internal.measurement.O.e(parcelG, y4Var);
        V(6, parcelG);
    }
}
