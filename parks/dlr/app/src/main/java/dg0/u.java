package dg0;

import android.media.Image;

/* JADX INFO: loaded from: classes8.dex */
public final class u {
    public final /* synthetic */ k3 a;

    public u(k3 k3Var) {
        this.a = k3Var;
    }

    public final void a(Image image) {
        image.close();
        int iDecrementAndGet = this.a.e.decrementAndGet();
        com.microblink.blinkcard.util.b.k(this, "[close] Active images: {}", Integer.valueOf(iDecrementAndGet));
        if (iDecrementAndGet != 0 || !this.a.f.get()) {
            this.a.d.c();
        } else {
            com.microblink.blinkcard.util.b.g(this, "Closing image reader", new Object[0]);
            this.a.a();
        }
    }
}
