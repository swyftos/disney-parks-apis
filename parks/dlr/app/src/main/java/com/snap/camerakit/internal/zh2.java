package com.snap.camerakit.internal;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zh2 extends lx3 {
    public static final int[] d = new int[0];
    public static final aq2 e = new c73(new Comparator() { // from class: com.snap.camerakit.internal.xh2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return zh2.d((Integer) obj, (Integer) obj2);
        }
    });
    public static final aq2 f = new c73(new Comparator() { // from class: com.snap.camerakit.internal.yh2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return zh2.i((Integer) obj, (Integer) obj2);
        }
    });
    public final ht1 b;
    public final AtomicReference c;

    public zh2(Context context) {
        ht1 ht1Var = new ht1();
        t31 t31Var = t31.M;
        t31 t31Var2 = new t31(new vd1(context));
        this.b = ht1Var;
        this.c = new AtomicReference(t31Var2);
    }

    public static int c(th4 th4Var, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(th4Var.c)) {
            return 4;
        }
        String strE = e(str);
        String strE2 = e(th4Var.c);
        if (strE2 == null || strE == null) {
            return (z && strE2 == null) ? 1 : 0;
        }
        if (strE2.startsWith(strE) || strE.startsWith(strE2)) {
            return 3;
        }
        int i = up3.a;
        return strE2.split("-", 2)[0].equals(strE.split("-", 2)[0]) ? 2 : 0;
    }

    public static /* synthetic */ int d(Integer num, Integer num2) {
        if (num.intValue() == -1) {
            return num2.intValue() == -1 ? 0 : -1;
        }
        if (num2.intValue() == -1) {
            return 1;
        }
        return num.intValue() - num2.intValue();
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    public static ArrayList f(ri2 ri2Var, int i, int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        Point point;
        ArrayList arrayList = new ArrayList(ri2Var.a);
        for (int i6 = 0; i6 < ri2Var.a; i6++) {
            arrayList.add(Integer.valueOf(i6));
        }
        if (i != Integer.MAX_VALUE && i2 != Integer.MAX_VALUE) {
            int i7 = Integer.MAX_VALUE;
            for (int i8 = 0; i8 < ri2Var.a; i8++) {
                th4 th4Var = ri2Var.b[i8];
                int i9 = th4Var.q;
                if (i9 > 0 && (i3 = th4Var.r) > 0) {
                    if (!z) {
                        i4 = i;
                        i5 = i2;
                    } else if ((i9 > i3) != (i > i2)) {
                        i5 = i;
                        i4 = i2;
                    } else {
                        i4 = i;
                        i5 = i2;
                    }
                    int i10 = i9 * i5;
                    int i11 = i3 * i4;
                    if (i10 >= i11) {
                        int i12 = up3.a;
                        point = new Point(i4, ((i11 + i9) - 1) / i9);
                    } else {
                        int i13 = up3.a;
                        point = new Point(((i10 + i3) - 1) / i3, i5);
                    }
                    int i14 = th4Var.q;
                    int i15 = th4Var.r;
                    int i16 = i14 * i15;
                    if (i14 >= ((int) (point.x * 0.98f)) && i15 >= ((int) (point.y * 0.98f)) && i16 < i7) {
                        i7 = i16;
                    }
                }
            }
            if (i7 != Integer.MAX_VALUE) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    int iA = ri2Var.b[((Integer) arrayList.get(size)).intValue()].a();
                    if (iA == -1 || iA > i7) {
                        arrayList.remove(size);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean g(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public static boolean h(th4 th4Var, String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        if ((th4Var.e & 16384) == 0 && g(i, false) && (i & i2) != 0 && ((str == null || up3.p(th4Var.l, str)) && (((i11 = th4Var.q) == -1 || (i7 <= i11 && i11 <= i3)) && ((i12 = th4Var.r) == -1 || (i8 <= i12 && i12 <= i4))))) {
            float f2 = th4Var.s;
            if ((f2 == -1.0f || (i9 <= f2 && f2 <= i5)) && (i13 = th4Var.h) != -1 && i10 <= i13 && i13 <= i6) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ int i(Integer num, Integer num2) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:183:0x033e  */
    /* JADX WARN: Code duplicated, block: B:405:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0197  */
    /* JADX WARN: Code duplicated, block: B:81:0x019c  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v67 */
    /* JADX WARN: Type inference failed for: r10v68, types: [com.snap.camerakit.internal.c82] */
    /* JADX WARN: Type inference failed for: r10v70 */
    /* JADX WARN: Type inference failed for: r10v71 */
    /* JADX WARN: Type inference failed for: r10v78 */
    /* JADX WARN: Type inference failed for: r4v90, types: [com.snap.camerakit.internal.c82] */
    /* JADX WARN: Type inference failed for: r5v102 */
    /* JADX WARN: Type inference failed for: r5v75, types: [com.snap.camerakit.internal.ri2] */
    /* JADX WARN: Type inference failed for: r5v78 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v83 */
    @Override // com.snap.camerakit.internal.lx3
    public final Pair b(hn3 hn3Var, int[][][] iArr, int[] iArr2, i6 i6Var, ps2 ps2Var) {
        int i;
        boolean z;
        double dLog;
        int[] iArr3;
        Object obj;
        int i2;
        Pair pairCreate;
        int i3;
        int i4;
        int i5;
        int i6;
        ro0 ro0Var;
        Pair pairCreate2;
        int i7;
        int i8;
        int i9;
        int i10;
        String str;
        int i11;
        int i12;
        ro0[] ro0VarArr;
        int i13;
        boolean z2;
        boolean z3;
        ro0 ro0Var2;
        ro0 ro0Var3;
        ro0 ro0Var4;
        ?? r6;
        int i14;
        int i15;
        ?? r5;
        ri2 ri2Var;
        ArrayList arrayListF;
        int[] iArr4;
        int i16;
        ?? r10;
        ?? r7;
        int i17;
        th4 th4Var;
        int i18;
        ?? c82Var;
        int i19;
        String str2;
        int[] iArrA;
        int i20;
        int i21;
        t31 t31Var = (t31) this.c.get();
        int i22 = hn3Var.a;
        ro0[] ro0VarArr2 = new ro0[i22];
        int i23 = 0;
        boolean z4 = false;
        boolean z5 = false;
        while (i23 < i22) {
            if (2 == hn3Var.b[i23]) {
                if (z4) {
                    ro0VarArr = ro0VarArr2;
                    i13 = i23;
                    z2 = z5;
                    z3 = true;
                } else {
                    ct2 ct2Var = hn3Var.c[i23];
                    int[][] iArr5 = iArr[i23];
                    int i24 = iArr2[i23];
                    if (t31Var.v || t31Var.u) {
                        ro0VarArr = ro0VarArr2;
                        i13 = i23;
                        z2 = z5;
                        ro0Var2 = null;
                    } else {
                        int i25 = t31Var.C ? 24 : 16;
                        boolean z6 = t31Var.B && (i24 & i25) != 0;
                        ro0Var2 = null;
                        int i26 = 0;
                        while (true) {
                            if (i26 < ct2Var.a) {
                                ri2 ri2Var2 = ct2Var.b[i26];
                                int[] iArr6 = iArr5[i26];
                                int i27 = t31Var.a;
                                int i28 = t31Var.b;
                                z3 = true;
                                int i29 = t31Var.c;
                                int i30 = t31Var.d;
                                ro0VarArr = ro0VarArr2;
                                int i31 = t31Var.e;
                                int i32 = t31Var.f;
                                int i33 = t31Var.g;
                                int i34 = t31Var.h;
                                int i35 = t31Var.i;
                                int i36 = t31Var.j;
                                i13 = i23;
                                boolean z7 = t31Var.k;
                                z2 = z5;
                                if (ri2Var2.a < 2) {
                                    iArrA = d;
                                } else {
                                    ArrayList arrayListF2 = f(ri2Var2, i35, i36, z7);
                                    if (arrayListF2.size() < 2) {
                                        iArrA = d;
                                    } else {
                                        if (z6) {
                                            str2 = null;
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            String str3 = null;
                                            int i37 = 0;
                                            int i38 = 0;
                                            while (i37 < arrayListF2.size()) {
                                                int i39 = i37;
                                                String str4 = ri2Var2.b[((Integer) arrayListF2.get(i37)).intValue()].l;
                                                HashSet hashSet2 = hashSet;
                                                if (hashSet.add(str4)) {
                                                    int i40 = 0;
                                                    int i41 = 0;
                                                    while (i41 < arrayListF2.size()) {
                                                        int iIntValue = ((Integer) arrayListF2.get(i41)).intValue();
                                                        int i42 = i28;
                                                        int i43 = i29;
                                                        if (h(ri2Var2.b[iIntValue], str4, iArr6[iIntValue], i25, i27, i42, i43, i30, i31, i32, i33, i34)) {
                                                            i40++;
                                                        }
                                                        i41++;
                                                        i28 = i42;
                                                        i29 = i43;
                                                    }
                                                    i20 = i28;
                                                    i21 = i29;
                                                    if (i40 > i38) {
                                                        i38 = i40;
                                                        str3 = str4;
                                                    }
                                                } else {
                                                    i20 = i28;
                                                    i21 = i29;
                                                }
                                                i37 = i39 + 1;
                                                i28 = i20;
                                                i29 = i21;
                                                hashSet = hashSet2;
                                            }
                                            str2 = str3;
                                        }
                                        int i44 = i28;
                                        int i45 = i29;
                                        for (int size = arrayListF2.size() - 1; size >= 0; size--) {
                                            int iIntValue2 = ((Integer) arrayListF2.get(size)).intValue();
                                            if (!h(ri2Var2.b[iIntValue2], str2, iArr6[iIntValue2], i25, i27, i44, i45, i30, i31, i32, i33, i34)) {
                                                arrayListF2.remove(size);
                                            }
                                        }
                                        iArrA = arrayListF2.size() < 2 ? d : kx0.a(arrayListF2);
                                    }
                                }
                                if (iArrA.length > 0) {
                                    ro0Var3 = new ro0(ri2Var2, iArrA);
                                    break;
                                }
                                i26++;
                                ro0VarArr2 = ro0VarArr;
                                i23 = i13;
                                z5 = z2;
                            } else {
                                ro0VarArr = ro0VarArr2;
                                i13 = i23;
                                z2 = z5;
                            }
                        }
                        if (ro0Var3 == null) {
                            ro0 ro0Var5 = ro0Var2;
                            r6 = ro0Var5;
                            i14 = 0;
                            i15 = -1;
                            r5 = ro0Var5;
                            while (i14 < ct2Var.a) {
                                ri2Var = ct2Var.b[i14];
                                arrayListF = f(ri2Var, t31Var.i, t31Var.j, t31Var.k);
                                iArr4 = iArr5[i14];
                                i16 = i15;
                                r10 = r6;
                                r7 = r5;
                                i17 = 0;
                                while (i17 < ri2Var.a) {
                                    th4Var = ri2Var.b[i17];
                                    if ((th4Var.e & 16384) != 0) {
                                        i18 = i14;
                                    } else {
                                        i18 = i14;
                                        if (g(iArr4[i17], t31Var.H)) {
                                            i19 = i17;
                                            c82Var = new c82(th4Var, t31Var, iArr4[i17], arrayListF.contains(Integer.valueOf(i19)));
                                            if ((c82Var.a || t31Var.A) && (r10 == 0 || c82Var.compareTo(r10) > 0)) {
                                                r10 = c82Var;
                                                r7 = ri2Var;
                                                i16 = i19;
                                            }
                                        }
                                        i17 = i19 + 1;
                                        i14 = i18;
                                        r7 = r7;
                                        r10 = r10;
                                    }
                                    i19 = i17;
                                    i17 = i19 + 1;
                                    i14 = i18;
                                    r7 = r7;
                                    r10 = r10;
                                }
                                i14++;
                                r5 = r7;
                                r6 = r10;
                                i15 = i16;
                            }
                            if (r5 == 0) {
                                ro0Var4 = ro0Var2;
                            } else {
                                ro0Var4 = new ro0(r5, i15);
                            }
                        } else {
                            ro0Var4 = ro0Var3;
                        }
                        ro0VarArr[i13] = ro0Var4;
                        if (ro0Var4 != null) {
                            z4 = z3;
                        } else {
                            z4 = false;
                        }
                    }
                    z3 = true;
                    ro0Var3 = ro0Var2;
                    if (ro0Var3 == null) {
                        ro0 ro0Var6 = ro0Var2;
                        r6 = ro0Var6;
                        i14 = 0;
                        i15 = -1;
                        r5 = ro0Var6;
                        while (i14 < ct2Var.a) {
                            ri2Var = ct2Var.b[i14];
                            arrayListF = f(ri2Var, t31Var.i, t31Var.j, t31Var.k);
                            iArr4 = iArr5[i14];
                            i16 = i15;
                            r10 = r6;
                            r7 = r5;
                            i17 = 0;
                            while (i17 < ri2Var.a) {
                                th4Var = ri2Var.b[i17];
                                if ((th4Var.e & 16384) != 0) {
                                    i18 = i14;
                                } else {
                                    i18 = i14;
                                    if (g(iArr4[i17], t31Var.H)) {
                                        i19 = i17;
                                        c82Var = new c82(th4Var, t31Var, iArr4[i17], arrayListF.contains(Integer.valueOf(i19)));
                                        if (c82Var.a) {
                                            r10 = c82Var;
                                            r7 = ri2Var;
                                            i16 = i19;
                                        } else {
                                            r10 = c82Var;
                                            r7 = ri2Var;
                                            i16 = i19;
                                        }
                                    }
                                    i17 = i19 + 1;
                                    i14 = i18;
                                    r7 = r7;
                                    r10 = r10;
                                }
                                i19 = i17;
                                i17 = i19 + 1;
                                i14 = i18;
                                r7 = r7;
                                r10 = r10;
                            }
                            i14++;
                            r5 = r7;
                            r6 = r10;
                            i15 = i16;
                        }
                        if (r5 == 0) {
                            ro0Var4 = ro0Var2;
                        } else {
                            ro0Var4 = new ro0(r5, i15);
                        }
                    } else {
                        ro0Var4 = ro0Var3;
                    }
                    ro0VarArr[i13] = ro0Var4;
                    if (ro0Var4 != null) {
                        z4 = z3;
                    } else {
                        z4 = false;
                    }
                }
                z5 = z2 | (hn3Var.c[i13].a > 0 ? z3 : false);
            } else {
                ro0VarArr = ro0VarArr2;
                i13 = i23;
            }
            i23 = i13 + 1;
            ro0VarArr2 = ro0VarArr;
        }
        ro0[] ro0VarArr3 = ro0VarArr2;
        boolean z8 = z5;
        Object obj2 = null;
        nj0 nj0Var = null;
        String str5 = null;
        int i46 = 0;
        int i47 = -1;
        while (i46 < i22) {
            if (1 == hn3Var.b[i46]) {
                boolean z9 = t31Var.J || !z8;
                ct2 ct2Var2 = hn3Var.c[i46];
                int[][] iArr7 = iArr[i46];
                int i48 = iArr2[i46];
                nj0 nj0Var2 = null;
                int i49 = 0;
                int i50 = -1;
                int i51 = -1;
                while (i49 < ct2Var2.a) {
                    ri2 ri2Var3 = ct2Var2.b[i49];
                    int[] iArr8 = iArr7[i49];
                    int i52 = i46;
                    boolean z10 = z9;
                    nj0 nj0Var3 = nj0Var2;
                    int i53 = i51;
                    int i54 = i50;
                    int i55 = 0;
                    while (i55 < ri2Var3.a) {
                        int[][] iArr9 = iArr7;
                        if (g(iArr8[i55], t31Var.H)) {
                            i12 = i49;
                            nj0 nj0Var4 = new nj0(ri2Var3.b[i55], t31Var, iArr8[i55]);
                            if ((nj0Var4.a || t31Var.D) && (nj0Var3 == null || nj0Var4.compareTo(nj0Var3) > 0)) {
                                nj0Var3 = nj0Var4;
                                i53 = i55;
                                i54 = i12;
                            }
                        } else {
                            i12 = i49;
                        }
                        i55++;
                        iArr7 = iArr9;
                        i49 = i12;
                    }
                    i49++;
                    i50 = i54;
                    i51 = i53;
                    z9 = z10;
                    nj0Var2 = nj0Var3;
                    i46 = i52;
                }
                i5 = i46;
                boolean z11 = z9;
                int[][] iArr10 = iArr7;
                if (i50 == -1) {
                    pairCreate2 = null;
                } else {
                    ri2 ri2Var4 = ct2Var2.b[i50];
                    if (t31Var.v || t31Var.u || !z11) {
                        i6 = i51;
                    } else {
                        int[] iArr11 = iArr10[i50];
                        int i56 = t31Var.p;
                        boolean z12 = t31Var.E;
                        boolean z13 = t31Var.F;
                        boolean z14 = t31Var.G;
                        th4 th4Var2 = ri2Var4.b[i51];
                        int[] iArr12 = new int[ri2Var4.a];
                        int i57 = 0;
                        int i58 = 0;
                        while (i57 < ri2Var4.a) {
                            if (i57 != i51) {
                                th4 th4Var3 = ri2Var4.b[i57];
                                i7 = i57;
                                i8 = i51;
                                if (!g(iArr11[i7], false) || (i9 = th4Var3.h) == -1 || i9 > i56 || ((!z14 && ((i11 = th4Var3.y) == -1 || i11 != th4Var2.y)) || ((!z12 && ((str = th4Var3.l) == null || !TextUtils.equals(str, th4Var2.l))) || (!z13 && ((i10 = th4Var3.z) == -1 || i10 != th4Var2.z))))) {
                                }
                                i57 = i7 + 1;
                                i51 = i8;
                            } else {
                                i7 = i57;
                                i8 = i51;
                            }
                            iArr12[i58] = i7;
                            i58++;
                            i57 = i7 + 1;
                            i51 = i8;
                        }
                        i6 = i51;
                        int[] iArrCopyOf = Arrays.copyOf(iArr12, i58);
                        ro0Var = iArrCopyOf.length > 1 ? new ro0(ri2Var4, iArrCopyOf) : null;
                        if (ro0Var == null) {
                            ro0Var = new ro0(ri2Var4, i6);
                        }
                        nj0Var2.getClass();
                        pairCreate2 = Pair.create(ro0Var, nj0Var2);
                    }
                    if (ro0Var == null) {
                        ro0Var = new ro0(ri2Var4, i6);
                    }
                    nj0Var2.getClass();
                    pairCreate2 = Pair.create(ro0Var, nj0Var2);
                }
                if (pairCreate2 != null && (nj0Var == null || ((nj0) pairCreate2.second).compareTo(nj0Var) > 0)) {
                    if (i47 != -1) {
                        ro0VarArr3[i47] = null;
                    }
                    ro0 ro0Var7 = (ro0) pairCreate2.first;
                    ro0VarArr3[i5] = ro0Var7;
                    str5 = ro0Var7.a.b[ro0Var7.b[0]].c;
                    nj0Var = (nj0) pairCreate2.second;
                    i47 = i5;
                }
            } else {
                i5 = i46;
            }
            i46 = i5 + 1;
        }
        zx1 zx1Var = null;
        int i59 = 0;
        int i60 = -1;
        while (i59 < i22) {
            int i61 = hn3Var.b[i59];
            if (i61 == 1 || i61 == 2) {
                i2 = i59;
            } else if (i61 != 3) {
                ct2 ct2Var3 = hn3Var.c[i59];
                int[][] iArr13 = iArr[i59];
                ri2 ri2Var5 = null;
                zt0 zt0Var = null;
                int i62 = 0;
                int i63 = 0;
                while (i62 < ct2Var3.a) {
                    ri2 ri2Var6 = ct2Var3.b[i62];
                    int[] iArr14 = iArr13[i62];
                    int i64 = i59;
                    ct2 ct2Var4 = ct2Var3;
                    zt0 zt0Var2 = zt0Var;
                    ri2 ri2Var7 = ri2Var5;
                    int i65 = i63;
                    int i66 = 0;
                    while (i66 < ri2Var6.a) {
                        int[][] iArr15 = iArr13;
                        if (g(iArr14[i66], t31Var.H)) {
                            i4 = i62;
                            zt0 zt0Var3 = new zt0(ri2Var6.b[i66], iArr14[i66]);
                            if (zt0Var2 == null || fi3.g(z31.a(zt0Var3.b, zt0Var2.b)).e(zt0Var3.a, zt0Var2.a).a() > 0) {
                                i65 = i66;
                                ri2Var7 = ri2Var6;
                                zt0Var2 = zt0Var3;
                            }
                        } else {
                            i4 = i62;
                        }
                        i66++;
                        iArr13 = iArr15;
                        i62 = i4;
                    }
                    i62++;
                    ct2Var3 = ct2Var4;
                    i63 = i65;
                    ri2Var5 = ri2Var7;
                    zt0Var = zt0Var2;
                    i59 = i64;
                }
                i2 = i59;
                ro0VarArr3[i2] = ri2Var5 == null ? null : new ro0(ri2Var5, i63);
            } else {
                i2 = i59;
                ct2 ct2Var5 = hn3Var.c[i2];
                int[][] iArr16 = iArr[i2];
                ri2 ri2Var8 = null;
                zx1 zx1Var2 = null;
                int i67 = 0;
                int i68 = -1;
                while (i67 < ct2Var5.a) {
                    ri2 ri2Var9 = ct2Var5.b[i67];
                    int[] iArr17 = iArr16[i67];
                    ct2 ct2Var6 = ct2Var5;
                    zx1 zx1Var3 = zx1Var2;
                    ri2 ri2Var10 = ri2Var8;
                    int i69 = i68;
                    int i70 = 0;
                    while (i70 < ri2Var9.a) {
                        int[][] iArr18 = iArr16;
                        if (g(iArr17[i70], t31Var.H)) {
                            i3 = i67;
                            zx1 zx1Var4 = new zx1(ri2Var9.b[i70], t31Var, iArr17[i70], str5);
                            if (zx1Var4.a && (zx1Var3 == null || zx1Var4.compareTo(zx1Var3) > 0)) {
                                zx1Var3 = zx1Var4;
                                i69 = i70;
                                ri2Var10 = ri2Var9;
                            }
                        } else {
                            i3 = i67;
                        }
                        i70++;
                        iArr16 = iArr18;
                        i67 = i3;
                    }
                    i67++;
                    ct2Var5 = ct2Var6;
                    i68 = i69;
                    ri2Var8 = ri2Var10;
                    zx1Var2 = zx1Var3;
                }
                if (ri2Var8 == null) {
                    pairCreate = null;
                } else {
                    ro0 ro0Var8 = new ro0(ri2Var8, i68);
                    zx1Var2.getClass();
                    pairCreate = Pair.create(ro0Var8, zx1Var2);
                }
                if (pairCreate != null && (zx1Var == null || ((zx1) pairCreate.second).compareTo(zx1Var) > 0)) {
                    if (i60 != -1) {
                        ro0VarArr3[i60] = null;
                    }
                    ro0VarArr3[i2] = (ro0) pairCreate.first;
                    zx1Var = (zx1) pairCreate.second;
                    i60 = i2;
                }
            }
            i59 = i2 + 1;
        }
        SparseArray sparseArray = new SparseArray();
        int i71 = hn3Var.a;
        for (int i72 = 0; i72 < i71; i72++) {
            ct2 ct2Var7 = hn3Var.c[i72];
            for (int i73 = 0; i73 < ct2Var7.a; i73++) {
                w84 w84Var = (w84) t31Var.w.a.get(ct2Var7.b[i73]);
                if (w84Var != null) {
                    int iD = el2.d(w84Var.a.b[0].l);
                    Pair pair = (Pair) sparseArray.get(iD);
                    if (pair == null || ((w84) pair.first).b.isEmpty()) {
                        sparseArray.put(iD, Pair.create(w84Var, Integer.valueOf(i72)));
                    }
                }
            }
        }
        ct2 ct2Var8 = hn3Var.e;
        for (int i74 = 0; i74 < ct2Var8.a; i74++) {
            w84 w84Var2 = (w84) t31Var.w.a.get(ct2Var8.b[i74]);
            if (w84Var2 != null) {
                int iD2 = el2.d(w84Var2.a.b[0].l);
                Pair pair2 = (Pair) sparseArray.get(iD2);
                if (pair2 == null || ((w84) pair2.first).b.isEmpty()) {
                    sparseArray.put(iD2, Pair.create(w84Var2, -1));
                }
            }
        }
        for (int i75 = 0; i75 < sparseArray.size(); i75++) {
            Pair pair3 = (Pair) sparseArray.valueAt(i75);
            int iKeyAt = sparseArray.keyAt(i75);
            w84 w84Var3 = (w84) pair3.first;
            int iIntValue3 = ((Integer) pair3.second).intValue();
            for (int i76 = 0; i76 < i22; i76++) {
                if (iIntValue3 == i76) {
                    ro0VarArr3[i76] = new ro0(w84Var3.a, kx0.a(w84Var3.b));
                } else if (hn3Var.b[i76] == iKeyAt) {
                    ro0VarArr3[i76] = null;
                }
            }
        }
        for (int i77 = 0; i77 < i22; i77++) {
            ct2 ct2Var9 = hn3Var.c[i77];
            Map map = (Map) t31Var.K.get(i77);
            if (map != null && map.containsKey(ct2Var9)) {
                ct2 ct2Var10 = hn3Var.c[i77];
                Map map2 = (Map) t31Var.K.get(i77);
                bo1 bo1Var = map2 != null ? (bo1) map2.get(ct2Var10) : null;
                ro0VarArr3[i77] = bo1Var == null ? null : new ro0(ct2Var10.b[bo1Var.a], bo1Var.b, bo1Var.c);
            }
        }
        for (int i78 = 0; i78 < i22; i78++) {
            int i79 = hn3Var.b[i78];
            if (t31Var.L.get(i78) || t31Var.x.contains(Integer.valueOf(i79))) {
                ro0VarArr3[i78] = null;
            }
        }
        ht1 ht1Var = this.b;
        this.a.getClass();
        ht1Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i80 = 0;
        while (i80 < i22) {
            ro0 ro0Var9 = ro0VarArr3[i80];
            if (ro0Var9 == null || ro0Var9.b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                na2 na2VarK = u43.k();
                na2VarK.e(new mj1(0L, 0L));
                arrayList.add(na2VarK);
                obj = obj2;
            }
            i80++;
            obj2 = obj;
        }
        long[][] jArr = new long[i22][];
        for (int i81 = 0; i81 < i22; i81++) {
            ro0 ro0Var10 = ro0VarArr3[i81];
            if (ro0Var10 == null) {
                jArr[i81] = new long[0];
            } else {
                jArr[i81] = new long[ro0Var10.b.length];
                int i82 = 0;
                while (true) {
                    int[] iArr19 = ro0Var10.b;
                    if (i82 >= iArr19.length) {
                        break;
                    }
                    jArr[i81][i82] = ro0Var10.a.b[iArr19[i82]].h;
                    i82++;
                }
                Arrays.sort(jArr[i81]);
            }
        }
        int[] iArr20 = new int[i22];
        long[] jArr2 = new long[i22];
        for (int i83 = 0; i83 < i22; i83++) {
            long[] jArr3 = jArr[i83];
            jArr2[i83] = jArr3.length == 0 ? 0L : jArr3[0];
        }
        u32.b(arrayList, jArr2);
        b24 b24Var = b24.a;
        b24Var.getClass();
        qr3.a(2, "expectedValuesPerKey");
        tq3 tq3Var = new tq3(new TreeMap(b24Var), new fg3());
        int i84 = 0;
        while (i84 < i22) {
            long[] jArr4 = jArr[i84];
            if (jArr4.length <= 1) {
                iArr3 = iArr20;
            } else {
                int length = jArr4.length;
                double[] dArr = new double[length];
                int i85 = 0;
                while (true) {
                    long[] jArr5 = jArr[i84];
                    dLog = 0.0d;
                    if (i85 >= jArr5.length) {
                        break;
                    }
                    int[] iArr21 = iArr20;
                    long j = jArr5[i85];
                    if (j != -1) {
                        dLog = Math.log(j);
                    }
                    dArr[i85] = dLog;
                    i85++;
                    iArr20 = iArr21;
                }
                iArr3 = iArr20;
                int i86 = length - 1;
                double d2 = dArr[i86] - dArr[0];
                int i87 = 0;
                while (i87 < i86) {
                    double d3 = dArr[i87];
                    i87++;
                    Double dValueOf = Double.valueOf(d2 == dLog ? 1.0d : (((d3 + dArr[i87]) * 0.5d) - dArr[0]) / d2);
                    Integer numValueOf = Integer.valueOf(i84);
                    long[][] jArr6 = jArr;
                    Collection collection = (Collection) tq3Var.d.get(dValueOf);
                    if (collection == null) {
                        List listA = tq3Var.a();
                        if (!listA.add(numValueOf)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        tq3Var.e++;
                        tq3Var.d.put(dValueOf, listA);
                    } else if (collection.add(numValueOf)) {
                        tq3Var.e++;
                    }
                    jArr = jArr6;
                    dLog = 0.0d;
                }
            }
            i84++;
            iArr20 = iArr3;
            jArr = jArr;
        }
        long[][] jArr7 = jArr;
        int[] iArr22 = iArr20;
        qe0 qe0Var = tq3Var.b;
        if (qe0Var == null) {
            qe0Var = new qe0(tq3Var);
            tq3Var.b = qe0Var;
        }
        u43 u43VarG = u43.g(qe0Var);
        for (int i88 = 0; i88 < u43VarG.size(); i88++) {
            int iIntValue4 = ((Integer) u43VarG.get(i88)).intValue();
            int i89 = iArr22[iIntValue4] + 1;
            iArr22[iIntValue4] = i89;
            jArr2[iIntValue4] = jArr7[iIntValue4][i89];
            u32.b(arrayList, jArr2);
        }
        for (int i90 = 0; i90 < i22; i90++) {
            if (arrayList.get(i90) != null) {
                jArr2[i90] = jArr2[i90] * 2;
            }
        }
        u32.b(arrayList, jArr2);
        na2 na2VarK2 = u43.k();
        for (int i91 = 0; i91 < arrayList.size(); i91++) {
            na2 na2Var = (na2) arrayList.get(i91);
            na2VarK2.e(na2Var == null ? if5.e : na2Var.f());
        }
        if5 if5VarF = na2VarK2.f();
        ji0[] ji0VarArr = new ji0[i22];
        for (int i92 = 0; i92 < i22; i92++) {
            ro0 ro0Var11 = ro0VarArr3[i92];
            if (ro0Var11 != null) {
                int[] iArr23 = ro0Var11.b;
                if (iArr23.length != 0) {
                    ji0VarArr[i92] = iArr23.length == 1 ? new b05(ro0Var11.a, iArr23[0], ro0Var11.c) : new u32(ro0Var11.a, iArr23, ro0Var11.c, 10000, 25000, (u43) if5VarF.get(i92));
                }
            }
        }
        km4[] km4VarArr = new km4[i22];
        for (int i93 = 0; i93 < i22; i93++) {
            km4VarArr[i93] = (t31Var.L.get(i93) || t31Var.x.contains(Integer.valueOf(hn3Var.b[i93])) || (hn3Var.b[i93] != -2 && ji0VarArr[i93] == null)) ? null : km4.b;
        }
        if (t31Var.I) {
            int i94 = 0;
            int i95 = -1;
            int i96 = -1;
            while (true) {
                if (i94 >= hn3Var.a) {
                    i = -1;
                    z = true;
                    break;
                }
                int i97 = hn3Var.b[i94];
                ji0 ji0Var = ji0VarArr[i94];
                if ((i97 != 1 && i97 != 2) || ji0Var == null) {
                    break;
                    break;
                }
                int[][] iArr24 = iArr[i94];
                ct2 ct2Var11 = hn3Var.c[i94];
                ri2 ri2Var11 = ji0Var.a;
                int i98 = 0;
                while (true) {
                    if (i98 >= ct2Var11.a) {
                        i98 = -1;
                        break;
                    }
                    if (ct2Var11.b[i98] == ri2Var11) {
                        break;
                    }
                    i98++;
                }
                int i99 = 0;
                while (true) {
                    int[] iArr25 = ji0Var.c;
                    if (i99 >= iArr25.length) {
                        if (i97 != 1) {
                            i = -1;
                            if (i96 == -1) {
                                i96 = i94;
                                break;
                            }
                            z = false;
                            break;
                        }
                        i = -1;
                        if (i95 == -1) {
                            i95 = i94;
                            break;
                        }
                        z = false;
                        break;
                    }
                    if ((iArr24[i98][iArr25[i99]] & 32) != 32) {
                        break;
                    }
                    i99++;
                }
                i94++;
            }
            if (z & ((i95 == i || i96 == i) ? false : true)) {
                km4 km4Var = new km4(true);
                km4VarArr[i95] = km4Var;
                km4VarArr[i96] = km4Var;
            }
        }
        return Pair.create(km4VarArr, ji0VarArr);
    }
}
