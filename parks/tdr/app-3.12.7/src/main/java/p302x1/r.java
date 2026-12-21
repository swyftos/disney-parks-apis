package p302x1;

import M0.v;
import java.io.IOException;
import p042d1.InterfaceC3282q;
import p042d1.N;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f60276a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (i10 == 1751476579 && z10) {
            return true;
        }
        for (int i11 : f60276a) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static N b(InterfaceC3282q interfaceC3282q) throws IOException {
        return c(interfaceC3282q, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[RETURN] */
    private static N c(InterfaceC3282q interfaceC3282q, boolean z10, boolean z11) throws IOException {
        N n10;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        long jB = interfaceC3282q.b();
        long j10 = -1;
        long j11 = 4096;
        if (jB != -1 && jB <= 4096) {
            j11 = jB;
        }
        int i13 = (int) j11;
        v vVar = new v(64);
        int i14 = 0;
        int i15 = 0;
        boolean z12 = false;
        while (true) {
            if (i15 < i13) {
                vVar.Q(8);
                boolean z13 = true;
                if (interfaceC3282q.d(vVar.e(), i14, 8, true)) {
                    long J10 = vVar.J();
                    int iQ = vVar.q();
                    if (J10 == 1) {
                        j10 = j10;
                        interfaceC3282q.o(vVar.e(), 8, 8);
                        i11 = 16;
                        vVar.T(16);
                        J10 = vVar.A();
                        i15 = i15;
                    } else {
                        j10 = j10;
                        if (J10 == 0) {
                            long jB2 = interfaceC3282q.b();
                            if (jB2 != j10) {
                                J10 = (jB2 - interfaceC3282q.j()) + ((long) 8);
                            }
                        }
                        i11 = 8;
                    }
                    long j12 = J10;
                    long j13 = i11;
                    if (j12 < j13) {
                        return new c(iQ, j12, i11);
                    }
                    int i16 = i15 + i11;
                    n10 = null;
                    if (iQ == 1836019574) {
                        i13 += (int) j12;
                        if (jB != -1 && i13 > jB) {
                            i13 = (int) jB;
                        }
                        i15 = i16;
                        i14 = 0;
                    } else if (iQ == 1836019558 || iQ == 1836475768) {
                        i10 = 1;
                    } else {
                        if (iQ == 1835295092) {
                            z12 = true;
                        }
                        long j14 = jB;
                        if ((((long) i16) + j12) - j13 >= i13) {
                            i10 = 0;
                        } else {
                            int i17 = (int) (j12 - j13);
                            i15 = i16 + i17;
                            if (iQ != 1718909296) {
                                i12 = 0;
                                if (i17 != 0) {
                                    interfaceC3282q.k(i17);
                                }
                            } else {
                                if (i17 < 8) {
                                    return new c(iQ, i17, 8);
                                }
                                vVar.Q(i17);
                                i12 = 0;
                                interfaceC3282q.o(vVar.e(), 0, i17);
                                int iQ2 = vVar.q();
                                if (a(iQ2, z11)) {
                                    z12 = true;
                                }
                                vVar.V(4);
                                int iA = vVar.a() / 4;
                                if (!z12 && iA > 0) {
                                    iArr = new int[iA];
                                    int i18 = 0;
                                    while (true) {
                                        if (i18 >= iA) {
                                            z13 = z12;
                                            break;
                                        }
                                        int iQ3 = vVar.q();
                                        iArr[i18] = iQ3;
                                        if (a(iQ3, z11)) {
                                            break;
                                        }
                                        i18++;
                                    }
                                } else {
                                    z13 = z12;
                                    iArr = null;
                                }
                                if (!z13) {
                                    return new w(iQ2, iArr);
                                }
                                z12 = z13;
                            }
                            i14 = i12;
                            jB = j14;
                        }
                    }
                }
                if (!z12) {
                    return n.f60263a;
                }
                if (z10 != i10) {
                    return i10 != 0 ? i.f60227b : i.f60228c;
                }
                return n10;
            }
            n10 = null;
            i10 = i14;
            if (!z12) {
                return n.f60263a;
            }
            if (z10 != i10) {
                if (i10 != 0) {
                }
            }
            return n10;
        }
    }

    public static N d(InterfaceC3282q interfaceC3282q, boolean z10) throws IOException {
        return c(interfaceC3282q, false, z10);
    }
}
