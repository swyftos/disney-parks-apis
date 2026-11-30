package d8;

import h6.c0;
import j7.r0;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public final class v {
    private static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    private static boolean a(int i, boolean z) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        if (i == 1751476579 && z) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static r0 b(j7.r rVar) throws IOException {
        return c(rVar, true, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0169  */
    /* JADX WARN: Code duplicated, block: B:104:0x016c  */
    /* JADX WARN: Code duplicated, block: B:106:0x016f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0160  */
    /* JADX WARN: Code duplicated, block: B:99:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    private static r0 c(j7.r rVar, boolean z, boolean z2) throws IOException {
        r0 r0Var;
        int i;
        int i2;
        long j;
        int i3;
        int[] iArr;
        long length = rVar.getLength();
        long j2 = -1;
        long j3 = 4096;
        if (length != -1 && length <= 4096) {
            j3 = length;
        }
        int i4 = (int) j3;
        c0 c0Var = new c0(64);
        int i5 = 0;
        int i10 = 0;
        boolean z3 = false;
        while (true) {
            if (i10 < i4) {
                c0Var.b0(8);
                boolean z4 = true;
                if (rVar.peekFully(c0Var.f(), i5, 8, true)) {
                    long jS = c0Var.S();
                    int iZ = c0Var.z();
                    if (jS == 1) {
                        j2 = j2;
                        rVar.peekFully(c0Var.f(), 8, 8);
                        i2 = 16;
                        c0Var.e0(16);
                        jS = c0Var.J();
                        i10 = i10;
                    } else {
                        j2 = j2;
                        if (jS == 0) {
                            long length2 = rVar.getLength();
                            if (length2 != j2) {
                                jS = (length2 - rVar.getPeekPosition()) + ((long) 8);
                            }
                        }
                        i2 = 8;
                    }
                    long j4 = jS;
                    r0Var = null;
                    long j5 = i2;
                    if (j4 < j5) {
                        if (iZ != 1718773093 || i2 != 8) {
                            return new a(iZ, j4, i2);
                        }
                        j4 = j5;
                    }
                    int i11 = i10 + i2;
                    if (iZ == 1836019574) {
                        i4 += (int) j4;
                        if (length != -1 && i4 > length) {
                            i4 = (int) length;
                        }
                        i10 = i11;
                        i5 = 0;
                    } else {
                        if (iZ == 1953653099 || iZ == 1835297121 || iZ == 1835626086) {
                            j = length;
                            i3 = 0;
                            i10 = i11;
                        } else if (iZ == 1836019558 || iZ == 1836475768) {
                            i = 1;
                        } else {
                            if (iZ == 1835295092) {
                                z3 = true;
                            }
                            if (iZ != 1937007212 || j4 <= 1000000) {
                                j = length;
                                if ((((long) i11) + j4) - j5 < i4) {
                                    int i12 = (int) (j4 - j5);
                                    i10 = i11 + i12;
                                    if (iZ != 1718909296) {
                                        i3 = 0;
                                        if (i12 != 0) {
                                            rVar.advancePeekPosition(i12);
                                        }
                                    } else {
                                        if (i12 < 8) {
                                            return new a(iZ, i12, 8);
                                        }
                                        c0Var.b0(i12);
                                        i3 = 0;
                                        rVar.peekFully(c0Var.f(), 0, i12);
                                        int iZ2 = c0Var.z();
                                        if (a(iZ2, z2)) {
                                            z3 = true;
                                        }
                                        c0Var.g0(4);
                                        int iA = c0Var.a() / 4;
                                        if (!z3 && iA > 0) {
                                            iArr = new int[iA];
                                            int i13 = 0;
                                            while (true) {
                                                if (i13 >= iA) {
                                                    z4 = z3;
                                                    break;
                                                }
                                                int iZ3 = c0Var.z();
                                                iArr[i13] = iZ3;
                                                if (a(iZ3, z2)) {
                                                    break;
                                                }
                                                i13++;
                                            }
                                        } else {
                                            z4 = z3;
                                            iArr = r0Var;
                                        }
                                        if (!z4) {
                                            return new a0(iZ2, iArr);
                                        }
                                        z3 = z4;
                                    }
                                }
                            }
                            i = 0;
                        }
                        i5 = i3;
                        length = j;
                    }
                }
                if (!z3) {
                    return r.a;
                }
                if (z != i) {
                    return i != 0 ? i.b : i.c;
                }
                return r0Var;
            }
            r0Var = null;
            i = i5;
            if (!z3) {
                return r.a;
            }
            if (z != i) {
                if (i != 0) {
                }
            }
            return r0Var;
        }
    }

    public static r0 d(j7.r rVar, boolean z) throws IOException {
        return c(rVar, false, z);
    }
}
