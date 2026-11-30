package u6;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import h6.q0;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j implements m.b {
    private final Context b;
    private final com.google.common.base.z<HandlerThread> c;
    private final com.google.common.base.z<HandlerThread> d;
    private int e;
    private boolean f;

    @Deprecated
    public j() {
        this.e = 0;
        this.f = true;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    private boolean c() {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        Context context = this.b;
        return context != null && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // u6.m.b
    public m b(m.a aVar) throws IOException {
        com.google.common.base.z<HandlerThread> zVar;
        int i = this.e;
        if (i != 1 && (i != 0 || !c())) {
            return new c0.b().b(aVar);
        }
        int iK = e6.v.k(aVar.c.o);
        h6.t.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + q0.w0(iK));
        com.google.common.base.z<HandlerThread> zVar2 = this.c;
        c.b bVar = (zVar2 == null || (zVar = this.d) == null) ? new c.b(iK) : new c.b(zVar2, zVar);
        bVar.f(this.f);
        return bVar.b(aVar);
    }

    public j(Context context) {
        this(context, null, null);
    }

    public j(Context context, com.google.common.base.z<HandlerThread> zVar, com.google.common.base.z<HandlerThread> zVar2) {
        this.b = context;
        this.e = 0;
        this.f = true;
        this.c = zVar;
        this.d = zVar2;
    }
}
