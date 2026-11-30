package com.snap.camerakit.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public final class k16 extends vm1 {
    public ir5 n;
    public int o;
    public boolean p;
    public yh q;
    public cb6 r;

    @Override // com.snap.camerakit.internal.vm1
    public final long a(t70 t70Var) {
        byte[] bArr = t70Var.a;
        byte b = bArr[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        ir5 ir5Var = this.n;
        if (ir5Var == null) {
            throw new IllegalStateException();
        }
        int i = !ir5Var.c[(b >> 1) & (255 >>> (8 - ir5Var.d))].a ? ir5Var.a.e : ir5Var.a.f;
        long j = this.p ? (this.o + i) / 4 : 0;
        int length = bArr.length;
        int i2 = t70Var.c + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            int length2 = bArrCopyOf.length;
            t70Var.a = bArrCopyOf;
            t70Var.c = length2;
            t70Var.b = 0;
        } else {
            t70Var.j(i2);
        }
        byte[] bArr2 = t70Var.a;
        int i3 = t70Var.c;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // com.snap.camerakit.internal.vm1
    public final void b(long j) {
        this.g = j;
        this.p = j != 0;
        yh yhVar = this.q;
        this.o = yhVar != null ? yhVar.e : 0;
    }

    @Override // com.snap.camerakit.internal.vm1
    public final void c(boolean z) {
        super.c(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0382 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:0x0385  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v28, types: [int] */
    @Override // com.snap.camerakit.internal.vm1
    public final boolean d(t70 t70Var, long j, o21 o21Var) throws z11 {
        ir5 ir5Var;
        int i;
        if (this.n != null) {
            o21Var.a.getClass();
            return false;
        }
        yh yhVar = this.q;
        int i2 = 1;
        if (yhVar != null) {
            if (this.r == null) {
                this.r = ls.b(t70Var, true, true);
            } else {
                int i3 = t70Var.c;
                byte[] bArr = new byte[i3];
                System.arraycopy(t70Var.a, 0, bArr, 0, i3);
                int i4 = yhVar.a;
                int i5 = 5;
                ls.c(5, t70Var, false);
                int iP = t70Var.p() + 1;
                l75 l75Var = new l75(t70Var.a);
                int i6 = 8;
                l75Var.c(t70Var.b * 8);
                int i7 = 0;
                while (true) {
                    int i8 = 4;
                    int i9 = 16;
                    if (i7 < iP) {
                        int i10 = i6;
                        if (l75Var.a(24) != 5653314) {
                            throw new z11("expected code book to start with [0x56, 0x43, 0x42] at " + ((l75Var.c * 8) + l75Var.d), null, true, 1);
                        }
                        int iA = l75Var.a(16);
                        int iA2 = l75Var.a(24);
                        long[] jArr = new long[iA2];
                        long jFloor = 0;
                        if (l75Var.b()) {
                            i = iP;
                            int iA3 = l75Var.a(i5) + 1;
                            int i11 = 0;
                            while (i11 < iA2) {
                                int i12 = 0;
                                for (int i13 = iA2 - i11; i13 > 0; i13 >>>= 1) {
                                    i12++;
                                }
                                int i14 = 0;
                                for (int iA4 = l75Var.a(i12); i14 < iA4 && i11 < iA2; iA4 = iA4) {
                                    int i15 = i11;
                                    jArr[i15] = iA3;
                                    i11 = i15 + 1;
                                    i14++;
                                }
                                iA3++;
                                i11 = i11;
                            }
                        } else {
                            boolean zB = l75Var.b();
                            int i16 = 0;
                            while (i16 < iA2) {
                                if (!zB) {
                                    jArr[i16] = l75Var.a(i5) + 1;
                                } else if (l75Var.b()) {
                                    jArr[i16] = l75Var.a(i5) + 1;
                                } else {
                                    jArr[i16] = 0;
                                }
                                i16++;
                                iP = iP;
                                i5 = 5;
                            }
                            i = iP;
                        }
                        int iA5 = l75Var.a(4);
                        if (iA5 > 2) {
                            throw new z11(ue5.a(iA5, "lookup type greater than 2 not decodable: "), null, true, 1);
                        }
                        int i17 = i2;
                        if (iA5 == i17 || iA5 == 2) {
                            l75Var.c(32);
                            l75Var.c(32);
                            int iA6 = l75Var.a(4) + i17;
                            l75Var.c(i17);
                            if (iA5 != i17) {
                                jFloor = ((long) iA2) * ((long) iA);
                            } else if (iA != 0) {
                                jFloor = (long) Math.floor(Math.pow(iA2, 1.0d / ((double) iA)));
                            }
                            l75Var.c((int) (((long) iA6) * jFloor));
                        }
                        i7++;
                        i6 = i10;
                        iP = i;
                        i2 = 1;
                        i5 = 5;
                    } else {
                        ?? r10 = i2;
                        int i18 = i6;
                        int i19 = 6;
                        int iA7 = l75Var.a(6) + (r10 == true ? 1 : 0);
                        for (int i20 = 0; i20 < iA7; i20++) {
                            if (l75Var.a(16) != 0) {
                                throw new z11("placeholder of time domain transforms not zeroed out", null, r10, r10 == true ? 1 : 0);
                            }
                        }
                        int iA8 = l75Var.a(6) + (r10 == true ? 1 : 0);
                        int i21 = 0;
                        ?? r11 = r10;
                        while (true) {
                            int i22 = 3;
                            if (i21 >= iA8) {
                                int i23 = 1;
                                int iA9 = l75Var.a(i19) + 1;
                                int i24 = 0;
                                while (i24 < iA9) {
                                    if (l75Var.a(16) > 2) {
                                        throw new z11("residueType greater than 2 is not decodable", null, true, 1);
                                    }
                                    l75Var.c(24);
                                    l75Var.c(24);
                                    l75Var.c(24);
                                    int iA10 = l75Var.a(i19) + 1;
                                    int i25 = 8;
                                    l75Var.c(8);
                                    int[] iArr = new int[iA10];
                                    for (int i26 = 0; i26 < iA10; i26++) {
                                        iArr[i26] = ((l75Var.b() ? l75Var.a(5) : 0) * 8) + l75Var.a(3);
                                    }
                                    int i27 = 0;
                                    while (i27 < iA10) {
                                        int i28 = 0;
                                        while (i28 < i25) {
                                            if ((iArr[i27] & (1 << i28)) != 0) {
                                                l75Var.c(i25);
                                            }
                                            i28++;
                                            i25 = 8;
                                        }
                                        i27++;
                                        i25 = 8;
                                    }
                                    i24++;
                                    i19 = 6;
                                    i23 = 1;
                                }
                                int iA11 = l75Var.a(i19) + i23;
                                for (int i29 = 0; i29 < iA11; i29++) {
                                    int iA12 = l75Var.a(16);
                                    if (iA12 != 0) {
                                        LogInstrumentation.e("VorbisUtil", "mapping type other than 0 not supported: " + iA12);
                                    } else {
                                        int iA13 = l75Var.b() ? l75Var.a(4) + 1 : 1;
                                        if (l75Var.b()) {
                                            int iA14 = l75Var.a(8) + 1;
                                            for (int i30 = 0; i30 < iA14; i30++) {
                                                int i31 = i4 - 1;
                                                int i32 = 0;
                                                for (int i33 = i31; i33 > 0; i33 >>>= 1) {
                                                    i32++;
                                                }
                                                l75Var.c(i32);
                                                int i34 = 0;
                                                while (i31 > 0) {
                                                    i34++;
                                                    i31 >>>= 1;
                                                }
                                                l75Var.c(i34);
                                            }
                                        }
                                        if (l75Var.a(2) != 0) {
                                            throw new z11("to reserved bits must be zero after mapping coupling steps", null, true, 1);
                                        }
                                        if (iA13 > 1) {
                                            for (int i35 = 0; i35 < i4; i35++) {
                                                l75Var.c(4);
                                            }
                                        }
                                        for (int i36 = 0; i36 < iA13; i36++) {
                                            l75Var.c(8);
                                            l75Var.c(8);
                                            l75Var.c(8);
                                        }
                                    }
                                }
                                int iA15 = l75Var.a(6);
                                int i37 = iA15 + 1;
                                u7[] u7VarArr = new u7[i37];
                                for (int i38 = 0; i38 < i37; i38++) {
                                    boolean zB2 = l75Var.b();
                                    l75Var.a(16);
                                    l75Var.a(16);
                                    l75Var.a(8);
                                    u7VarArr[i38] = new u7(zB2);
                                }
                                if (!l75Var.b()) {
                                    throw new z11("framing bit after modes not set as expected", null, true, 1);
                                }
                                int i39 = 0;
                                while (iA15 > 0) {
                                    i39++;
                                    iA15 >>>= 1;
                                }
                                ir5Var = new ir5(yhVar, bArr, u7VarArr, i39);
                                break;
                            }
                            int iA16 = l75Var.a(i9);
                            if (iA16 == 0) {
                                int i40 = i18;
                                l75Var.c(i40);
                                l75Var.c(16);
                                l75Var.c(16);
                                l75Var.c(6);
                                l75Var.c(i40);
                                ?? A = l75Var.a(4) + r11;
                                int i41 = 0;
                                while (i41 < A) {
                                    l75Var.c(i40);
                                    i41++;
                                    i40 = 8;
                                }
                            } else {
                                if (iA16 != r11) {
                                    throw new z11(ue5.a(iA16, "floor type greater than 1 not decodable: "), null, true, 1);
                                }
                                int iA17 = l75Var.a(5);
                                int[] iArr2 = new int[iA17];
                                int i42 = -1;
                                for (int i43 = 0; i43 < iA17; i43++) {
                                    int iA18 = l75Var.a(i8);
                                    iArr2[i43] = iA18;
                                    if (iA18 > i42) {
                                        i42 = iA18;
                                    }
                                }
                                int i44 = i42 + 1;
                                int[] iArr3 = new int[i44];
                                int i45 = 0;
                                while (i45 < i44) {
                                    iArr3[i45] = l75Var.a(i22) + 1;
                                    int iA19 = l75Var.a(2);
                                    int i46 = i18;
                                    if (iA19 > 0) {
                                        l75Var.c(i46);
                                    }
                                    int i47 = 0;
                                    for (int i48 = 1; i47 < (i48 << iA19); i48 = 1) {
                                        l75Var.c(i46);
                                        i47++;
                                        i46 = 8;
                                    }
                                    i45++;
                                    i18 = 8;
                                    i22 = 3;
                                }
                                l75Var.c(2);
                                int iA20 = l75Var.a(4);
                                int i49 = 0;
                                int i50 = 0;
                                for (int i51 = 0; i51 < iA17; i51++) {
                                    i49 += iArr3[iArr2[i51]];
                                    while (i50 < i49) {
                                        l75Var.c(iA20);
                                        i50++;
                                    }
                                }
                            }
                            i21++;
                            i18 = 8;
                            i19 = 6;
                            i9 = 16;
                            r11 = 1;
                            i8 = 4;
                        }
                    }
                }
            }
            this.n = ir5Var;
            if (ir5Var == null) {
                return true;
            }
            yh yhVar2 = ir5Var.a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(yhVar2.g);
            arrayList.add(ir5Var.b);
            s54 s54Var = new s54();
            s54Var.k = "audio/vorbis";
            s54Var.f = yhVar2.d;
            s54Var.g = yhVar2.c;
            s54Var.x = yhVar2.a;
            s54Var.y = yhVar2.b;
            s54Var.m = arrayList;
            o21Var.a = new th4(s54Var);
            return true;
        }
        this.q = ls.a(t70Var);
        ir5Var = null;
        this.n = ir5Var;
        if (ir5Var == null) {
            return true;
        }
        yh yhVar3 = ir5Var.a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(yhVar3.g);
        arrayList2.add(ir5Var.b);
        s54 s54Var2 = new s54();
        s54Var2.k = "audio/vorbis";
        s54Var2.f = yhVar3.d;
        s54Var2.g = yhVar3.c;
        s54Var2.x = yhVar3.a;
        s54Var2.y = yhVar3.b;
        s54Var2.m = arrayList2;
        o21Var.a = new th4(s54Var2);
        return true;
    }
}
