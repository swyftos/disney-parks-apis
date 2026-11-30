package m1;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u001f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0015\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\u001c\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010 R\u0017\u0010#\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b)\u0010\u000eR\u0017\u0010-\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b,\u0010\u000eR\u0017\u00100\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b/\u0010\u000eR\u0017\u00103\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b2\u0010\u000eR\u0017\u00105\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b\"\u0010\u000eR\u0017\u00108\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b7\u0010\u000eR\u0017\u0010;\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b:\u0010\u000eR\u0017\u0010>\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\u000eR\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010G\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010\f\u001a\u0004\bF\u0010\u000eR\u0017\u0010J\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bH\u0010\f\u001a\u0004\bI\u0010\u000eR\u0017\u0010M\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010\f\u001a\u0004\bL\u0010\u000eR\u0017\u0010P\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bN\u0010\f\u001a\u0004\bO\u0010\u000eR\u0017\u0010R\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bQ\u0010\f\u001a\u0004\b$\u0010\u000eR\u0017\u0010U\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bS\u0010\f\u001a\u0004\bT\u0010\u000eR\u0017\u0010X\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bV\u0010\f\u001a\u0004\bW\u0010\u000eR\u0017\u0010[\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bY\u0010\f\u001a\u0004\bZ\u0010\u000eR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\\\u0010\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006^"}, d2 = {"Lm1/e0;", "", "<init>", "()V", "Lx3/h;", "b", "F", "a", "()F", "ContainerHeight", "Lm1/n;", "c", "Lm1/n;", "getDisabledIconColor", "()Lm1/n;", "DisabledIconColor", "", "d", "getDisabledIconOpacity", "DisabledIconOpacity", "e", "DisabledLabelTextColor", "f", "DisabledLabelTextOpacity", "g", "getDisabledOutlineColor", "DisabledOutlineColor", "h", "DisabledOutlineOpacity", "Lm1/a1;", "i", "Lm1/a1;", "()Lm1/a1;", "LabelTextFont", "j", "OutlineColor", "k", "OutlineWidth", "l", "SelectedContainerColor", "m", "getSelectedFocusIconColor", "SelectedFocusIconColor", "n", "getSelectedFocusLabelTextColor", "SelectedFocusLabelTextColor", "o", "getSelectedHoverIconColor", "SelectedHoverIconColor", "p", "getSelectedHoverLabelTextColor", "SelectedHoverLabelTextColor", "q", "SelectedLabelTextColor", "r", "getSelectedPressedIconColor", "SelectedPressedIconColor", "s", "getSelectedPressedLabelTextColor", "SelectedPressedLabelTextColor", "t", "getSelectedIconColor", "SelectedIconColor", "Lm1/m0;", "u", "Lm1/m0;", "getShape", "()Lm1/m0;", "Shape", "v", "getUnselectedFocusIconColor", "UnselectedFocusIconColor", "w", "getUnselectedFocusLabelTextColor", "UnselectedFocusLabelTextColor", "x", "getUnselectedHoverIconColor", "UnselectedHoverIconColor", "y", "getUnselectedHoverLabelTextColor", "UnselectedHoverLabelTextColor", "z", "UnselectedLabelTextColor", "A", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "B", "getUnselectedPressedLabelTextColor", "UnselectedPressedLabelTextColor", "C", "getUnselectedIconColor", "UnselectedIconColor", "D", "IconSize", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedSegmentedButtonTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedSegmentedButtonTokens.kt\nandroidx/compose/material3/tokens/OutlinedSegmentedButtonTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,55:1\n118#2:56\n118#2:57\n118#2:58\n*S KotlinDebug\n*F\n+ 1 OutlinedSegmentedButtonTokens.kt\nandroidx/compose/material3/tokens/OutlinedSegmentedButtonTokens\n*L\n25#1:56\n34#1:57\n53#1:58\n*E\n"})
public final class e0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedIconColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedIconColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e0 f18254a = new e0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ContainerHeight = x3.h.h((float) 40.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledIconColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledIconOpacity;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledLabelTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledLabelTextOpacity;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n DisabledOutlineColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledOutlineOpacity;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final a1 LabelTextFont;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n OutlineColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final float OutlineWidth;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedContainerColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusIconColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusLabelTextColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverIconColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoverLabelTextColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedLabelTextColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedPressedIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedIconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final m0 Shape;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusLabelTextColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverIconColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedHoverLabelTextColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n UnselectedLabelTextColor;

    static {
        n nVar = n.OnSurface;
        DisabledIconColor = nVar;
        DisabledIconOpacity = 0.38f;
        DisabledLabelTextColor = nVar;
        DisabledLabelTextOpacity = 0.38f;
        DisabledOutlineColor = nVar;
        DisabledOutlineOpacity = 0.12f;
        LabelTextFont = a1.LabelLarge;
        OutlineColor = n.Outline;
        OutlineWidth = x3.h.h((float) 1.0d);
        SelectedContainerColor = n.SecondaryContainer;
        n nVar2 = n.OnSecondaryContainer;
        SelectedFocusIconColor = nVar2;
        SelectedFocusLabelTextColor = nVar2;
        SelectedHoverIconColor = nVar2;
        SelectedHoverLabelTextColor = nVar2;
        SelectedLabelTextColor = nVar2;
        SelectedPressedIconColor = nVar2;
        SelectedPressedLabelTextColor = nVar2;
        SelectedIconColor = nVar2;
        Shape = m0.CornerFull;
        UnselectedFocusIconColor = nVar;
        UnselectedFocusLabelTextColor = nVar;
        UnselectedHoverIconColor = nVar;
        UnselectedHoverLabelTextColor = nVar;
        UnselectedLabelTextColor = nVar;
        UnselectedPressedIconColor = nVar;
        UnselectedPressedLabelTextColor = nVar;
        UnselectedIconColor = nVar;
        IconSize = x3.h.h((float) 18.0d);
    }

    private e0() {
    }

    public final float a() {
        return ContainerHeight;
    }

    @NotNull
    public final n b() {
        return DisabledLabelTextColor;
    }

    public final float c() {
        return DisabledLabelTextOpacity;
    }

    public final float d() {
        return DisabledOutlineOpacity;
    }

    public final float e() {
        return IconSize;
    }

    @NotNull
    public final a1 f() {
        return LabelTextFont;
    }

    @NotNull
    public final n g() {
        return OutlineColor;
    }

    public final float h() {
        return OutlineWidth;
    }

    @NotNull
    public final n i() {
        return SelectedContainerColor;
    }

    @NotNull
    public final n j() {
        return SelectedLabelTextColor;
    }

    @NotNull
    public final n k() {
        return UnselectedLabelTextColor;
    }
}
