package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0019\u0010\u0016R*\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u0018\u0010\u0016R*\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R*\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R*\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0012\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R*\u0010.\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020(8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010\n\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00102\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020(8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010\n\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u00105\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0012\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010\u0016R*\u00109\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0012\u001a\u0004\b7\u0010\u0014\"\u0004\b8\u0010\u0016R*\u0010<\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0012\u001a\u0004\b:\u0010\u0014\"\u0004\b;\u0010\u0016R*\u0010=\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0012\u001a\u0004\b)\u0010\u0014\"\u0004\b6\u0010\u0016R*\u0010A\u001a\u00020>2\u0006\u0010\u0010\u001a\u00020>8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\n\u001a\u0004\b?\u0010+\"\u0004\b@\u0010-R*\u0010H\u001a\u00020B2\u0006\u0010\u0010\u001a\u00020B8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b;\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR*\u0010O\u001a\u00020I2\u0006\u0010\u0010\u001a\u00020I8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\b/\u0010NR*\u0010T\u001a\u00020P2\u0006\u0010\u0010\u001a\u00020P8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bQ\u0010\t\u001a\u0004\bR\u0010\u000b\"\u0004\bS\u0010\rR\"\u0010W\u001a\u00020U8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\n\u001a\u0004\b\u0011\u0010+\"\u0004\bV\u0010-R\"\u0010^\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010d\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bL\u0010`\u001a\u0004\b\u0012\u0010a\"\u0004\bb\u0010cR.\u0010j\u001a\u0004\u0018\u00010e2\b\u0010\u0010\u001a\u0004\u0018\u00010e8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bf\u0010h\"\u0004\b!\u0010iR*\u0010l\u001a\u00020k2\u0006\u0010\u0010\u001a\u00020k8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010\t\u001a\u0004\bQ\u0010\u000b\"\u0004\b\u001b\u0010\rR.\u0010s\u001a\u0004\u0018\u00010m2\b\u0010\u0010\u001a\u0004\u0018\u00010m8\u0000@AX\u0080\u000e¢\u0006\u0012\n\u0004\b:\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u0014\u0010u\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010\u0014R\u0014\u0010w\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010\u0014R.\u0010y\u001a\u0004\u0018\u00010x2\b\u0010\u0010\u001a\u0004\u0018\u00010x8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~¨\u0006\u007f"}, d2 = {"Landroidx/compose/ui/graphics/s1;", "Landroidx/compose/ui/graphics/x0;", "<init>", "()V", "", "T", "Y", "", "a", "I", "J", "()I", "setMutatedFields$ui_release", "(I)V", "mutatedFields", "", "value", "b", "F", "D", "()F", "z", "(F)V", "scaleX", "c", "E", "scaleY", "d", "e", "alpha", "s", "H", "translationX", "f", "r", "g", "translationY", "O", "n", "shadowElevation", "Landroidx/compose/ui/graphics/i0;", "h", "j", "()J", "y", "(J)V", "ambientShadowColor", "i", "S", "B", "spotShadowColor", "G", "l", "rotationX", "k", "v", "m", "rotationY", "w", "o", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/f2;", "n1", "c0", "transformOrigin", "Landroidx/compose/ui/graphics/x1;", "Landroidx/compose/ui/graphics/x1;", "R", "()Landroidx/compose/ui/graphics/x1;", "B0", "(Landroidx/compose/ui/graphics/x1;)V", "shape", "", "p", "Z", "t", "()Z", "(Z)V", "clip", "Landroidx/compose/ui/graphics/s0;", "q", "x", "P", "compositingStrategy", "Le2/k;", "W", "size", "Lu3/d;", "Lu3/d;", "C", "()Lu3/d;", "U", "(Lu3/d;)V", "graphicsDensity", "Lu3/t;", "Lu3/t;", "()Lu3/t;", "V", "(Lu3/t;)V", "layoutDirection", "Landroidx/compose/ui/graphics/j0;", "u", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "Landroidx/compose/ui/graphics/x;", "blendMode", "Landroidx/compose/ui/graphics/g1;", "Landroidx/compose/ui/graphics/g1;", "K", "()Landroidx/compose/ui/graphics/g1;", "setOutline$ui_release", "(Landroidx/compose/ui/graphics/g1;)V", "outline", "getDensity", "density", "R1", "fontScale", "Landroidx/compose/ui/graphics/r1;", "renderEffect", "Landroidx/compose/ui/graphics/r1;", "N", "()Landroidx/compose/ui/graphics/r1;", "A", "(Landroidx/compose/ui/graphics/r1;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s1 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mutatedFields;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private float translationX;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private float translationY;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private float shadowElevation;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private float rotationX;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float rotationY;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rotationZ;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean clip;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private j0 colorFilter;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private g1 outline;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private float scaleX = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float scaleY = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private float alpha = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long ambientShadowColor = y0.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private long spotShadowColor = y0.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private float cameraDistance = 8.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long transformOrigin = f2.INSTANCE.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private x1 shape = q1.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int compositingStrategy = s0.INSTANCE.a();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long size = e2.k.INSTANCE.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private u3.d graphicsDensity = u3.f.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private u3.t layoutDirection = u3.t.Ltr;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int blendMode = x.INSTANCE.B();

    @Override // androidx.compose.ui.graphics.x0
    public void A(r1 r1Var) {
        if (Intrinsics.areEqual((Object) null, r1Var)) {
            return;
        }
        this.mutatedFields |= 131072;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void B(long j6) {
        if (i0.r(this.spotShadowColor, j6)) {
            return;
        }
        this.mutatedFields |= 128;
        this.spotShadowColor = j6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void B0(x1 x1Var) {
        if (Intrinsics.areEqual(this.shape, x1Var)) {
            return;
        }
        this.mutatedFields |= 8192;
        this.shape = x1Var;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final u3.d getGraphicsDensity() {
        return this.graphicsDensity;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: D, reason: from getter */
    public float getScaleX() {
        return this.scaleX;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void E(float f6) {
        if (this.scaleY == f6) {
            return;
        }
        this.mutatedFields |= 2;
        this.scaleY = f6;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final u3.t getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: G, reason: from getter */
    public float getRotationX() {
        return this.rotationX;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void H(float f6) {
        if (this.translationX == f6) {
            return;
        }
        this.mutatedFields |= 8;
        this.translationX = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: I, reason: from getter */
    public float getScaleY() {
        return this.scaleY;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final int getMutatedFields() {
        return this.mutatedFields;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final g1 getOutline() {
        return this.outline;
    }

    public r1 N() {
        return null;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public float getShadowElevation() {
        return this.shadowElevation;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void P(int i6) {
        if (s0.g(this.compositingStrategy, i6)) {
            return;
        }
        this.mutatedFields |= 32768;
        this.compositingStrategy = i6;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public x1 getShape() {
        return this.shape;
    }

    @Override // u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.graphicsDensity.getFontScale();
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public long getSpotShadowColor() {
        return this.spotShadowColor;
    }

    public final void T() {
        z(1.0f);
        E(1.0f);
        c(1.0f);
        H(0.0f);
        g(0.0f);
        n(0.0f);
        y(y0.a());
        B(y0.a());
        l(0.0f);
        m(0.0f);
        o(0.0f);
        k(8.0f);
        c0(f2.INSTANCE.a());
        B0(q1.a());
        i(false);
        A(null);
        f(null);
        d(x.INSTANCE.B());
        P(s0.INSTANCE.a());
        W(e2.k.INSTANCE.a());
        this.outline = null;
        this.mutatedFields = 0;
    }

    public final void U(u3.d dVar) {
        this.graphicsDensity = dVar;
    }

    public final void V(u3.t tVar) {
        this.layoutDirection = tVar;
    }

    public void W(long j6) {
        this.size = j6;
    }

    public final void Y() {
        this.outline = getShape().a(getSize(), this.layoutDirection, this.graphicsDensity);
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: b, reason: from getter */
    public long getSize() {
        return this.size;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void c(float f6) {
        if (this.alpha == f6) {
            return;
        }
        this.mutatedFields |= 4;
        this.alpha = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void c0(long j6) {
        if (f2.e(this.transformOrigin, j6)) {
            return;
        }
        this.mutatedFields |= 4096;
        this.transformOrigin = j6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void d(int i6) {
        if (x.G(this.blendMode, i6)) {
            return;
        }
        this.mutatedFields |= 524288;
        this.blendMode = i6;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void f(j0 j0Var) {
        if (Intrinsics.areEqual(this.colorFilter, j0Var)) {
            return;
        }
        this.mutatedFields |= 262144;
        this.colorFilter = j0Var;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void g(float f6) {
        if (this.translationY == f6) {
            return;
        }
        this.mutatedFields |= 16;
        this.translationY = f6;
    }

    @Override // u3.d
    public float getDensity() {
        return this.graphicsDensity.getDensity();
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: h, reason: from getter */
    public float getCameraDistance() {
        return this.cameraDistance;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void i(boolean z6) {
        if (this.clip != z6) {
            this.mutatedFields |= 16384;
            this.clip = z6;
        }
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public long getAmbientShadowColor() {
        return this.ambientShadowColor;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void k(float f6) {
        if (this.cameraDistance == f6) {
            return;
        }
        this.mutatedFields |= 2048;
        this.cameraDistance = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void l(float f6) {
        if (this.rotationX == f6) {
            return;
        }
        this.mutatedFields |= 256;
        this.rotationX = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void m(float f6) {
        if (this.rotationY == f6) {
            return;
        }
        this.mutatedFields |= 512;
        this.rotationY = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void n(float f6) {
        if (this.shadowElevation == f6) {
            return;
        }
        this.mutatedFields |= 32;
        this.shadowElevation = f6;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: n1, reason: from getter */
    public long getTransformOrigin() {
        return this.transformOrigin;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void o(float f6) {
        if (this.rotationZ == f6) {
            return;
        }
        this.mutatedFields |= 1024;
        this.rotationZ = f6;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public int getBlendMode() {
        return this.blendMode;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: r, reason: from getter */
    public float getTranslationY() {
        return this.translationY;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: s, reason: from getter */
    public float getTranslationX() {
        return this.translationX;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public boolean getClip() {
        return this.clip;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public j0 getColorFilter() {
        return this.colorFilter;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: v, reason: from getter */
    public float getRotationY() {
        return this.rotationY;
    }

    @Override // androidx.compose.ui.graphics.x0
    /* JADX INFO: renamed from: w, reason: from getter */
    public float getRotationZ() {
        return this.rotationZ;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public int getCompositingStrategy() {
        return this.compositingStrategy;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void y(long j6) {
        if (i0.r(this.ambientShadowColor, j6)) {
            return;
        }
        this.mutatedFields |= 64;
        this.ambientShadowColor = j6;
    }

    @Override // androidx.compose.ui.graphics.x0
    public void z(float f6) {
        if (this.scaleX == f6) {
            return;
        }
        this.mutatedFields |= 1;
        this.scaleX = f6;
    }
}
