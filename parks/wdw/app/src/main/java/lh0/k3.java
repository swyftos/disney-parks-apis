package lh0;

import android.media.ImageReader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class k3 {
    public ImageReader a;
    public final x4 b;
    public a c;
    public final z2 d;
    public final AtomicInteger e = new AtomicInteger(0);
    public AtomicBoolean f = new AtomicBoolean(false);
    public long g = 0;
    public final k2 h = new k2(this);
    public final u i = new u(this);

    public k3(x4 x4Var, z2 z2Var) {
        this.d = z2Var;
        this.b = x4Var;
    }

    public final void a() {
        ImageReader imageReader = this.a;
        if (imageReader != null) {
            imageReader.close();
            this.a = null;
        }
    }
}
