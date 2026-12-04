package p018d1;

import N0.G;
import N0.u;
import N0.v;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: ProjectionDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f {
    public static e a(byte[] bArr, int i5) {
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
            return new e(arrayListF.get(0), i5);
        }
        if (size != 2) {
            return null;
        }
        return new e(arrayListF.get(0), arrayListF.get(1), i5);
    }

    private static int b(int i5) {
        return (-(i5 & 1)) ^ (i5 >> 1);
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
        for (int i5 = 0; i5 < iQ; i5++) {
            fArr[i5] = vVar.p();
        }
        int iQ2 = vVar.q();
        if (iQ2 > 32000) {
            return null;
        }
        double d5 = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iQ) * 2.0d) / dLog);
        u uVar = new u(vVar.e());
        int i6 = 8;
        uVar.p(vVar.f() * 8);
        float[] fArr2 = new float[iQ2 * 5];
        int[] iArr = new int[5];
        int i7 = 0;
        int i8 = 0;
        while (i7 < iQ2) {
            e.a aVar2 = aVar;
            int i9 = 0;
            while (i9 < 5) {
                int iB = iArr[i9] + b(uVar.h(iCeil));
                if (iB >= iQ || iB < 0) {
                    return aVar2;
                }
                fArr2[i8] = fArr[iB];
                iArr[i9] = iB;
                i9++;
                i8++;
            }
            i7++;
            aVar = aVar2;
        }
        e.a aVar3 = aVar;
        uVar.p((uVar.e() + 7) & (-8));
        int i10 = 32;
        int iH = uVar.h(32);
        e.b[] bVarArr = new e.b[iH];
        int i11 = 0;
        while (i11 < iH) {
            int iH2 = uVar.h(i6);
            int iH3 = uVar.h(i6);
            int iH4 = uVar.h(i10);
            if (iH4 > 128000) {
                return aVar3;
            }
            int i12 = iH;
            int iCeil2 = (int) Math.ceil(Math.log(((double) iQ2) * d5) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int i13 = 0;
            int i14 = 0;
            while (i13 < iH4) {
                int iB2 = i14 + b(uVar.h(iCeil2));
                if (iB2 < 0 || iB2 >= iQ2) {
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
            bVarArr[i11] = new e.b(iH2, fArr3, fArr4, iH3);
            i11++;
            iH = i12;
            i10 = 32;
            d5 = 2.0d;
            i6 = 8;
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
