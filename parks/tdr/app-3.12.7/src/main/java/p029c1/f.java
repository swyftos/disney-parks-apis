package p029c1;

import M0.G;
import M0.u;
import M0.v;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: ProjectionDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f {
    public static e a(byte[] bArr, int i10) {
        ArrayList<e.a> arrayListF;
        v vVar = new v(bArr);
        try {
            arrayListF = c(vVar) ? f(vVar) : e(vVar);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new e(arrayListF.get(0), i10);
        }
        if (size != 2) {
            return null;
        }
        return new e(arrayListF.get(0), arrayListF.get(1), i10);
    }

    private static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >> 1);
    }

    private static boolean c(v vVar) {
        vVar.V(4);
        int iQ = vVar.q();
        vVar.U(0);
        return iQ == 1886547818;
    }

    private static e.a d(v vVar) {
        int iQ = vVar.q();
        e.a aVar = null;
        if (iQ > 10000) {
            return null;
        }
        float[] fArr = new float[iQ];
        for (int i10 = 0; i10 < iQ; i10++) {
            fArr[i10] = vVar.p();
        }
        int iQ2 = vVar.q();
        if (iQ2 > 32000) {
            return null;
        }
        double d10 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iQ) * 2.0d) / dLog);
        u uVar = new u(vVar.e());
        int i11 = 8;
        uVar.p(vVar.f() * 8);
        float[] fArr2 = new float[iQ2 * 5];
        int[] iArr = new int[5];
        int i12 = 0;
        int i13 = 0;
        while (i12 < iQ2) {
            e.a aVar2 = aVar;
            int i14 = 0;
            while (i14 < 5) {
                int iB = iArr[i14] + b(uVar.h(iCeil));
                if (iB >= iQ || iB < 0) {
                    return aVar2;
                }
                fArr2[i13] = fArr[iB];
                iArr[i14] = iB;
                i14++;
                i13++;
            }
            i12++;
            aVar = aVar2;
        }
        e.a aVar3 = aVar;
        uVar.p((uVar.e() + 7) & (-8));
        int i15 = 32;
        int iH = uVar.h(32);
        e.b[] bVarArr = new e.b[iH];
        int i16 = 0;
        while (i16 < iH) {
            int iH2 = uVar.h(i11);
            int iH3 = uVar.h(i11);
            int iH4 = uVar.h(i15);
            if (iH4 > 128000) {
                return aVar3;
            }
            int i17 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iQ2) * d10) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i18 = 0;
            int i19 = 0;
            while (i18 < iH4) {
                int iB2 = i19 + b(uVar.h(iCeil2));
                if (iB2 < 0 || iB2 >= iQ2) {
                    return aVar3;
                }
                int i20 = i18 * 3;
                int i21 = iB2 * 5;
                fArr3[i20] = fArr2[i21];
                fArr3[i20 + 1] = fArr2[i21 + 1];
                fArr3[i20 + 2] = fArr2[i21 + 2];
                int i22 = i18 * 2;
                fArr4[i22] = fArr2[i21 + 3];
                fArr4[i22 + 1] = fArr2[i21 + 4];
                i18++;
                i19 = iB2;
            }
            bVarArr[i16] = new e.b(iH2, fArr3, fArr4, iH3);
            i16++;
            iH = i17;
            i15 = 32;
            d10 = 2.0d;
            i11 = 8;
        }
        return new e.a(bVarArr);
    }

    private static ArrayList<e.a> e(v vVar) {
        if (vVar.H() != 0) {
            return null;
        }
        vVar.V(7);
        int iQ = vVar.q();
        if (iQ == 1684433976) {
            v vVar2 = new v();
            Inflater inflater = new Inflater(true);
            try {
                if (!G.x0(vVar, vVar2, inflater)) {
                    inflater.end();
                    return null;
                }
                inflater.end();
                vVar = vVar2;
            } catch (Throwable th) {
                inflater.end();
                throw th;
            }
        } else if (iQ != 1918990112) {
            return null;
        }
        return g(vVar);
    }

    private static ArrayList<e.a> f(v vVar) {
        int iQ;
        vVar.V(8);
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG && (iQ = vVar.q() + iF) > iF && iQ <= iG) {
            int iQ2 = vVar.q();
            if (iQ2 == 2037673328 || iQ2 == 1836279920) {
                vVar.T(iQ);
                return e(vVar);
            }
            vVar.U(iQ);
            iF = iQ;
        }
        return null;
    }

    private static ArrayList<e.a> g(v vVar) {
        ArrayList<e.a> arrayList = new ArrayList<>();
        int iF = vVar.f();
        int iG = vVar.g();
        while (iF < iG) {
            int iQ = vVar.q() + iF;
            if (iQ <= iF || iQ > iG) {
                return null;
            }
            if (vVar.q() == 1835365224) {
                e.a aVarD = d(vVar);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            vVar.U(iQ);
            iF = iQ;
        }
        return arrayList;
    }
}
