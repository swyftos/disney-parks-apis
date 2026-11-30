package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\bz\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u0017\u0010!\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u001a\u0010%\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b$\u0010\u000eR\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\bR\u001a\u0010+\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b*\u0010\u000eR\u0017\u0010.\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\bR\u001a\u00101\u001a\u00020\"8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b0\u0010\u000eR\u0017\u00104\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b3\u0010\u000eR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010:\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\bR\u0017\u0010=\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b<\u0010\u000eR\u0017\u0010@\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010F\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bE\u0010\bR\u0017\u0010I\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\bH\u0010\u000eR\u0017\u0010L\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010\u000eR\u0017\u0010O\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\bN\u0010\bR\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bP\u0010\u0006\u001a\u0004\bQ\u0010\bR\u0017\u0010U\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bT\u0010\bR\u0017\u0010X\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bV\u0010\f\u001a\u0004\bW\u0010\u000eR\u0017\u0010[\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bY\u0010\f\u001a\u0004\bZ\u0010\u000eR\u0017\u0010^\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\\\u0010\u0015\u001a\u0004\b]\u0010\u0017R\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\bc\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\be\u0010\u0006\u001a\u0004\bf\u0010\bR\u0017\u0010i\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\bh\u0010\u0017R\u0017\u0010l\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bj\u0010\u0015\u001a\u0004\bk\u0010\u0017R\u0017\u0010o\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bm\u0010\u0006\u001a\u0004\bn\u0010\bR\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bp\u0010\u0006\u001a\u0004\bq\u0010\bR\u0017\u0010u\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bs\u0010\u0006\u001a\u0004\bt\u0010\bR\u0017\u0010x\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bv\u0010\u0006\u001a\u0004\bw\u0010\bR\u0017\u0010{\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\by\u0010\u0006\u001a\u0004\bz\u0010\bR\u0017\u0010~\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b|\u0010\u0006\u001a\u0004\b}\u0010\bR\u0019\u0010\u0081\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0004\b\u007f\u0010\u0006\u001a\u0005\b\u0080\u0001\u0010\bR\u0019\u0010\u0083\u0001\u001a\u00020\n8\u0006¢\u0006\r\n\u0005\b\u0082\u0001\u0010\f\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010\u0006\u001a\u0005\b\u0085\u0001\u0010\bR\u001a\u0010\u0089\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\u0006\u001a\u0005\b\u0088\u0001\u0010\bR\u001a\u0010\u008c\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010\u0006\u001a\u0005\b\u008b\u0001\u0010\bR\u001a\u0010\u008f\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0006\u001a\u0005\b\u008e\u0001\u0010\bR\u001a\u0010\u0092\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010\u0006\u001a\u0005\b\u0091\u0001\u0010\bR\u001a\u0010\u0095\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\u0006\u001a\u0005\b\u0094\u0001\u0010\bR\u001a\u0010\u0098\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u0006\u001a\u0005\b\u0097\u0001\u0010\bR\u001a\u0010\u009b\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u0006\u001a\u0005\b\u009a\u0001\u0010\b¨\u0006\u009c\u0001"}, d2 = {"Lm1/h;", "", "<init>", "()V", "Lm1/n;", "b", "Lm1/n;", "getContainerColor", "()Lm1/n;", "ContainerColor", "Lx3/h;", "c", "F", "getContainerElevation-D9Ej5fM", "()F", "ContainerElevation", "d", "getContainerHeight-D9Ej5fM", "ContainerHeight", "Lm1/m0;", "e", "Lm1/m0;", "getContainerShapeRound", "()Lm1/m0;", "ContainerShapeRound", "f", "getContainerShapeSquare", "ContainerShapeSquare", "g", "getDisabledContainerColor", "DisabledContainerColor", "h", "getDisabledContainerElevation-D9Ej5fM", "DisabledContainerElevation", "", "i", "getDisabledContainerOpacity", "DisabledContainerOpacity", "j", "getDisabledIconColor", "DisabledIconColor", "k", "getDisabledIconOpacity", "DisabledIconOpacity", "l", "getDisabledLabelTextColor", "DisabledLabelTextColor", "m", "getDisabledLabelTextOpacity", "DisabledLabelTextOpacity", "n", "getFocusedContainerElevation-D9Ej5fM", "FocusedContainerElevation", "o", "getFocusedIconColor", "FocusedIconColor", "p", "getFocusedLabelTextColor", "FocusedLabelTextColor", "q", "getHoveredContainerElevation-D9Ej5fM", "HoveredContainerElevation", "r", "getHoveredIconColor", "HoveredIconColor", "s", "getHoveredLabelTextColor", "HoveredLabelTextColor", "t", "getIconColor", "IconColor", "u", "getIconLabelSpace-D9Ej5fM", "IconLabelSpace", "v", "getIconSize-D9Ej5fM", "IconSize", "w", "getLabelTextColor", "LabelTextColor", "x", "getLabelTextSelectedColor", "LabelTextSelectedColor", "y", "getLabelTextUnselectedColor", "LabelTextUnselectedColor", "z", "a", "LeadingSpace", "A", "getPressedContainerElevation-D9Ej5fM", "PressedContainerElevation", "B", "getPressedContainerShape", "PressedContainerShape", "C", "getPressedIconColor", "PressedIconColor", "D", "getPressedLabelTextColor", "PressedLabelTextColor", "E", "getSelectedContainerColor", "SelectedContainerColor", "getSelectedContainerShapeRound", "SelectedContainerShapeRound", "G", "getSelectedContainerShapeSquare", "SelectedContainerShapeSquare", "H", "getSelectedFocusedIconColor", "SelectedFocusedIconColor", "I", "getSelectedFocusedLabelTextColor", "SelectedFocusedLabelTextColor", "J", "getSelectedHoveredIconColor", "SelectedHoveredIconColor", "K", "getSelectedHoveredLabelTextColor", "SelectedHoveredLabelTextColor", "L", "getSelectedIconColor", "SelectedIconColor", "M", "getSelectedPressedIconColor", "SelectedPressedIconColor", "N", "getSelectedPressedLabelTextColor", "SelectedPressedLabelTextColor", "O", "TrailingSpace", "P", "getUnselectedContainerColor", "UnselectedContainerColor", "Q", "getUnselectedFocusedIconColor", "UnselectedFocusedIconColor", "R", "getUnselectedFocusedLabelTextColor", "UnselectedFocusedLabelTextColor", "S", "getUnselectedHoveredIconColor", "UnselectedHoveredIconColor", "T", "getUnselectedHoveredLabelTextColor", "UnselectedHoveredLabelTextColor", "U", "getUnselectedIconColor", "UnselectedIconColor", "V", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "W", "getUnselectedPressedLabelTextColor", "UnselectedPressedLabelTextColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaselineButtonTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaselineButtonTokens.kt\nandroidx/compose/material3/tokens/BaselineButtonTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,73:1\n118#2:74\n118#2:75\n118#2:76\n118#2:77\n118#2:78\n*S KotlinDebug\n*F\n+ 1 BaselineButtonTokens.kt\nandroidx/compose/material3/tokens/BaselineButtonTokens\n*L\n26#1:74\n43#1:75\n44#1:76\n48#1:77\n63#1:78\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final float PressedContainerElevation;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final m0 PressedContainerShape;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n PressedIconColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n PressedLabelTextColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedContainerColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final m0 SelectedContainerShapeRound;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final m0 SelectedContainerShapeSquare;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedFocusedIconColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedFocusedLabelTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedHoveredIconColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedHoveredLabelTextColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedIconColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedIconColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final float TrailingSpace;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedContainerColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusedIconColor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusedLabelTextColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoveredIconColor;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoveredLabelTextColor;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedIconColor;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedIconColor;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f18389a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n ContainerColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShapeRound;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 ContainerShapeSquare;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledContainerElevation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledContainerOpacity;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledIconOpacity;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLabelTextColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledLabelTextOpacity;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float FocusedContainerElevation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusedIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusedLabelTextColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final float HoveredContainerElevation;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoveredIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoveredLabelTextColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n IconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final float IconLabelSpace;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LabelTextColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LabelTextSelectedColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LabelTextUnselectedColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final float LeadingSpace;

    static {
        n nVar = n.Primary;
        ContainerColor = nVar;
        t tVar = t.f18750a;
        ContainerElevation = tVar.a();
        ContainerHeight = x3.h.h((float) 40.0d);
        m0 m0Var = m0.CornerFull;
        ContainerShapeRound = m0Var;
        m0 m0Var2 = m0.CornerMedium;
        ContainerShapeSquare = m0Var2;
        DisabledContainerColor = n.OnSurface;
        DisabledContainerElevation = tVar.a();
        DisabledContainerOpacity = 0.1f;
        n nVar2 = n.OnSurfaceVariant;
        DisabledIconColor = nVar2;
        DisabledIconOpacity = 0.38f;
        DisabledLabelTextColor = nVar2;
        DisabledLabelTextOpacity = 0.38f;
        FocusedContainerElevation = tVar.a();
        n nVar3 = n.OnPrimary;
        FocusedIconColor = nVar3;
        FocusedLabelTextColor = nVar3;
        HoveredContainerElevation = tVar.b();
        HoveredIconColor = nVar3;
        HoveredLabelTextColor = nVar3;
        IconColor = nVar3;
        IconLabelSpace = x3.h.h((float) 8.0d);
        IconSize = x3.h.h((float) 20.0d);
        LabelTextColor = nVar3;
        LabelTextSelectedColor = nVar3;
        LabelTextUnselectedColor = nVar2;
        float f6 = (float) 24.0d;
        LeadingSpace = x3.h.h(f6);
        PressedContainerElevation = tVar.a();
        PressedContainerShape = m0.CornerSmall;
        PressedIconColor = nVar3;
        PressedLabelTextColor = nVar3;
        SelectedContainerColor = nVar;
        SelectedContainerShapeRound = m0Var;
        SelectedContainerShapeSquare = m0Var2;
        SelectedFocusedIconColor = nVar3;
        SelectedFocusedLabelTextColor = nVar3;
        SelectedHoveredIconColor = nVar3;
        SelectedHoveredLabelTextColor = nVar3;
        SelectedIconColor = nVar3;
        SelectedPressedIconColor = nVar3;
        SelectedPressedLabelTextColor = nVar3;
        TrailingSpace = x3.h.h(f6);
        UnselectedContainerColor = n.SurfaceContainer;
        UnselectedFocusedIconColor = nVar2;
        UnselectedFocusedLabelTextColor = nVar2;
        UnselectedHoveredIconColor = nVar2;
        UnselectedHoveredLabelTextColor = nVar2;
        UnselectedIconColor = nVar2;
        UnselectedPressedIconColor = nVar2;
        UnselectedPressedLabelTextColor = nVar2;
    }

    private h() {
    }

    public final float a() {
        return LeadingSpace;
    }

    public final float b() {
        return TrailingSpace;
    }
}
