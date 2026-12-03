package X1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: ViewOverlayApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f5119a;

    y(View view) {
        this.f5119a = view.getOverlay();
    }

    @Override // X1.z
    public void a(Drawable drawable) {
        this.f5119a.add(drawable);
    }

    @Override // X1.z
    public void b(Drawable drawable) {
        this.f5119a.remove(drawable);
    }
}
