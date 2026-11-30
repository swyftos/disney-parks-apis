package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bz\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001e\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010%\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b$\u0010\u001dR\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u001a\u0010\rR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010,\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b\u001f\u0010\rR\u0017\u0010/\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\u001dR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u00106\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\rR\u0017\u00109\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b7\u0010\u001b\u001a\u0004\b8\u0010\u001dR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010?\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010\u0011\u001a\u0004\b>\u0010\u0012R\u0017\u0010A\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b@\u0010\u001b\u001a\u0004\b&\u0010\u001dR\u0017\u0010C\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\b(\u0010\rR\u0017\u0010E\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\b+\u0010\rR\u0017\u0010H\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bF\u0010\u0011\u001a\u0004\bG\u0010\u0012R\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\b-\u0010\bR\u0017\u0010L\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010\f\u001a\u0004\b0\u0010\rR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u0010Y\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bd\u0010\f\u001a\u0004\b:\u0010\rR\u0017\u0010g\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bf\u0010\f\u001a\u0004\b=\u0010\rR\u0017\u0010j\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bh\u0010\f\u001a\u0004\bi\u0010\rR\u0017\u0010l\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bk\u0010\f\u001a\u0004\b@\u0010\rR\u0017\u0010n\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bm\u0010\u001b\u001a\u0004\bB\u0010\u001dR\u0017\u0010p\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bo\u0010\f\u001a\u0004\bD\u0010\rR\u0017\u0010r\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bq\u0010\u0011\u001a\u0004\bF\u0010\u0012R\u0017\u0010t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010w\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bv\u0010\bR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bx\u0010\u0006\u001a\u0004\by\u0010\bR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\bK\u0010\bR\u0017\u0010\u007f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b}\u0010\u0006\u001a\u0004\b~\u0010\bR\u001a\u0010\u0082\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u0006\u001a\u0005\b\u0081\u0001\u0010\bR\u001a\u0010\u0085\u0001\u001a\u00020\u000f8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0011\u001a\u0005\b\u0084\u0001\u0010\u0012R\u0019\u0010\u0087\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0086\u0001\u0010\u0006\u001a\u0004\bM\u0010\bR\u001a\u0010\u008a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010\u0006\u001a\u0005\b\u0089\u0001\u0010\bR\u001a\u0010\u008d\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\u0006\u001a\u0005\b\u008c\u0001\u0010\bR\u0019\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u008e\u0001\u0010\u0006\u001a\u0004\bO\u0010\bR\u001a\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u0010\b¨\u0006\u0093\u0001"}, d2 = {"Lm1/x0;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "a", "()Lm1/n;", "ClockDialColor", "Lx3/h;", "c", "F", "()F", "ClockDialContainerSize", "Lm1/a1;", "d", "Lm1/a1;", "()Lm1/a1;", "ClockDialLabelTextFont", "e", "ClockDialSelectedLabelTextColor", "f", "getClockDialSelectorCenterContainerColor", "ClockDialSelectorCenterContainerColor", "Lm1/m0;", "g", "Lm1/m0;", "getClockDialSelectorCenterContainerShape", "()Lm1/m0;", "ClockDialSelectorCenterContainerShape", "h", "ClockDialSelectorCenterContainerSize", "i", "ClockDialSelectorHandleContainerColor", "j", "getClockDialSelectorHandleContainerShape", "ClockDialSelectorHandleContainerShape", "k", "ClockDialSelectorHandleContainerSize", "l", "getClockDialSelectorTrackContainerColor", "ClockDialSelectorTrackContainerColor", "m", "ClockDialSelectorTrackContainerWidth", "n", "getClockDialShape", "ClockDialShape", "o", "ClockDialUnselectedLabelTextColor", "p", "ContainerColor", "q", "getContainerElevation-D9Ej5fM", "ContainerElevation", "r", "getContainerShape", "ContainerShape", "s", "getHeadlineColor", "HeadlineColor", "t", "getHeadlineFont", "HeadlineFont", "u", "PeriodSelectorContainerShape", "v", "PeriodSelectorHorizontalContainerHeight", "w", "PeriodSelectorHorizontalContainerWidth", "x", "getPeriodSelectorLabelTextFont", "PeriodSelectorLabelTextFont", "y", "PeriodSelectorOutlineColor", "z", "PeriodSelectorOutlineWidth", "A", "PeriodSelectorSelectedContainerColor", "B", "getPeriodSelectorSelectedFocusLabelTextColor", "PeriodSelectorSelectedFocusLabelTextColor", "C", "getPeriodSelectorSelectedHoverLabelTextColor", "PeriodSelectorSelectedHoverLabelTextColor", "D", "PeriodSelectorSelectedLabelTextColor", "E", "getPeriodSelectorSelectedPressedLabelTextColor", "PeriodSelectorSelectedPressedLabelTextColor", "getPeriodSelectorUnselectedFocusLabelTextColor", "PeriodSelectorUnselectedFocusLabelTextColor", "G", "getPeriodSelectorUnselectedHoverLabelTextColor", "PeriodSelectorUnselectedHoverLabelTextColor", "H", "PeriodSelectorUnselectedLabelTextColor", "I", "getPeriodSelectorUnselectedPressedLabelTextColor", "PeriodSelectorUnselectedPressedLabelTextColor", "J", "PeriodSelectorVerticalContainerHeight", "K", "PeriodSelectorVerticalContainerWidth", "L", "getTimeSelector24HVerticalContainerWidth-D9Ej5fM", "TimeSelector24HVerticalContainerWidth", "M", "TimeSelectorContainerHeight", "N", "TimeSelectorContainerShape", "O", "TimeSelectorContainerWidth", "P", "TimeSelectorLabelTextFont", "Q", "TimeSelectorSelectedContainerColor", "R", "getTimeSelectorSelectedFocusLabelTextColor", "TimeSelectorSelectedFocusLabelTextColor", "S", "getTimeSelectorSelectedHoverLabelTextColor", "TimeSelectorSelectedHoverLabelTextColor", "T", "TimeSelectorSelectedLabelTextColor", "U", "getTimeSelectorSelectedPressedLabelTextColor", "TimeSelectorSelectedPressedLabelTextColor", "V", "getTimeSelectorSeparatorColor", "TimeSelectorSeparatorColor", "W", "getTimeSelectorSeparatorFont", "TimeSelectorSeparatorFont", "X", "TimeSelectorUnselectedContainerColor", "Y", "getTimeSelectorUnselectedFocusLabelTextColor", "TimeSelectorUnselectedFocusLabelTextColor", "Z", "getTimeSelectorUnselectedHoverLabelTextColor", "TimeSelectorUnselectedHoverLabelTextColor", "a0", "TimeSelectorUnselectedLabelTextColor", "b0", "getTimeSelectorUnselectedPressedLabelTextColor", "TimeSelectorUnselectedPressedLabelTextColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePickerTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerTokens.kt\nandroidx/compose/material3/tokens/TimePickerTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,78:1\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n*S KotlinDebug\n*F\n+ 1 TimePickerTokens.kt\nandroidx/compose/material3/tokens/TimePickerTokens\n*L\n25#1:79\n30#1:80\n33#1:81\n35#1:82\n44#1:83\n45#1:84\n48#1:85\n58#1:86\n59#1:87\n60#1:88\n61#1:89\n63#1:90\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedLabelTextColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedLabelTextColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final float PeriodSelectorVerticalContainerHeight;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final float PeriodSelectorVerticalContainerWidth;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final float TimeSelector24HVerticalContainerWidth;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float TimeSelectorContainerHeight;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final m0 TimeSelectorContainerShape;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final float TimeSelectorContainerWidth;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final a1 TimeSelectorLabelTextFont;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSelectedLabelTextColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorSeparatorColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final a1 TimeSelectorSeparatorFont;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorUnselectedContainerColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorUnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final n TimeSelectorUnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final x0 f18967a = new x0();

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n TimeSelectorUnselectedLabelTextColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialColor;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n TimeSelectorUnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ClockDialContainerSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 ClockDialLabelTextFont;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialSelectedLabelTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialSelectorCenterContainerColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ClockDialSelectorCenterContainerShape;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float ClockDialSelectorCenterContainerSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialSelectorHandleContainerColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ClockDialSelectorHandleContainerShape;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float ClockDialSelectorHandleContainerSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialSelectorTrackContainerColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float ClockDialSelectorTrackContainerWidth;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ClockDialShape;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ClockDialUnselectedLabelTextColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ContainerColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShape;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HeadlineColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 HeadlineFont;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 PeriodSelectorContainerShape;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorHorizontalContainerHeight;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorHorizontalContainerWidth;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 PeriodSelectorLabelTextFont;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorOutlineColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorOutlineWidth;

    static {
        n nVar = n.SurfaceContainerHighest;
        ClockDialColor = nVar;
        ClockDialContainerSize = x3.h.h((float) 256.0d);
        ClockDialLabelTextFont = a1.BodyLarge;
        ClockDialSelectedLabelTextColor = n.OnPrimary;
        n nVar2 = n.Primary;
        ClockDialSelectorCenterContainerColor = nVar2;
        m0 m0Var = m0.CornerFull;
        ClockDialSelectorCenterContainerShape = m0Var;
        ClockDialSelectorCenterContainerSize = x3.h.h((float) 8.0d);
        ClockDialSelectorHandleContainerColor = nVar2;
        ClockDialSelectorHandleContainerShape = m0Var;
        ClockDialSelectorHandleContainerSize = x3.h.h((float) 48.0d);
        ClockDialSelectorTrackContainerColor = nVar2;
        ClockDialSelectorTrackContainerWidth = x3.h.h((float) 2.0d);
        ClockDialShape = m0Var;
        n nVar3 = n.OnSurface;
        ClockDialUnselectedLabelTextColor = nVar3;
        ContainerColor = n.SurfaceContainerHigh;
        ContainerElevation = t.f18750a.d();
        ContainerShape = m0.CornerExtraLarge;
        n nVar4 = n.OnSurfaceVariant;
        HeadlineColor = nVar4;
        HeadlineFont = a1.LabelMedium;
        m0 m0Var2 = m0.CornerSmall;
        PeriodSelectorContainerShape = m0Var2;
        PeriodSelectorHorizontalContainerHeight = x3.h.h((float) 38.0d);
        PeriodSelectorHorizontalContainerWidth = x3.h.h((float) 216.0d);
        PeriodSelectorLabelTextFont = a1.TitleMedium;
        PeriodSelectorOutlineColor = n.Outline;
        PeriodSelectorOutlineWidth = x3.h.h((float) 1.0d);
        PeriodSelectorSelectedContainerColor = n.TertiaryContainer;
        n nVar5 = n.OnTertiaryContainer;
        PeriodSelectorSelectedFocusLabelTextColor = nVar5;
        PeriodSelectorSelectedHoverLabelTextColor = nVar5;
        PeriodSelectorSelectedLabelTextColor = nVar5;
        PeriodSelectorSelectedPressedLabelTextColor = nVar5;
        PeriodSelectorUnselectedFocusLabelTextColor = nVar4;
        PeriodSelectorUnselectedHoverLabelTextColor = nVar4;
        PeriodSelectorUnselectedLabelTextColor = nVar4;
        PeriodSelectorUnselectedPressedLabelTextColor = nVar4;
        float f6 = (float) 80.0d;
        PeriodSelectorVerticalContainerHeight = x3.h.h(f6);
        PeriodSelectorVerticalContainerWidth = x3.h.h((float) 52.0d);
        TimeSelector24HVerticalContainerWidth = x3.h.h((float) 114.0d);
        TimeSelectorContainerHeight = x3.h.h(f6);
        TimeSelectorContainerShape = m0Var2;
        TimeSelectorContainerWidth = x3.h.h((float) 96.0d);
        a1 a1Var = a1.DisplayLarge;
        TimeSelectorLabelTextFont = a1Var;
        TimeSelectorSelectedContainerColor = n.PrimaryContainer;
        n nVar6 = n.OnPrimaryContainer;
        TimeSelectorSelectedFocusLabelTextColor = nVar6;
        TimeSelectorSelectedHoverLabelTextColor = nVar6;
        TimeSelectorSelectedLabelTextColor = nVar6;
        TimeSelectorSelectedPressedLabelTextColor = nVar6;
        TimeSelectorSeparatorColor = nVar3;
        TimeSelectorSeparatorFont = a1Var;
        TimeSelectorUnselectedContainerColor = nVar;
        TimeSelectorUnselectedFocusLabelTextColor = nVar3;
        TimeSelectorUnselectedHoverLabelTextColor = nVar3;
        TimeSelectorUnselectedLabelTextColor = nVar3;
        TimeSelectorUnselectedPressedLabelTextColor = nVar3;
    }

    private x0() {
    }

    @NotNull
    public final n A() {
        return TimeSelectorUnselectedContainerColor;
    }

    @NotNull
    public final n B() {
        return TimeSelectorUnselectedLabelTextColor;
    }

    @NotNull
    public final n a() {
        return ClockDialColor;
    }

    public final float b() {
        return ClockDialContainerSize;
    }

    @NotNull
    public final a1 c() {
        return ClockDialLabelTextFont;
    }

    @NotNull
    public final n d() {
        return ClockDialSelectedLabelTextColor;
    }

    public final float e() {
        return ClockDialSelectorCenterContainerSize;
    }

    @NotNull
    public final n f() {
        return ClockDialSelectorHandleContainerColor;
    }

    public final float g() {
        return ClockDialSelectorHandleContainerSize;
    }

    public final float h() {
        return ClockDialSelectorTrackContainerWidth;
    }

    @NotNull
    public final n i() {
        return ClockDialUnselectedLabelTextColor;
    }

    @NotNull
    public final n j() {
        return ContainerColor;
    }

    @NotNull
    public final m0 k() {
        return PeriodSelectorContainerShape;
    }

    public final float l() {
        return PeriodSelectorHorizontalContainerHeight;
    }

    public final float m() {
        return PeriodSelectorHorizontalContainerWidth;
    }

    @NotNull
    public final n n() {
        return PeriodSelectorOutlineColor;
    }

    public final float o() {
        return PeriodSelectorOutlineWidth;
    }

    @NotNull
    public final n p() {
        return PeriodSelectorSelectedContainerColor;
    }

    @NotNull
    public final n q() {
        return PeriodSelectorSelectedLabelTextColor;
    }

    @NotNull
    public final n r() {
        return PeriodSelectorUnselectedLabelTextColor;
    }

    public final float s() {
        return PeriodSelectorVerticalContainerHeight;
    }

    public final float t() {
        return PeriodSelectorVerticalContainerWidth;
    }

    public final float u() {
        return TimeSelectorContainerHeight;
    }

    @NotNull
    public final m0 v() {
        return TimeSelectorContainerShape;
    }

    public final float w() {
        return TimeSelectorContainerWidth;
    }

    @NotNull
    public final a1 x() {
        return TimeSelectorLabelTextFont;
    }

    @NotNull
    public final n y() {
        return TimeSelectorSelectedContainerColor;
    }

    @NotNull
    public final n z() {
        return TimeSelectorSelectedLabelTextColor;
    }
}
