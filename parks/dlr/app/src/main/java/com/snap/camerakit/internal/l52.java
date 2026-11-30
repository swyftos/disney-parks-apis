package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class l52 {
    public static final int[] a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    public static final int[] b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zu1 a(byte[] bArr) throws z11 {
        int iA;
        int iA2;
        um umVar = new um(bArr);
        int iA3 = umVar.a(5);
        if (iA3 == 31) {
            iA3 = umVar.a(6) + 32;
        }
        int iA4 = umVar.a(4);
        if (iA4 == 15) {
            iA = umVar.a(24);
        } else {
            if (iA4 >= 13) {
                throw new z11(null, null, true, 1);
            }
            iA = a[iA4];
        }
        int iA5 = umVar.a(4);
        String strA = ue5.a(iA3, "mp4a.40.");
        if (iA3 == 5 || iA3 == 29) {
            int iA6 = umVar.a(4);
            if (iA6 == 15) {
                iA2 = umVar.a(24);
            } else {
                if (iA6 >= 13) {
                    throw new z11(null, null, true, 1);
                }
                iA2 = a[iA6];
            }
            iA = iA2;
            int iA7 = umVar.a(5);
            if (iA7 == 31) {
                iA7 = umVar.a(6) + 32;
            }
            if (iA7 == 22) {
                iA5 = umVar.a(4);
            }
        }
        int i = b[iA5];
        if (i != -1) {
            return new zu1(strA, iA, i);
        }
        throw new z11(null, null, true, 1);
    }
}
