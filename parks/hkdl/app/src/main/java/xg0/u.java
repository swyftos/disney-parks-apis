package xg0;

import android.media.Image;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class u {
    public final /* synthetic */ j3 a;

    public u(j3 j3Var) {
        this.a = j3Var;
    }

    public final void a(Image image) {
        image.close();
        int iDecrementAndGet = this.a.e.decrementAndGet();
        zg0.e.k(this, "[close] Active images: {}", Integer.valueOf(iDecrementAndGet));
        if (iDecrementAndGet != 0 || !this.a.f.get()) {
            this.a.d.c();
        } else {
            zg0.e.g(this, "Closing image reader", new Object[0]);
            this.a.a();
        }
    }
}
