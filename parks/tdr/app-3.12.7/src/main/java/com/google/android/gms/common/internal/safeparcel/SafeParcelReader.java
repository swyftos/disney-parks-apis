package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class SafeParcelReader {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public static class ParseException extends RuntimeException {
        public ParseException(String str, Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static int A(Parcel parcel, int i10) {
        return (i10 & (-65536)) != -65536 ? (char) (i10 >> 16) : parcel.readInt();
    }

    public static void B(Parcel parcel, int i10) {
        parcel.setDataPosition(parcel.dataPosition() + A(parcel, i10));
    }

    public static int C(Parcel parcel) {
        int iT = t(parcel);
        int iA = A(parcel, iT);
        int iL = l(iT);
        int iDataPosition = parcel.dataPosition();
        if (iL != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iT))), parcel);
        }
        int i10 = iA + iDataPosition;
        if (i10 >= iDataPosition && i10 <= parcel.dataSize()) {
            return i10;
        }
        throw new ParseException("Size read is invalid start=" + iDataPosition + " end=" + i10, parcel);
    }

    private static void D(Parcel parcel, int i10, int i11, int i12) {
        if (i11 == i12) {
            return;
        }
        throw new ParseException("Expected size " + i12 + " got " + i11 + " (0x" + Integer.toHexString(i11) + ")", parcel);
    }

    private static void E(Parcel parcel, int i10, int i11) {
        int iA = A(parcel, i10);
        if (iA == i11) {
            return;
        }
        throw new ParseException("Expected size " + i11 + " got " + iA + " (0x" + Integer.toHexString(iA) + ")", parcel);
    }

    public static Bundle a(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iA);
        return bundle;
    }

    public static byte[] b(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iA);
        return bArrCreateByteArray;
    }

    public static float[] c(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iA);
        return fArrCreateFloatArray;
    }

    public static int[] d(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iA);
        return iArrCreateIntArray;
    }

    public static <T extends Parcelable> T e(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iA);
        return tCreateFromParcel;
    }

    public static String f(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iA);
        return string;
    }

    public static String[] g(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iA);
        return strArrCreateStringArray;
    }

    public static ArrayList<String> h(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateStringArrayList;
    }

    public static <T> T[] i(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return tArr;
    }

    public static <T> ArrayList<T> j(Parcel parcel, int i10, Parcelable.Creator<T> creator) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iA);
        return arrayListCreateTypedArrayList;
    }

    public static void k(Parcel parcel, int i10) {
        if (parcel.dataPosition() == i10) {
            return;
        }
        throw new ParseException("Overread allowed size end=" + i10, parcel);
    }

    public static int l(int i10) {
        return (char) i10;
    }

    public static boolean m(Parcel parcel, int i10) {
        E(parcel, i10, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean n(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        if (iA == 0) {
            return null;
        }
        D(parcel, i10, iA, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static byte o(Parcel parcel, int i10) {
        E(parcel, i10, 4);
        return (byte) parcel.readInt();
    }

    public static double p(Parcel parcel, int i10) {
        E(parcel, i10, 8);
        return parcel.readDouble();
    }

    public static Double q(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        if (iA == 0) {
            return null;
        }
        D(parcel, i10, iA, 8);
        return Double.valueOf(parcel.readDouble());
    }

    public static float r(Parcel parcel, int i10) {
        E(parcel, i10, 4);
        return parcel.readFloat();
    }

    public static Float s(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        if (iA == 0) {
            return null;
        }
        D(parcel, i10, iA, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static int t(Parcel parcel) {
        return parcel.readInt();
    }

    public static IBinder u(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        int iDataPosition = parcel.dataPosition();
        if (iA == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iA);
        return strongBinder;
    }

    public static int v(Parcel parcel, int i10) {
        E(parcel, i10, 4);
        return parcel.readInt();
    }

    public static Integer w(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        if (iA == 0) {
            return null;
        }
        D(parcel, i10, iA, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long x(Parcel parcel, int i10) {
        E(parcel, i10, 8);
        return parcel.readLong();
    }

    public static Long y(Parcel parcel, int i10) {
        int iA = A(parcel, i10);
        if (iA == 0) {
            return null;
        }
        D(parcel, i10, iA, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short z(Parcel parcel, int i10) {
        E(parcel, i10, 4);
        return (short) parcel.readInt();
    }
}
