package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0013\u0010\b\u001a\u00060\u0002j\u0002`\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001e\u0010\u0014\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R.\u0010!\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010#\"\u0004\b\u0012\u0010$R$\u0010'\u001a\u00020&2\u0006\u0010'\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010/\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b,\u0010-\"\u0004\b\u0016\u0010.R$\u00103\u001a\u0002002\u0006\u0010\u001a\u001a\u0002008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u0010-\"\u0004\b2\u0010.R$\u00106\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u0010#\"\u0004\b5\u0010$R$\u0010:\u001a\u0002072\u0006\u0010\u001a\u001a\u0002078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b8\u0010-\"\u0004\b9\u0010.R$\u0010>\u001a\u00020;2\u0006\u0010\u001a\u001a\u00020;8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010-\"\u0004\b=\u0010.R$\u0010A\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\"8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010#\"\u0004\b@\u0010$R$\u0010E\u001a\u00020B2\u0006\u0010\u001a\u001a\u00020B8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010-\"\u0004\bD\u0010.R4\u0010J\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00112\u000e\u0010\u001a\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u00118V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR(\u0010N\u001a\u0004\u0018\u00010\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u00158V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010K\"\u0004\bL\u0010M¨\u0006O"}, d2 = {"Landroidx/compose/ui/graphics/l;", "Landroidx/compose/ui/graphics/i1;", "Landroid/graphics/Paint;", "internalPaint", "<init>", "(Landroid/graphics/Paint;)V", "()V", "Landroidx/compose/ui/graphics/NativePaint;", "r", "()Landroid/graphics/Paint;", "a", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/x;", "b", "I", "_blendMode", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "c", "Landroid/graphics/Shader;", "internalShader", "Landroidx/compose/ui/graphics/j0;", "d", "Landroidx/compose/ui/graphics/j0;", "internalColorFilter", "Landroidx/compose/ui/graphics/l1;", "value", "e", "Landroidx/compose/ui/graphics/l1;", "y", "()Landroidx/compose/ui/graphics/l1;", "x", "(Landroidx/compose/ui/graphics/l1;)V", "pathEffect", "", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/i0;", "color", "g", "()J", "o", "(J)V", "j", "()I", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/j1;", "getStyle-TiuSbCo", "u", "style", "w", "v", "strokeWidth", "Landroidx/compose/ui/graphics/z1;", "m", "k", "strokeCap", "Landroidx/compose/ui/graphics/a2;", "p", "n", "strokeJoin", "q", "t", "strokeMiterLimit", "Landroidx/compose/ui/graphics/t0;", "A", "l", "filterQuality", "s", "()Landroid/graphics/Shader;", "z", "(Landroid/graphics/Shader;)V", "shader", "()Landroidx/compose/ui/graphics/j0;", "f", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Paint internalPaint;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int _blendMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Shader internalShader;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private j0 internalColorFilter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l1 pathEffect;

    public l(Paint paint) {
        this.internalPaint = paint;
        this._blendMode = x.INSTANCE.B();
    }

    @Override // androidx.compose.ui.graphics.i1
    public int A() {
        return m.e(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    public float a() {
        return m.c(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void c(float f6) {
        m.k(this.internalPaint, f6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void d(int i6) {
        if (x.G(this._blendMode, i6)) {
            return;
        }
        this._blendMode = i6;
        m.l(this.internalPaint, i6);
    }

    @Override // androidx.compose.ui.graphics.i1
    /* JADX INFO: renamed from: e, reason: from getter */
    public j0 getInternalColorFilter() {
        return this.internalColorFilter;
    }

    @Override // androidx.compose.ui.graphics.i1
    public void f(j0 j0Var) {
        this.internalColorFilter = j0Var;
        m.n(this.internalPaint, j0Var);
    }

    @Override // androidx.compose.ui.graphics.i1
    public long g() {
        return m.d(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    /* JADX INFO: renamed from: j, reason: from getter */
    public int get_blendMode() {
        return this._blendMode;
    }

    @Override // androidx.compose.ui.graphics.i1
    public void k(int i6) {
        m.r(this.internalPaint, i6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void l(int i6) {
        m.o(this.internalPaint, i6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public int m() {
        return m.f(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void n(int i6) {
        m.s(this.internalPaint, i6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void o(long j6) {
        m.m(this.internalPaint, j6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public int p() {
        return m.g(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    public float q() {
        return m.h(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    /* JADX INFO: renamed from: r, reason: from getter */
    public Paint getInternalPaint() {
        return this.internalPaint;
    }

    @Override // androidx.compose.ui.graphics.i1
    /* JADX INFO: renamed from: s, reason: from getter */
    public Shader getInternalShader() {
        return this.internalShader;
    }

    @Override // androidx.compose.ui.graphics.i1
    public void t(float f6) {
        m.t(this.internalPaint, f6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void u(int i6) {
        m.v(this.internalPaint, i6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void v(float f6) {
        m.u(this.internalPaint, f6);
    }

    @Override // androidx.compose.ui.graphics.i1
    public float w() {
        return m.i(this.internalPaint);
    }

    @Override // androidx.compose.ui.graphics.i1
    public void x(l1 l1Var) {
        m.p(this.internalPaint, l1Var);
        this.pathEffect = l1Var;
    }

    @Override // androidx.compose.ui.graphics.i1
    /* JADX INFO: renamed from: y, reason: from getter */
    public l1 getPathEffect() {
        return this.pathEffect;
    }

    @Override // androidx.compose.ui.graphics.i1
    public void z(Shader shader) {
        this.internalShader = shader;
        m.q(this.internalPaint, shader);
    }

    public l() {
        this(m.j());
    }
}
