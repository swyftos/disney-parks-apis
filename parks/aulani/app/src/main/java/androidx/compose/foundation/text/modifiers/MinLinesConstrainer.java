package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MinLinesConstrainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "inputTextStyle", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "<init>", "(Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "getInputTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "resolvedStyle", "lineHeightCache", "", "oneLineHeightCache", "coerceMinLines", "Landroidx/compose/ui/unit/Constraints;", "inConstraints", "minLines", "", "coerceMinLines-Oh53vG4$foundation_release", "(JI)J", "Companion", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MinLinesConstrainer {
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static MinLinesConstrainer last;
    private final Density density;
    private final FontFamily.Resolver fontFamilyResolver;
    private final TextStyle inputTextStyle;
    private final LayoutDirection layoutDirection;
    private float lineHeightCache;
    private float oneLineHeightCache;
    private final TextStyle resolvedStyle;

    /* JADX INFO: compiled from: MinLinesConstrainer.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer$Companion;", "", "<init>", "()V", "last", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "from", "minMaxUtil", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "paramStyle", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public final MinLinesConstrainer from(MinLinesConstrainer r2, LayoutDirection r3, TextStyle r4, Density r5, FontFamily.Resolver r6) {
            if (r2 != null) goto L4;
        L12:
            MinLinesConstrainer r1 = MinLinesConstrainer.access$getLast$cp();
            if (r1 != null) goto L15;
        L23:
            MinLinesConstrainer r7 = new MinLinesConstrainer(r3, TextStyleKt.resolveDefaults(r4, r3), DensityKt.Density(r5.getDensity(), r5.getFontScale()), r6);
            Companion r8 = MinLinesConstrainer.Companion;
            MinLinesConstrainer.access$setLast$cp(r7);
            return r7;
        L15:
            if (r3 != r1.getLayoutDirection()) goto L23;
            if (Intrinsics.areEqual(TextStyleKt.resolveDefaults(r4, r3), r1.getInputTextStyle()) == false) goto L23;
            if (r5.getDensity() != r1.getDensity().getDensity()) goto L23;
            if (r6 != r1.getFontFamilyResolver()) goto L23;
            return r1;
        L4:
            if (r3 != r2.getLayoutDirection()) goto L12;
            if (Intrinsics.areEqual(TextStyleKt.resolveDefaults(r4, r3), r2.getInputTextStyle()) == false) goto L12;
            if (r5.getDensity() != r2.getDensity().getDensity()) goto L12;
            if (r6 != r2.getFontFamilyResolver()) goto L12;
            return r2;
        }
    }

    static {
        Companion = new Companion(null);
        $stable = 8;
    }

    public static final /* synthetic */ MinLinesConstrainer access$getLast$cp() {
        return last;
    }

    public static final /* synthetic */ void access$setLast$cp(MinLinesConstrainer r0) {
        last = r0;
    }

    public MinLinesConstrainer(LayoutDirection r1, TextStyle r2, Density r3, FontFamily.Resolver r4) {
        this.layoutDirection = r1;
        this.inputTextStyle = r2;
        this.density = r3;
        this.fontFamilyResolver = r4;
        this.resolvedStyle = TextStyleKt.resolveDefaults(r2, r1);
        this.lineHeightCache = Float.NaN;
        this.oneLineHeightCache = Float.NaN;
    }

    public final LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    public final TextStyle getInputTextStyle() {
        return this.inputTextStyle;
    }

    public final Density getDensity() {
        return this.density;
    }

    public final FontFamily.Resolver getFontFamilyResolver() {
        return this.fontFamilyResolver;
    }

    /* JADX INFO: renamed from: coerceMinLines-Oh53vG4$foundation_release, reason: not valid java name */
    public final long m1994coerceMinLinesOh53vG4$foundation_release(long r18, int r20) {
        float r2 = this.oneLineHeightCache;
        float r3 = this.lineHeightCache;
        if (Float.isNaN(r2) == false) goto L5;
    L6:
        r2 = ParagraphKt.Paragraph-Ul8oQg4$default(MinLinesConstrainerKt.access$getEmptyTextReplacement$p(), this.resolvedStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, null, null, 1, TextOverflow.Companion.getClip-gIe3tQ8(), 96, null).getHeight();
        r3 = ParagraphKt.Paragraph-Ul8oQg4$default(MinLinesConstrainerKt.access$getTwoLineTextReplacement$p(), this.resolvedStyle, ConstraintsKt.Constraints$default(0, 0, 0, 0, 15, null), this.density, this.fontFamilyResolver, null, null, 2, TextOverflow.Companion.getClip-gIe3tQ8(), 96, null).getHeight() - r2;
        this.oneLineHeightCache = r2;
        this.lineHeightCache = r3;
    L8:
        if (r20 == 1) goto L10;
        int r0 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(Math.round(r2 + (r3 * (r20 - 1))), 0), Constraints.getMaxHeight-impl(r18));
    L12:
        return ConstraintsKt.Constraints(Constraints.getMinWidth-impl(r18), Constraints.getMaxWidth-impl(r18), r0, Constraints.getMaxHeight-impl(r18));
    L10:
        r0 = Constraints.getMinHeight-impl(r18);
        goto L12
    L5:
        if (Float.isNaN(r3) == false) goto L8;
        goto L6
    }
}
