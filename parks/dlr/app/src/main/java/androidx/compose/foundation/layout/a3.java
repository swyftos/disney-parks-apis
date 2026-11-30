package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/z2;", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "Landroidx/compose/ui/layout/m;", "measureScope", "", "Lx2/c0;", "measurables", "", "Landroidx/compose/ui/layout/v;", "placeables", "startIndex", "endIndex", "", "crossAxisOffset", "currentLineIndex", "Lx2/e0;", "a", "(Landroidx/compose/foundation/layout/z2;IIIIILandroidx/compose/ui/layout/m;Ljava/util/List;[Landroidx/compose/ui/layout/v;II[II)Lx2/e0;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n26#2:281\n26#2:285\n26#2:286\n26#2:291\n105#3:282\n105#3:283\n123#3:284\n101#3,10:292\n105#3:302\n47#4,4:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:291\n135#1:282\n144#1:283\n165#1:284\n220#1:292,10\n252#1:302\n187#1:287,4\n*E\n"})
public final class a3 {
    @NotNull
    public static final x2.e0 a(@NotNull z2 z2Var, int i6, int i7, int i8, int i9, int i10, @NotNull androidx.compose.ui.layout.m mVar, @NotNull List<? extends x2.c0> list, @NotNull androidx.compose.ui.layout.v[] vVarArr, int i11, int i12, @Nullable int[] iArr, int i13) {
        int i14;
        char c6;
        char c7;
        int i15;
        int iMax;
        int iMax2;
        z2 z2Var2;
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
            x2.c0 c0Var = list.get(i20);
            RowColumnParentData rowColumnParentDataD = y2.d(c0Var);
            float fE = y2.e(rowColumnParentDataD);
            if (i23 == 0 && !y2.f(rowColumnParentDataD)) {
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
                androidx.compose.ui.layout.v vVarU0 = vVarArr[i20];
                if (vVarU0 == null) {
                    int i28 = i8 != Integer.MAX_VALUE ? i27 < 0 ? i19 : i27 : Integer.MAX_VALUE;
                    z2Var2 = z2Var;
                    i16 = i22;
                    vVarU0 = c0Var.u0(z2.o(z2Var2, 0, 0, i28, i17, false, 16, null));
                } else {
                    z2Var2 = z2Var;
                    i16 = i22;
                }
                int iH = z2Var2.h(vVarU0);
                int iE = z2Var2.e(vVarU0);
                iArr2[i20 - i11] = iH;
                int i29 = i27 - iH;
                if (i29 < 0) {
                    i29 = 0;
                }
                int iMin = Math.min(i10, i29);
                i25 += iH + iMin;
                int iMax3 = Math.max(i16, iE);
                vVarArr[i20] = vVarU0;
                i22 = iMax3;
                i21 = iMin;
            }
            i20++;
            i23 = i26;
            j6 = j6;
            i19 = 0;
        }
        z2 z2Var3 = z2Var;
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
                jRound -= (long) Math.round(y2.e(y2.d(list.get(i31))) * f7);
            }
            int i32 = i11;
            int i33 = 0;
            while (i32 < i12) {
                if (vVarArr[i32] == null) {
                    x2.c0 c0Var2 = list.get(i32);
                    RowColumnParentData rowColumnParentDataD2 = y2.d(c0Var2);
                    float fE2 = y2.e(rowColumnParentDataD2);
                    if (i17 != Integer.MAX_VALUE && rowColumnParentDataD2 != null) {
                        rowColumnParentDataD2.c();
                    }
                    if (!(fE2 > 0.0f)) {
                        h0.a.b("All weights <= 0 should have placeables");
                    }
                    int sign = MathKt.getSign(jRound);
                    long j9 = jRound - ((long) sign);
                    int iMax4 = Math.max(0, Math.round(fE2 * f7) + sign);
                    if (y2.b(rowColumnParentDataD2)) {
                        c6 = 65535;
                        if (iMax4 != Integer.MAX_VALUE) {
                            c7 = 65535;
                            i15 = iMax4;
                        }
                        z2Var3 = z2Var;
                        androidx.compose.ui.layout.v vVarU1 = c0Var2.u0(z2Var3.a(i15, 0, iMax4, i17, true));
                        int iH2 = z2Var3.h(vVarU1);
                        int iE2 = z2Var3.e(vVarU1);
                        iArr2[i32 - i11] = iH2;
                        i33 += iH2;
                        int iMax5 = Math.max(i30, iE2);
                        vVarArr[i32] = vVarU1;
                        i30 = iMax5;
                        jRound = j9;
                    } else {
                        c6 = 65535;
                    }
                    c7 = c6;
                    i15 = 0;
                    z2Var3 = z2Var;
                    androidx.compose.ui.layout.v vVarU2 = c0Var2.u0(z2Var3.a(i15, 0, iMax4, i17, true));
                    int iH3 = z2Var3.h(vVarU2);
                    int iE3 = z2Var3.e(vVarU2);
                    iArr2[i32 - i11] = iH3;
                    i33 += iH3;
                    int iMax6 = Math.max(i30, iE3);
                    vVarArr[i32] = vVarU2;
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
                k0 k0VarA = y2.a(y2.c(vVar));
                Integer numB = k0VarA != null ? k0VarA.b(vVar) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    int iE4 = z2Var3.e(vVar);
                    iMax = Math.max(iMax, iIntValue != Integer.MIN_VALUE ? numB.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iE4;
                    }
                    iMax2 = Math.max(iMax2, iE4 - iIntValue);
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
        z2Var3.b(iMax7, iArr2, iArr3, mVar);
        return z2Var3.g(vVarArr, mVar, iMax, iArr3, iMax7, iMax8, iArr, i13, i11, i12);
    }
}
