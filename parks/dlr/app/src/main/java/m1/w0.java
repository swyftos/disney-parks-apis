package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b_\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b#\u0010\u000eR\u0017\u0010'\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b%\u0010\u0012\u001a\u0004\b&\u0010\u0014R\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b)\u0010\u000eR\u0017\u0010-\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010 R\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u00103\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u000eR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bG\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bL\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bR\u0010\f\u001a\u0004\bS\u0010\u000eR\u0017\u0010W\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bU\u0010\u0012\u001a\u0004\bV\u0010\u0014R\u0017\u0010Z\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bX\u0010\f\u001a\u0004\bY\u0010\u000eR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010`\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\b_\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\bb\u0010\bR\u0017\u0010f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bd\u0010\f\u001a\u0004\be\u0010\u000eR\u0017\u0010i\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\bh\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\bj\u0010\bR\u0017\u0010n\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bl\u0010\u001e\u001a\u0004\bm\u0010 R\u0017\u0010q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bo\u0010\u0006\u001a\u0004\bp\u0010\bR\u0017\u0010t\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\br\u0010\u001e\u001a\u0004\bs\u0010 R\u0017\u0010w\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bu\u0010\u0006\u001a\u0004\bv\u0010\bR\u0017\u0010z\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bx\u0010\u001e\u001a\u0004\by\u0010 ¨\u0006{"}, d2 = {"Lm1/w0;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "getContainerColor", "()Lm1/n;", "ContainerColor", "Lx3/h;", "c", "F", "getContainerElevation-D9Ej5fM", "()F", "ContainerElevation", "Lm1/m0;", "d", "Lm1/m0;", "getContainerShape", "()Lm1/m0;", "ContainerShape", "e", "getFocusIndicatorColor", "FocusIndicatorColor", "f", "getHeadlineColor", "HeadlineColor", "Lm1/a1;", "g", "Lm1/a1;", "getHeadlineFont", "()Lm1/a1;", "HeadlineFont", "h", "getPeriodSelectorContainerHeight-D9Ej5fM", "PeriodSelectorContainerHeight", "i", "getPeriodSelectorContainerShape", "PeriodSelectorContainerShape", "j", "getPeriodSelectorContainerWidth-D9Ej5fM", "PeriodSelectorContainerWidth", "k", "getPeriodSelectorLabelTextFont", "PeriodSelectorLabelTextFont", "l", "getPeriodSelectorOutlineColor", "PeriodSelectorOutlineColor", "m", "getPeriodSelectorOutlineWidth-D9Ej5fM", "PeriodSelectorOutlineWidth", "n", "getPeriodSelectorSelectedContainerColor", "PeriodSelectorSelectedContainerColor", "o", "getPeriodSelectorSelectedFocusLabelTextColor", "PeriodSelectorSelectedFocusLabelTextColor", "p", "getPeriodSelectorSelectedHoverLabelTextColor", "PeriodSelectorSelectedHoverLabelTextColor", "q", "getPeriodSelectorSelectedLabelTextColor", "PeriodSelectorSelectedLabelTextColor", "r", "getPeriodSelectorSelectedPressedLabelTextColor", "PeriodSelectorSelectedPressedLabelTextColor", "s", "getPeriodSelectorUnselectedFocusLabelTextColor", "PeriodSelectorUnselectedFocusLabelTextColor", "t", "getPeriodSelectorUnselectedHoverLabelTextColor", "PeriodSelectorUnselectedHoverLabelTextColor", "u", "getPeriodSelectorUnselectedLabelTextColor", "PeriodSelectorUnselectedLabelTextColor", "v", "getPeriodSelectorUnselectedPressedLabelTextColor", "PeriodSelectorUnselectedPressedLabelTextColor", "w", "getTimeFieldContainerColor", "TimeFieldContainerColor", "x", "getTimeFieldContainerHeight-D9Ej5fM", "TimeFieldContainerHeight", "y", "getTimeFieldContainerShape", "TimeFieldContainerShape", "z", "getTimeFieldContainerWidth-D9Ej5fM", "TimeFieldContainerWidth", "A", "getTimeFieldFocusContainerColor", "TimeFieldFocusContainerColor", "B", "getTimeFieldFocusLabelTextColor", "TimeFieldFocusLabelTextColor", "C", "getTimeFieldFocusOutlineColor", "TimeFieldFocusOutlineColor", "D", "getTimeFieldFocusOutlineWidth-D9Ej5fM", "TimeFieldFocusOutlineWidth", "E", "getTimeFieldHoverLabelTextColor", "TimeFieldHoverLabelTextColor", "getTimeFieldLabelTextColor", "TimeFieldLabelTextColor", "G", "getTimeFieldLabelTextFont", "TimeFieldLabelTextFont", "H", "a", "TimeFieldSeparatorColor", "I", "getTimeFieldSeparatorFont", "TimeFieldSeparatorFont", "J", "getTimeFieldSupportingTextColor", "TimeFieldSupportingTextColor", "K", "getTimeFieldSupportingTextFont", "TimeFieldSupportingTextFont", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimeInputTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeInputTokens.kt\nandroidx/compose/material3/tokens/TimeInputTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,61:1\n118#2:62\n118#2:63\n118#2:64\n118#2:65\n118#2:66\n118#2:67\n*S KotlinDebug\n*F\n+ 1 TimeInputTokens.kt\nandroidx/compose/material3/tokens/TimeInputTokens\n*L\n30#1:62\n32#1:63\n35#1:64\n46#1:65\n48#1:66\n52#1:67\n*E\n"})
public final class w0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldFocusContainerColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldFocusLabelTextColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldFocusOutlineColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final float TimeFieldFocusOutlineWidth;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldHoverLabelTextColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldLabelTextColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final a1 TimeFieldLabelTextFont;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldSeparatorColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final a1 TimeFieldSeparatorFont;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n TimeFieldSupportingTextColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final a1 TimeFieldSupportingTextFont;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final w0 f18899a = new w0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ContainerColor = n.SurfaceContainerHigh;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation = t.f18750a.d();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShape = m0.CornerExtraLarge;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusIndicatorColor = n.Secondary;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HeadlineColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 HeadlineFont;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorContainerHeight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 PeriodSelectorContainerShape;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorContainerWidth;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 PeriodSelectorLabelTextFont;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorOutlineColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float PeriodSelectorOutlineWidth;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedContainerColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedLabelTextColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorSelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedLabelTextColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PeriodSelectorUnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n TimeFieldContainerColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final float TimeFieldContainerHeight;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 TimeFieldContainerShape;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float TimeFieldContainerWidth;

    static {
        n nVar = n.OnSurfaceVariant;
        HeadlineColor = nVar;
        HeadlineFont = a1.LabelMedium;
        float f6 = (float) 72.0d;
        PeriodSelectorContainerHeight = x3.h.h(f6);
        m0 m0Var = m0.CornerSmall;
        PeriodSelectorContainerShape = m0Var;
        PeriodSelectorContainerWidth = x3.h.h((float) 52.0d);
        PeriodSelectorLabelTextFont = a1.TitleMedium;
        PeriodSelectorOutlineColor = n.Outline;
        PeriodSelectorOutlineWidth = x3.h.h((float) 1.0d);
        PeriodSelectorSelectedContainerColor = n.TertiaryContainer;
        n nVar2 = n.OnTertiaryContainer;
        PeriodSelectorSelectedFocusLabelTextColor = nVar2;
        PeriodSelectorSelectedHoverLabelTextColor = nVar2;
        PeriodSelectorSelectedLabelTextColor = nVar2;
        PeriodSelectorSelectedPressedLabelTextColor = nVar2;
        PeriodSelectorUnselectedFocusLabelTextColor = nVar;
        PeriodSelectorUnselectedHoverLabelTextColor = nVar;
        PeriodSelectorUnselectedLabelTextColor = nVar;
        PeriodSelectorUnselectedPressedLabelTextColor = nVar;
        TimeFieldContainerColor = n.SurfaceContainerHighest;
        TimeFieldContainerHeight = x3.h.h(f6);
        TimeFieldContainerShape = m0Var;
        TimeFieldContainerWidth = x3.h.h((float) 96.0d);
        TimeFieldFocusContainerColor = n.PrimaryContainer;
        TimeFieldFocusLabelTextColor = n.OnPrimaryContainer;
        TimeFieldFocusOutlineColor = n.Primary;
        TimeFieldFocusOutlineWidth = x3.h.h((float) 2.0d);
        n nVar3 = n.OnSurface;
        TimeFieldHoverLabelTextColor = nVar3;
        TimeFieldLabelTextColor = nVar3;
        TimeFieldLabelTextFont = a1.DisplayMedium;
        TimeFieldSeparatorColor = nVar3;
        TimeFieldSeparatorFont = a1.DisplayLarge;
        TimeFieldSupportingTextColor = nVar;
        TimeFieldSupportingTextFont = a1.BodySmall;
    }

    private w0() {
    }

    @NotNull
    public final n a() {
        return TimeFieldSeparatorColor;
    }
}
