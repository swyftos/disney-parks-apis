package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bu\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u0012\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u001a\u0010\u0016\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\f\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u001a\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001b\u0010\rR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b!\u0010)R\u0017\u0010.\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b-\u0010\rR\u0017\u00100\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b#\u0010\rR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b'\u0010\bR\u0017\u0010>\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\rR\u0017\u0010@\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b,\u0010\rR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\b/\u0010\bR\u0017\u0010N\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bL\u0010\f\u001a\u0004\bM\u0010\rR\u0017\u0010Q\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bP\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bR\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010W\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bV\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010[\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bY\u0010(\u001a\u0004\bZ\u0010)R\u0017\u0010]\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b\\\u0010\f\u001a\u0004\b4\u0010\rR\u0017\u0010_\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b^\u0010\f\u001a\u0004\b7\u0010\rR\u0017\u0010a\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b`\u0010\f\u001a\u0004\b:\u0010\rR\u0017\u0010c\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bb\u0010(\u001a\u0004\b<\u0010)R\u0017\u0010e\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bd\u0010\f\u001a\u0004\b?\u0010\rR\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\bg\u0010\bR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bi\u0010\u0006\u001a\u0004\bj\u0010\bR\u0017\u0010n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bl\u0010\u0006\u001a\u0004\bm\u0010\bR\u0017\u0010p\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bo\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010u\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bs\u0010\f\u001a\u0004\bt\u0010\rR\u0017\u0010w\u001a\u00020+8\u0006¢\u0006\f\n\u0004\bv\u0010\f\u001a\u0004\bG\u0010\rR\u0017\u0010z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bx\u0010\u0006\u001a\u0004\by\u0010\bR\u0017\u0010}\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\b|\u0010\bR\u0018\u0010\u0080\u0001\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b~\u0010\u0006\u001a\u0004\b\u007f\u0010\bR\u001a\u0010\u0083\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010\u0006\u001a\u0005\b\u0082\u0001\u0010\bR\u0019\u0010\u0085\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0004\bJ\u0010\bR\u001a\u0010\u0088\u0001\u001a\u00020+8\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\f\u001a\u0005\b\u0087\u0001\u0010\rR\u001a\u0010\u008b\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR\u001a\u0010\u008e\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR\u001a\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR\u001a\u0010\u0094\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010\u0006\u001a\u0005\b\u0093\u0001\u0010\bR\u0019\u0010\u0096\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0005\b\u0095\u0001\u0010\u0006\u001a\u0004\bL\u0010\bR\u001a\u0010\u0099\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0006\u001a\u0005\b\u0098\u0001\u0010\bR\u001a\u0010\u009c\u0001\u001a\u00020+8\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\f\u001a\u0005\b\u009b\u0001\u0010\rR\u001a\u0010\u009f\u0001\u001a\u00020+8\u0006¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\f\u001a\u0005\b\u009e\u0001\u0010\r¨\u0006 \u0001"}, d2 = {"Lm1/u0;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "a", "()Lm1/n;", "DisabledSelectedHandleColor", "", "c", "F", "()F", "DisabledSelectedHandleOpacity", "d", "DisabledSelectedIconColor", "e", "DisabledSelectedIconOpacity", "f", "DisabledSelectedTrackColor", "g", "DisabledTrackOpacity", "h", "DisabledUnselectedHandleColor", "i", "DisabledUnselectedHandleOpacity", "j", "DisabledUnselectedIconColor", "k", "DisabledUnselectedIconOpacity", "l", "DisabledUnselectedTrackColor", "m", "DisabledUnselectedTrackOutlineColor", "n", "getFocusIndicatorColor", "FocusIndicatorColor", "Lm1/m0;", "o", "Lm1/m0;", "()Lm1/m0;", "HandleShape", "Lx3/h;", "p", "getPressedHandleHeight-D9Ej5fM", "PressedHandleHeight", "q", "PressedHandleWidth", "r", "getSelectedFocusHandleColor", "SelectedFocusHandleColor", "s", "getSelectedFocusIconColor", "SelectedFocusIconColor", "t", "getSelectedFocusTrackColor", "SelectedFocusTrackColor", "u", "SelectedHandleColor", "v", "getSelectedHandleHeight-D9Ej5fM", "SelectedHandleHeight", "w", "SelectedHandleWidth", "x", "getSelectedHoverHandleColor", "SelectedHoverHandleColor", "y", "getSelectedHoverIconColor", "SelectedHoverIconColor", "z", "getSelectedHoverTrackColor", "SelectedHoverTrackColor", "A", "SelectedIconColor", "B", "getSelectedIconSize-D9Ej5fM", "SelectedIconSize", "C", "getSelectedPressedHandleColor", "SelectedPressedHandleColor", "D", "getSelectedPressedIconColor", "SelectedPressedIconColor", "E", "getSelectedPressedTrackColor", "SelectedPressedTrackColor", "SelectedTrackColor", "G", "getStateLayerShape", "StateLayerShape", "H", "StateLayerSize", "I", "TrackHeight", "J", "TrackOutlineWidth", "K", "TrackShape", "L", "TrackWidth", "M", "getUnselectedFocusHandleColor", "UnselectedFocusHandleColor", "N", "getUnselectedFocusIconColor", "UnselectedFocusIconColor", "O", "getUnselectedFocusTrackColor", "UnselectedFocusTrackColor", "P", "UnselectedFocusTrackOutlineColor", "Q", "UnselectedHandleColor", "R", "getUnselectedHandleHeight-D9Ej5fM", "UnselectedHandleHeight", "S", "UnselectedHandleWidth", "T", "getUnselectedHoverHandleColor", "UnselectedHoverHandleColor", "U", "getUnselectedHoverIconColor", "UnselectedHoverIconColor", "V", "getUnselectedHoverTrackColor", "UnselectedHoverTrackColor", "W", "getUnselectedHoverTrackOutlineColor", "UnselectedHoverTrackOutlineColor", "X", "UnselectedIconColor", "Y", "getUnselectedIconSize-D9Ej5fM", "UnselectedIconSize", "Z", "getUnselectedPressedHandleColor", "UnselectedPressedHandleColor", "a0", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "b0", "getUnselectedPressedTrackColor", "UnselectedPressedTrackColor", "c0", "getUnselectedPressedTrackOutlineColor", "UnselectedPressedTrackOutlineColor", "d0", "UnselectedTrackColor", "e0", "getUnselectedTrackOutlineColor", "UnselectedTrackOutlineColor", "f0", "getIconHandleHeight-D9Ej5fM", "IconHandleHeight", "g0", "getIconHandleWidth-D9Ej5fM", "IconHandleWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitchTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchTokens.kt\nandroidx/compose/material3/tokens/SwitchTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,83:1\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n*S KotlinDebug\n*F\n+ 1 SwitchTokens.kt\nandroidx/compose/material3/tokens/SwitchTokens\n*L\n38#1:84\n39#1:85\n44#1:86\n45#1:87\n50#1:88\n56#1:89\n57#1:90\n58#1:91\n60#1:92\n66#1:93\n67#1:94\n73#1:95\n80#1:96\n81#1:97\n*E\n"})
public final class u0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float SelectedIconSize;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedHandleColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedTrackColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedTrackColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final m0 StateLayerShape;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final float StateLayerSize;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final float TrackHeight;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final float TrackOutlineWidth;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final m0 TrackShape;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final float TrackWidth;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusHandleColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusIconColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusTrackColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusTrackOutlineColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHandleColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final float UnselectedHandleHeight;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final float UnselectedHandleWidth;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverHandleColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverTrackColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverTrackOutlineColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedIconColor;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private static final float UnselectedIconSize;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedHandleColor;

    /* JADX INFO: renamed from: a0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedIconColor;

    /* JADX INFO: renamed from: b0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedTrackColor;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedTrackOutlineColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledSelectedIconColor;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedTrackColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledSelectedIconOpacity;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedTrackOutlineColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledSelectedTrackColor;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    private static final float IconHandleHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledTrackOpacity;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    private static final float IconHandleWidth;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledUnselectedHandleColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledUnselectedHandleOpacity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledUnselectedIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledUnselectedIconOpacity;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledUnselectedTrackColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledUnselectedTrackOutlineColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusIndicatorColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 HandleShape;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float PressedHandleHeight;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float PressedHandleWidth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusHandleColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusIconColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusTrackColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHandleColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedHandleHeight;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedHandleWidth;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverHandleColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverIconColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverTrackColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final u0 f18796a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledSelectedHandleColor = n.Surface;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledSelectedHandleOpacity = 1.0f;

    static {
        n nVar = n.OnSurface;
        DisabledSelectedIconColor = nVar;
        DisabledSelectedIconOpacity = 0.38f;
        DisabledSelectedTrackColor = nVar;
        DisabledTrackOpacity = 0.12f;
        DisabledUnselectedHandleColor = nVar;
        DisabledUnselectedHandleOpacity = 0.38f;
        n nVar2 = n.SurfaceContainerHighest;
        DisabledUnselectedIconColor = nVar2;
        DisabledUnselectedIconOpacity = 0.38f;
        DisabledUnselectedTrackColor = nVar2;
        DisabledUnselectedTrackOutlineColor = nVar;
        FocusIndicatorColor = n.Secondary;
        m0 m0Var = m0.CornerFull;
        HandleShape = m0Var;
        float f6 = (float) 28.0d;
        PressedHandleHeight = x3.h.h(f6);
        PressedHandleWidth = x3.h.h(f6);
        n nVar3 = n.PrimaryContainer;
        SelectedFocusHandleColor = nVar3;
        n nVar4 = n.OnPrimaryContainer;
        SelectedFocusIconColor = nVar4;
        n nVar5 = n.Primary;
        SelectedFocusTrackColor = nVar5;
        SelectedHandleColor = n.OnPrimary;
        float f7 = (float) 24.0d;
        SelectedHandleHeight = x3.h.h(f7);
        SelectedHandleWidth = x3.h.h(f7);
        SelectedHoverHandleColor = nVar3;
        SelectedHoverIconColor = nVar4;
        SelectedHoverTrackColor = nVar5;
        SelectedIconColor = nVar4;
        float f8 = (float) 16.0d;
        SelectedIconSize = x3.h.h(f8);
        SelectedPressedHandleColor = nVar3;
        SelectedPressedIconColor = nVar4;
        SelectedPressedTrackColor = nVar5;
        SelectedTrackColor = nVar5;
        StateLayerShape = m0Var;
        StateLayerSize = x3.h.h((float) 40.0d);
        TrackHeight = x3.h.h((float) 32.0d);
        TrackOutlineWidth = x3.h.h((float) 2.0d);
        TrackShape = m0Var;
        TrackWidth = x3.h.h((float) 52.0d);
        n nVar6 = n.OnSurfaceVariant;
        UnselectedFocusHandleColor = nVar6;
        UnselectedFocusIconColor = nVar2;
        UnselectedFocusTrackColor = nVar2;
        n nVar7 = n.Outline;
        UnselectedFocusTrackOutlineColor = nVar7;
        UnselectedHandleColor = nVar7;
        UnselectedHandleHeight = x3.h.h(f8);
        UnselectedHandleWidth = x3.h.h(f8);
        UnselectedHoverHandleColor = nVar6;
        UnselectedHoverIconColor = nVar2;
        UnselectedHoverTrackColor = nVar2;
        UnselectedHoverTrackOutlineColor = nVar7;
        UnselectedIconColor = nVar2;
        UnselectedIconSize = x3.h.h(f8);
        UnselectedPressedHandleColor = nVar6;
        UnselectedPressedIconColor = nVar2;
        UnselectedPressedTrackColor = nVar2;
        UnselectedPressedTrackOutlineColor = nVar7;
        UnselectedTrackColor = nVar2;
        UnselectedTrackOutlineColor = nVar7;
        IconHandleHeight = x3.h.h(f7);
        IconHandleWidth = x3.h.h(f7);
    }

    private u0() {
    }

    @NotNull
    public final n A() {
        return UnselectedIconColor;
    }

    @NotNull
    public final n B() {
        return UnselectedTrackColor;
    }

    @NotNull
    public final n a() {
        return DisabledSelectedHandleColor;
    }

    public final float b() {
        return DisabledSelectedHandleOpacity;
    }

    @NotNull
    public final n c() {
        return DisabledSelectedIconColor;
    }

    public final float d() {
        return DisabledSelectedIconOpacity;
    }

    @NotNull
    public final n e() {
        return DisabledSelectedTrackColor;
    }

    public final float f() {
        return DisabledTrackOpacity;
    }

    @NotNull
    public final n g() {
        return DisabledUnselectedHandleColor;
    }

    public final float h() {
        return DisabledUnselectedHandleOpacity;
    }

    @NotNull
    public final n i() {
        return DisabledUnselectedIconColor;
    }

    public final float j() {
        return DisabledUnselectedIconOpacity;
    }

    @NotNull
    public final n k() {
        return DisabledUnselectedTrackColor;
    }

    @NotNull
    public final n l() {
        return DisabledUnselectedTrackOutlineColor;
    }

    @NotNull
    public final m0 m() {
        return HandleShape;
    }

    public final float n() {
        return PressedHandleWidth;
    }

    @NotNull
    public final n o() {
        return SelectedHandleColor;
    }

    public final float p() {
        return SelectedHandleWidth;
    }

    @NotNull
    public final n q() {
        return SelectedIconColor;
    }

    @NotNull
    public final n r() {
        return SelectedTrackColor;
    }

    public final float s() {
        return StateLayerSize;
    }

    public final float t() {
        return TrackHeight;
    }

    public final float u() {
        return TrackOutlineWidth;
    }

    @NotNull
    public final m0 v() {
        return TrackShape;
    }

    public final float w() {
        return TrackWidth;
    }

    @NotNull
    public final n x() {
        return UnselectedFocusTrackOutlineColor;
    }

    @NotNull
    public final n y() {
        return UnselectedHandleColor;
    }

    public final float z() {
        return UnselectedHandleWidth;
    }
}
