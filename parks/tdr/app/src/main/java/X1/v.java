package X1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: ViewGroupOverlayApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class v implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f5118a;

    v(ViewGroup viewGroup) {
        this.f5118a = viewGroup.getOverlay();
    }

    @Override // X1.z
    public void a(Drawable drawable) {
        this.f5118a.add(drawable);
    }

    @Override // X1.z
    public void b(Drawable drawable) {
        this.f5118a.remove(drawable);
    }

    @Override // X1.w
    public void c(View view) {
        this.f5118a.add(view);
    }

    @Override // X1.w
    public void d(View view) {
        this.f5118a.remove(view);
    }
}
