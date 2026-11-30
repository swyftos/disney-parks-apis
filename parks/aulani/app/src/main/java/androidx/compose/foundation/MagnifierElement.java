package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016J\u0013\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0096\u0002J\b\u0010!\u001a\u00020\"H\u0016J\f\u0010#\u001a\u00020\u000b*\u00020$H\u0016R\u001f\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MagnifierNode;", "sourceCenter", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "magnifierCenter", "onSizeChanged", "Landroidx/compose/ui/unit/DpSize;", "", "zoom", "", "useTextDefault", "", "size", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "platformMagnifierFactory", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "F", "create", "update", "node", "equals", "other", "", "hashCode", "", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MagnifierElement extends ModifierNodeElement<MagnifierNode> {
    public static final int $stable = 0;
    private final boolean clippingEnabled;
    private final float cornerRadius;
    private final float elevation;
    private final Function1<Density, Offset> magnifierCenter;
    private final Function1<DpSize, Unit> onSizeChanged;
    private final PlatformMagnifierFactory platformMagnifierFactory;
    private final long size;
    private final Function1<Density, Offset> sourceCenter;
    private final boolean useTextDefault;
    private final float zoom;

    static {
    }

    public /* synthetic */ MagnifierElement(Function1 r1, Function1 r2, Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, PlatformMagnifierFactory r11, DefaultConstructorMarker r12) {
        this(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11);
    }

    /* JADX INFO: renamed from: create, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Modifier.Node m429create() {
        return create();
    }

    public /* bridge */ /* synthetic */ void update(Modifier.Node r1) {
        update((MagnifierNode) r1);
    }

    public /* synthetic */ MagnifierElement(Function1 r2, Function1 r3, Function1 r4, float r5, boolean r6, long r7, float r9, float r10, boolean r11, PlatformMagnifierFactory r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r13 & 4) == 0) goto L9;
        r4 = null;
    L9:
        if ((r13 & 8) == 0) goto L12;
        r5 = Float.NaN;
    L12:
        if ((r13 & 16) == 0) goto L15;
        r6 = false;
    L15:
        if ((r13 & 32) == 0) goto L18;
        r7 = DpSize.Companion.getUnspecified-MYxV2XQ();
    L18:
        if ((r13 & 64) == 0) goto L21;
        r9 = Dp.Companion.getUnspecified-D9Ej5fM();
    L21:
        if ((r13 & 128) == 0) goto L24;
        r10 = Dp.Companion.getUnspecified-D9Ej5fM();
    L24:
        if ((r13 & 256) == 0) goto L26;
        r11 = true;
    L26:
        this(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12, null);
    }

    private MagnifierElement(Function1<? super Density, Offset> r1, Function1<? super Density, Offset> r2, Function1<? super DpSize, Unit> r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, PlatformMagnifierFactory r11) {
        this.sourceCenter = r1;
        this.magnifierCenter = r2;
        this.onSizeChanged = r3;
        this.zoom = r4;
        this.useTextDefault = r5;
        this.size = r6;
        this.cornerRadius = r8;
        this.elevation = r9;
        this.clippingEnabled = r10;
        this.platformMagnifierFactory = r11;
    }

    public MagnifierNode create() {
        Function1<Density, Offset> r1 = this.sourceCenter;
        Function1<Density, Offset> r2 = this.magnifierCenter;
        float r4 = this.zoom;
        boolean r5 = this.useTextDefault;
        long r6 = this.size;
        float r8 = this.cornerRadius;
        float r9 = this.elevation;
        boolean r10 = this.clippingEnabled;
        return new MagnifierNode(r1, r2, this.onSizeChanged, r4, r5, r6, r8, r9, r10, this.platformMagnifierFactory, null);
    }

    public void update(MagnifierNode r13) {
        r13.m439update5F03MCQ(this.sourceCenter, this.magnifierCenter, this.zoom, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, this.onSizeChanged, this.platformMagnifierFactory);
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof MagnifierElement) == true) goto L8;
        return false;
    L8:
        MagnifierElement r9 = (MagnifierElement) r8;
        if (this.sourceCenter == r9.sourceCenter) goto L12;
        return false;
    L12:
        if (this.magnifierCenter == r9.magnifierCenter) goto L15;
        return false;
    L15:
        if (this.zoom == r9.zoom) goto L17;
        return false;
    L17:
        if (this.useTextDefault == r9.useTextDefault) goto L20;
        return false;
    L20:
        if (DpSize.equals-impl0(this.size, r9.size) == true) goto L23;
        return false;
    L23:
        if (Dp.equals-impl0(this.cornerRadius, r9.cornerRadius) == true) goto L26;
        return false;
    L26:
        if (Dp.equals-impl0(this.elevation, r9.elevation) == true) goto L29;
        return false;
    L29:
        if (this.clippingEnabled == r9.clippingEnabled) goto L32;
        return false;
    L32:
        if (this.onSizeChanged == r9.onSizeChanged) goto L35;
        return false;
    L35:
        if (Intrinsics.areEqual(this.platformMagnifierFactory, r9.platformMagnifierFactory) == true) goto L37;
        return false;
    L37:
        return true;
    }

    public int hashCode() {
        int r0 = this.sourceCenter.hashCode() * 31;
        Function1<Density, Offset> r1 = this.magnifierCenter;
        int r2 = 0;
        if (r1 == null) goto L5;
        int r3 = r1.hashCode();
    L6:
        int r4 = (((((((((((((r0 + r3) * 31) + Float.hashCode(this.zoom)) * 31) + Boolean.hashCode(this.useTextDefault)) * 31) + DpSize.hashCode-impl(this.size)) * 31) + Dp.hashCode-impl(this.cornerRadius)) * 31) + Dp.hashCode-impl(this.elevation)) * 31) + Boolean.hashCode(this.clippingEnabled)) * 31;
        Function1<DpSize, Unit> r5 = this.onSizeChanged;
        if (r5 == null) goto L10;
        r2 = r5.hashCode();
    L10:
        return ((r4 + r2) * 31) + this.platformMagnifierFactory.hashCode();
    L5:
        r3 = 0;
        goto L6
    }

    public void inspectableProperties(InspectorInfo r4) {
        r4.setName("magnifier");
        r4.getProperties().set("sourceCenter", this.sourceCenter);
        r4.getProperties().set("magnifierCenter", this.magnifierCenter);
        r4.getProperties().set("zoom", Float.valueOf(this.zoom));
        r4.getProperties().set("size", DpSize.box-impl(this.size));
        r4.getProperties().set("cornerRadius", Dp.box-impl(this.cornerRadius));
        r4.getProperties().set("elevation", Dp.box-impl(this.elevation));
        r4.getProperties().set("clippingEnabled", Boolean.valueOf(this.clippingEnabled));
    }
}
