package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bt\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0010\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0013\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010$\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0005\u0010#R\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b)\u0010\u0018R\u0017\u0010-\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u0018R\u0017\u0010/\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b\u000b\u0010#R\u001a\u00101\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u00103\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b\u0011\u0010#R\u001a\u00105\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u0017\u00108\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010:\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b9\u0010\"\u001a\u0004\b\u001a\u0010#R\u001a\u0010<\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010?\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b=\u0010\"\u001a\u0004\b>\u0010#R\u0017\u0010B\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010#R\u0017\u0010E\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010H\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bF\u0010\"\u001a\u0004\bG\u0010#R\u0017\u0010K\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bI\u0010\"\u001a\u0004\bJ\u0010#R\u0017\u0010M\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bL\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010O\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u0010Q\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bP\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u0017\u0010S\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010V\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bT\u0010\"\u001a\u0004\bU\u0010#R\u0017\u0010Y\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bX\u0010\bR\u0017\u0010\\\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bZ\u0010\"\u001a\u0004\b[\u0010#R\u001a\u0010^\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\b]\u0010\bR\u0017\u0010`\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b_\u0010\"\u001a\u0004\b.\u0010#R\u0017\u0010b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\ba\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u0010e\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bc\u0010\u0016\u001a\u0004\bd\u0010\u0018R\u0017\u0010h\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bf\u0010\"\u001a\u0004\bg\u0010#R\u0017\u0010k\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bi\u0010\"\u001a\u0004\bj\u0010#R\u0017\u0010n\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bl\u0010\"\u001a\u0004\bm\u0010#R\u0017\u0010q\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bo\u0010\"\u001a\u0004\bp\u0010#R\u0017\u0010t\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\br\u0010\u0006\u001a\u0004\bs\u0010\bR\u0017\u0010w\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bu\u0010\"\u001a\u0004\bv\u0010#R\u0017\u0010z\u001a\u00020 8\u0006¢\u0006\f\n\u0004\bx\u0010\"\u001a\u0004\by\u0010#R\u0017\u0010}\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b{\u0010\"\u001a\u0004\b|\u0010#R\u0018\u0010\u0080\u0001\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b~\u0010\"\u001a\u0004\b\u007f\u0010#R\u001a\u0010\u0083\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\"\u001a\u0005\b\u0082\u0001\u0010#R\u001a\u0010\u0086\u0001\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0016\u001a\u0005\b\u0085\u0001\u0010\u0018R\u0019\u0010\u0088\u0001\u001a\u00020\n8\u0006¢\u0006\r\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0004\b2\u0010\bR\u001a\u0010\u008b\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR\u001a\u0010\u008e\u0001\u001a\u00020\n8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR\u001a\u0010\u0091\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\"\u001a\u0005\b\u0090\u0001\u0010#R\u001a\u0010\u0094\u0001\u001a\u00020 8\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\"\u001a\u0005\b\u0093\u0001\u0010#R\u001d\u0010\u009a\u0001\u001a\u00030\u0095\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, d2 = {"Lm1/p0;", "", "<init>", "()V", "", "b", "F", "getActiveContainerOpacity", "()F", "ActiveContainerOpacity", "Lx3/h;", "c", "getActiveHandleHeight-D9Ej5fM", "ActiveHandleHeight", "d", "a", "ActiveHandleLeadingSpace", "e", "getActiveHandlePadding-D9Ej5fM", "ActiveHandlePadding", "Lm1/m0;", "f", "Lm1/m0;", "getActiveHandleShape", "()Lm1/m0;", "ActiveHandleShape", "g", "getActiveHandleTrailingSpace-D9Ej5fM", "ActiveHandleTrailingSpace", "h", "getActiveHandleWidth-D9Ej5fM", "ActiveHandleWidth", "Lm1/n;", "i", "Lm1/n;", "()Lm1/n;", "ActiveTrackColor", "j", "getActiveTrackHeight-D9Ej5fM", "ActiveTrackHeight", "k", "getActiveTrackShape", "ActiveTrackShape", "l", "getActiveTrackShapeLeading", "ActiveTrackShapeLeading", "m", "DisabledActiveTrackColor", "n", "DisabledActiveTrackOpacity", "o", "DisabledHandleColor", "p", "DisabledHandleOpacity", "q", "getDisabledHandleWidth-D9Ej5fM", "DisabledHandleWidth", "r", "DisabledInactiveTrackColor", "s", "DisabledInactiveTrackOpacity", "t", "getDisabledStopColor", "DisabledStopColor", "u", "getFocusActiveTrackColor", "FocusActiveTrackColor", "v", "getFocusHandleWidth-D9Ej5fM", "FocusHandleWidth", "w", "getFocusInactiveTrackColor", "FocusInactiveTrackColor", "x", "getFocusStopColor", "FocusStopColor", "y", "HandleColor", "z", "HandleHeight", "A", "HandleShape", "B", "HandleWidth", "C", "getHoverHandleColor", "HoverHandleColor", "D", "getHoverHandleWidth-D9Ej5fM", "HoverHandleWidth", "E", "getHoverStopColor", "HoverStopColor", "getInactiveContainerOpacity", "InactiveContainerOpacity", "G", "InactiveTrackColor", "H", "InactiveTrackHeight", "I", "getInactiveTrackShape", "InactiveTrackShape", "J", "getLabelContainerColor", "LabelContainerColor", "K", "getLabelTextColor", "LabelTextColor", "L", "getPressedActiveTrackColor", "PressedActiveTrackColor", "M", "getPressedHandleColor", "PressedHandleColor", "N", "getPressedHandleWidth-D9Ej5fM", "PressedHandleWidth", "O", "getPressedInactiveTrackColor", "PressedInactiveTrackColor", "P", "getPressedStopColor", "PressedStopColor", "Q", "getSliderActiveHandleColor", "SliderActiveHandleColor", "R", "getStopIndicatorColor", "StopIndicatorColor", "S", "getStopIndicatorColorSelected", "StopIndicatorColorSelected", "T", "getStopIndicatorShape", "StopIndicatorShape", "U", "StopIndicatorSize", "V", "getStopIndicatorTrailingSpace-D9Ej5fM", "StopIndicatorTrailingSpace", "W", "getValueIndicatorActiveBottomSpace-D9Ej5fM", "ValueIndicatorActiveBottomSpace", "X", "getValueIndicatorContainerColor", "ValueIndicatorContainerColor", "Y", "getValueIndicatorLabelTextColor", "ValueIndicatorLabelTextColor", "Lm1/a1;", "Z", "Lm1/a1;", "getValueIndicatorLabelTextFont", "()Lm1/a1;", "ValueIndicatorLabelTextFont", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSliderTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SliderTokens.kt\nandroidx/compose/material3/tokens/SliderTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,76:1\n118#2:77\n118#2:78\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n*S KotlinDebug\n*F\n+ 1 SliderTokens.kt\nandroidx/compose/material3/tokens/SliderTokens\n*L\n25#1:77\n26#1:78\n27#1:79\n29#1:80\n30#1:81\n32#1:82\n39#1:83\n44#1:84\n48#1:85\n50#1:86\n52#1:87\n56#1:88\n62#1:89\n69#1:90\n70#1:91\n71#1:92\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final m0 HandleShape;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float HandleWidth;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n HoverHandleColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final float HoverHandleWidth;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n HoverStopColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final float InactiveContainerOpacity;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final n InactiveTrackColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final float InactiveTrackHeight;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final m0 InactiveTrackShape;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n LabelContainerColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n LabelTextColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n PressedActiveTrackColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n PressedHandleColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final float PressedHandleWidth;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n PressedInactiveTrackColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final n PressedStopColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n SliderActiveHandleColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n StopIndicatorColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n StopIndicatorColorSelected;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final m0 StopIndicatorShape;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final float StopIndicatorSize;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final float StopIndicatorTrailingSpace;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final float ValueIndicatorActiveBottomSpace;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n ValueIndicatorContainerColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @NotNull
    private static final n ValueIndicatorLabelTextColor;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final a1 ValueIndicatorLabelTextFont;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final p0 f18633a = new p0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveContainerOpacity = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveHandleHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveHandleLeadingSpace;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveHandlePadding;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ActiveHandleShape;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveHandleTrailingSpace;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveHandleWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ActiveTrackColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveTrackHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ActiveTrackShape;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ActiveTrackShapeLeading;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledActiveTrackColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledActiveTrackOpacity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledHandleColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledHandleOpacity;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledHandleWidth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledInactiveTrackColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledInactiveTrackOpacity;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledStopColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusActiveTrackColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final float FocusHandleWidth;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusInactiveTrackColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusStopColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HandleColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float HandleHeight;

    static {
        float f6 = (float) 44.0d;
        ActiveHandleHeight = x3.h.h(f6);
        float f7 = (float) 6.0d;
        ActiveHandleLeadingSpace = x3.h.h(f7);
        ActiveHandlePadding = x3.h.h(f7);
        m0 m0Var = m0.CornerFull;
        ActiveHandleShape = m0Var;
        ActiveHandleTrailingSpace = x3.h.h(f7);
        float f8 = (float) 4.0d;
        ActiveHandleWidth = x3.h.h(f8);
        n nVar = n.Primary;
        ActiveTrackColor = nVar;
        float f9 = (float) 16.0d;
        ActiveTrackHeight = x3.h.h(f9);
        ActiveTrackShape = m0Var;
        ActiveTrackShapeLeading = m0Var;
        n nVar2 = n.OnSurface;
        DisabledActiveTrackColor = nVar2;
        DisabledActiveTrackOpacity = 0.38f;
        DisabledHandleColor = nVar2;
        DisabledHandleOpacity = 0.38f;
        DisabledHandleWidth = x3.h.h(f8);
        DisabledInactiveTrackColor = nVar2;
        DisabledInactiveTrackOpacity = 0.12f;
        DisabledStopColor = nVar2;
        FocusActiveTrackColor = nVar;
        float f10 = (float) 2.0d;
        FocusHandleWidth = x3.h.h(f10);
        n nVar3 = n.SecondaryContainer;
        FocusInactiveTrackColor = nVar3;
        FocusStopColor = nVar;
        HandleColor = nVar;
        HandleHeight = x3.h.h(f6);
        HandleShape = m0Var;
        HandleWidth = x3.h.h(f8);
        HoverHandleColor = nVar;
        HoverHandleWidth = x3.h.h(f8);
        HoverStopColor = nVar;
        InactiveContainerOpacity = 1.0f;
        InactiveTrackColor = nVar3;
        InactiveTrackHeight = x3.h.h(f9);
        InactiveTrackShape = m0Var;
        LabelContainerColor = nVar;
        n nVar4 = n.InverseOnSurface;
        LabelTextColor = nVar4;
        PressedActiveTrackColor = nVar;
        PressedHandleColor = nVar;
        PressedHandleWidth = x3.h.h(f10);
        PressedInactiveTrackColor = nVar3;
        PressedStopColor = nVar;
        SliderActiveHandleColor = nVar;
        StopIndicatorColor = nVar3;
        StopIndicatorColorSelected = nVar3;
        StopIndicatorShape = m0Var;
        StopIndicatorSize = x3.h.h(f8);
        StopIndicatorTrailingSpace = x3.h.h(f7);
        ValueIndicatorActiveBottomSpace = x3.h.h((float) 12.0d);
        ValueIndicatorContainerColor = n.InverseSurface;
        ValueIndicatorLabelTextColor = nVar4;
        ValueIndicatorLabelTextFont = a1.LabelLarge;
    }

    private p0() {
    }

    public final float a() {
        return ActiveHandleLeadingSpace;
    }

    @NotNull
    public final n b() {
        return ActiveTrackColor;
    }

    @NotNull
    public final n c() {
        return DisabledActiveTrackColor;
    }

    public final float d() {
        return DisabledActiveTrackOpacity;
    }

    @NotNull
    public final n e() {
        return DisabledHandleColor;
    }

    public final float f() {
        return DisabledHandleOpacity;
    }

    @NotNull
    public final n g() {
        return DisabledInactiveTrackColor;
    }

    public final float h() {
        return DisabledInactiveTrackOpacity;
    }

    @NotNull
    public final n i() {
        return HandleColor;
    }

    public final float j() {
        return HandleHeight;
    }

    @NotNull
    public final m0 k() {
        return HandleShape;
    }

    public final float l() {
        return HandleWidth;
    }

    @NotNull
    public final n m() {
        return InactiveTrackColor;
    }

    public final float n() {
        return InactiveTrackHeight;
    }

    public final float o() {
        return StopIndicatorSize;
    }
}
