package I3;

import Q3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* JADX INFO: compiled from: ByteBufferGifDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a implements p291w3.j<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C0043a f2724f = new C0043a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f2725g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ImageHeaderParser> f2727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f2728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C0043a f2729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final I3.b f2730e;

    /* JADX INFO: renamed from: I3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class C0043a {
        C0043a() {
        }

        p278v3.a a(p278v3.a.InterfaceC0540a interfaceC0540a, p278v3.c cVar, ByteBuffer byteBuffer, int i10) {
            return new p278v3.e(interfaceC0540a, cVar, byteBuffer, i10);
        }
    }

    /* JADX INFO: compiled from: ByteBufferGifDecoder.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<p278v3.d> f2731a = l.g(0);

        b() {
        }

        synchronized p278v3.d a(ByteBuffer byteBuffer) {
            p278v3.d dVarPoll;
            try {
                dVarPoll = this.f2731a.poll();
                if (dVarPoll == null) {
                    dVarPoll = new p278v3.d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return dVarPoll.p(byteBuffer);
        }

        synchronized void b(p278v3.d dVar) {
            dVar.a();
            this.f2731a.offer(dVar);
        }
    }

    public a(Context context, List<ImageHeaderParser> list, p330z3.d dVar, p330z3.b bVar) {
        this(context, list, dVar, bVar, f2725g, f2724f);
    }

    private e c(ByteBuffer byteBuffer, int i10, int i11, p278v3.d dVar, p291w3.h hVar) {
        StringBuilder sb2;
        long jB = Q3.g.b();
        try {
            p278v3.c cVarC = dVar.c();
            if (cVarC.b() > 0 && cVarC.c() == 0) {
                Bitmap.Config config = hVar.c(i.f2771a) == p291w3.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                p278v3.a aVarA = this.f2729d.a(this.f2730e, cVarC, byteBuffer, e(cVarC, i10, i11));
                aVarA.d(config);
                aVarA.b();
                Bitmap bitmapA = aVarA.a();
                if (bitmapA == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb2 = new StringBuilder();
                    }
                    return null;
                }
                e eVar = new e(new c(this.f2726a, aVarA, E3.c.c(), i10, i11, bitmapA));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + Q3.g.a(jB));
                }
                return eVar;
            }
            if (!Log.isLoggable("BufferGifDecoder", 2)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append("Decoded GIF from stream in ");
            sb2.append(Q3.g.a(jB));
            Log.v("BufferGifDecoder", sb2.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + Q3.g.a(jB));
            }
            throw th;
        }
    }

    private static int e(p278v3.c cVar, int i10, int i11) {
        int iMin = Math.min(cVar.a() / i11, cVar.d() / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i10 + "x" + i11 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return iMax;
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e a(ByteBuffer byteBuffer, int i10, int i11, p291w3.h hVar) {
        p278v3.d dVarA = this.f2728c.a(byteBuffer);
        try {
            return c(byteBuffer, i10, i11, dVarA, hVar);
        } finally {
            this.f2728c.b(dVarA);
        }
    }

    @Override // p291w3.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, p291w3.h hVar) throws IOException {
        return !((Boolean) hVar.c(i.f2772b)).booleanValue() && com.bumptech.glide.load.a.g(this.f2727b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    a(Context context, List<ImageHeaderParser> list, p330z3.d dVar, p330z3.b bVar, b bVar2, C0043a c0043a) {
        this.f2726a = context.getApplicationContext();
        this.f2727b = list;
        this.f2729d = c0043a;
        this.f2730e = new I3.b(dVar, bVar);
        this.f2728c = bVar2;
    }
}
