package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import io.flutter.plugin.editing.SpellCheckPlugin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: RowColumnMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "crossAxisOffset", "", "currentLineIndex", "(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n26#2:281\n26#2:285\n26#2:286\n26#2:292\n105#3:282\n105#3:283\n123#3:284\n101#3,10:293\n105#3:303\n46#4,5:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:292\n135#1:282\n144#1:283\n165#1:284\n220#1:293,10\n252#1:303\n187#1:287,5\n*E\n"})
public final class RowColumnMeasurePolicyKt {
    public static final MeasureResult measure(RowColumnMeasurePolicy rowColumnMeasurePolicy, int i, int i2, int i3, int i4, int i5, MeasureScope measureScope, List<? extends Measurable> list, Placeable[] placeableArr, int i6, int i7, int[] iArr, int i8) {
        int i9;
        char c;
        char c2;
        int i10;
        int iMax;
        int iMax2;
        RowColumnMeasurePolicy rowColumnMeasurePolicy2;
        int i11;
        int i12 = i4;
        long j = i5;
        int i13 = i7 - i6;
        int[] iArr2 = new int[i13];
        int i14 = 0;
        int i15 = i6;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        float f = 0.0f;
        while (true) {
            int i21 = 1;
            if (i15 >= i7) {
                break;
            }
            Measurable measurable = list.get(i15);
            RowColumnParentData rowColumnParentData = RowColumnImplKt.getRowColumnParentData(measurable);
            float weight = RowColumnImplKt.getWeight(rowColumnParentData);
            if (i18 == 0 && !RowColumnImplKt.isRelative(rowColumnParentData)) {
                i21 = i14;
            }
            if (weight > 0.0f) {
                f += weight;
                i19++;
                i15 = i15;
                j = j;
            } else {
                if (i12 != Integer.MAX_VALUE && rowColumnParentData != null) {
                    rowColumnParentData.getFlowLayoutData();
                }
                int i22 = i3 - i20;
                Placeable placeableMo1728measureBRTryo0 = placeableArr[i15];
                if (placeableMo1728measureBRTryo0 == null) {
                    int i23 = i3 != Integer.MAX_VALUE ? i22 < 0 ? i14 : i22 : Integer.MAX_VALUE;
                    rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
                    i11 = i17;
                    placeableMo1728measureBRTryo0 = measurable.mo1728measureBRTryo0(RowColumnMeasurePolicy.m303createConstraintsxF2OJ5Q$default(rowColumnMeasurePolicy2, 0, 0, i23, i12, false, 16, null));
                } else {
                    rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
                    i11 = i17;
                }
                int iMainAxisSize = rowColumnMeasurePolicy2.mainAxisSize(placeableMo1728measureBRTryo0);
                int iCrossAxisSize = rowColumnMeasurePolicy2.crossAxisSize(placeableMo1728measureBRTryo0);
                iArr2[i15 - i6] = iMainAxisSize;
                int i24 = i22 - iMainAxisSize;
                if (i24 < 0) {
                    i24 = 0;
                }
                int iMin = Math.min(i5, i24);
                i20 += iMainAxisSize + iMin;
                int iMax3 = Math.max(i11, iCrossAxisSize);
                placeableArr[i15] = placeableMo1728measureBRTryo0;
                i17 = iMax3;
                i16 = iMin;
            }
            i15++;
            i18 = i21;
            j = j;
            i14 = 0;
        }
        RowColumnMeasurePolicy rowColumnMeasurePolicy3 = rowColumnMeasurePolicy;
        long j2 = j;
        int i25 = i17;
        if (i19 == 0) {
            i20 -= i16;
            i9 = 0;
        } else {
            long j3 = j2 * ((long) (i19 - 1));
            long jRound = ((long) ((i3 != Integer.MAX_VALUE ? i3 : i) - i20)) - j3;
            if (jRound < 0) {
                jRound = 0;
            }
            float f2 = jRound / f;
            for (int i26 = i6; i26 < i7; i26++) {
                jRound -= (long) Math.round(RowColumnImplKt.getWeight(RowColumnImplKt.getRowColumnParentData(list.get(i26))) * f2);
            }
            int i27 = i6;
            int i28 = 0;
            while (i27 < i7) {
                if (placeableArr[i27] == null) {
                    Measurable measurable2 = list.get(i27);
                    RowColumnParentData rowColumnParentData2 = RowColumnImplKt.getRowColumnParentData(measurable2);
                    float weight2 = RowColumnImplKt.getWeight(rowColumnParentData2);
                    if (i12 != Integer.MAX_VALUE && rowColumnParentData2 != null) {
                        rowColumnParentData2.getFlowLayoutData();
                    }
                    if (!(weight2 > 0.0f)) {
                        InlineClassHelperKt.throwIllegalStateException("All weights <= 0 should have placeables");
                    }
                    int sign = MathKt.getSign(jRound);
                    long j4 = jRound - ((long) sign);
                    int iMax4 = Math.max(0, Math.round(weight2 * f2) + sign);
                    if (RowColumnImplKt.getFill(rowColumnParentData2)) {
                        c = CharCompanionObject.MAX_VALUE;
                        if (iMax4 != Integer.MAX_VALUE) {
                            c2 = 65535;
                            i10 = iMax4;
                        }
                        rowColumnMeasurePolicy3 = rowColumnMeasurePolicy;
                        Placeable placeableMo1728measureBRTryo1 = measurable2.mo1728measureBRTryo0(rowColumnMeasurePolicy3.mo277createConstraintsxF2OJ5Q(i10, 0, iMax4, i12, true));
                        int iMainAxisSize2 = rowColumnMeasurePolicy3.mainAxisSize(placeableMo1728measureBRTryo1);
                        int iCrossAxisSize2 = rowColumnMeasurePolicy3.crossAxisSize(placeableMo1728measureBRTryo1);
                        iArr2[i27 - i6] = iMainAxisSize2;
                        i28 += iMainAxisSize2;
                        int iMax5 = Math.max(i25, iCrossAxisSize2);
                        placeableArr[i27] = placeableMo1728measureBRTryo1;
                        i25 = iMax5;
                        jRound = j4;
                    } else {
                        c = CharCompanionObject.MAX_VALUE;
                    }
                    c2 = c;
                    i10 = 0;
                    rowColumnMeasurePolicy3 = rowColumnMeasurePolicy;
                    Placeable placeableMo1728measureBRTryo2 = measurable2.mo1728measureBRTryo0(rowColumnMeasurePolicy3.mo277createConstraintsxF2OJ5Q(i10, 0, iMax4, i12, true));
                    int iMainAxisSize3 = rowColumnMeasurePolicy3.mainAxisSize(placeableMo1728measureBRTryo2);
                    int iCrossAxisSize3 = rowColumnMeasurePolicy3.crossAxisSize(placeableMo1728measureBRTryo2);
                    iArr2[i27 - i6] = iMainAxisSize3;
                    i28 += iMainAxisSize3;
                    int iMax6 = Math.max(i25, iCrossAxisSize3);
                    placeableArr[i27] = placeableMo1728measureBRTryo2;
                    i25 = iMax6;
                    jRound = j4;
                }
                i27++;
                i12 = i4;
            }
            i9 = (int) (((long) i28) + j3);
            int i29 = i3 - i20;
            if (i9 < 0) {
                i9 = 0;
            }
            if (i9 > i29) {
                i9 = i29;
            }
        }
        int i30 = i25;
        if (i18 != 0) {
            iMax = 0;
            iMax2 = 0;
            for (int i31 = i6; i31 < i7; i31++) {
                Placeable placeable = placeableArr[i31];
                Intrinsics.checkNotNull(placeable);
                CrossAxisAlignment crossAxisAlignment = RowColumnImplKt.getCrossAxisAlignment(RowColumnImplKt.getRowColumnParentData(placeable));
                Integer numCalculateAlignmentLinePosition$foundation_layout_release = crossAxisAlignment != null ? crossAxisAlignment.calculateAlignmentLinePosition$foundation_layout_release(placeable) : null;
                if (numCalculateAlignmentLinePosition$foundation_layout_release != null) {
                    int iIntValue = numCalculateAlignmentLinePosition$foundation_layout_release.intValue();
                    int iCrossAxisSize4 = rowColumnMeasurePolicy3.crossAxisSize(placeable);
                    iMax = Math.max(iMax, iIntValue != Integer.MIN_VALUE ? numCalculateAlignmentLinePosition$foundation_layout_release.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iCrossAxisSize4;
                    }
                    iMax2 = Math.max(iMax2, iCrossAxisSize4 - iIntValue);
                }
            }
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        int i32 = i20 + i9;
        if (i32 < 0) {
            i32 = 0;
        }
        int iMax7 = Math.max(i32, i);
        int iMax8 = Math.max(i30, Math.max(i2, iMax2 + iMax));
        int[] iArr3 = new int[i13];
        rowColumnMeasurePolicy3.populateMainAxisPositions(iMax7, iArr2, iArr3, measureScope);
        return rowColumnMeasurePolicy3.placeHelper(placeableArr, measureScope, iMax, iArr3, iMax7, iMax8, iArr, i8, i6, i7);
    }
}
