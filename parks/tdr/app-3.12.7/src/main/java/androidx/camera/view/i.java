package androidx.camera.view;

import android.graphics.Bitmap;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import p261u.n0;

/* JADX INFO: compiled from: PreviewViewImplementation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Size f17118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    FrameLayout f17119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f17120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f17121d = false;

    /* JADX INFO: compiled from: PreviewViewImplementation.java */
    interface a {
        void a();
    }

    i(FrameLayout frameLayout, e eVar) {
        this.f17119b = frameLayout;
        this.f17120c = eVar;
    }

    Bitmap a() {
        Bitmap bitmapC = c();
        if (bitmapC == null) {
            return null;
        }
        return this.f17120c.a(bitmapC, new Size(this.f17119b.getWidth(), this.f17119b.getHeight()), this.f17119b.getLayoutDirection());
    }

    abstract View b();

    abstract Bitmap c();

    abstract void d();

    abstract void e();

    void f() {
        this.f17121d = true;
        h();
    }

    abstract void g(n0 n0Var, a aVar);

    void h() {
        View viewB = b();
        if (viewB == null || !this.f17121d) {
            return;
        }
        this.f17120c.s(new Size(this.f17119b.getWidth(), this.f17119b.getHeight()), this.f17119b.getLayoutDirection(), viewB);
    }

    abstract com.google.common.util.concurrent.f<Void> i();
}
