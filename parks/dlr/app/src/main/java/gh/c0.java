package gh;

import android.annotation.TargetApi;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class c0<T> implements xg.j<T, Bitmap> {
    public static final xg.g<Long> d = xg.g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());
    public static final xg.g<Integer> e = xg.g.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", 2, new b());
    private static final e f = new e();
    private final f<T> a;
    private final ah.d b;
    private final e c;

    class a implements xg.g.b<Long> {
        private final ByteBuffer a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // xg.g.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Long l, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.a) {
                this.a.position(0);
                messageDigest.update(this.a.putLong(l.longValue()).array());
            }
        }
    }

    class b implements xg.g.b<Integer> {
        private final ByteBuffer a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // xg.g.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.a) {
                this.a.position(0);
                messageDigest.update(this.a.putInt(num.intValue()).array());
            }
        }
    }

    private static final class c implements f<AssetFileDescriptor> {
        private c() {
        }

        @Override // gh.c0.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, AssetFileDescriptor assetFileDescriptor) {
            mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    static final class d implements f<ByteBuffer> {

        class a extends MediaDataSource {
            final /* synthetic */ ByteBuffer a;

            a(ByteBuffer byteBuffer) {
                this.a = byteBuffer;
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return this.a.limit();
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr, int i, int i2) {
                if (j >= this.a.limit()) {
                    return -1;
                }
                this.a.position((int) j);
                int iMin = Math.min(i2, this.a.remaining());
                this.a.get(bArr, i, iMin);
                return iMin;
            }
        }

        d() {
        }

        @Override // gh.c0.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ByteBuffer byteBuffer) {
            mediaMetadataRetriever.setDataSource(new a(byteBuffer));
        }
    }

    static class e {
        e() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    interface f<T> {
        void a(MediaMetadataRetriever mediaMetadataRetriever, T t);
    }

    static final class g implements f<ParcelFileDescriptor> {
        g() {
        }

        @Override // gh.c0.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MediaMetadataRetriever mediaMetadataRetriever, ParcelFileDescriptor parcelFileDescriptor) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        }
    }

    private static final class h extends RuntimeException {
        private static final long serialVersionUID = -2556382523004027815L;

        h() {
            super("MediaMetadataRetriever failed to retrieve a frame without throwing, check the adb logs for .*MetadataRetriever.* prior to this exception for details");
        }
    }

    c0(ah.d dVar, f<T> fVar) {
        this(dVar, fVar, f);
    }

    public static xg.j<AssetFileDescriptor, Bitmap> c(ah.d dVar) {
        return new c0(dVar, new c(null));
    }

    public static xg.j<ByteBuffer, Bitmap> d(ah.d dVar) {
        return new c0(dVar, new d());
    }

    private static Bitmap e(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, m mVar) {
        Bitmap bitmapG = (i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE || mVar == m.f) ? null : g(mediaMetadataRetriever, j, i, i2, i3, mVar);
        if (bitmapG == null) {
            bitmapG = f(mediaMetadataRetriever, j, i);
        }
        if (bitmapG != null) {
            return bitmapG;
        }
        throw new h();
    }

    private static Bitmap f(MediaMetadataRetriever mediaMetadataRetriever, long j, int i) {
        return mediaMetadataRetriever.getFrameAtTime(j, i);
    }

    @TargetApi(27)
    private static Bitmap g(MediaMetadataRetriever mediaMetadataRetriever, long j, int i, int i2, int i3, m mVar) {
        try {
            int i4 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(18));
            int i5 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(19));
            int i10 = Integer.parseInt(mediaMetadataRetriever.extractMetadata(24));
            if (i10 == 90 || i10 == 270) {
                i5 = i4;
                i4 = i5;
            }
            float fB = mVar.b(i4, i5, i2, i3);
            return mediaMetadataRetriever.getScaledFrameAtTime(j, i, Math.round(i4 * fB), Math.round(fB * i5));
        } catch (Throwable th2) {
            if (!Log.isLoggable("VideoDecoder", 3)) {
                return null;
            }
            LogInstrumentation.d("VideoDecoder", "Exception trying to decode a scaled frame on oreo+, falling back to a fullsize frame", th2);
            return null;
        }
    }

    public static xg.j<ParcelFileDescriptor, Bitmap> h(ah.d dVar) {
        return new c0(dVar, new g());
    }

    @Override // xg.j
    public zg.v<Bitmap> a(T t, int i, int i2, xg.h hVar) throws IOException {
        long jLongValue = ((Long) hVar.c(d)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) hVar.c(e);
        if (num == null) {
            num = 2;
        }
        m mVar = (m) hVar.c(m.h);
        if (mVar == null) {
            mVar = m.g;
        }
        m mVar2 = mVar;
        MediaMetadataRetriever mediaMetadataRetrieverA = this.c.a();
        try {
            this.a.a(mediaMetadataRetrieverA, t);
            return gh.e.d(e(mediaMetadataRetrieverA, jLongValue, num.intValue(), i, i2, mVar2), this.b);
        } finally {
            mediaMetadataRetrieverA.close();
        }
    }

    @Override // xg.j
    public boolean b(T t, xg.h hVar) {
        return true;
    }

    c0(ah.d dVar, f<T> fVar, e eVar) {
        this.b = dVar;
        this.a = fVar;
        this.c = eVar;
    }
}
