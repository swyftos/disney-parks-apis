package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.TextAutoSizeLayoutScope;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextAutoSize.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\u00020\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0002J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0013H\u0002J\f\u0010\u0015\u001a\u00020\u0012*\u00020\u0013H\u0002J\u0013\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/AutoSizeStepBased;", "Landroidx/compose/foundation/text/TextAutoSize;", "minFontSize", "Landroidx/compose/ui/unit/TextUnit;", "maxFontSize", "stepSize", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "getFontSize", "Landroidx/compose/foundation/text/modifiers/TextAutoSizeLayoutScope;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "getFontSize-Ci0_558", "(Landroidx/compose/foundation/text/modifiers/TextAutoSizeLayoutScope;JLandroidx/compose/ui/text/AnnotatedString;)J", "didOverflow", "", "Landroidx/compose/ui/text/TextLayoutResult;", "didOverflowBounds", "didOverflowByEllipsize", "equals", "other", "", "hashCode", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class AutoSizeStepBased implements TextAutoSize {
    private final long maxFontSize;
    private long minFontSize;
    private final long stepSize;

    public /* synthetic */ AutoSizeStepBased(long r1, long r3, long r5, DefaultConstructorMarker r7) {
        this(r1, r3, r5);
    }

    private AutoSizeStepBased(long r3, long r5, long r7) {
        this.minFontSize = r3;
        this.maxFontSize = r5;
        this.stepSize = r7;
        if (TextUnit.equals-impl0(r3, TextUnit.Companion.getUnspecified-XSAIIZE()) == true) goto L34;
        if (TextUnit.equals-impl0(r5, TextUnit.Companion.getUnspecified-XSAIIZE()) == true) goto L32;
        if (TextUnit.equals-impl0(r7, TextUnit.Companion.getUnspecified-XSAIIZE()) == true) goto L30;
        if (TextUnitType.equals-impl0(TextUnit.getType-UIouoOA(this.minFontSize), TextUnit.getType-UIouoOA(r5)) == false) goto L14;
        long r4 = this.minFontSize;
        TextUnitKt.checkArithmetic-NB67dxo(r4, r5);
        if (Float.compare(TextUnit.getValue-impl(r4), TextUnit.getValue-impl(r5)) <= 0) goto L14;
        this.minFontSize = r5;
    L14:
        if (TextUnitType.equals-impl0(TextUnit.getType-UIouoOA(r7), TextUnitType.Companion.getSp-UIouoOA()) == false) goto L21;
        long r6 = TextUnitKt.getSp(1.0E-4f);
        TextUnitKt.checkArithmetic-NB67dxo(r7, r6);
        if (Float.compare(TextUnit.getValue-impl(r7), TextUnit.getValue-impl(r6)) >= 0) goto L21;
        throw new IllegalArgumentException("AutoSize.StepBased: stepSize must be greater than or equal to 0.0001f.sp");
    L21:
        if (TextUnit.getValue-impl(this.minFontSize) < 0.0f) goto L28;
        if (TextUnit.getValue-impl(r5) < 0.0f) goto L26;
        return;
    L26:
        throw new IllegalArgumentException("AutoSize.StepBased: maxFontSize must not be negative");
    L28:
        throw new IllegalArgumentException("AutoSize.StepBased: minFontSize must not be negative");
    L30:
        throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for stepSize. Try using other values e.g. 0.25.sp");
    L32:
        throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for maxFontSize. Try using other values e.g. 100.sp");
    L34:
        throw new IllegalArgumentException("AutoSize.StepBased: TextUnit.Unspecified is not a valid value for minFontSize. Try using other values e.g. 10.sp");
    }

    @Override // androidx.compose.foundation.text.TextAutoSize
    /* JADX INFO: renamed from: getFontSize-Ci0_558, reason: not valid java name */
    public long mo1459getFontSizeCi0_558(TextAutoSizeLayoutScope r15, long r16, AnnotatedString r18) {
        float r0 = r15.toPx--R2X_6o(this.stepSize);
        float r1 = r15.toPx--R2X_6o(this.minFontSize);
        float r2 = r15.toPx--R2X_6o(this.maxFontSize);
        float r4 = 2;
        float r3 = (r1 + r2) / r4;
        float r6 = r1;
        float r5 = r2;
    L4:
        if ((r5 - r6) < r0) goto L10;
        if (didOverflow(r15.mo2006performLayout5ZSfY2I(r16, r18, r15.toSp-kPz2Gy4(r3))) == false) goto L8;
        r5 = r3;
    L9:
        r3 = (r6 + r5) / r4;
        goto L4
    L8:
        r6 = r3;
        goto L9
    L10:
        float r7 = (((float) Math.floor((r6 - r1) / r0)) * r0) + r1;
        float r8 = r0 + r7;
        if (r8 > r2) goto L16;
        if (didOverflow(r15.mo2006performLayout5ZSfY2I(r16, r18, r15.toSp-kPz2Gy4(r8))) == true) goto L16;
        r7 = r8;
    L16:
        return r15.toSp-kPz2Gy4(r7);
    }

    private final boolean didOverflow(TextLayoutResult r3) {
        int r0 = r3.getLayoutInput().getOverflow-gIe3tQ8();
        if (TextOverflow.equals-impl0(r0, TextOverflow.Companion.getClip-gIe3tQ8()) == true) goto L19;
        if (TextOverflow.equals-impl0(r0, TextOverflow.Companion.getVisible-gIe3tQ8()) == true) goto L19;
        if (TextOverflow.equals-impl0(r0, TextOverflow.Companion.getStartEllipsis-gIe3tQ8()) == true) goto L17;
        if (TextOverflow.equals-impl0(r0, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8()) == true) goto L17;
        if (TextOverflow.equals-impl0(r0, TextOverflow.Companion.getEllipsis-gIe3tQ8()) == true) goto L17;
        throw new IllegalArgumentException("TextOverflow type " + TextOverflow.toString-impl(r3.getLayoutInput().getOverflow-gIe3tQ8()) + " is not supported.");
    L17:
        return didOverflowByEllipsize(r3);
    L19:
        return didOverflowBounds(r3);
    }

    private final boolean didOverflowBounds(TextLayoutResult r1) {
        if (r1.getDidOverflowWidth() == false) goto L5;
        return true;
    L5:
        if (r1.getDidOverflowHeight() == true) goto L11;
        return false;
    L11:
        return true;
    }

    private final boolean didOverflowByEllipsize(TextLayoutResult r5) {
        int r0 = r5.getLineCount();
        if (r0 != 0) goto L5;
        return false;
    L5:
        if (r0 == 1) goto L19;
        int r1 = r5.getLayoutInput().getOverflow-gIe3tQ8();
        if (TextOverflow.equals-impl0(r1, TextOverflow.Companion.getStartEllipsis-gIe3tQ8()) == true) goto L17;
        if (TextOverflow.equals-impl0(r1, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8()) == true) goto L17;
        if (TextOverflow.equals-impl0(r1, TextOverflow.Companion.getEllipsis-gIe3tQ8()) == true) goto L14;
        return false;
    L14:
        return r5.isLineEllipsized(r5.getLineCount() - 1);
    L17:
        return didOverflowBounds(r5);
    L19:
        return r5.isLineEllipsized(0);
    }

    @Override // androidx.compose.foundation.text.TextAutoSize
    public boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if (r7 != null) goto L9;
        return false;
    L9:
        if ((r7 instanceof AutoSizeStepBased) == true) goto L11;
        return false;
    L11:
        AutoSizeStepBased r8 = (AutoSizeStepBased) r7;
        if (TextUnit.equals-impl0(r8.minFontSize, this.minFontSize) == true) goto L15;
        return false;
    L15:
        if (TextUnit.equals-impl0(r8.maxFontSize, this.maxFontSize) == true) goto L18;
        return false;
    L18:
        if (TextUnit.equals-impl0(r8.stepSize, this.stepSize) == true) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // androidx.compose.foundation.text.TextAutoSize
    public int hashCode() {
        return (((TextUnit.hashCode-impl(this.minFontSize) * 31) + TextUnit.hashCode-impl(this.maxFontSize)) * 31) + TextUnit.hashCode-impl(this.stepSize);
    }
}
