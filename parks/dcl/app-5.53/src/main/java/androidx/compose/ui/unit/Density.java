package androidx.compose.ui.unit;

import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u0003*\u00020\u0002H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u0007*\u00020\u0002H\u0017ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0006\u001a\u00020\u0003*\u00020\u000bH\u0017ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\n\u001a\u00020\u0007*\u00020\u000bH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u0002*\u00020\u0007H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u0002*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u000b*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u001a\u001a\u00020\u0017*\u00020\u0016H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001c\u001a\u00020\u0016*\u00020\u0017H\u0017ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0019R\u001a\u0010!\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "Landroidx/compose/ui/unit/Dp;", "", "toPx-0680j_4", "(F)F", "toPx", "", "roundToPx-0680j_4", "(F)I", "roundToPx", "Landroidx/compose/ui/unit/TextUnit;", "toPx--R2X_6o", "(J)F", "roundToPx--R2X_6o", "(J)I", "toDp-u2uoSUM", "(I)F", "toDp", "toSp-kPz2Gy4", "(F)J", "toSp", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toSize-XkaWNTQ", "(J)J", "toSize", "toDpSize-k-rfVVM", "toDpSize", "getDensity", "()F", "getDensity$annotations", "()V", "density", "ui-unit_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,111:1\n26#2:112\n26#2:118\n22#2:129\n52#3,5:113\n123#4:119\n123#4:120\n363#4:121\n33#5:122\n148#5:126\n53#6,3:123\n60#6:128\n70#6:131\n57#7:127\n61#7:130\n*S KotlinDebug\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n*L\n58#1:112\n73#1:118\n106#1:129\n68#1:113,5\n76#1:119\n82#1:120\n96#1:121\n97#1:122\n105#1:126\n97#1:123,3\n106#1:128\n106#1:131\n106#1:127\n106#1:130\n*E\n"})
public interface Density extends FontScaling {
    float getDensity();

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo255toDpSizekrfVVM(long j) {
        if (j != 9205357640488583168L) {
            return DpKt.m2761DpSizeYgX7TsA(mo253toDpu2uoSUM(Float.intBitsToFloat((int) (j >> 32))), mo253toDpu2uoSUM(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return DpSize.INSTANCE.m2779getUnspecifiedMYxV2XQ();
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo257toPx0680j_4(float f) {
        return f * getDensity();
    }

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo251roundToPx0680j_4(float f) {
        float fMo257toPx0680j_4 = mo257toPx0680j_4(f);
        if (Float.isInfinite(fMo257toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fMo257toPx0680j_4);
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo256toPxR2X_6o(long j) {
        if (!TextUnitType.m2828equalsimpl0(TextUnit.m2817getTypeUIouoOA(j), TextUnitType.INSTANCE.m2833getSpUIouoOA())) {
            InlineClassHelperKt.throwIllegalStateException("Only Sp can convert to Px");
        }
        return mo257toPx0680j_4(mo252toDpGaN1DYA(j));
    }

    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo423roundToPxR2X_6o(long j) {
        return Math.round(mo256toPxR2X_6o(j));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo254toDpu2uoSUM(int i) {
        return Dp.m2752constructorimpl(i / getDensity());
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo253toDpu2uoSUM(float f) {
        return Dp.m2752constructorimpl(f / getDensity());
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo260toSpkPz2Gy4(float f) {
        return mo259toSp0xMU5do(mo253toDpu2uoSUM(f));
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo258toSizeXkaWNTQ(long j) {
        if (j != 9205357640488583168L) {
            float fMo257toPx0680j_4 = mo257toPx0680j_4(DpSize.m2775getWidthD9Ej5fM(j));
            float fMo257toPx0680j_5 = mo257toPx0680j_4(DpSize.m2774getHeightD9Ej5fM(j));
            return Size.m1352constructorimpl((((long) Float.floatToRawIntBits(fMo257toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo257toPx0680j_5)) & 4294967295L));
        }
        return Size.INSTANCE.m1362getUnspecifiedNHjbRc();
    }
}
