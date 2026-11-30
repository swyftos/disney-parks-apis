package xg0;

import android.media.ImageReader;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class j3 {
    public ImageReader a;
    public final w4 b;
    public a c;
    public final y2 d;
    public final AtomicInteger e = new AtomicInteger(0);
    public AtomicBoolean f = new AtomicBoolean(false);
    public long g = 0;
    public final j2 h = new j2(this);
    public final u i = new u(this);

    public j3(w4 w4Var, y2 y2Var) {
        this.d = y2Var;
        this.b = w4Var;
    }

    public final void a() {
        ImageReader imageReader = this.a;
        if (imageReader != null) {
            imageReader.close();
            this.a = null;
        }
    }
}
