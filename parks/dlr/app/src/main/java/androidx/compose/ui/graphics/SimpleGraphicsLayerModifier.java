package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B©\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J#\u0010-\u001a\u00020**\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\u00020\"*\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00107\"\u0004\b<\u00109R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00105\u001a\u0004\b>\u00107\"\u0004\b=\u00109R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00105\u001a\u0004\b@\u00107\"\u0004\bA\u00109R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00105\u001a\u0004\bC\u00107\"\u0004\bD\u00109R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00105\u001a\u0004\bE\u00107\"\u0004\bF\u00109R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00105\u001a\u0004\b5\u00107\"\u0004\bH\u00109R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u00105\u001a\u0004\bJ\u00107\"\u0004\bK\u00109R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u00105\u001a\u0004\bM\u00107\"\u0004\bN\u00109R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00105\u001a\u0004\bI\u00107\"\u0004\bP\u00109R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bL\u0010^R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR\"\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010Q\u001a\u0004\ba\u0010S\"\u0004\bb\u0010UR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010;\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010;\u001a\u0004\bi\u0010e\"\u0004\b?\u0010gR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010j\u001a\u0004\bk\u0010l\"\u0004\bB\u0010mR\u001a\u0010o\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b@\u0010[\u001a\u0004\bn\u0010]R'\u0010u\u001a\u0013\u0012\u0004\u0012\u00020q\u0012\u0004\u0012\u00020\"0p¢\u0006\u0002\br8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0014\u0010|\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b{\u0010]¨\u0006}"}, d2 = {"Landroidx/compose/ui/graphics/SimpleGraphicsLayerModifier;", "Lz2/e0;", "Lz2/c2;", "Landroidx/compose/ui/e$c;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/f2;", "transformOrigin", "Landroidx/compose/ui/graphics/x1;", "shape", "", "clip", "Landroidx/compose/ui/graphics/r1;", "renderEffect", "Landroidx/compose/ui/graphics/i0;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/s0;", "compositingStrategy", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/x1;ZLandroidx/compose/ui/graphics/r1;JJIILandroidx/compose/ui/graphics/j0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "X2", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "", "toString", "()Ljava/lang/String;", "Lg3/g0;", "C0", "(Lg3/g0;)V", "a", "F", "C", "()F", "z", "(F)V", "b", "I", "D", "c", "N2", "d", "s", "G", "e", "r", "f", "U2", "n", "g", "l", "h", "u", "m", "i", "w", "o", "j", "k", "J", "q1", "()J", "e0", "(J)V", "Landroidx/compose/ui/graphics/x1;", "V2", "()Landroidx/compose/ui/graphics/x1;", "z0", "(Landroidx/compose/ui/graphics/x1;)V", "Z", "Q2", "()Z", "(Z)V", "O2", "y", "W2", "B", "p", "S2", "()I", "S", "(I)V", "q", "P2", "Landroidx/compose/ui/graphics/j0;", "R2", "()Landroidx/compose/ui/graphics/j0;", "(Landroidx/compose/ui/graphics/j0;)V", "S0", "isImportantForBounds", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/x0;", "Lkotlin/ExtensionFunctionType;", "t", "Lkotlin/jvm/functions/Function1;", "layerBlock", "Landroidx/compose/ui/graphics/r1;", "T2", "()Landroidx/compose/ui/graphics/r1;", "A", "(Landroidx/compose/ui/graphics/r1;)V", "q2", "shouldAutoInvalidate", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGraphicsLayerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/SimpleGraphicsLayerModifier\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,827:1\n82#2:828\n*S KotlinDebug\n*F\n+ 1 GraphicsLayerModifier.kt\nandroidx/compose/ui/graphics/SimpleGraphicsLayerModifier\n*L\n785#1:828\n*E\n"})
final class SimpleGraphicsLayerModifier extends androidx.compose.ui.e.c implements z2.e0, z2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private float scaleX;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private float scaleY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private float translationX;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private float translationY;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private float shadowElevation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private float rotationX;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private float rotationY;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private float rotationZ;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private float cameraDistance;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private long transformOrigin;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private x1 shape;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean clip;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private long ambientShadowColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private long spotShadowColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private int compositingStrategy;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private int blendMode;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private j0 colorFilter;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function1<? super x0, Unit> layerBlock;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/x0;", "", "a", "(Landroidx/compose/ui/graphics/x0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<x0, Unit> {
        a() {
            super(1);
        }

        public final void a(x0 x0Var) {
            x0Var.z(SimpleGraphicsLayerModifier.this.getScaleX());
            x0Var.D(SimpleGraphicsLayerModifier.this.getScaleY());
            x0Var.c(SimpleGraphicsLayerModifier.this.getAlpha());
            x0Var.G(SimpleGraphicsLayerModifier.this.getTranslationX());
            x0Var.f(SimpleGraphicsLayerModifier.this.getTranslationY());
            x0Var.n(SimpleGraphicsLayerModifier.this.getShadowElevation());
            x0Var.l(SimpleGraphicsLayerModifier.this.getRotationX());
            x0Var.m(SimpleGraphicsLayerModifier.this.getRotationY());
            x0Var.o(SimpleGraphicsLayerModifier.this.getRotationZ());
            x0Var.k(SimpleGraphicsLayerModifier.this.getCameraDistance());
            x0Var.e0(SimpleGraphicsLayerModifier.this.getTransformOrigin());
            x0Var.z0(SimpleGraphicsLayerModifier.this.getShape());
            x0Var.i(SimpleGraphicsLayerModifier.this.getClip());
            SimpleGraphicsLayerModifier.this.T2();
            x0Var.A(null);
            x0Var.y(SimpleGraphicsLayerModifier.this.getAmbientShadowColor());
            x0Var.B(SimpleGraphicsLayerModifier.this.getSpotShadowColor());
            x0Var.S(SimpleGraphicsLayerModifier.this.getCompositingStrategy());
            x0Var.d(SimpleGraphicsLayerModifier.this.getBlendMode());
            x0Var.e(SimpleGraphicsLayerModifier.this.getColorFilter());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((x0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.layout.v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.v f5091l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ SimpleGraphicsLayerModifier f5092p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.v vVar, SimpleGraphicsLayerModifier simpleGraphicsLayerModifier) {
            super(1);
            this.f5091l = vVar;
            this.f5092p = simpleGraphicsLayerModifier;
        }

        public final void a(androidx.compose.ui.layout.v.a aVar) {
            androidx.compose.ui.layout.v.a.l0(aVar, this.f5091l, 0, 0, 0.0f, this.f5092p.layerBlock, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((androidx.compose.ui.layout.v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ SimpleGraphicsLayerModifier(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6, int i7, j0 j0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, j6, x1Var, z5, r1Var, j7, j8, i6, i7, j0Var);
    }

    public final void A(@Nullable r1 r1Var) {
    }

    public final void B(long j6) {
        this.spotShadowColor = j6;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final float getScaleX() {
        return this.scaleX;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
    }

    public final void D(float f6) {
        this.scaleY = f6;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final float getRotationX() {
        return this.rotationX;
    }

    public final void G(float f6) {
        this.translationX = f6;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final float getAlpha() {
        return this.alpha;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final int getBlendMode() {
        return this.blendMode;
    }

    /* JADX INFO: renamed from: Q2, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    @Nullable
    /* JADX INFO: renamed from: R2, reason: from getter */
    public final j0 getColorFilter() {
        return this.colorFilter;
    }

    public final void S(int i6) {
        this.compositingStrategy = i6;
    }

    @Override // z2.c2
    /* JADX INFO: renamed from: S0, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public final int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Nullable
    public final r1 T2() {
        return null;
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public final float getShadowElevation() {
        return this.shadowElevation;
    }

    @NotNull
    /* JADX INFO: renamed from: V2, reason: from getter */
    public final x1 getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: W2, reason: from getter */
    public final long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    public final void X2() {
        z2.f1 wrapped = z2.k.k(this, z2.h1.a(2)).getWrapped();
        if (wrapped != null) {
            wrapped.N3(this.layerBlock, true);
        }
    }

    public final void c(float f6) {
        this.alpha = f6;
    }

    public final void d(int i6) {
        this.blendMode = i6;
    }

    public final void e(@Nullable j0 j0Var) {
        this.colorFilter = j0Var;
    }

    public final void e0(long j6) {
        this.transformOrigin = j6;
    }

    public final void f(float f6) {
        this.translationY = f6;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getCameraDistance() {
        return this.cameraDistance;
    }

    public final void i(boolean z5) {
        this.clip = z5;
    }

    public final void k(float f6) {
        this.cameraDistance = f6;
    }

    public final void l(float f6) {
        this.rotationX = f6;
    }

    public final void m(float f6) {
        this.rotationY = f6;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        androidx.compose.ui.layout.v vVarU0 = c0Var.u0(j6);
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new b(vVarU0, this), 4, null);
    }

    public final void n(float f6) {
        this.shadowElevation = f6;
    }

    public final void o(float f6) {
        this.rotationZ = f6;
    }

    /* JADX INFO: renamed from: q1, reason: from getter */
    public final long getTransformOrigin() {
        return this.transformOrigin;
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final float getTranslationY() {
        return this.translationY;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final float getTranslationX() {
        return this.translationX;
    }

    @NotNull
    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.scaleX + ", scaleY=" + this.scaleY + ", alpha = " + this.alpha + ", translationX=" + this.translationX + ", translationY=" + this.translationY + ", shadowElevation=" + this.shadowElevation + ", rotationX=" + this.rotationX + ", rotationY=" + this.rotationY + ", rotationZ=" + this.rotationZ + ", cameraDistance=" + this.cameraDistance + ", transformOrigin=" + ((Object) f2.i(this.transformOrigin)) + ", shape=" + this.shape + ", clip=" + this.clip + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) i0.z(this.ambientShadowColor)) + ", spotShadowColor=" + ((Object) i0.z(this.spotShadowColor)) + ", compositingStrategy=" + ((Object) s0.i(this.compositingStrategy)) + ", blendMode=" + ((Object) x.I(this.blendMode)) + ", colorFilter=" + this.colorFilter + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final float getRotationY() {
        return this.rotationY;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final float getRotationZ() {
        return this.rotationZ;
    }

    public final void y(long j6) {
        this.ambientShadowColor = j6;
    }

    public final void z(float f6) {
        this.scaleX = f6;
    }

    public final void z0(@NotNull x1 x1Var) {
        this.shape = x1Var;
    }

    private SimpleGraphicsLayerModifier(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, long j6, x1 x1Var, boolean z5, r1 r1Var, long j7, long j8, int i6, int i7, j0 j0Var) {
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
        this.layerBlock = new a();
    }
}
