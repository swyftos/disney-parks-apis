package androidx.media3.exoplayer.mediacodec;

import K0.y;
import N0.G;
import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultMediaCodecAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10933b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10934c = true;

    public g(Context context) {
        this.f10932a = context;
    }

    private boolean b() {
        int i5 = G.f3052a;
        if (i5 >= 31) {
            return true;
        }
        Context context = this.f10932a;
        return context != null && i5 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // androidx.media3.exoplayer.mediacodec.h.b
    public h a(h.a aVar) throws IOException {
        int i5;
        if (G.f3052a < 23 || !((i5 = this.f10933b) == 1 || (i5 == 0 && b()))) {
            return new q.b().a(aVar);
        }
        int i6 = y.i(aVar.f10937c.f1908n);
        N0.m.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + G.p0(i6));
        b.C0118b c0118b = new b.C0118b(i6);
        c0118b.e(this.f10934c);
        return c0118b.a(aVar);
    }
}
