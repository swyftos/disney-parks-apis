package W1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: ViewGroupOverlayApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class v implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f12613a;

    v(ViewGroup viewGroup) {
        this.f12613a = viewGroup.getOverlay();
    }

    @Override // W1.z
    public void a(Drawable drawable) {
        this.f12613a.add(drawable);
    }

    @Override // W1.z
    public void b(Drawable drawable) {
        this.f12613a.remove(drawable);
    }

    @Override // W1.w
    public void c(View view) {
        this.f12613a.add(view);
    }

    @Override // W1.w
    public void d(View view) {
        this.f12613a.remove(view);
    }
}
