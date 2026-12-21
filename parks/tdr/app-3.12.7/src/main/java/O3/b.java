package O3;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: compiled from: DrawableCrossFadeTransition.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements d<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9467b;

    public b(int i10, boolean z10) {
        this.f9466a = i10;
        this.f9467b = z10;
    }

    @Override // O3.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, d.a aVar) {
        Drawable drawableD = aVar.d();
        if (drawableD == null) {
            drawableD = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableD, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f9467b);
        transitionDrawable.startTransition(this.f9466a);
        aVar.b(transitionDrawable);
        return true;
    }
}
