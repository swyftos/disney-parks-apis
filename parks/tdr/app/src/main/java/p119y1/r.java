package p119y1;

import N0.v;
import java.io.IOException;
import p023e1.InterfaceC1162q;
import p023e1.N;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f21632a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i5, boolean z4) {
        if ((i5 >>> 8) == 3368816) {
            return true;
        }
        if (i5 == 1751476579 && z4) {
            return true;
        }
        for (int i6 : f21632a) {
            if (i6 == i5) {
                return true;
            }
        }
        return false;
    }

    public static N b(InterfaceC1162q interfaceC1162q) throws IOException {
        return c(interfaceC1162q, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0132  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0138  */
    /* JADX WARN: Code duplicated, block: B:85:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e A[RETURN] */
    private static N c(InterfaceC1162q interfaceC1162q, boolean z4, boolean z5) throws IOException {
        N n5;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        long jB = interfaceC1162q.b();
        long j5 = -1;
        long j6 = 4096;
        if (jB != -1 && jB <= 4096) {
            j6 = jB;
        }
        int i8 = (int) j6;
        v vVar = new v(64);
        int i9 = 0;
        int i10 = 0;
        boolean z6 = false;
        while (true) {
            if (i10 < i8) {
                vVar.Q(8);
                boolean z7 = true;
                if (interfaceC1162q.e(vVar.e(), i9, 8, true)) {
                    long J4 = vVar.J();
                    int iQ = vVar.q();
                    if (J4 == 1) {
                        j5 = j5;
                        interfaceC1162q.o(vVar.e(), 8, 8);
                        i6 = 16;
                        vVar.T(16);
                        J4 = vVar.A();
                        i10 = i10;
                    } else {
                        j5 = j5;
                        if (J4 == 0) {
                            long jB2 = interfaceC1162q.b();
                            if (jB2 != j5) {
                                J4 = (jB2 - interfaceC1162q.j()) + ((long) 8);
                            }
                        }
                        i6 = 8;
                    }
                    long j7 = J4;
                    long j8 = i6;
                    if (j7 < j8) {
                        return new c(iQ, j7, i6);
                    }
                    int i11 = i10 + i6;
                    n5 = null;
                    if (iQ == 1836019574) {
                        i8 += (int) j7;
                        if (jB != -1 && i8 > jB) {
                            i8 = (int) jB;
                        }
                        i10 = i11;
                        i9 = 0;
                    } else if (iQ == 1836019558 || iQ == 1836475768) {
                        i5 = 1;
                    } else {
                        if (iQ == 1835295092) {
                            z6 = true;
                        }
                        long j9 = jB;
                        if ((((long) i11) + j7) - j8 >= i8) {
                            i5 = 0;
                        } else {
                            int i12 = (int) (j7 - j8);
                            i10 = i11 + i12;
                            if (iQ != 1718909296) {
                                i7 = 0;
                                if (i12 != 0) {
                                    interfaceC1162q.k(i12);
                                }
                            } else {
                                if (i12 < 8) {
                                    return new c(iQ, i12, 8);
                                }
                                vVar.Q(i12);
                                i7 = 0;
                                interfaceC1162q.o(vVar.e(), 0, i12);
                                int iQ2 = vVar.q();
                                if (a(iQ2, z5)) {
                                    z6 = true;
                                }
                                vVar.V(4);
                                int iA = vVar.a() / 4;
                                if (!z6 && iA > 0) {
                                    iArr = new int[iA];
                                    int i13 = 0;
                                    while (true) {
                                        if (i13 >= iA) {
                                            z7 = z6;
                                            break;
                                        }
                                        int iQ3 = vVar.q();
                                        iArr[i13] = iQ3;
                                        if (a(iQ3, z5)) {
                                            break;
                                        }
                                        i13++;
                                    }
                                } else {
                                    z7 = z6;
                                    iArr = null;
                                }
                                if (!z7) {
                                    return new w(iQ2, iArr);
                                }
                                z6 = z7;
                            }
                            i9 = i7;
                            jB = j9;
                        }
                    }
                }
                if (!z6) {
                    return n.f21619a;
                }
                if (z4 != i5) {
                    return i5 != 0 ? i.f21583b : i.f21584c;
                }
                return n5;
            }
            n5 = null;
            i5 = i9;
            if (!z6) {
                return n.f21619a;
            }
            if (z4 != i5) {
                if (i5 != 0) {
                }
            }
            return n5;
        }
    }

    public static N d(InterfaceC1162q interfaceC1162q, boolean z4) throws IOException {
        return c(interfaceC1162q, false, z4);
    }
}
