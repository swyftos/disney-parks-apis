package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import p098u.n0;

/* JADX INFO: compiled from: PreviewViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Size f7766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FrameLayout f7767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f7768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7769d = false;

    /* JADX INFO: compiled from: PreviewViewImplementation.java */
    interface a {
        void a();
    }

    i(FrameLayout frameLayout, e eVar) {
        this.f7767b = frameLayout;
        this.f7768c = eVar;
    }

    Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        return this.f7768c.a(bitmapC, new Size(this.f7767b.getWidth(), this.f7767b.getHeight()), this.f7767b.getLayoutDirection());
    }

    abstract View b();

    abstract Bitmap c();

    abstract void d();

    abstract void e();

    void f() {
        this.f7769d = true;
        h();
    }

    abstract void g(n0 n0Var, a aVar);

    void h() {
        View viewB = b();
        if (viewB == null || !this.f7769d) {
            return;
        }
        this.f7768c.s(new Size(this.f7767b.getWidth(), this.f7767b.getHeight()), this.f7767b.getLayoutDirection(), viewB);
    }

    abstract com.google.common.util.concurrent.f<Void> i();
}
