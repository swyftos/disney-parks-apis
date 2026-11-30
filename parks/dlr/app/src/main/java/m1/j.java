package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.RoundedCornerShape;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0018\u0002\n\u0002\b8\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001d\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0005\u0010\u001aR\u0017\u0010 \u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001f\u0010\bR\u0017\u0010#\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u0017\u0010&\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u0017\u0010)\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010\u001aR\u0017\u0010,\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00102\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b1\u0010\u001aR\u0017\u00105\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b3\u0010\u0018\u001a\u0004\b4\u0010\u001aR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010;\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010\u001aR\u0017\u0010>\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010\u001aR\u0017\u0010A\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b?\u0010\u0018\u001a\u0004\b@\u0010\u001aR\u0017\u0010D\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\bC\u0010\bR\u0017\u0010G\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bE\u0010\u0018\u001a\u0004\bF\u0010\u001aR\u0017\u0010J\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bH\u0010\u0018\u001a\u0004\bI\u0010\u001aR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bN\u0010\u0018\u001a\u0004\bO\u0010\u001aR\u0017\u0010S\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010\u0018\u001a\u0004\bR\u0010\u001aR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010X\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bW\u0010\u0018\u001a\u0004\b\u000b\u0010\u001aR\u0017\u0010[\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bZ\u0010\bR\u0017\u0010^\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010\u0018\u001a\u0004\b]\u0010\u001aR\u0017\u0010a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b_\u0010\u0018\u001a\u0004\b`\u0010\u001aR\u0017\u0010d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010i\u001a\u00020e8\u0006¢\u0006\f\n\u0004\b\u0006\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010k\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010m\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bl\u0010\u0018\u001a\u0004\b\u0013\u0010\u001aR\u0017\u0010p\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bn\u0010\u0006\u001a\u0004\bo\u0010\bR\u0017\u0010s\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bq\u0010\u0018\u001a\u0004\br\u0010\u001aR\u0017\u0010v\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bt\u0010\u0006\u001a\u0004\bu\u0010\bR\u0017\u0010y\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bw\u0010\u0018\u001a\u0004\bx\u0010\u001aR\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bz\u0010\u0006\u001a\u0004\b{\u0010\bR\u0017\u0010\u007f\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b}\u0010\u0018\u001a\u0004\b~\u0010\u001aR\u001a\u0010\u0082\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010\u0018\u001a\u0005\b\u0081\u0001\u0010\u001aR\u001a\u0010\u0085\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0006\u001a\u0005\b\u0084\u0001\u0010\bR\u001a\u0010\u0088\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010\u0018\u001a\u0005\b\u0087\u0001\u0010\u001aR\u001a\u0010\u008b\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\u0006\u001a\u0005\b\u008a\u0001\u0010\bR\u001a\u0010\u008e\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010\u0018\u001a\u0005\b\u008d\u0001\u0010\u001aR\u001a\u0010\u0091\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u0090\u0001\u0010\bR\u0019\u0010\u0093\u0001\u001a\u00020\u00168\u0006¢\u0006\r\n\u0005\b\u0092\u0001\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001a\u0010\u0096\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010\u0006\u001a\u0005\b\u0095\u0001\u0010\bR\u001a\u0010\u0099\u0001\u001a\u00020\u00168\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0018\u001a\u0005\b\u0098\u0001\u0010\u001aR\u001a\u0010\u009c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u009a\u0001\u0010\u0006\u001a\u0005\b\u009b\u0001\u0010\b¨\u0006\u009d\u0001"}, d2 = {"Lm1/j;", "", "<init>", "()V", "Lx3/h;", "b", "F", "getContainerHeight-D9Ej5fM", "()F", "ContainerHeight", "Lo0/g;", "c", "Lo0/g;", "getContainerShape", "()Lo0/g;", "ContainerShape", "d", "getContainerWidth-D9Ej5fM", "ContainerWidth", "e", "getIconSize-D9Ej5fM", "IconSize", "Lm1/n;", "f", "Lm1/n;", "a", "()Lm1/n;", "SelectedContainerColor", "g", "SelectedDisabledContainerColor", "h", "getSelectedDisabledContainerOutlineWidth-D9Ej5fM", "SelectedDisabledContainerOutlineWidth", "i", "getSelectedDisabledIconColor", "SelectedDisabledIconColor", "j", "getSelectedErrorContainerColor", "SelectedErrorContainerColor", "k", "getSelectedErrorFocusContainerColor", "SelectedErrorFocusContainerColor", "l", "getSelectedErrorFocusIconColor", "SelectedErrorFocusIconColor", "m", "getSelectedErrorFocusOutlineWidth-D9Ej5fM", "SelectedErrorFocusOutlineWidth", "n", "getSelectedErrorHoverContainerColor", "SelectedErrorHoverContainerColor", "o", "getSelectedErrorHoverIconColor", "SelectedErrorHoverIconColor", "p", "getSelectedErrorHoverOutlineWidth-D9Ej5fM", "SelectedErrorHoverOutlineWidth", "q", "getSelectedErrorIconColor", "SelectedErrorIconColor", "r", "getSelectedErrorPressedContainerColor", "SelectedErrorPressedContainerColor", "s", "getSelectedErrorPressedIconColor", "SelectedErrorPressedIconColor", "t", "getSelectedErrorPressedOutlineWidth-D9Ej5fM", "SelectedErrorPressedOutlineWidth", "u", "getSelectedFocusContainerColor", "SelectedFocusContainerColor", "v", "getSelectedFocusIconColor", "SelectedFocusIconColor", "w", "getSelectedFocusOutlineWidth-D9Ej5fM", "SelectedFocusOutlineWidth", "x", "getSelectedHoverContainerColor", "SelectedHoverContainerColor", "y", "getSelectedHoverIconColor", "SelectedHoverIconColor", "z", "getSelectedHoverOutlineWidth-D9Ej5fM", "SelectedHoverOutlineWidth", "A", "SelectedIconColor", "B", "getSelectedOutlineWidth-D9Ej5fM", "SelectedOutlineWidth", "C", "getSelectedPressedContainerColor", "SelectedPressedContainerColor", "D", "getSelectedPressedIconColor", "SelectedPressedIconColor", "E", "getSelectedPressedOutlineWidth-D9Ej5fM", "SelectedPressedOutlineWidth", "Lm1/m0;", "Lm1/m0;", "getStateLayerShape", "()Lm1/m0;", "StateLayerShape", "G", "StateLayerSize", "H", "UnselectedDisabledOutlineColor", "I", "getUnselectedDisabledOutlineWidth-D9Ej5fM", "UnselectedDisabledOutlineWidth", "J", "getUnselectedErrorFocusOutlineColor", "UnselectedErrorFocusOutlineColor", "K", "getUnselectedErrorFocusOutlineWidth-D9Ej5fM", "UnselectedErrorFocusOutlineWidth", "L", "getUnselectedErrorHoverOutlineColor", "UnselectedErrorHoverOutlineColor", "M", "getUnselectedErrorHoverOutlineWidth-D9Ej5fM", "UnselectedErrorHoverOutlineWidth", "N", "getUnselectedErrorOutlineColor", "UnselectedErrorOutlineColor", "O", "getUnselectedErrorPressedOutlineColor", "UnselectedErrorPressedOutlineColor", "P", "getUnselectedErrorPressedOutlineWidth-D9Ej5fM", "UnselectedErrorPressedOutlineWidth", "Q", "getUnselectedFocusOutlineColor", "UnselectedFocusOutlineColor", "R", "getUnselectedFocusOutlineWidth-D9Ej5fM", "UnselectedFocusOutlineWidth", "S", "getUnselectedHoverOutlineColor", "UnselectedHoverOutlineColor", "T", "getUnselectedHoverOutlineWidth-D9Ej5fM", "UnselectedHoverOutlineWidth", "U", "UnselectedOutlineColor", "V", "getUnselectedOutlineWidth-D9Ej5fM", "UnselectedOutlineWidth", "W", "getUnselectedPressedOutlineColor", "UnselectedPressedOutlineColor", "X", "getUnselectedPressedOutlineWidth-D9Ej5fM", "UnselectedPressedOutlineWidth", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckboxTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckboxTokens.kt\nandroidx/compose/material3/tokens/CheckboxTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,77:1\n118#2:78\n118#2:79\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n118#2:98\n*S KotlinDebug\n*F\n+ 1 CheckboxTokens.kt\nandroidx/compose/material3/tokens/CheckboxTokens\n*L\n25#1:78\n26#1:79\n27#1:80\n28#1:81\n32#1:82\n37#1:83\n40#1:84\n44#1:85\n47#1:86\n50#1:87\n52#1:88\n55#1:89\n57#1:90\n60#1:91\n62#1:92\n64#1:93\n67#1:94\n69#1:95\n71#1:96\n73#1:97\n75#1:98\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final float SelectedOutlineWidth;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedContainerColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedIconColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final float SelectedPressedOutlineWidth;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final m0 StateLayerShape;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final float StateLayerSize;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedDisabledOutlineColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final float UnselectedDisabledOutlineWidth;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedErrorFocusOutlineColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final float UnselectedErrorFocusOutlineWidth;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedErrorHoverOutlineColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final float UnselectedErrorHoverOutlineWidth;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedErrorOutlineColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedErrorPressedOutlineColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final float UnselectedErrorPressedOutlineWidth;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusOutlineColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final float UnselectedFocusOutlineWidth;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverOutlineColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final float UnselectedHoverOutlineWidth;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedOutlineColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final float UnselectedOutlineWidth;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedOutlineColor;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private static final float UnselectedPressedOutlineWidth;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f18439a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape ContainerShape;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedContainerColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedDisabledContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedDisabledContainerOutlineWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedDisabledIconColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorContainerColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorFocusContainerColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorFocusIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedErrorFocusOutlineWidth;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorHoverContainerColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorHoverIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedErrorHoverOutlineWidth;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorPressedContainerColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedErrorPressedIconColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedErrorPressedOutlineWidth;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusContainerColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedFocusOutlineWidth;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverContainerColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverIconColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float SelectedHoverOutlineWidth;

    static {
        float f6 = (float) 18.0d;
        ContainerHeight = x3.h.h(f6);
        float f7 = (float) 2.0d;
        ContainerShape = o0.h.d(x3.h.h(f7));
        ContainerWidth = x3.h.h(f6);
        IconSize = x3.h.h(f6);
        n nVar = n.Primary;
        SelectedContainerColor = nVar;
        n nVar2 = n.OnSurface;
        SelectedDisabledContainerColor = nVar2;
        float f8 = (float) 0.0d;
        SelectedDisabledContainerOutlineWidth = x3.h.h(f8);
        SelectedDisabledIconColor = n.Surface;
        n nVar3 = n.Error;
        SelectedErrorContainerColor = nVar3;
        SelectedErrorFocusContainerColor = nVar3;
        n nVar4 = n.OnError;
        SelectedErrorFocusIconColor = nVar4;
        SelectedErrorFocusOutlineWidth = x3.h.h(f8);
        SelectedErrorHoverContainerColor = nVar3;
        SelectedErrorHoverIconColor = nVar4;
        SelectedErrorHoverOutlineWidth = x3.h.h(f8);
        SelectedErrorIconColor = nVar4;
        SelectedErrorPressedContainerColor = nVar3;
        SelectedErrorPressedIconColor = nVar4;
        SelectedErrorPressedOutlineWidth = x3.h.h(f8);
        SelectedFocusContainerColor = nVar;
        n nVar5 = n.OnPrimary;
        SelectedFocusIconColor = nVar5;
        SelectedFocusOutlineWidth = x3.h.h(f8);
        SelectedHoverContainerColor = nVar;
        SelectedHoverIconColor = nVar5;
        SelectedHoverOutlineWidth = x3.h.h(f8);
        SelectedIconColor = nVar5;
        SelectedOutlineWidth = x3.h.h(f8);
        SelectedPressedContainerColor = nVar;
        SelectedPressedIconColor = nVar5;
        SelectedPressedOutlineWidth = x3.h.h(f8);
        StateLayerShape = m0.CornerFull;
        StateLayerSize = x3.h.h((float) 40.0d);
        UnselectedDisabledOutlineColor = nVar2;
        UnselectedDisabledOutlineWidth = x3.h.h(f7);
        UnselectedErrorFocusOutlineColor = nVar3;
        UnselectedErrorFocusOutlineWidth = x3.h.h(f7);
        UnselectedErrorHoverOutlineColor = nVar3;
        UnselectedErrorHoverOutlineWidth = x3.h.h(f7);
        UnselectedErrorOutlineColor = nVar3;
        UnselectedErrorPressedOutlineColor = nVar3;
        UnselectedErrorPressedOutlineWidth = x3.h.h(f7);
        UnselectedFocusOutlineColor = nVar2;
        UnselectedFocusOutlineWidth = x3.h.h(f7);
        UnselectedHoverOutlineColor = nVar2;
        UnselectedHoverOutlineWidth = x3.h.h(f7);
        UnselectedOutlineColor = n.OnSurfaceVariant;
        UnselectedOutlineWidth = x3.h.h(f7);
        UnselectedPressedOutlineColor = nVar2;
        UnselectedPressedOutlineWidth = x3.h.h(f7);
    }

    private j() {
    }

    @NotNull
    public final n a() {
        return SelectedContainerColor;
    }

    @NotNull
    public final n b() {
        return SelectedDisabledContainerColor;
    }

    @NotNull
    public final n c() {
        return SelectedIconColor;
    }

    public final float d() {
        return StateLayerSize;
    }

    @NotNull
    public final n e() {
        return UnselectedDisabledOutlineColor;
    }

    @NotNull
    public final n f() {
        return UnselectedOutlineColor;
    }
}
