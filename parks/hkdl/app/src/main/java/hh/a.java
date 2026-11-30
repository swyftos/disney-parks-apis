package hh;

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
import ph.l;
import ug.k;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public class a implements k<ByteBuffer, c> {
    private static final C0186a f = new C0186a();
    private static final b g = new b();
    private final Context a;
    private final List<ImageHeaderParser> b;
    private final b c;
    private final C0186a d;
    private final hh.b e;

    /* JADX INFO: renamed from: hh.a$a, reason: collision with other inner class name */
    static class C0186a {
        C0186a() {
        }

        qg.a a(qg.a.InterfaceC0236a interfaceC0236a, qg.c cVar, ByteBuffer byteBuffer, int i) {
            return new qg.e(interfaceC0236a, cVar, byteBuffer, i);
        }
    }

    static class b {
        private final Queue<qg.d> a = l.f(0);

        b() {
        }

        synchronized qg.d a(ByteBuffer byteBuffer) {
            qg.d dVarPoll;
            try {
                dVarPoll = this.a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new qg.d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(qg.d dVar) {
            dVar.a();
            this.a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, xg.d dVar, xg.b bVar) {
        this(context, list, dVar, bVar, g, f);
    }

    private e c(ByteBuffer byteBuffer, int i, int i2, qg.d dVar, ug.i iVar) {
        StringBuilder sb;
        long jB = ph.g.b();
        try {
            qg.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = iVar.c(i.a) == ug.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                qg.a aVarA = this.d.a(this.e, cVarC, byteBuffer, e(cVarC, i, i2));
                aVarA.b(config);
                aVarA.a();
                Bitmap bitmapF = aVarA.f();
                if (bitmapF == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.a, aVarA, ch.c.c(), i, i2, bitmapF));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + ph.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(ph.g.a(jB));
            LogInstrumentation.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                LogInstrumentation.v("BufferGifDecoder", "Decoded GIF from stream in " + ph.g.a(jB));
            }
            throw th2;
        }
    }

    private static int e(qg.c cVar, int i, int i2) {
        int iMin = Math.min(cVar.a() / i2, cVar.d() / i);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            LogInstrumentation.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // ug.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e b(ByteBuffer byteBuffer, int i, int i2, ug.i iVar) {
        qg.d dVarA = this.c.a(byteBuffer);
        try {
            return c(byteBuffer, i, i2, dVarA, iVar);
        } finally {
            this.c.b(dVarA);
        }
    }

    @Override // ug.k
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, ug.i iVar) throws IOException {
        return !((Boolean) iVar.c(i.b)).booleanValue() && com.bumptech.glide.load.a.g(this.b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, xg.d dVar, xg.b bVar, b bVar2, C0186a c0186a) {
        this.a = context.getApplicationContext();
        this.b = list;
        this.d = c0186a;
        this.e = new hh.b(dVar, bVar);
        this.c = bVar2;
    }
}
