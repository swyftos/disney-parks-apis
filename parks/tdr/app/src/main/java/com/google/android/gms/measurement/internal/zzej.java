package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbn;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzej extends zzbn implements zzek {
    public zzej() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                C1423v c1423v = (C1423v) com.google.android.gms.internal.measurement.O.a(parcel, C1423v.CREATOR);
                y4 y4Var = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                c1(c1423v, y4Var);
                parcel2.writeNoException();
                return true;
            case 2:
                p4 p4Var = (p4) com.google.android.gms.internal.measurement.O.a(parcel, p4.CREATOR);
                y4 y4Var2 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                L1(p4Var, y4Var2);
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                y4 y4Var3 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                f1(y4Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                C1423v c1423v2 = (C1423v) com.google.android.gms.internal.measurement.O.a(parcel, C1423v.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                M3(c1423v2, string, string2);
                parcel2.writeNoException();
                return true;
            case 6:
                y4 y4Var4 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                u2(y4Var4);
                parcel2.writeNoException();
                return true;
            case 7:
                y4 y4Var5 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                boolean zG = com.google.android.gms.internal.measurement.O.g(parcel);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listR0 = r0(y4Var5, zG);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR0);
                return true;
            case 9:
                C1423v c1423v3 = (C1423v) com.google.android.gms.internal.measurement.O.a(parcel, C1423v.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                byte[] bArrR2 = R2(c1423v3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrR2);
                return true;
            case 10:
                long j = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                n1(j, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                y4 y4Var6 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                String strV2 = V2(y4Var6);
                parcel2.writeNoException();
                parcel2.writeString(strV2);
                return true;
            case 12:
                C1331d c1331d = (C1331d) com.google.android.gms.internal.measurement.O.a(parcel, C1331d.CREATOR);
                y4 y4Var7 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                d4(c1331d, y4Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                C1331d c1331d2 = (C1331d) com.google.android.gms.internal.measurement.O.a(parcel, C1331d.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                p0(c1331d2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG2 = com.google.android.gms.internal.measurement.O.g(parcel);
                y4 y4Var8 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listI1 = I1(string7, string8, zG2, y4Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listI1);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zG3 = com.google.android.gms.internal.measurement.O.g(parcel);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listE2 = E2(string9, string10, string11, zG3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listE2);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                y4 y4Var9 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listG3 = G3(string12, string13, y4Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listG3);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listD3 = d3(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listD3);
                return true;
            case 18:
                y4 y4Var10 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                P1(y4Var10);
                parcel2.writeNoException();
                return true;
            case 19:
                Bundle bundle = (Bundle) com.google.android.gms.internal.measurement.O.a(parcel, Bundle.CREATOR);
                y4 y4Var11 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                C2(bundle, y4Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                y4 y4Var12 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                E1(y4Var12);
                parcel2.writeNoException();
                return true;
        }
    }
}
