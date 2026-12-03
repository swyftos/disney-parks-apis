package J3;

import R3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a implements p116x3.j<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0026a f1421f = new C0026a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f1422g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f1424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f1425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0026a f1426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J3.b f1427e;

    /* JADX INFO: renamed from: J3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C0026a {
        C0026a() {
        }

        p111w3.a a(p111w3.a.InterfaceC0228a interfaceC0228a, p111w3.c cVar, ByteBuffer byteBuffer, int i5) {
            return new p111w3.e(interfaceC0228a, cVar, byteBuffer, i5);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<p111w3.d> f1428a = l.g(0);

        b() {
        }

        synchronized p111w3.d a(ByteBuffer byteBuffer) {
            p111w3.d dVarPoll;
            try {
                dVarPoll = this.f1428a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new p111w3.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(p111w3.d dVar) {
            dVar.a();
            this.f1428a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, A3.d dVar, A3.b bVar) {
        this(context, list, dVar, bVar, f1422g, f1421f);
    }

    private e c(ByteBuffer byteBuffer, int i5, int i6, p111w3.d dVar, p116x3.h hVar) {
        StringBuilder sb;
        long jB = R3.g.b();
        try {
            p111w3.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.f1468a) == p116x3.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                p111w3.a aVarA = this.f1426d.a(this.f1427e, cVarC, byteBuffer, e(cVarC, i5, i6));
                aVarA.d(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.f1423a, aVarA, F3.c.c(), i5, i6, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + R3.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(R3.g.a(jB));
            Log.v("BufferGifDecoder", sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + R3.g.a(jB));
            }
            throw th;
        }
    }

    private static int e(p111w3.c cVar, int i5, int i6) {
        int iMin = Math.min(cVar.a() / i6, cVar.d() / i5);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i5 + "x" + i6 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i5, int i6, p116x3.h hVar) {
        p111w3.d dVarA = this.f1425c.a(byteBuffer);
        try {
            return c(byteBuffer, i5, i6, dVarA, hVar);
        } finally {
            this.f1425c.b(dVarA);
        }
    }

    @Override // p116x3.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, p116x3.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.f1469b)).booleanValue() && com.bumptech.glide.load.a.g(this.f1424b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, A3.d dVar, A3.b bVar, b bVar2, C0026a c0026a) {
        this.f1423a = context.getApplicationContext();
        this.f1424b = list;
        this.f1426d = c0026a;
        this.f1427e = new J3.b(dVar, bVar);
        this.f1425c = bVar2;
    }
}
