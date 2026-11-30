package q6;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import java.io.IOException;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class j implements m.b {
    private final Context b;
    private final com.google.common.base.w<HandlerThread> c;
    private final com.google.common.base.w<HandlerThread> d;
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

    private boolean e() {
        if (Build.VERSION.SDK_INT >= 31) {
            return true;
        }
        Context context = this.b;
        return context != null && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // q6.m.b
    public m a(m.a aVar) throws IOException {
        com.google.common.base.w<HandlerThread> wVar;
        int i = this.e;
        if (i != 1 && (i != 0 || !e())) {
            return new c0.b().a(aVar);
        }
        int iK = x5.v.k(aVar.c.o);
        z5.v.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + t0.w0(iK));
        com.google.common.base.w<HandlerThread> wVar2 = this.c;
        c.b bVar = (wVar2 == null || (wVar = this.d) == null) ? new c.b(iK) : new c.b(wVar2, wVar);
        bVar.f(this.f);
        return bVar.a(aVar);
    }

    public j c() {
        this.e = 2;
        return this;
    }

    public j d() {
        this.e = 1;
        return this;
    }

    public j(Context context) {
        this(context, null, null);
    }

    public j(Context context, com.google.common.base.w<HandlerThread> wVar, com.google.common.base.w<HandlerThread> wVar2) {
        this.b = context;
        this.e = 0;
        this.f = true;
        this.c = wVar;
        this.d = wVar2;
    }
}
