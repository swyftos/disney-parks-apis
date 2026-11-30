package androidx.media3.exoplayer.video.spherical;

import java.util.ArrayList;
import java.util.zip.Inflater;
import z5.d0;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d {
    public static c a(byte[] bArr, int i) {
        ArrayList<c.a> arrayListF;
        e0 e0Var = new e0(bArr);
        try {
            arrayListF = c(e0Var) ? f(e0Var) : e(e0Var);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new c(arrayListF.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new c(arrayListF.get(0), arrayListF.get(1), i);
    }

    private static int b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    private static boolean c(e0 e0Var) {
        e0Var.g0(4);
        int iZ = e0Var.z();
        e0Var.f0(0);
        return iZ == 1886547818;
    }

    private static c.a d(e0 e0Var) {
        int iZ = e0Var.z();
        c.a aVar = null;
        if (iZ > 10000) {
            return null;
        }
        float[] fArr = new float[iZ];
        for (int i = 0; i < iZ; i++) {
            fArr[i] = e0Var.y();
        }
        int iZ2 = e0Var.z();
        if (iZ2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iZ) * 2.0d) / dLog);
        d0 d0Var = new d0(e0Var.f());
        int i2 = 8;
        d0Var.p(e0Var.g() * 8);
        float[] fArr2 = new float[iZ2 * 5];
        int[] iArr = new int[5];
        int i3 = 0;
        int i4 = 0;
        while (i3 < iZ2) {
            c.a aVar2 = aVar;
            int i5 = 0;
            while (i5 < 5) {
                int iB = iArr[i5] + b(d0Var.h(iCeil));
                if (iB >= iZ || iB < 0) {
                    return aVar2;
                }
                fArr2[i4] = fArr[iB];
                iArr[i5] = iB;
                i5++;
                i4++;
            }
            i3++;
            aVar = aVar2;
        }
        c.a aVar3 = aVar;
        d0Var.p((d0Var.e() + 7) & (-8));
        int i10 = 32;
        int iH = d0Var.h(32);
        c.b[] bVarArr = new c.b[iH];
        int i11 = 0;
        while (i11 < iH) {
            int iH2 = d0Var.h(i2);
            int iH3 = d0Var.h(i2);
            int iH4 = d0Var.h(i10);
            if (iH4 > 128000) {
                return aVar3;
            }
            int i12 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iZ2) * d) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i13 = 0;
            int i14 = 0;
            while (i13 < iH4) {
                int iB2 = i14 + b(d0Var.h(iCeil2));
                if (iB2 < 0 || iB2 >= iZ2) {
                    return aVar3;
                }
                int i15 = i13 * 3;
                int i16 = iB2 * 5;
                fArr3[i15] = fArr2[i16];
                fArr3[i15 + 1] = fArr2[i16 + 1];
                fArr3[i15 + 2] = fArr2[i16 + 2];
                int i17 = i13 * 2;
                fArr4[i17] = fArr2[i16 + 3];
                fArr4[i17 + 1] = fArr2[i16 + 4];
                i13++;
                i14 = iB2;
            }
            bVarArr[i11] = new c.b(iH2, fArr3, fArr4, iH3);
            i11++;
            iH = i12;
            i10 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new c.a(bVarArr);
    }

    private static ArrayList<c.a> e(e0 e0Var) {
        if (e0Var.Q() != 0) {
            return null;
        }
        e0Var.g0(7);
        int iZ = e0Var.z();
        if (iZ == 1684433976) {
            e0 e0Var2 = new e0();
            Inflater inflater = new Inflater(true);
            try {
                if (!t0.E0(e0Var, e0Var2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                e0Var = e0Var2;
            } catch (Throwable th2) {
                inflater.end();
                throw th2;
            }
        } else if (iZ != 1918990112) {
            return null;
        }
        return g(e0Var);
    }

    private static ArrayList<c.a> f(e0 e0Var) {
        int iZ;
        e0Var.g0(8);
        int iG = e0Var.g();
        int iJ = e0Var.j();
        while (iG < iJ && (iZ = e0Var.z() + iG) > iG && iZ <= iJ) {
            int iZ2 = e0Var.z();
            if (iZ2 == 2037673328 || iZ2 == 1836279920) {
                e0Var.e0(iZ);
                return e(e0Var);
            }
            e0Var.f0(iZ);
            iG = iZ;
        }
        return null;
    }

    private static ArrayList<c.a> g(e0 e0Var) {
        ArrayList<c.a> arrayList = new ArrayList<>();
        int iG = e0Var.g();
        int iJ = e0Var.j();
        while (iG < iJ) {
            int iZ = e0Var.z() + iG;
            if (iZ <= iG || iZ > iJ) {
                return null;
            }
            if (e0Var.z() == 1835365224) {
                c.a aVarD = d(e0Var);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            e0Var.f0(iZ);
            iG = iZ;
        }
        return arrayList;
    }
}
