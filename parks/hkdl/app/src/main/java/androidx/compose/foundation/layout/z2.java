package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/y2;", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "Landroidx/compose/ui/layout/m;", "measureScope", "", "Lu2/c0;", "measurables", "", "Landroidx/compose/ui/layout/v;", "placeables", "startIndex", "endIndex", "", "crossAxisOffset", "currentLineIndex", "Lu2/e0;", "a", "(Landroidx/compose/foundation/layout/y2;IIIIILandroidx/compose/ui/layout/m;Ljava/util/List;[Landroidx/compose/ui/layout/v;II[II)Lu2/e0;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n26#2:281\n26#2:285\n26#2:286\n26#2:291\n105#3:282\n105#3:283\n123#3:284\n101#3,10:292\n105#3:302\n47#4,4:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:291\n135#1:282\n144#1:283\n165#1:284\n220#1:292,10\n252#1:302\n187#1:287,4\n*E\n"})
public final class z2 {
    public static final u2.e0 a(y2 y2Var, int i6, int i7, int i8, int i9, int i10, androidx.compose.ui.layout.m mVar, List<? extends u2.c0> list, androidx.compose.ui.layout.v[] vVarArr, int i11, int i12, int[] iArr, int i13) {
        int i14;
        char c7;
        char c8;
        int i15;
        int iMax;
        int iMax2;
        y2 y2Var2;
        int i16;
        int i17 = i9;
        long j6 = i10;
        int i18 = i12 - i11;
        int[] iArr2 = new int[i18];
        int i19 = 0;
        int i20 = i11;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        float f6 = 0.0f;
        while (true) {
            int i26 = 1;
            if (i20 >= i12) {
                break;
            }
            u2.c0 c0Var = list.get(i20);
            RowColumnParentData rowColumnParentDataD = x2.d(c0Var);
            float fE = x2.e(rowColumnParentDataD);
            if (i23 == 0 && !x2.f(rowColumnParentDataD)) {
                i26 = i19;
            }
            if (fE > 0.0f) {
                f6 += fE;
                i24++;
                i20 = i20;
                j6 = j6;
            } else {
                if (i17 != Integer.MAX_VALUE && rowColumnParentDataD != null) {
                    rowColumnParentDataD.c();
                }
                int i27 = i8 - i25;
                androidx.compose.ui.layout.v vVarN0 = vVarArr[i20];
                if (vVarN0 == null) {
                    int i28 = i8 != Integer.MAX_VALUE ? i27 < 0 ? i19 : i27 : Integer.MAX_VALUE;
                    y2Var2 = y2Var;
                    i16 = i22;
                    vVarN0 = c0Var.n0(y2.q(y2Var2, 0, 0, i28, i17, false, 16, null));
                } else {
                    y2Var2 = y2Var;
                    i16 = i22;
                }
                int iK = y2Var2.k(vVarN0);
                int iG = y2Var2.g(vVarN0);
                iArr2[i20 - i11] = iK;
                int i29 = i27 - iK;
                if (i29 < 0) {
                    i29 = 0;
                }
                int iMin = Math.min(i10, i29);
                i25 += iK + iMin;
                int iMax3 = Math.max(i16, iG);
                vVarArr[i20] = vVarN0;
                i22 = iMax3;
                i21 = iMin;
            }
            i20++;
            i23 = i26;
            j6 = j6;
            i19 = 0;
        }
        y2 y2Var3 = y2Var;
        long j7 = j6;
        int i30 = i22;
        if (i24 == 0) {
            i25 -= i21;
            i14 = 0;
        } else {
            long j8 = j7 * ((long) (i24 - 1));
            long jRound = ((long) ((i8 != Integer.MAX_VALUE ? i8 : i6) - i25)) - j8;
            if (jRound < 0) {
                jRound = 0;
            }
            float f7 = jRound / f6;
            for (int i31 = i11; i31 < i12; i31++) {
                jRound -= (long) Math.round(x2.e(x2.d(list.get(i31))) * f7);
            }
            int i32 = i11;
            int i33 = 0;
            while (i32 < i12) {
                if (vVarArr[i32] == null) {
                    u2.c0 c0Var2 = list.get(i32);
                    RowColumnParentData rowColumnParentDataD2 = x2.d(c0Var2);
                    float fE2 = x2.e(rowColumnParentDataD2);
                    if (i17 != Integer.MAX_VALUE && rowColumnParentDataD2 != null) {
                        rowColumnParentDataD2.c();
                    }
                    if (!(fE2 > 0.0f)) {
                        g0.a.b("All weights <= 0 should have placeables");
                    }
                    int sign = MathKt.getSign(jRound);
                    long j9 = jRound - ((long) sign);
                    int iMax4 = Math.max(0, Math.round(fE2 * f7) + sign);
                    if (x2.b(rowColumnParentDataD2)) {
                        c7 = 65535;
                        if (iMax4 != Integer.MAX_VALUE) {
                            c8 = 65535;
                            i15 = iMax4;
                        }
                        y2Var3 = y2Var;
                        androidx.compose.ui.layout.v vVarN1 = c0Var2.n0(y2Var3.a(i15, 0, iMax4, i17, true));
                        int iK2 = y2Var3.k(vVarN1);
                        int iG2 = y2Var3.g(vVarN1);
                        iArr2[i32 - i11] = iK2;
                        i33 += iK2;
                        int iMax5 = Math.max(i30, iG2);
                        vVarArr[i32] = vVarN1;
                        i30 = iMax5;
                        jRound = j9;
                    } else {
                        c7 = 65535;
                    }
                    c8 = c7;
                    i15 = 0;
                    y2Var3 = y2Var;
                    androidx.compose.ui.layout.v vVarN2 = c0Var2.n0(y2Var3.a(i15, 0, iMax4, i17, true));
                    int iK3 = y2Var3.k(vVarN2);
                    int iG3 = y2Var3.g(vVarN2);
                    iArr2[i32 - i11] = iK3;
                    i33 += iK3;
                    int iMax6 = Math.max(i30, iG3);
                    vVarArr[i32] = vVarN2;
                    i30 = iMax6;
                    jRound = j9;
                }
                i32++;
                i17 = i9;
            }
            i14 = (int) (((long) i33) + j8);
            int i34 = i8 - i25;
            if (i14 < 0) {
                i14 = 0;
            }
            if (i14 > i34) {
                i14 = i34;
            }
        }
        int i35 = i30;
        if (i23 != 0) {
            iMax = 0;
            iMax2 = 0;
            for (int i36 = i11; i36 < i12; i36++) {
                androidx.compose.ui.layout.v vVar = vVarArr[i36];
                Intrinsics.checkNotNull(vVar);
                j0 j0VarA = x2.a(x2.c(vVar));
                Integer numB = j0VarA != null ? j0VarA.b(vVar) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    int iG4 = y2Var3.g(vVar);
                    iMax = Math.max(iMax, iIntValue != Integer.MIN_VALUE ? numB.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iG4;
                    }
                    iMax2 = Math.max(iMax2, iG4 - iIntValue);
                }
            }
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        int i37 = i25 + i14;
        if (i37 < 0) {
            i37 = 0;
        }
        int iMax7 = Math.max(i37, i6);
        int iMax8 = Math.max(i35, Math.max(i7, iMax2 + iMax));
        int[] iArr3 = new int[i18];
        y2Var3.d(iMax7, iArr2, iArr3, mVar);
        return y2Var3.i(vVarArr, mVar, iMax, iArr3, iMax7, iMax8, iArr, i13, i11, i12);
    }
}
