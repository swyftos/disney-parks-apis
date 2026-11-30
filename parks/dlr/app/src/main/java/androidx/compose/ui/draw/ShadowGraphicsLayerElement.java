package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.BlockGraphicsLayerModifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;
import z2.z0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ \u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0010*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105¨\u00068"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Lz2/z0;", "Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "Lx3/h;", "elevation", "Landroidx/compose/ui/graphics/x1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/i0;", "ambientColor", "spotColor", "<init>", "(FLandroidx/compose/ui/graphics/x1;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "", "Lkotlin/ExtensionFunctionType;", "r", "()Lkotlin/jvm/functions/Function1;", "m", "()Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "node", "A", "(Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "F", "w", "()F", "f", "Landroidx/compose/ui/graphics/x1;", "y", "()Landroidx/compose/ui/graphics/x1;", "g", "Z", "u", "()Z", "h", "J", "s", "()J", "i", "z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShadowGraphicsLayerElement extends z0<BlockGraphicsLayerModifier> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final float elevation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final x1 shape;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean clip;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final long ambientColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final long spotColor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<x0, Unit> {
        a() {
            super(1);
        }

        public final void a(x0 x0Var) {
            x0Var.n(x0Var.T1(ShadowGraphicsLayerElement.this.getElevation()));
            x0Var.z0(ShadowGraphicsLayerElement.this.getShape());
            x0Var.i(ShadowGraphicsLayerElement.this.getClip());
            x0Var.y(ShadowGraphicsLayerElement.this.getAmbientColor());
            x0Var.B(ShadowGraphicsLayerElement.this.getSpotColor());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float f6, x1 x1Var, boolean z5, long j6, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, x1Var, z5, j6, j7);
    }

    private final Function1<x0, Unit> r() {
        return new a();
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull BlockGraphicsLayerModifier node) {
        node.O2(r());
        node.N2();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShadowGraphicsLayerElement)) {
            return false;
        }
        ShadowGraphicsLayerElement shadowGraphicsLayerElement = (ShadowGraphicsLayerElement) other;
        return h.j(this.elevation, shadowGraphicsLayerElement.elevation) && Intrinsics.areEqual(this.shape, shadowGraphicsLayerElement.shape) && this.clip == shadowGraphicsLayerElement.clip && i0.s(this.ambientColor, shadowGraphicsLayerElement.ambientColor) && i0.s(this.spotColor, shadowGraphicsLayerElement.spotColor);
    }

    public int hashCode() {
        return (((((((h.k(this.elevation) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 31) + i0.y(this.ambientColor)) * 31) + i0.y(this.spotColor);
    }

    @Override // z2.z0
    public void k(@NotNull y1 y1Var) {
        y1Var.d("shadow");
        y1Var.getProperties().a("elevation", h.e(this.elevation));
        y1Var.getProperties().a("shape", this.shape);
        y1Var.getProperties().a("clip", Boolean.valueOf(this.clip));
        y1Var.getProperties().a("ambientColor", i0.m(this.ambientColor));
        y1Var.getProperties().a("spotColor", i0.m(this.spotColor));
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public BlockGraphicsLayerModifier f() {
        return new BlockGraphicsLayerModifier(r());
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final long getAmbientColor() {
        return this.ambientColor;
    }

    @NotNull
    public String toString() {
        return "ShadowGraphicsLayerElement(elevation=" + ((Object) h.l(this.elevation)) + ", shape=" + this.shape + ", clip=" + this.clip + ", ambientColor=" + ((Object) i0.z(this.ambientColor)) + ", spotColor=" + ((Object) i0.z(this.spotColor)) + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final float getElevation() {
        return this.elevation;
    }

    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final x1 getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final long getSpotColor() {
        return this.spotColor;
    }

    private ShadowGraphicsLayerElement(float f6, x1 x1Var, boolean z5, long j6, long j7) {
        this.elevation = f6;
        this.shape = x1Var;
        this.clip = z5;
        this.ambientColor = j6;
        this.spotColor = j7;
    }
}
