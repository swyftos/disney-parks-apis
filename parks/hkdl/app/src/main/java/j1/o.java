package j1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\bY\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0005\u0010\u000eR\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u0017\u0010\u001e\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u0010\u0010\u0017R\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0019\u0010$R\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u0010\f\u001a\u0004\b+\u0010\u000eR\u0017\u0010/\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b-\u0010\u0015\u001a\u0004\b.\u0010\u0017R\u0017\u00102\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u000eR\u0017\u00104\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u00106\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u0010\f\u001a\u0004\b\"\u0010\u000eR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010<\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b*\u0010\u000eR\u0017\u0010?\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b>\u0010\u000eR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u0010C\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bB\u0010#\u001a\u0004\b0\u0010$R\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\b3\u0010\bR\u0017\u0010G\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bF\u0010#\u001a\u0004\b5\u0010$R\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010L\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010\u000eR\u0017\u0010O\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bM\u0010\u0015\u001a\u0004\bN\u0010\u0017R\u0017\u0010R\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bP\u0010\f\u001a\u0004\bQ\u0010\u000eR\u0017\u0010U\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bS\u0010\u0015\u001a\u0004\bT\u0010\u0017R\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bV\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010Y\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\f\u001a\u0004\bX\u0010\u000eR\u0017\u0010\\\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bZ\u0010#\u001a\u0004\b[\u0010$R\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010a\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b_\u0010#\u001a\u0004\b`\u0010$R\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010e\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bd\u0010#\u001a\u0004\bP\u0010$R\u0017\u0010g\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bf\u0010\f\u001a\u0004\b=\u0010\u000eR\u0017\u0010i\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bh\u0010\f\u001a\u0004\b@\u0010\u000eR\u0017\u0010k\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bj\u0010#\u001a\u0004\bB\u0010$R\u0017\u0010m\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010o\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bp\u0010\f\u001a\u0004\bq\u0010\u000eR\u0017\u0010t\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bs\u0010\u0015\u001a\u0004\bH\u0010\u0017R\u0017\u0010w\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bu\u0010\f\u001a\u0004\bv\u0010\u000eR\u0017\u0010y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bx\u0010\u0006\u001a\u0004\bJ\u0010\b¨\u0006z"}, d2 = {"Lj1/o;", "", "<init>", "()V", "Lj1/n;", "b", "Lj1/n;", "a", "()Lj1/n;", "ContainerColor", "Lu3/h;", "c", "F", "getContainerElevation-D9Ej5fM", "()F", "ContainerElevation", "d", "getContainerHeight-D9Ej5fM", "ContainerHeight", "Lj1/m0;", "e", "Lj1/m0;", "getContainerShape", "()Lj1/m0;", "ContainerShape", "f", "ContainerWidth", "g", "DateContainerHeight", "h", "DateContainerShape", "i", "DateContainerWidth", "Lj1/y0;", "j", "Lj1/y0;", "()Lj1/y0;", "DateLabelTextFont", "k", "DateSelectedContainerColor", "l", "DateSelectedLabelTextColor", "m", "getDateStateLayerHeight-D9Ej5fM", "DateStateLayerHeight", "n", "getDateStateLayerShape", "DateStateLayerShape", "o", "getDateStateLayerWidth-D9Ej5fM", "DateStateLayerWidth", "p", "DateTodayContainerOutlineColor", "q", "DateTodayContainerOutlineWidth", "r", "DateTodayLabelTextColor", "s", "DateUnselectedLabelTextColor", "t", "HeaderContainerHeight", "u", "getHeaderContainerWidth-D9Ej5fM", "HeaderContainerWidth", "v", "HeaderHeadlineColor", "w", "HeaderHeadlineFont", "x", "HeaderSupportingTextColor", "y", "HeaderSupportingTextFont", "z", "RangeSelectionActiveIndicatorContainerColor", "A", "getRangeSelectionActiveIndicatorContainerHeight-D9Ej5fM", "RangeSelectionActiveIndicatorContainerHeight", "B", "getRangeSelectionActiveIndicatorContainerShape", "RangeSelectionActiveIndicatorContainerShape", "C", "getRangeSelectionContainerElevation-D9Ej5fM", "RangeSelectionContainerElevation", "D", "getRangeSelectionContainerShape", "RangeSelectionContainerShape", "E", "SelectionDateInRangeLabelTextColor", "getRangeSelectionHeaderContainerHeight-D9Ej5fM", "RangeSelectionHeaderContainerHeight", "G", "getRangeSelectionHeaderHeadlineFont", "RangeSelectionHeaderHeadlineFont", "H", "RangeSelectionMonthSubheadColor", "I", "getRangeSelectionMonthSubheadFont", "RangeSelectionMonthSubheadFont", "J", "WeekdaysLabelTextColor", "K", "WeekdaysLabelTextFont", "L", "SelectionYearContainerHeight", "M", "SelectionYearContainerWidth", "N", "SelectionYearLabelTextFont", "O", "SelectionYearSelectedContainerColor", "P", "SelectionYearSelectedLabelTextColor", "Q", "getSelectionYearStateLayerHeight-D9Ej5fM", "SelectionYearStateLayerHeight", "R", "SelectionYearStateLayerShape", "S", "getSelectionYearStateLayerWidth-D9Ej5fM", "SelectionYearStateLayerWidth", "T", "SelectionYearUnselectedLabelTextColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatePickerModalTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePickerModalTokens.kt\nandroidx/compose/material3/tokens/DatePickerModalTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,70:1\n118#2:71\n118#2:72\n118#2:73\n118#2:74\n118#2:75\n118#2:76\n118#2:77\n118#2:78\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n*S KotlinDebug\n*F\n+ 1 DatePickerModalTokens.kt\nandroidx/compose/material3/tokens/DatePickerModalTokens\n*L\n26#1:71\n28#1:72\n29#1:73\n31#1:74\n35#1:75\n37#1:76\n39#1:77\n42#1:78\n43#1:79\n49#1:80\n54#1:81\n60#1:82\n61#1:83\n65#1:84\n67#1:85\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final float RangeSelectionActiveIndicatorContainerHeight;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final m0 RangeSelectionActiveIndicatorContainerShape;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final float RangeSelectionContainerElevation;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final m0 RangeSelectionContainerShape;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final n SelectionDateInRangeLabelTextColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final float RangeSelectionHeaderContainerHeight;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final y0 RangeSelectionHeaderHeadlineFont;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final n RangeSelectionMonthSubheadColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final y0 RangeSelectionMonthSubheadFont;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final n WeekdaysLabelTextColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final y0 WeekdaysLabelTextFont;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final float SelectionYearContainerHeight;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float SelectionYearContainerWidth;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final y0 SelectionYearLabelTextFont;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final n SelectionYearSelectedContainerColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final n SelectionYearSelectedLabelTextColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final float SelectionYearStateLayerHeight;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final m0 SelectionYearStateLayerShape;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final float SelectionYearStateLayerWidth;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final n SelectionYearUnselectedLabelTextColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f17976a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final n ContainerColor = n.SurfaceContainerHigh;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final m0 ContainerShape;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float DateContainerHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final m0 DateContainerShape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float DateContainerWidth;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final y0 DateLabelTextFont;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final n DateSelectedContainerColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final n DateSelectedLabelTextColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float DateStateLayerHeight;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final m0 DateStateLayerShape;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final float DateStateLayerWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final n DateTodayContainerOutlineColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float DateTodayContainerOutlineWidth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final n DateTodayLabelTextColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final n DateUnselectedLabelTextColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final float HeaderContainerHeight;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final float HeaderContainerWidth;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final n HeaderHeadlineColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final y0 HeaderHeadlineFont;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final n HeaderSupportingTextColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final y0 HeaderSupportingTextFont;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final n RangeSelectionActiveIndicatorContainerColor;

    static {
        t tVar = t.f18131a;
        ContainerElevation = tVar.d();
        ContainerHeight = u3.h.h((float) 568.0d);
        ContainerShape = m0.CornerExtraLarge;
        float f6 = (float) 360.0d;
        ContainerWidth = u3.h.h(f6);
        float f7 = (float) 40.0d;
        DateContainerHeight = u3.h.h(f7);
        m0 m0Var = m0.CornerFull;
        DateContainerShape = m0Var;
        DateContainerWidth = u3.h.h(f7);
        y0 y0Var = y0.BodyLarge;
        DateLabelTextFont = y0Var;
        n nVar = n.Primary;
        DateSelectedContainerColor = nVar;
        n nVar2 = n.OnPrimary;
        DateSelectedLabelTextColor = nVar2;
        DateStateLayerHeight = u3.h.h(f7);
        DateStateLayerShape = m0Var;
        DateStateLayerWidth = u3.h.h(f7);
        DateTodayContainerOutlineColor = nVar;
        DateTodayContainerOutlineWidth = u3.h.h((float) 1.0d);
        DateTodayLabelTextColor = nVar;
        n nVar3 = n.OnSurface;
        DateUnselectedLabelTextColor = nVar3;
        HeaderContainerHeight = u3.h.h((float) 120.0d);
        HeaderContainerWidth = u3.h.h(f6);
        n nVar4 = n.OnSurfaceVariant;
        HeaderHeadlineColor = nVar4;
        HeaderHeadlineFont = y0.HeadlineLarge;
        HeaderSupportingTextColor = nVar4;
        HeaderSupportingTextFont = y0.LabelLarge;
        RangeSelectionActiveIndicatorContainerColor = n.SecondaryContainer;
        RangeSelectionActiveIndicatorContainerHeight = u3.h.h(f7);
        RangeSelectionActiveIndicatorContainerShape = m0Var;
        RangeSelectionContainerElevation = tVar.a();
        RangeSelectionContainerShape = m0.CornerNone;
        SelectionDateInRangeLabelTextColor = n.OnSecondaryContainer;
        RangeSelectionHeaderContainerHeight = u3.h.h((float) 128.0d);
        RangeSelectionHeaderHeadlineFont = y0.TitleLarge;
        RangeSelectionMonthSubheadColor = nVar4;
        RangeSelectionMonthSubheadFont = y0.TitleSmall;
        WeekdaysLabelTextColor = nVar3;
        WeekdaysLabelTextFont = y0Var;
        float f8 = (float) 36.0d;
        SelectionYearContainerHeight = u3.h.h(f8);
        float f9 = (float) 72.0d;
        SelectionYearContainerWidth = u3.h.h(f9);
        SelectionYearLabelTextFont = y0Var;
        SelectionYearSelectedContainerColor = nVar;
        SelectionYearSelectedLabelTextColor = nVar2;
        SelectionYearStateLayerHeight = u3.h.h(f8);
        SelectionYearStateLayerShape = m0Var;
        SelectionYearStateLayerWidth = u3.h.h(f9);
        SelectionYearUnselectedLabelTextColor = nVar4;
    }

    private o() {
    }

    public final n A() {
        return SelectionYearUnselectedLabelTextColor;
    }

    public final n B() {
        return WeekdaysLabelTextColor;
    }

    public final y0 C() {
        return WeekdaysLabelTextFont;
    }

    public final n a() {
        return ContainerColor;
    }

    public final float b() {
        return ContainerWidth;
    }

    public final float c() {
        return DateContainerHeight;
    }

    public final m0 d() {
        return DateContainerShape;
    }

    public final float e() {
        return DateContainerWidth;
    }

    public final y0 f() {
        return DateLabelTextFont;
    }

    public final n g() {
        return DateSelectedContainerColor;
    }

    public final n h() {
        return DateSelectedLabelTextColor;
    }

    public final n i() {
        return DateTodayContainerOutlineColor;
    }

    public final float j() {
        return DateTodayContainerOutlineWidth;
    }

    public final n k() {
        return DateTodayLabelTextColor;
    }

    public final n l() {
        return DateUnselectedLabelTextColor;
    }

    public final float m() {
        return HeaderContainerHeight;
    }

    public final n n() {
        return HeaderHeadlineColor;
    }

    public final y0 o() {
        return HeaderHeadlineFont;
    }

    public final n p() {
        return HeaderSupportingTextColor;
    }

    public final y0 q() {
        return HeaderSupportingTextFont;
    }

    public final n r() {
        return RangeSelectionActiveIndicatorContainerColor;
    }

    public final n s() {
        return RangeSelectionMonthSubheadColor;
    }

    public final n t() {
        return SelectionDateInRangeLabelTextColor;
    }

    public final float u() {
        return SelectionYearContainerHeight;
    }

    public final float v() {
        return SelectionYearContainerWidth;
    }

    public final y0 w() {
        return SelectionYearLabelTextFont;
    }

    public final n x() {
        return SelectionYearSelectedContainerColor;
    }

    public final n y() {
        return SelectionYearSelectedLabelTextColor;
    }

    public final m0 z() {
        return SelectionYearStateLayerShape;
    }
}
