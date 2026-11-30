package com.snap.camerakit.internal;

import android.os.Parcel;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nh5 extends cs2 {
    public final String b;
    public final String c;

    public nh5(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nh5.class == obj.getClass()) {
            nh5 nh5Var = (nh5) obj;
            if (up3.p(this.a, nh5Var.a) && up3.p(this.b, nh5Var.b) && up3.p(this.c, nh5Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = c21.a(this.a, n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER, 31);
        String str = this.b;
        int iHashCode = (iA + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.snap.camerakit.internal.et3
    public final void k0(hf5 hf5Var) {
        byte b;
        String str = this.a;
        str.getClass();
        switch (str) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TDAT":
                b = 12;
                break;
            case "TDRC":
                b = 13;
                break;
            case "TDRL":
                b = 14;
                break;
            case "TEXT":
                b = 15;
                break;
            case "TIT2":
                b = 16;
                break;
            case "TPE1":
                b = 17;
                break;
            case "TPE2":
                b = 18;
                break;
            case "TPE3":
                b = 19;
                break;
            case "TRCK":
                b = 20;
                break;
            case "TYER":
                b = 21;
                break;
            default:
                b = -1;
                break;
        }
        try {
            switch (b) {
                case 0:
                case 10:
                    hf5Var.c = this.c;
                    break;
                case 1:
                case 11:
                    hf5Var.w = this.c;
                    break;
                case 2:
                case 12:
                    int i = Integer.parseInt(this.c.substring(2, 4));
                    int i2 = Integer.parseInt(this.c.substring(0, 2));
                    hf5Var.q = Integer.valueOf(i);
                    hf5Var.r = Integer.valueOf(i2);
                    break;
                case 3:
                case 17:
                    hf5Var.b = this.c;
                    break;
                case 4:
                case 18:
                    hf5Var.d = this.c;
                    break;
                case 5:
                case 19:
                    hf5Var.x = this.c;
                    break;
                case 6:
                case 20:
                    String str2 = this.c;
                    int i3 = up3.a;
                    String[] strArrSplit = str2.split(Constants.SEPARATOR, -1);
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    hf5Var.l = Integer.valueOf(i4);
                    hf5Var.m = numValueOf;
                    break;
                case 7:
                case 16:
                    hf5Var.a = this.c;
                    break;
                case 8:
                case 15:
                    hf5Var.v = this.c;
                    break;
                case 9:
                case 21:
                    hf5Var.p = Integer.valueOf(Integer.parseInt(this.c));
                    break;
                case 13:
                    ArrayList arrayListA = a(this.c);
                    int size = arrayListA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                hf5Var.r = (Integer) arrayListA.get(2);
                            }
                        }
                        hf5Var.q = (Integer) arrayListA.get(1);
                    }
                    hf5Var.p = (Integer) arrayListA.get(0);
                    break;
                case 14:
                    ArrayList arrayListA2 = a(this.c);
                    int size2 = arrayListA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                hf5Var.u = (Integer) arrayListA2.get(2);
                            }
                        }
                        hf5Var.t = (Integer) arrayListA2.get(1);
                    }
                    hf5Var.s = (Integer) arrayListA2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // com.snap.camerakit.internal.cs2
    public final String toString() {
        return this.a + ": description=" + this.b + ": value=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
