package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b/\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B£\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020$*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u00107R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b:\u00107R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u00107R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b=\u00105\u001a\u0004\b>\u00107R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b?\u00105\u001a\u0004\b@\u00107R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bA\u00105\u001a\u0004\bB\u00107R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\bC\u00107R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u00107R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u00105\u001a\u0004\bF\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bS\u0010H\u001a\u0004\bT\u0010JR\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b%\u0010H\u001a\u0004\bU\u0010JR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010/R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bY\u0010W\u001a\u0004\bZ\u0010/R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^¨\u0006_"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerElement;", "Lz2/z0;", "Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "Landroidx/compose/ui/graphics/x1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/r1;", "renderEffect", "Landroidx/compose/ui/graphics/i0;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/s0;", "compositingStrategy", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/x1;ZLandroidx/compose/ui/graphics/r1;JJIILandroidx/compose/ui/graphics/j0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "m", "()Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "node", "", "r", "(Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;)V", "Landroidx/compose/ui/platform/y1;", "k", "(Landroidx/compose/ui/platform/y1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "F", "getScaleX", "()F", "f", "getScaleY", "getAlpha", "g", "getTranslationX", "h", "getTranslationY", "i", "getShadowElevation", "j", "getRotationX", "getRotationY", "l", "getRotationZ", "getCameraDistance", "n", "J", "getTransformOrigin-SzJe1aQ", "()J", "o", "Landroidx/compose/ui/graphics/x1;", "getShape", "()Landroidx/compose/ui/graphics/x1;", "p", "Z", "getClip", "()Z", "q", "getAmbientShadowColor-0d7_KjU", "getSpotShadowColor-0d7_KjU", "s", "I", "getCompositingStrategy--NrFUSI", "t", "getBlendMode-0nO6VwU", "u", "Landroidx/compose/ui/graphics/j0;", "getColorFilter", "()Landroidx/compose/ui/graphics/j0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class GraphicsLayerElement extends z2.z0<SimpleGraphicsLayerModifier> {
    private final float alpha;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final float scaleX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final float scaleY;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final float translationX;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final float translationY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final float shadowElevation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final float rotationX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final float rotationY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final float rotationZ;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final float cameraDistance;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final long transformOrigin;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final x1 shape;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean clip;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final long ambientShadowColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final long spotShadowColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final int compositingStrategy;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final int blendMode;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private final j0 colorFilter;

    public /* synthetic */ GraphicsLayerElement(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6, int i7, j0 j0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, j6, x1Var, z5, r1Var, j7, j8, i6, i7, j0Var);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) other;
        return Float.compare(this.scaleX, graphicsLayerElement.scaleX) == 0 && Float.compare(this.scaleY, graphicsLayerElement.scaleY) == 0 && Float.compare(this.alpha, graphicsLayerElement.alpha) == 0 && Float.compare(this.translationX, graphicsLayerElement.translationX) == 0 && Float.compare(this.translationY, graphicsLayerElement.translationY) == 0 && Float.compare(this.shadowElevation, graphicsLayerElement.shadowElevation) == 0 && Float.compare(this.rotationX, graphicsLayerElement.rotationX) == 0 && Float.compare(this.rotationY, graphicsLayerElement.rotationY) == 0 && Float.compare(this.rotationZ, graphicsLayerElement.rotationZ) == 0 && Float.compare(this.cameraDistance, graphicsLayerElement.cameraDistance) == 0 && f2.e(this.transformOrigin, graphicsLayerElement.transformOrigin) && Intrinsics.areEqual(this.shape, graphicsLayerElement.shape) && this.clip == graphicsLayerElement.clip && Intrinsics.areEqual((Object) null, (Object) null) && i0.s(this.ambientShadowColor, graphicsLayerElement.ambientShadowColor) && i0.s(this.spotShadowColor, graphicsLayerElement.spotShadowColor) && s0.g(this.compositingStrategy, graphicsLayerElement.compositingStrategy) && x.G(this.blendMode, graphicsLayerElement.blendMode) && Intrinsics.areEqual(this.colorFilter, graphicsLayerElement.colorFilter);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((Float.hashCode(this.scaleX) * 31) + Float.hashCode(this.scaleY)) * 31) + Float.hashCode(this.alpha)) * 31) + Float.hashCode(this.translationX)) * 31) + Float.hashCode(this.translationY)) * 31) + Float.hashCode(this.shadowElevation)) * 31) + Float.hashCode(this.rotationX)) * 31) + Float.hashCode(this.rotationY)) * 31) + Float.hashCode(this.rotationZ)) * 31) + Float.hashCode(this.cameraDistance)) * 31) + f2.h(this.transformOrigin)) * 31) + this.shape.hashCode()) * 31) + Boolean.hashCode(this.clip)) * 961) + i0.y(this.ambientShadowColor)) * 31) + i0.y(this.spotShadowColor)) * 31) + s0.h(this.compositingStrategy)) * 31) + x.H(this.blendMode)) * 31;
        j0 j0Var = this.colorFilter;
        return iHashCode + (j0Var == null ? 0 : j0Var.hashCode());
    }

    @Override // z2.z0
    public void k(@NotNull androidx.compose.ui.platform.y1 y1Var) {
        y1Var.d("graphicsLayer");
        y1Var.getProperties().a("scaleX", Float.valueOf(this.scaleX));
        y1Var.getProperties().a("scaleY", Float.valueOf(this.scaleY));
        y1Var.getProperties().a("alpha", Float.valueOf(this.alpha));
        y1Var.getProperties().a("translationX", Float.valueOf(this.translationX));
        y1Var.getProperties().a("translationY", Float.valueOf(this.translationY));
        y1Var.getProperties().a("shadowElevation", Float.valueOf(this.shadowElevation));
        y1Var.getProperties().a("rotationX", Float.valueOf(this.rotationX));
        y1Var.getProperties().a("rotationY", Float.valueOf(this.rotationY));
        y1Var.getProperties().a("rotationZ", Float.valueOf(this.rotationZ));
        y1Var.getProperties().a("cameraDistance", Float.valueOf(this.cameraDistance));
        y1Var.getProperties().a("transformOrigin", f2.b(this.transformOrigin));
        y1Var.getProperties().a("shape", this.shape);
        y1Var.getProperties().a("clip", Boolean.valueOf(this.clip));
        y1Var.getProperties().a("renderEffect", null);
        y1Var.getProperties().a("ambientShadowColor", i0.m(this.ambientShadowColor));
        y1Var.getProperties().a("spotShadowColor", i0.m(this.spotShadowColor));
        y1Var.getProperties().a("compositingStrategy", s0.d(this.compositingStrategy));
        y1Var.getProperties().a("blendMode", x.D(this.blendMode));
        y1Var.getProperties().a("colorFilter", this.colorFilter);
    }

    @Override // z2.z0
    @NotNull
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public SimpleGraphicsLayerModifier f() {
        return new SimpleGraphicsLayerModifier(this.scaleX, this.scaleY, this.alpha, this.translationX, this.translationY, this.shadowElevation, this.rotationX, this.rotationY, this.rotationZ, this.cameraDistance, this.transformOrigin, this.shape, this.clip, null, this.ambientShadowColor, this.spotShadowColor, this.compositingStrategy, this.blendMode, this.colorFilter, null);
    }

    @Override // z2.z0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void l(@NotNull SimpleGraphicsLayerModifier node) {
        node.z(this.scaleX);
        node.D(this.scaleY);
        node.c(this.alpha);
        node.G(this.translationX);
        node.f(this.translationY);
        node.n(this.shadowElevation);
        node.l(this.rotationX);
        node.m(this.rotationY);
        node.o(this.rotationZ);
        node.k(this.cameraDistance);
        node.e0(this.transformOrigin);
        node.z0(this.shape);
        node.i(this.clip);
        node.A(null);
        node.y(this.ambientShadowColor);
        node.B(this.spotShadowColor);
        node.S(this.compositingStrategy);
        node.d(this.blendMode);
        node.e(this.colorFilter);
        node.X2();
    }

    @NotNull
    public String toString() {
        return "GraphicsLayerElement(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha=" + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) f2.i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) i0.z(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) i0.z(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) s0.i(this.compositingStrategy)) + ", blendMode=" + ((Object) x.I(this.blendMode)) + ", colorFilter=" + this.colorFilter + ')';
    }

    private GraphicsLayerElement(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6, int i7, j0 j0Var) {
        this.scaleX = f6;
        this.scaleY = f7;
        this.alpha = f8;
        this.translationX = f9;
        this.translationY = f10;
        this.shadowElevation = f11;
        this.rotationX = f12;
        this.rotationY = f13;
        this.rotationZ = f14;
        this.cameraDistance = f15;
        this.transformOrigin = j6;
        this.shape = x1Var;
        this.clip = z5;
        this.ambientShadowColor = j7;
        this.spotShadowColor = j8;
        this.compositingStrategy = i6;
        this.blendMode = i7;
        this.colorFilter = j0Var;
    }
}
