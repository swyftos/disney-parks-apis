package j1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.RoundedCornerShape;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u001b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0015\u0010\rR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00100\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\rR\u0017\u00103\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\rR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b;\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010B\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\bA\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010J\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bI\u0010\bR\u0017\u0010M\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\u0006\u001a\u0004\bL\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010S\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bT\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010[\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\b\u0017\u0010Z¨\u0006\\"}, d2 = {"Lj1/h0;", "", "<init>", "()V", "Lj1/n;", "b", "Lj1/n;", "a", "()Lj1/n;", "ActiveIndicatorColor", "Lu3/h;", "c", "F", "()F", "ActiveIndicatorHeight", "Ln0/g;", "d", "Ln0/g;", "getActiveIndicatorShape", "()Ln0/g;", "ActiveIndicatorShape", "e", "ContainerColor", "f", "getContainerElevation-D9Ej5fM", "ContainerElevation", "g", "ContainerHeight", "Lj1/m0;", "h", "Lj1/m0;", "getContainerShape", "()Lj1/m0;", "ContainerShape", "i", "getActiveFocusIconColor", "ActiveFocusIconColor", "j", "getActiveHoverIconColor", "ActiveHoverIconColor", "k", "getActiveIconColor", "ActiveIconColor", "l", "getActivePressedIconColor", "ActivePressedIconColor", "m", "getIconAndLabelTextContainerHeight-D9Ej5fM", "IconAndLabelTextContainerHeight", "n", "getIconSize-D9Ej5fM", "IconSize", "o", "getInactiveFocusIconColor", "InactiveFocusIconColor", "p", "getInactiveHoverIconColor", "InactiveHoverIconColor", "q", "getInactiveIconColor", "InactiveIconColor", "r", "getInactivePressedIconColor", "InactivePressedIconColor", "s", "getActiveFocusLabelTextColor", "ActiveFocusLabelTextColor", "t", "getActiveHoverLabelTextColor", "ActiveHoverLabelTextColor", "u", "ActiveLabelTextColor", "v", "getActivePressedLabelTextColor", "ActivePressedLabelTextColor", "w", "getInactiveFocusLabelTextColor", "InactiveFocusLabelTextColor", "x", "getInactiveHoverLabelTextColor", "InactiveHoverLabelTextColor", "y", "getInactiveLabelTextColor", "InactiveLabelTextColor", "z", "getInactivePressedLabelTextColor", "InactivePressedLabelTextColor", "Lj1/y0;", "A", "Lj1/y0;", "()Lj1/y0;", "LabelTextFont", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrimaryNavigationTabTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimaryNavigationTabTokens.kt\nandroidx/compose/material3/tokens/PrimaryNavigationTabTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,53:1\n118#2:54\n118#2:55\n118#2:56\n118#2:57\n118#2:58\n*S KotlinDebug\n*F\n+ 1 PrimaryNavigationTabTokens.kt\nandroidx/compose/material3/tokens/PrimaryNavigationTabTokens\n*L\n27#1:54\n28#1:55\n31#1:56\n37#1:57\n38#1:58\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final y0 LabelTextFont;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f17788a = new h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveIndicatorColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ActiveIndicatorHeight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final RoundedCornerShape ActiveIndicatorShape;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final n ContainerColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerElevation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final m0 ContainerShape;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveFocusIconColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveHoverIconColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final n ActivePressedIconColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final float IconAndLabelTextContainerHeight;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveFocusIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveHoverIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final n InactivePressedIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveFocusLabelTextColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveHoverLabelTextColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final n ActiveLabelTextColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final n ActivePressedLabelTextColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveFocusLabelTextColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveHoverLabelTextColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final n InactiveLabelTextColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final n InactivePressedLabelTextColor;

    static {
        n nVar = n.Primary;
        ActiveIndicatorColor = nVar;
        float f6 = (float) 3.0d;
        ActiveIndicatorHeight = u3.h.h(f6);
        ActiveIndicatorShape = n0.h.d(u3.h.h(f6));
        ContainerColor = n.Surface;
        ContainerElevation = t.f18131a.a();
        ContainerHeight = u3.h.h((float) 48.0d);
        ContainerShape = m0.CornerNone;
        ActiveFocusIconColor = nVar;
        ActiveHoverIconColor = nVar;
        ActiveIconColor = nVar;
        ActivePressedIconColor = nVar;
        IconAndLabelTextContainerHeight = u3.h.h((float) 64.0d);
        IconSize = u3.h.h((float) 24.0d);
        n nVar2 = n.OnSurface;
        InactiveFocusIconColor = nVar2;
        InactiveHoverIconColor = nVar2;
        n nVar3 = n.OnSurfaceVariant;
        InactiveIconColor = nVar3;
        InactivePressedIconColor = nVar2;
        ActiveFocusLabelTextColor = nVar;
        ActiveHoverLabelTextColor = nVar;
        ActiveLabelTextColor = nVar;
        ActivePressedLabelTextColor = nVar;
        InactiveFocusLabelTextColor = nVar2;
        InactiveHoverLabelTextColor = nVar2;
        InactiveLabelTextColor = nVar3;
        InactivePressedLabelTextColor = nVar2;
        LabelTextFont = y0.TitleSmall;
    }

    private h0() {
    }

    public final n a() {
        return ActiveIndicatorColor;
    }

    public final float b() {
        return ActiveIndicatorHeight;
    }

    public final n c() {
        return ActiveLabelTextColor;
    }

    public final n d() {
        return ContainerColor;
    }

    public final float e() {
        return ContainerHeight;
    }

    public final y0 f() {
        return LabelTextFont;
    }
}
