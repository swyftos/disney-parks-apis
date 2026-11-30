package m1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bs\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0005\u0010\u000eR\u001a\u0010\u0016\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u0019\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u001c\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u001f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\"\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b!\u0010\u000eR\u0017\u0010%\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010\f\u001a\u0004\b$\u0010\u000eR\u0017\u0010(\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b'\u0010\u000eR\u0017\u0010+\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010\f\u001a\u0004\b*\u0010\u000eR\u0017\u0010.\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b-\u0010\u000eR\u0017\u00100\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u0017\u00102\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b\u0013\u0010\u000eR\u0017\u00105\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b4\u0010\u000eR\u0017\u00108\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b7\u0010\u000eR\u0017\u0010;\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b:\u0010\u000eR\u0017\u0010>\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\u000eR\u0017\u0010A\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b@\u0010\u000eR\u0017\u0010D\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\bC\u0010\u000eR\u0017\u0010G\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010\f\u001a\u0004\bF\u0010\u000eR\u0017\u0010J\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bH\u0010\f\u001a\u0004\bI\u0010\u000eR\u0017\u0010M\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bK\u0010\f\u001a\u0004\bL\u0010\u000eR\u0017\u0010P\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bN\u0010\f\u001a\u0004\bO\u0010\u000eR\u0017\u0010S\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bQ\u0010\f\u001a\u0004\bR\u0010\u000eR\u0017\u0010V\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bT\u0010\f\u001a\u0004\bU\u0010\u000eR\u0017\u0010Y\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bW\u0010\f\u001a\u0004\bX\u0010\u000eR\u0017\u0010\\\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bZ\u0010\f\u001a\u0004\b[\u0010\u000eR\u0017\u0010_\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b]\u0010\f\u001a\u0004\b^\u0010\u000eR\u0017\u0010a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b`\u0010\u000eR\u0017\u0010d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bb\u0010\f\u001a\u0004\bc\u0010\u000eR\u0017\u0010g\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\be\u0010\f\u001a\u0004\bf\u0010\u000eR\u0017\u0010j\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bh\u0010\f\u001a\u0004\bi\u0010\u000eR\u0017\u0010m\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bk\u0010\f\u001a\u0004\bl\u0010\u000eR\u0017\u0010p\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bn\u0010\f\u001a\u0004\bo\u0010\u000eR\u0017\u0010s\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bq\u0010\f\u001a\u0004\br\u0010\u000eR\u0017\u0010v\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bt\u0010\f\u001a\u0004\bu\u0010\u000eR\u0017\u0010y\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bw\u0010\f\u001a\u0004\bx\u0010\u000eR\u0017\u0010|\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bz\u0010\f\u001a\u0004\b{\u0010\u000e¨\u0006}"}, d2 = {"Lm1/d0;", "", "<init>", "()V", "", "b", "F", "a", "()F", "DisabledContainerOpacity", "Lm1/n;", "c", "Lm1/n;", "getDisabledIconColor", "()Lm1/n;", "DisabledIconColor", "d", "getDisabledIconOpacity", "DisabledIconOpacity", "e", "DisabledLabelTextColor", "f", "DisabledLabelTextOpacity", "g", "getDisabledOutlineColor", "DisabledOutlineColor", "h", "getFocusedIconColor", "FocusedIconColor", "i", "getFocusedLabelTextColor", "FocusedLabelTextColor", "j", "getFocusedOutlineColor", "FocusedOutlineColor", "k", "getHoveredIconColor", "HoveredIconColor", "l", "getHoveredLabelTextColor", "HoveredLabelTextColor", "m", "getHoveredOutlineColor", "HoveredOutlineColor", "n", "getIconColor", "IconColor", "o", "LabelTextColor", "p", "OutlineColor", "q", "getPressedIconColor", "PressedIconColor", "r", "getPressedLabelTextColor", "PressedLabelTextColor", "s", "getPressedOutlineColor", "PressedOutlineColor", "t", "getSelectedContainerColor", "SelectedContainerColor", "u", "getSelectedDisabledContainerColor", "SelectedDisabledContainerColor", "v", "getSelectedFocusedIconColor", "SelectedFocusedIconColor", "w", "getSelectedFocusedLabelTextColor", "SelectedFocusedLabelTextColor", "x", "getSelectedHoveredIconColor", "SelectedHoveredIconColor", "y", "getSelectedHoveredLabelTextColor", "SelectedHoveredLabelTextColor", "z", "getSelectedIconColor", "SelectedIconColor", "A", "getSelectedLabelTextColor", "SelectedLabelTextColor", "B", "getSelectedPressedIconColor", "SelectedPressedIconColor", "C", "getSelectedPressedLabelTextColor", "SelectedPressedLabelTextColor", "D", "getUnselectedDisabledOutlineColor", "UnselectedDisabledOutlineColor", "E", "getUnselectedFocusedIconColor", "UnselectedFocusedIconColor", "getUnselectedFocusedLabelTextColor", "UnselectedFocusedLabelTextColor", "G", "getUnselectedFocusedOutlineColor", "UnselectedFocusedOutlineColor", "H", "getUnselectedHoveredIconColor", "UnselectedHoveredIconColor", "I", "getUnselectedHoveredLabelTextColor", "UnselectedHoveredLabelTextColor", "J", "getUnselectedHoveredOutlineColor", "UnselectedHoveredOutlineColor", "K", "getUnselectedIconColor", "UnselectedIconColor", "L", "getUnselectedLabelTextColor", "UnselectedLabelTextColor", "M", "getUnselectedPressedIconColor", "UnselectedPressedIconColor", "N", "getUnselectedPressedLabelTextColor", "UnselectedPressedLabelTextColor", "O", "getUnselectedPressedOutlineColor", "UnselectedPressedOutlineColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedLabelTextColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedIconColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final n SelectedPressedLabelTextColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedDisabledOutlineColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusedIconColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusedLabelTextColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedFocusedOutlineColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoveredIconColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoveredLabelTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedHoveredOutlineColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedIconColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedLabelTextColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedIconColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedLabelTextColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    private static final n UnselectedPressedOutlineColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d0 f18224a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float DisabledContainerOpacity = 0.1f;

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
    @NotNull
    private static final n FocusedIconColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusedLabelTextColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n FocusedOutlineColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoveredIconColor;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoveredLabelTextColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n HoveredOutlineColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n IconColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n LabelTextColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n OutlineColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PressedIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PressedLabelTextColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n PressedOutlineColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedContainerColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedDisabledContainerColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusedIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedFocusedLabelTextColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoveredIconColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedHoveredLabelTextColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final n SelectedIconColor;

    static {
        n nVar = n.OnSurfaceVariant;
        DisabledIconColor = nVar;
        DisabledIconOpacity = 0.38f;
        DisabledLabelTextColor = nVar;
        DisabledLabelTextOpacity = 0.38f;
        n nVar2 = n.OutlineVariant;
        DisabledOutlineColor = nVar2;
        FocusedIconColor = nVar;
        FocusedLabelTextColor = nVar;
        FocusedOutlineColor = nVar2;
        HoveredIconColor = nVar;
        HoveredLabelTextColor = nVar;
        HoveredOutlineColor = nVar2;
        IconColor = nVar;
        LabelTextColor = nVar;
        OutlineColor = nVar2;
        PressedIconColor = nVar;
        PressedLabelTextColor = nVar;
        PressedOutlineColor = nVar2;
        SelectedContainerColor = n.InverseSurface;
        SelectedDisabledContainerColor = n.OnSurface;
        n nVar3 = n.InverseOnSurface;
        SelectedFocusedIconColor = nVar3;
        SelectedFocusedLabelTextColor = nVar3;
        SelectedHoveredIconColor = nVar3;
        SelectedHoveredLabelTextColor = nVar3;
        SelectedIconColor = nVar3;
        SelectedLabelTextColor = nVar3;
        SelectedPressedIconColor = nVar3;
        SelectedPressedLabelTextColor = nVar3;
        UnselectedDisabledOutlineColor = nVar2;
        UnselectedFocusedIconColor = nVar;
        UnselectedFocusedLabelTextColor = nVar;
        UnselectedFocusedOutlineColor = nVar2;
        UnselectedHoveredIconColor = nVar;
        UnselectedHoveredLabelTextColor = nVar;
        UnselectedHoveredOutlineColor = nVar2;
        UnselectedIconColor = nVar;
        UnselectedLabelTextColor = nVar;
        UnselectedPressedIconColor = nVar;
        UnselectedPressedLabelTextColor = nVar;
        UnselectedPressedOutlineColor = nVar2;
    }

    private d0() {
    }

    public final float a() {
        return DisabledContainerOpacity;
    }

    @NotNull
    public final n b() {
        return DisabledLabelTextColor;
    }

    public final float c() {
        return DisabledLabelTextOpacity;
    }

    @NotNull
    public final n d() {
        return LabelTextColor;
    }

    @NotNull
    public final n e() {
        return OutlineColor;
    }
}
