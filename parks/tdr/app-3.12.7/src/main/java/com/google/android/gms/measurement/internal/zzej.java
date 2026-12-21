package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzbn;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzej extends zzbn implements zzek {
    public zzej() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbn
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                C3212v c3212v = (C3212v) com.google.android.gms.internal.measurement.O.a(parcel, C3212v.CREATOR);
                y4 y4Var = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                b1(c3212v, y4Var);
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
            case p314y0.e.BYTES_FIELD_NUMBER /* 8 */:
            default:
                return false;
            case 4:
                y4 y4Var3 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                d1(y4Var3);
                parcel2.writeNoException();
                return true;
            case 5:
                C3212v c3212v2 = (C3212v) com.google.android.gms.internal.measurement.O.a(parcel, C3212v.CREATOR);
                String string = parcel.readString();
                String string2 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                L3(c3212v2, string, string2);
                parcel2.writeNoException();
                return true;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                y4 y4Var4 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                w2(y4Var4);
                parcel2.writeNoException();
                return true;
            case p314y0.e.DOUBLE_FIELD_NUMBER /* 7 */:
                y4 y4Var5 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                boolean zG = com.google.android.gms.internal.measurement.O.g(parcel);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listR0 = r0(y4Var5, zG);
                parcel2.writeNoException();
                parcel2.writeTypedList(listR0);
                return true;
            case 9:
                C3212v c3212v3 = (C3212v) com.google.android.gms.internal.measurement.O.a(parcel, C3212v.CREATOR);
                String string3 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                byte[] bArrS2 = S2(c3212v3, string3);
                parcel2.writeNoException();
                parcel2.writeByteArray(bArrS2);
                return true;
            case 10:
                long j10 = parcel.readLong();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                m1(j10, string4, string5, string6);
                parcel2.writeNoException();
                return true;
            case 11:
                y4 y4Var6 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                String strW2 = W2(y4Var6);
                parcel2.writeNoException();
                parcel2.writeString(strW2);
                return true;
            case 12:
                C3120d c3120d = (C3120d) com.google.android.gms.internal.measurement.O.a(parcel, C3120d.CREATOR);
                y4 y4Var7 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                c4(c3120d, y4Var7);
                parcel2.writeNoException();
                return true;
            case 13:
                C3120d c3120d2 = (C3120d) com.google.android.gms.internal.measurement.O.a(parcel, C3120d.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                p0(c3120d2);
                parcel2.writeNoException();
                return true;
            case 14:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zG2 = com.google.android.gms.internal.measurement.O.g(parcel);
                y4 y4Var8 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listH1 = H1(string7, string8, zG2, y4Var8);
                parcel2.writeNoException();
                parcel2.writeTypedList(listH1);
                return true;
            case 15:
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                boolean zG3 = com.google.android.gms.internal.measurement.O.g(parcel);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listG2 = G2(string9, string10, string11, zG3);
                parcel2.writeNoException();
                parcel2.writeTypedList(listG2);
                return true;
            case 16:
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                y4 y4Var9 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listF3 = F3(string12, string13, y4Var9);
                parcel2.writeNoException();
                parcel2.writeTypedList(listF3);
                return true;
            case 17:
                String string14 = parcel.readString();
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                com.google.android.gms.internal.measurement.O.c(parcel);
                List listC3 = c3(string14, string15, string16);
                parcel2.writeNoException();
                parcel2.writeTypedList(listC3);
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
                E2(bundle, y4Var11);
                parcel2.writeNoException();
                return true;
            case 20:
                y4 y4Var12 = (y4) com.google.android.gms.internal.measurement.O.a(parcel, y4.CREATOR);
                com.google.android.gms.internal.measurement.O.c(parcel);
                D1(y4Var12);
                parcel2.writeNoException();
                return true;
        }
    }
}
