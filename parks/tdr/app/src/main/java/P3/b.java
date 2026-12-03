package P3;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: compiled from: DrawableCrossFadeTransition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements d<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3726b;

    public b(int i5, boolean z4) {
        this.f3725a = i5;
        this.f3726b = z4;
    }

    @Override // P3.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableF = aVar.f();
        if (drawableF == null) {
            drawableF = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableF, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f3726b);
        transitionDrawable.startTransition(this.f3725a);
        aVar.b(transitionDrawable);
        return true;
    }
}
