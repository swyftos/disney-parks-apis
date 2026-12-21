package N3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: ImageViewTarget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class e<Z> extends j<ImageView, Z> implements O3.d.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Animatable f9231h;

    public e(ImageView imageView) {
        super(imageView);
    }

    private void p(Z z10) {
        if (!(z10 instanceof Animatable)) {
            this.f9231h = null;
            return;
        }
        Animatable animatable = (Animatable) z10;
        this.f9231h = animatable;
        animatable.start();
    }

    private void s(Z z10) {
        q(z10);
        p(z10);
    }

    @Override // O3.d.a
    public void b(Drawable drawable) {
        ((ImageView) this.f9236a).setImageDrawable(drawable);
    }

    @Override // N3.i
    public void c(Z z10, O3.d<? super Z> dVar) {
        if (dVar == null || !dVar.a(z10, this)) {
            s(z10);
        } else {
            p(z10);
        }
    }

    @Override // O3.d.a
    public Drawable d() {
        return ((ImageView) this.f9236a).getDrawable();
    }

    @Override // N3.j, N3.a, N3.i
    public void e(Drawable drawable) {
        super.e(drawable);
        s(null);
        b(drawable);
    }

    @Override // N3.j, N3.a, N3.i
    public void g(Drawable drawable) {
        super.g(drawable);
        Animatable animatable = this.f9231h;
        if (animatable != null) {
            animatable.stop();
        }
        s(null);
        b(drawable);
    }

    @Override // N3.a, N3.i
    public void j(Drawable drawable) {
        super.j(drawable);
        s(null);
        b(drawable);
    }

    @Override // N3.a, com.bumptech.glide.manager.k
    public void o() {
        Animatable animatable = this.f9231h;
        if (animatable != null) {
            animatable.start();
        }
    }

    protected abstract void q(Z z10);

    @Override // N3.a, com.bumptech.glide.manager.k
    public void w() {
        Animatable animatable = this.f9231h;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
