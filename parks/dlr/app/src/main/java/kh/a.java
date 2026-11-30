package kh;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import sh.l;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class a implements xg.j<ByteBuffer, c> {
    private static final C0249a f = new C0249a();
    private static final b g = new b();
    private final Context a;
    private final List<ImageHeaderParser> b;
    private final b c;
    private final C0249a d;
    private final kh.b e;

    /* JADX INFO: renamed from: kh.a$a, reason: collision with other inner class name */
    static class C0249a {
        C0249a() {
        }

        vg.a a(vg.a.InterfaceC0324a interfaceC0324a, vg.c cVar, ByteBuffer byteBuffer, int i) {
            return new vg.e(interfaceC0324a, cVar, byteBuffer, i);
        }
    }

    static class b {
        private final Queue<vg.d> a = l.f(0);

        b() {
        }

        synchronized vg.d a(ByteBuffer byteBuffer) {
            vg.d dVarPoll;
            try {
                dVarPoll = this.a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new vg.d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(vg.d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, ah.d dVar, ah.b bVar) {
        this(context, list, dVar, bVar, g, f);
    }

    private e c(ByteBuffer byteBuffer, int i, int i2, vg.d dVar, xg.h hVar) {
        StringBuilder sb;
        long jB = sh.g.b();
        try {
            vg.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.a) == xg.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                vg.a aVarA = this.d.a(this.e, cVarC, byteBuffer, e(cVarC, i, i2));
                aVarA.b(config);
                aVarA.a();
                Bitmap bitmapF = aVarA.f();
                if (bitmapF == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.a, aVarA, fh.c.c(), i, i2, bitmapF));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + sh.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(sh.g.a(jB));
            LogInstrumentation.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + sh.g.a(jB));
            }
            throw th2;
        }
    }

    private static int e(vg.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.a() / i2, cVar.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            LogInstrumentation.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // xg.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i, int i2, xg.h hVar) {
        vg.d dVarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, dVarA, hVar);
        } finally {
            this.c.b(dVarA);
        }
    }

    @Override // xg.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, xg.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, ah.d dVar, ah.b bVar, b bVar2, C0249a c0249a) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = c0249a;
        this.e = new kh.b(dVar, bVar);
        this.c = bVar2;
    }
}
