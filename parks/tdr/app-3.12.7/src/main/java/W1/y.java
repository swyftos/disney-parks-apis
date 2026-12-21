package W1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: ViewOverlayApi18.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f12614a;

    y(View view) {
        this.f12614a = view.getOverlay();
    }

    @Override // W1.z
    public void a(Drawable drawable) {
        this.f12614a.add(drawable);
    }

    @Override // W1.z
    public void b(Drawable drawable) {
        this.f12614a.remove(drawable);
    }
}
