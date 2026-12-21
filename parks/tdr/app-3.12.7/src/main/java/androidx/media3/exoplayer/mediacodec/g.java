package androidx.media3.exoplayer.mediacodec;

import J0.y;
import M0.G;
import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultMediaCodecAdapterFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g implements h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20285b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20286c = true;

    public g(Context context) {
        this.f20284a = context;
    }

    private boolean b() {
        int i10 = G.f7399a;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f20284a;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // androidx.media3.exoplayer.mediacodec.h.b
    public h a(h.a aVar) throws IOException {
        int i10;
        if (G.f7399a < 23 || !((i10 = this.f20285b) == 1 || (i10 == 0 && b()))) {
            return new q.b().a(aVar);
        }
        int i11 = y.i(aVar.f20289c.f3463n);
        M0.m.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + G.p0(i11));
        b.C0234b c0234b = new b.C0234b(i11);
        c0234b.e(this.f20286c);
        return c0234b.a(aVar);
    }
}
