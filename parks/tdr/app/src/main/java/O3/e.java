package O3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: ImageViewTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class e<Z> extends j<ImageView, Z> implements P3.d.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animatable f3593h;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void p(Z z4) {
        if (!(z4 instanceof Animatable)) {
            this.f3593h = null;
            return;
        }
        Animatable animatable = (Animatable) z4;
        this.f3593h = animatable;
        animatable.start();
    }

    private void s(Z z4) {
        q(z4);
        p(z4);
    }

    @Override // P3.d.a
    public void b(Drawable drawable) {
        ((ImageView) this.f3598a).setImageDrawable(drawable);
    }

    @Override // O3.i
    public void d(Z z4, P3.d<? super Z> dVar) {
        if (dVar == null || !dVar.a(z4, this)) {
            s(z4);
        } else {
            p(z4);
        }
    }

    @Override // P3.d.a
    public Drawable f() {
        return ((ImageView) this.f3598a).getDrawable();
    }

    @Override // O3.j, O3.a, O3.i
    public void g(Drawable drawable) {
        super.g(drawable);
        s(null);
        b(drawable);
    }

    @Override // O3.j, O3.a, O3.i
    public void i(Drawable drawable) {
        super.i(drawable);
        Animatable animatable = this.f3593h;
        if (animatable != null) {
            animatable.stop();
        }
        s(null);
        b(drawable);
    }

    @Override // O3.a, O3.i
    public void j(Drawable drawable) {
        super.j(drawable);
        s(null);
        b(drawable);
    }

    @Override // O3.a, com.bumptech.glide.manager.k
    public void o() {
        Animatable animatable = this.f3593h;
        if (animatable != null) {
            animatable.start();
        }
    }

    protected abstract void q(Z z4);

    @Override // O3.a, com.bumptech.glide.manager.k
    public void w() {
        Animatable animatable = this.f3593h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
