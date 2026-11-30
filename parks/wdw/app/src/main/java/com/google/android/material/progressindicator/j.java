package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.progressindicator.a;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public final class j<S extends a> extends g {
    private h<S> r;
    private i<ObjectAnimator> s;
    private Drawable t;

    j(Context context, a aVar, h<S> hVar, i<ObjectAnimator> iVar) {
        super(context, aVar);
        B(hVar);
        A(iVar);
    }

    static j<e> v(Context context, e eVar, b bVar) {
        j<e> jVar = new j<>(context, eVar, bVar, eVar.o == 1 ? new d(context, eVar) : new c(eVar));
        jVar.C(androidx.vectordrawable.graphics.drawable.g.b(context.getResources(), qa0.f.ic_mtrl_arrow_circle, (Resources.Theme) null));
        return jVar;
    }

    static j<n> w(Context context, n nVar, k kVar) {
        return new j<>(context, nVar, kVar, nVar.o == 0 ? new l(nVar) : new m(context, nVar));
    }

    private boolean z() {
        cb0.a aVar = this.c;
        return aVar != null && aVar.a(this.a.getContentResolver()) == BitmapDescriptorFactory.HUE_RED;
    }

    void A(i<ObjectAnimator> iVar) {
        this.s = iVar;
        iVar.e(this);
    }

    void B(h<S> hVar) {
        this.r = hVar;
    }

    public void C(Drawable drawable) {
        this.t = drawable;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Drawable drawable;
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(this.p)) {
            if (z() && (drawable = this.t) != null) {
                drawable.setBounds(getBounds());
                this.t.setTint(this.b.e[0]);
                this.t.draw(canvas);
                return;
            }
            canvas.save();
            this.r.h(canvas, getBounds(), h(), m(), l());
            int i2 = this.b.i;
            int alpha = getAlpha();
            a aVar = this.b;
            boolean z = (aVar instanceof n) || ((aVar instanceof e) && ((e) aVar).s);
            boolean z2 = z && i2 == 0 && !aVar.b(false);
            if (!z2) {
                if (z) {
                    h.a aVar2 = this.s.b.get(0);
                    List<h.a> list = this.s.b;
                    h.a aVar3 = list.get(list.size() - 1);
                    h<S> hVar = this.r;
                    if (hVar instanceof k) {
                        i = i2;
                        hVar.d(canvas, this.n, BitmapDescriptorFactory.HUE_RED, aVar2.a, this.b.f, alpha, i);
                        this.r.d(canvas, this.n, aVar3.b, 1.0f, this.b.f, alpha, i);
                    } else {
                        i = i2;
                        canvas.save();
                        canvas.rotate(aVar3.g);
                        this.r.d(canvas, this.n, aVar3.b, aVar2.a + 1.0f, this.b.f, alpha, i);
                        canvas.restore();
                    }
                }
                for (int i3 = 0; i3 < this.s.b.size(); i3++) {
                    h.a aVar4 = this.s.b.get(i3);
                    aVar4.f = i();
                    this.r.c(canvas, this.n, aVar4, getAlpha());
                    if (i3 <= 0 && !z2 && z) {
                        this.r.d(canvas, this.n, this.s.b.get(i3 - 1).b, aVar4.a, this.b.f, alpha, i);
                    }
                }
                canvas.restore();
            }
            this.r.d(canvas, this.n, BitmapDescriptorFactory.HUE_RED, 1.0f, this.b.f, alpha, 0);
            i = i2;
            while (i3 < this.s.b.size()) {
                h.a aVar5 = this.s.b.get(i3);
                aVar5.f = i();
                this.r.c(canvas, this.n, aVar5, getAlpha());
                if (i3 <= 0) {
                }
            }
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.r.e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.r.f();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean l() {
        return super.l();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean m() {
        return super.m();
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ void o(androidx.vectordrawable.graphics.drawable.b bVar) {
        super.o(bVar);
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean s(boolean z, boolean z2, boolean z3) {
        return super.s(z, z2, z3);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @Override // com.google.android.material.progressindicator.g
    boolean t(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean zT = super.t(z, z2, z3);
        if (z() && (drawable = this.t) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.s.a();
        }
        if (!z || !z3) {
            return zT;
        }
        this.s.g();
        return zT;
    }

    @Override // com.google.android.material.progressindicator.g
    public /* bridge */ /* synthetic */ boolean u(androidx.vectordrawable.graphics.drawable.b bVar) {
        return super.u(bVar);
    }

    i<ObjectAnimator> x() {
        return this.s;
    }

    h<S> y() {
        return this.r;
    }
}
