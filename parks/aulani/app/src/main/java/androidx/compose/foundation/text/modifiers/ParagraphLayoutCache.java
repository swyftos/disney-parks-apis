package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.Paragraph;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphIntrinsicsKt;
import androidx.compose.ui.text.ParagraphKt;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ParagraphLayoutCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020CH\u0002¢\u0006\u0004\bD\u00100J\u001d\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u0002082\u0006\u0010G\u001a\u000206¢\u0006\u0004\bH\u0010IJ)\u0010J\u001a\u0002082\u0006\u0010F\u001a\u0002082\u0006\u0010G\u001a\u0002062\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010LJ\u0016\u0010M\u001a\u00020\r2\u0006\u0010N\u001a\u00020\r2\u0006\u0010G\u001a\u000206JE\u0010O\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u0002042\u0006\u0010G\u001a\u000206H\u0002J\u001f\u0010S\u001a\u00020!2\u0006\u0010F\u001a\u0002082\u0006\u0010G\u001a\u000206H\u0000¢\u0006\u0004\bT\u0010UJ\u001f\u0010V\u001a\u00020\u000b2\u0006\u0010F\u001a\u0002082\u0006\u0010G\u001a\u000206H\u0002¢\u0006\u0004\bW\u0010IJ\b\u0010X\u001a\u00020\u001dH\u0002J\u0010\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010[\u001a\u00020\r2\u0006\u0010G\u001a\u000206J\u000e\u0010\\\u001a\u00020\r2\u0006\u0010G\u001a\u000206J\b\u0010]\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u00020,X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u00109\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010;\u001a\u00020<8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b=\u0010>\u001a\u0004\b?\u0010.\"\u0004\b@\u00100¨\u0006^"}, d2 = {"Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "lastDensity", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "J", "value", "Landroidx/compose/ui/unit/Density;", "density", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "observeFontChanges", "", "getObserveFontChanges$foundation_release", "()Lkotlin/Unit;", "paragraph", "Landroidx/compose/ui/text/Paragraph;", "getParagraph$foundation_release", "()Landroidx/compose/ui/text/Paragraph;", "setParagraph$foundation_release", "(Landroidx/compose/ui/text/Paragraph;)V", "didOverflow", "getDidOverflow$foundation_release", "()Z", "setDidOverflow$foundation_release", "(Z)V", "layoutSize", "Landroidx/compose/ui/unit/IntSize;", "getLayoutSize-YbymL2g$foundation_release", "()J", "setLayoutSize-ozmzZPI$foundation_release", "(J)V", "mMinLinesConstrainer", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "paragraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "intrinsicsLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "prevConstraints", "Landroidx/compose/ui/unit/Constraints;", "cachedIntrinsicHeightInputWidth", "cachedIntrinsicHeight", "historyFlag", "", "getHistoryFlag$foundation_release$annotations", "()V", "getHistoryFlag$foundation_release", "setHistoryFlag$foundation_release", "recordHistory", "op", "Landroidx/compose/foundation/text/modifiers/LayoutCacheOperation;", "recordHistory-4ETZmGE", "layoutWithConstraints", "constraints", "layoutDirection", "layoutWithConstraints-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Z", "useMinLinesConstrainer", "useMinLinesConstrainer-euUD3Qg", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/TextStyle;)J", "intrinsicHeight", "width", "update", "update-L6sJoHM", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZII)V", "setLayoutDirection", "layoutText", "layoutText-K40F9xA$foundation_release", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/Paragraph;", "newLayoutWillBeDifferent", "newLayoutWillBeDifferent-K40F9xA", "markDirty", "slowCreateTextLayoutResultOrNull", "Landroidx/compose/ui/text/TextLayoutResult;", "minIntrinsicWidth", "maxIntrinsicWidth", "toString", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ParagraphLayoutCache {
    public static final int $stable = 8;
    private int cachedIntrinsicHeight;
    private int cachedIntrinsicHeightInputWidth;
    private Density density;
    private boolean didOverflow;
    private FontFamily.Resolver fontFamilyResolver;
    private long historyFlag;
    private LayoutDirection intrinsicsLayoutDirection;
    private long lastDensity;
    private long layoutSize;
    private MinLinesConstrainer mMinLinesConstrainer;
    private int maxLines;
    private int minLines;
    private int overflow;
    private Paragraph paragraph;
    private ParagraphIntrinsics paragraphIntrinsics;
    private long prevConstraints;
    private boolean softWrap;
    private TextStyle style;
    private String text;

    static {
    }

    public /* synthetic */ ParagraphLayoutCache(String r1, TextStyle r2, FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, DefaultConstructorMarker r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ void getHistoryFlag$foundation_release$annotations() {
    }

    private ParagraphLayoutCache(String r1, TextStyle r2, FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7) {
        this.text = r1;
        this.style = r2;
        this.fontFamilyResolver = r3;
        this.overflow = r4;
        this.softWrap = r5;
        this.maxLines = r6;
        this.minLines = r7;
        this.lastDensity = InlineDensity.Companion.m1978getUnspecifiedL26CHvs();
        long r8 = 0;
        this.layoutSize = IntSize.constructor-impl((r8 & 4294967295L) | (r8 << 32));
        this.prevConstraints = Constraints.Companion.fixed-JhjzzOo(0, 0);
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
    }

    public /* synthetic */ ParagraphLayoutCache(String r10, TextStyle r11, FontFamily.Resolver r12, int r13, boolean r14, int r15, int r16, int r17, DefaultConstructorMarker r18) {
        if ((r17 & 8) == 0) goto L5;
        r13 = TextOverflow.Companion.getClip-gIe3tQ8();
    L5:
        int r4 = r13;
        if ((r17 & 16) == 0) goto L8;
        boolean r5 = true;
    L10:
        if ((r17 & 32) == 0) goto L12;
        int r6 = Integer.MAX_VALUE;
    L14:
        if ((r17 & 64) == 0) goto L16;
        int r7 = 1;
    L17:
        this(r10, r11, r12, r4, r5, r6, r7, null);
        return;
    L16:
        r7 = r16;
        goto L17
    L12:
        r6 = r15;
        goto L14
    L8:
        r5 = r14;
        goto L10
    }

    public final Density getDensity$foundation_release() {
        return this.density;
    }

    public final void setDensity$foundation_release(Density r6) {
        Density r0 = this.density;
        if (r6 == null) goto L5;
        long r1 = InlineDensity.m1970constructorimpl(r6);
    L6:
        if (r0 != null) goto L9;
        this.density = r6;
        this.lastDensity = r1;
        return;
    L9:
        if (r6 != null) goto L11;
    L14:
        this.density = r6;
        this.lastDensity = r1;
        m2011recordHistory4ETZmGE(LayoutCacheOperation.Companion.m1987getMarkDirtyDensityDEKiAbY());
        markDirty();
        return;
    L11:
        if (InlineDensity.m1972equalsimpl0(this.lastDensity, r1) == false) goto L14;
        return;
    L5:
        r1 = InlineDensity.Companion.m1978getUnspecifiedL26CHvs();
        goto L6
    }

    public final Unit getObserveFontChanges$foundation_release() {
        ParagraphIntrinsics r0 = this.paragraphIntrinsics;
        if (r0 == null) goto L6;
        r0.getHasStaleResolvedFonts();
    L6:
        return Unit.INSTANCE;
    }

    public final Paragraph getParagraph$foundation_release() {
        return this.paragraph;
    }

    public final void setParagraph$foundation_release(Paragraph r1) {
        this.paragraph = r1;
    }

    public final boolean getDidOverflow$foundation_release() {
        return this.didOverflow;
    }

    public final void setDidOverflow$foundation_release(boolean r1) {
        this.didOverflow = r1;
    }

    /* JADX INFO: renamed from: getLayoutSize-YbymL2g$foundation_release, reason: not valid java name */
    public final long m2014getLayoutSizeYbymL2g$foundation_release() {
        return this.layoutSize;
    }

    /* JADX INFO: renamed from: setLayoutSize-ozmzZPI$foundation_release, reason: not valid java name */
    public final void m2017setLayoutSizeozmzZPI$foundation_release(long r1) {
        this.layoutSize = r1;
    }

    public final long getHistoryFlag$foundation_release() {
        return this.historyFlag;
    }

    public final void setHistoryFlag$foundation_release(long r1) {
        this.historyFlag = r1;
    }

    /* JADX INFO: renamed from: recordHistory-4ETZmGE, reason: not valid java name */
    private final void m2011recordHistory4ETZmGE(long r4) {
        this.historyFlag = r4 | (this.historyFlag << 2);
    }

    /* JADX INFO: renamed from: layoutWithConstraints-K40F9xA, reason: not valid java name */
    public final boolean m2016layoutWithConstraintsK40F9xA(long r10, LayoutDirection r12) {
        m2011recordHistory4ETZmGE(LayoutCacheOperation.Companion.m1986getLayoutWithConstraintsDEKiAbY());
        boolean r1 = true;
        if (this.minLines <= 1) goto L5;
        ParagraphLayoutCache r2 = this;
        LayoutDirection r5 = r12;
        r10 = m2013useMinLinesConstrainereuUD3Qg$default(r2, r10, r5, null, 4, null);
    L6:
        boolean r13 = false;
        if (r2.m2010newLayoutWillBeDifferentK40F9xA(r10, r5) == false) goto L9;
        Paragraph r9 = r2.m2015layoutTextK40F9xA$foundation_release(r10, r5);
        r2.prevConstraints = r10;
        long r11 = ConstraintsKt.constrain-4WqzIAM(r10, IntSize.constructor-impl((((long) TextDelegateKt.ceilToIntPx(r9.getHeight())) & 4294967295L) | (((long) TextDelegateKt.ceilToIntPx(r9.getWidth())) << 32)));
        r2.layoutSize = r11;
        if (TextOverflow.equals-impl0(r2.overflow, TextOverflow.Companion.getVisible-gIe3tQ8()) == false) goto L23;
    L27:
        r2.didOverflow = r13;
        r2.paragraph = r9;
        return true;
    L23:
        if (((int) (r11 >> 32)) >= r9.getWidth()) goto L25;
    L26:
        r13 = true;
        goto L27
    L25:
        if (((int) (r11 & 4294967295L)) >= r9.getHeight()) goto L27;
    L9:
        if (Constraints.equals-impl0(r10, r2.prevConstraints) == true) goto L19;
        Paragraph r14 = r2.paragraph;
        Intrinsics.checkNotNull(r14);
        long r6 = ConstraintsKt.constrain-4WqzIAM(r10, IntSize.constructor-impl((((long) TextDelegateKt.ceilToIntPx(r14.getHeight())) & 4294967295L) | (((long) TextDelegateKt.ceilToIntPx(Math.min(r14.getMaxIntrinsicWidth(), r14.getWidth()))) << 32)));
        r2.layoutSize = r6;
        if (TextOverflow.equals-impl0(r2.overflow, TextOverflow.Companion.getVisible-gIe3tQ8()) == false) goto L13;
    L17:
        r1 = false;
    L18:
        r2.didOverflow = r1;
        r2.prevConstraints = r10;
        goto L19
    L13:
        if (((int) (r6 >> 32)) < r14.getWidth()) goto L18;
        if (((int) (4294967295L & r6)) >= r14.getHeight()) goto L17;
    L19:
        return false;
    L5:
        r2 = this;
        r5 = r12;
        goto L6
    }

    /* JADX INFO: renamed from: useMinLinesConstrainer-euUD3Qg$default, reason: not valid java name */
    static /* synthetic */ long m2013useMinLinesConstrainereuUD3Qg$default(ParagraphLayoutCache r0, long r1, LayoutDirection r3, TextStyle r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r4 = r0.style;
    L6:
        return r0.m2012useMinLinesConstrainereuUD3Qg(r1, r3, r4);
    }

    /* JADX INFO: renamed from: useMinLinesConstrainer-euUD3Qg, reason: not valid java name */
    private final long m2012useMinLinesConstrainereuUD3Qg(long r7, LayoutDirection r9, TextStyle r10) {
        MinLinesConstrainer.Companion r0 = MinLinesConstrainer.Companion;
        MinLinesConstrainer r1 = this.mMinLinesConstrainer;
        Density r4 = this.density;
        Intrinsics.checkNotNull(r4);
        MinLinesConstrainer r11 = r0.from(r1, r9, r10, r4, this.fontFamilyResolver);
        this.mMinLinesConstrainer = r11;
        return r11.m1994coerceMinLinesOh53vG4$foundation_release(r7, this.minLines);
    }

    public final int intrinsicHeight(int r10, LayoutDirection r11) {
        int r0 = this.cachedIntrinsicHeightInputWidth;
        int r1 = this.cachedIntrinsicHeight;
        if (r10 == r0) goto L5;
    L7:
        long r3 = ConstraintsKt.Constraints(0, r10, 0, Integer.MAX_VALUE);
        if (this.minLines <= 1) goto L10;
        ParagraphLayoutCache r2 = this;
        LayoutDirection r5 = r11;
        r3 = m2013useMinLinesConstrainereuUD3Qg$default(r2, r3, r5, null, 4, null);
    L11:
        int r9 = RangesKt.coerceAtLeast(TextDelegateKt.ceilToIntPx(r2.m2015layoutTextK40F9xA$foundation_release(r3, r5).getHeight()), Constraints.getMinHeight-impl(r3));
        r2.cachedIntrinsicHeightInputWidth = r10;
        r2.cachedIntrinsicHeight = r9;
        return r9;
    L10:
        r2 = this;
        r5 = r11;
        goto L11
    L5:
        if (r0 == (-1)) goto L7;
        return r1;
    }

    /* JADX INFO: renamed from: update-L6sJoHM, reason: not valid java name */
    public final void m2018updateL6sJoHM(String r1, TextStyle r2, FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7) {
        this.text = r1;
        this.style = r2;
        this.fontFamilyResolver = r3;
        this.overflow = r4;
        this.softWrap = r5;
        this.maxLines = r6;
        this.minLines = r7;
        m2011recordHistory4ETZmGE(LayoutCacheOperation.Companion.m1988getMarkDirtyNodeDEKiAbY());
        markDirty();
    }

    private final ParagraphIntrinsics setLayoutDirection(LayoutDirection r9) {
        ParagraphIntrinsics r0 = this.paragraphIntrinsics;
        if (r0 != null) goto L5;
    L8:
        this.intrinsicsLayoutDirection = r9;
        String r2 = this.text;
        TextStyle r3 = TextStyleKt.resolveDefaults(this.style, r9);
        List r4 = CollectionsKt.emptyList();
        Density r5 = this.density;
        Intrinsics.checkNotNull(r5);
        r0 = ParagraphIntrinsicsKt.ParagraphIntrinsics(r2, r3, r4, r5, this.fontFamilyResolver, CollectionsKt.emptyList());
    L9:
        this.paragraphIntrinsics = r0;
        return r0;
    L5:
        if (r9 != this.intrinsicsLayoutDirection) goto L8;
        if (r0.getHasStaleResolvedFonts() == false) goto L9;
        goto L8
    }

    /* JADX INFO: renamed from: layoutText-K40F9xA$foundation_release, reason: not valid java name */
    public final Paragraph m2015layoutTextK40F9xA$foundation_release(long r4, LayoutDirection r6) {
        ParagraphIntrinsics r7 = setLayoutDirection(r6);
        return ParagraphKt.Paragraph-czeN-Hc(r7, LayoutUtilsKt.m1990finalConstraintstfFHcEY(r4, this.softWrap, this.overflow, r7.getMaxIntrinsicWidth()), LayoutUtilsKt.m1991finalMaxLinesxdlQI24(this.softWrap, this.overflow, this.maxLines), this.overflow);
    }

    /* JADX INFO: renamed from: newLayoutWillBeDifferent-K40F9xA, reason: not valid java name */
    private final boolean m2010newLayoutWillBeDifferentK40F9xA(long r6, LayoutDirection r8) {
        Paragraph r0 = this.paragraph;
        if (r0 != null) goto L5;
        return true;
    L5:
        ParagraphIntrinsics r2 = this.paragraphIntrinsics;
        if (r2 != null) goto L9;
        return true;
    L9:
        if (r2.getHasStaleResolvedFonts() == false) goto L12;
        return true;
    L12:
        if (r8 == this.intrinsicsLayoutDirection) goto L15;
        return true;
    L15:
        if (Constraints.equals-impl0(r6, this.prevConstraints) == false) goto L18;
        return false;
    L18:
        if (Constraints.getMaxWidth-impl(r6) == Constraints.getMaxWidth-impl(this.prevConstraints)) goto L21;
        return true;
    L21:
        if (Constraints.getMinWidth-impl(r6) == Constraints.getMinWidth-impl(this.prevConstraints)) goto L24;
        return true;
    L24:
        if (Constraints.getMaxHeight-impl(r6) >= r0.getHeight()) goto L26;
    L29:
        return true;
    L26:
        if (r0.getDidExceedMaxLines() == true) goto L29;
        return false;
    }

    private final void markDirty() {
        this.paragraph = null;
        this.paragraphIntrinsics = null;
        this.intrinsicsLayoutDirection = null;
        this.cachedIntrinsicHeightInputWidth = -1;
        this.cachedIntrinsicHeight = -1;
        this.prevConstraints = Constraints.Companion.fixed-JhjzzOo(0, 0);
        long r2 = 0;
        this.layoutSize = IntSize.constructor-impl((r2 & 4294967295L) | (r2 << 32));
        this.didOverflow = false;
    }

    public final TextLayoutResult slowCreateTextLayoutResultOrNull(TextStyle r20) {
        LayoutDirection r9 = this.intrinsicsLayoutDirection;
        if (r9 != null) goto L5;
        return null;
    L5:
        Density r6 = this.density;
        if (r6 != null) goto L8;
        return null;
    L8:
        AnnotatedString r2 = new AnnotatedString(this.text, null, 2, null);
        if (this.paragraph != null) goto L12;
        return null;
    L12:
        if (this.paragraphIntrinsics != null) goto L14;
        return null;
    L14:
        long r11 = Constraints.constructor-impl(this.prevConstraints & (-8589934589L));
        return new TextLayoutResult(new TextLayoutInput(r2, r20, CollectionsKt.emptyList(), this.maxLines, this.softWrap, this.overflow, r6, r9, this.fontFamilyResolver, r11, null), new MultiParagraph(new MultiParagraphIntrinsics(r2, r20, CollectionsKt.emptyList(), r6, this.fontFamilyResolver), r11, this.maxLines, this.overflow, null), this.layoutSize, null);
    }

    public final int minIntrinsicWidth(LayoutDirection r1) {
        return TextDelegateKt.ceilToIntPx(setLayoutDirection(r1).getMinIntrinsicWidth());
    }

    public final int maxIntrinsicWidth(LayoutDirection r1) {
        return TextDelegateKt.ceilToIntPx(setLayoutDirection(r1).getMaxIntrinsicWidth());
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        if (this.paragraph == null) goto L5;
        String r1 = "<paragraph>";
    L7:
        return r0.append(r1).append(", lastDensity=").append(InlineDensity.m1976toStringimpl(this.lastDensity)).append(", history=").append(this.historyFlag).append(", constraints=$)").toString();
    L5:
        r1 = "null";
        goto L7
    }
}
