package gh;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class n {
    public static final xg.g<xg.b> f = xg.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", xg.b.DEFAULT);
    public static final xg.g<xg.i> g = xg.g.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    @Deprecated
    public static final xg.g<m> h = m.h;
    public static final xg.g<Boolean> i;
    public static final xg.g<Boolean> j;
    private static final Set<String> k;
    private static final b l;
    private static final Set<ImageHeaderParser.ImageType> m;
    private static final Queue<BitmapFactory.Options> n;
    private final ah.d a;
    private final DisplayMetrics b;
    private final ah.b c;
    private final List<ImageHeaderParser> d;
    private final s e = s.b();

    class a implements b {
        a() {
        }

        @Override // gh.n.b
        public void a() {
        }

        @Override // gh.n.b
        public void b(ah.d dVar, Bitmap bitmap) {
        }
    }

    public interface b {
        void a();

        void b(ah.d dVar, Bitmap bitmap) throws IOException;
    }

    static {
        Boolean bool = Boolean.FALSE;
        i = xg.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        j = xg.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        l = new a();
        m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        n = sh.l.f(0);
    }

    public n(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, ah.d dVar, ah.b bVar) {
        this.d = list;
        this.b = (DisplayMetrics) sh.k.d(displayMetrics);
        this.a = (ah.d) sh.k.d(dVar);
        this.c = (ah.b) sh.k.d(bVar);
    }

    private static int a(double d) {
        int iL = l(d);
        int iX = x(((double) iL) * d);
        return x((d / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(t tVar, xg.b bVar, boolean z, boolean z2, BitmapFactory.Options options, int i2, int i3) {
        boolean zHasAlpha;
        if (this.e.i(i2, i3, options, z, z2)) {
            return;
        }
        if (bVar == xg.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = tVar.d().hasAlpha();
        } catch (IOException e) {
            if (Log.isLoggable("Downsampler", 3)) {
                LogInstrumentation.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, t tVar, b bVar, ah.d dVar, m mVar, int i2, int i3, int i4, int i5, int i10, BitmapFactory.Options options) throws IOException {
        int i11;
        int i12;
        int i13;
        int iFloor;
        int iFloor2;
        if (i3 <= 0 || i4 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                LogInstrumentation.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i5 + "x" + i10 + "]");
                return;
            }
            return;
        }
        if (r(i2)) {
            i12 = i3;
            i11 = i4;
        } else {
            i11 = i3;
            i12 = i4;
        }
        float fB = mVar.b(i11, i12, i5, i10);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + mVar + ", source: [" + i3 + "x" + i4 + "], target: [" + i5 + "x" + i10 + "]");
        }
        m.g gVarA = mVar.a(i11, i12, i5, i10);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f2 = i11;
        float f3 = i12;
        int i14 = i11;
        int i15 = i12;
        int iX = i14 / x(fB * f2);
        int iX2 = i15 / x(fB * f3);
        m.g gVar = m.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i13 = 0;
            iFloor = (int) Math.ceil(f2 / fMin);
            iFloor2 = (int) Math.ceil(f3 / fMin);
            int i16 = iMax / 8;
            if (i16 > 0) {
                iFloor /= i16;
                iFloor2 /= i16;
            }
        } else {
            i13 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f4 = iMax;
                iFloor = (int) Math.floor(f2 / f4);
                iFloor2 = (int) Math.floor(f3 / f4);
            } else if (imageType.isWebp()) {
                float f5 = iMax;
                iFloor = Math.round(f2 / f5);
                iFloor2 = Math.round(f3 / f5);
            } else if (i14 % iMax == 0 && i15 % iMax == 0) {
                iFloor = i14 / iMax;
                iFloor2 = i15 / iMax;
            } else {
                int[] iArrM = m(tVar, options, bVar, dVar);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = mVar.b(iFloor, iFloor2, i5, i10);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            int i17 = i13;
            options.inTargetDensity = i17;
            options.inDensity = i17;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            LogInstrumentation.v("Downsampler", "Calculate scaling, source: [" + i3 + "x" + i4 + "], degreesToRotate: " + i2 + ", target: [" + i5 + "x" + i10 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private zg.v<Bitmap> e(t tVar, int i2, int i3, xg.h hVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.c.c(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        xg.b bVar2 = (xg.b) hVar.c(f);
        xg.i iVar = (xg.i) hVar.c(g);
        m mVar = (m) hVar.c(m.h);
        boolean zBooleanValue = ((Boolean) hVar.c(i)).booleanValue();
        xg.g<Boolean> gVar = j;
        try {
            return e.d(h(tVar, optionsK, mVar, bVar2, iVar, hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue(), i2, i3, zBooleanValue, bVar), this.a);
        } finally {
            v(optionsK);
            this.c.put(bArr);
        }
    }

    private Bitmap h(t tVar, BitmapFactory.Options options, m mVar, xg.b bVar, xg.i iVar, boolean z, int i2, int i3, boolean z2, b bVar2) throws IOException {
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jB = sh.g.b();
        int[] iArrM = m(tVar, options, bVar2, this.a);
        int i4 = iArrM[0];
        int i5 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z3 = (i4 == -1 || i5 == -1) ? false : z;
        int iB = tVar.b();
        int iJ = a0.j(iB);
        boolean zM = a0.m(iB);
        int i10 = i2;
        if (i10 == Integer.MIN_VALUE) {
            i10 = r(iJ) ? i5 : i4;
        }
        if (i3 == -2147483648) {
            i3 = r(iJ) ? i4 : i5;
        }
        ImageHeaderParser.ImageType imageTypeD = tVar.d();
        c(imageTypeD, tVar, bVar2, this.a, mVar, iJ, i4, i5, i10, i3, options);
        int i11 = i10;
        int i12 = i3;
        b(tVar, bVar, z3, zM, options, i11, i12);
        if (z(imageTypeD)) {
            if (i4 < 0 || i5 < 0 || !z2) {
                float f2 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i13 = options.inSampleSize;
                float f3 = i4;
                float f4 = i13;
                int iCeil = (int) Math.ceil(f3 / f4);
                int iCeil2 = (int) Math.ceil(i5 / f4);
                int iRound2 = Math.round(iCeil * f2);
                iRound = Math.round(iCeil2 * f2);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    LogInstrumentation.v(str, "Calculated target [" + iRound2 + "x" + iRound + "] for source [" + i4 + "x" + i5 + "], sampleSize: " + i13 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f2);
                }
                i11 = iRound2;
            } else {
                str = "Downsampler";
                iRound = i12;
            }
            if (i11 > 0 && iRound > 0) {
                y(options, this.a, i11, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (iVar != null) {
            options.inPreferredColorSpace = ColorSpace.get((iVar == xg.i.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(tVar, options, bVar2, this.a);
        bVar2.b(this.a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i4, i5, str2, options, bitmapI, i2, i3, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.b.densityDpi);
        Bitmap bitmapN = a0.n(this.a, bitmapI, iB);
        if (!bitmapI.equals(bitmapN)) {
            this.a.c(bitmapI);
        }
        return bitmapN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Bitmap i(gh.t r5, android.graphics.BitmapFactory.Options r6, gh.n.b r7, ah.d r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r6.inJustDecodeBounds
            if (r1 != 0) goto Lc
            r7.a()
            r5.a()
        Lc:
            int r1 = r6.outWidth
            int r2 = r6.outHeight
            java.lang.String r3 = r6.outMimeType
            java.util.concurrent.locks.Lock r4 = gh.a0.i()
            r4.lock()
            android.graphics.Bitmap r5 = r5.c(r6)     // Catch: java.lang.IllegalArgumentException -> L25 java.lang.Throwable -> L47
        L1d:
            java.util.concurrent.locks.Lock r6 = gh.a0.i()
            r6.unlock()
            return r5
        L25:
            r4 = move-exception
            java.io.IOException r1 = u(r4, r1, r2, r3, r6)     // Catch: java.lang.Throwable -> L47
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L36
            java.lang.String r2 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            com.newrelic.agent.android.instrumentation.LogInstrumentation.d(r0, r2, r1)     // Catch: java.lang.Throwable -> L47
        L36:
            android.graphics.Bitmap r0 = r6.inBitmap     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L46
            r8.c(r0)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            r0 = 0
            r6.inBitmap = r0     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            android.graphics.Bitmap r5 = i(r5, r6, r7, r8)     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L47
            goto L1d
        L45:
            throw r1     // Catch: java.lang.Throwable -> L47
        L46:
            throw r1     // Catch: java.lang.Throwable -> L47
        L47:
            r5 = move-exception
            java.util.concurrent.locks.Lock r6 = gh.a0.i()
            r6.unlock()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: gh.n.i(gh.t, android.graphics.BitmapFactory$Options, gh.n$b, ah.d):android.graphics.Bitmap");
    }

    @TargetApi(19)
    private static String j(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    private static synchronized BitmapFactory.Options k() {
        BitmapFactory.Options optionsPoll;
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d) {
        if (d > 1.0d) {
            d = 1.0d / d;
        }
        return (int) Math.round(d * 2.147483647E9d);
    }

    private static int[] m(t tVar, BitmapFactory.Options options, b bVar, ah.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(tVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i2) {
        return i2 == 90 || i2 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i2;
        int i3 = options.inTargetDensity;
        return i3 > 0 && (i2 = options.inDensity) > 0 && i3 != i2;
    }

    private static void t(int i2, int i3, String str, BitmapFactory.Options options, Bitmap bitmap, int i4, int i5, long j2) {
        LogInstrumentation.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i2 + "x" + i3 + "] " + str + " with inBitmap " + n(options) + " for [" + i4 + "x" + i5 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + sh.g.a(j2));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i2, int i3, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i2 + ", outHeight: " + i3 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = n;
        synchronized (queue) {
            queue.offer(options);
        }
    }

    private static void w(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.inPreferredColorSpace = null;
        options.outColorSpace = null;
        options.outConfig = null;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    private static int x(double d) {
        return (int) (d + 0.5d);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, ah.d dVar, int i2, int i3) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = dVar.e(i2, i3, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public zg.v<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i2, int i3, xg.h hVar) throws IOException {
        return e(new t.c(parcelFileDescriptor, this.d, this.c), i2, i3, hVar, l);
    }

    public zg.v<Bitmap> f(InputStream inputStream, int i2, int i3, xg.h hVar, b bVar) throws IOException {
        return e(new t.b(inputStream, this.d, this.c), i2, i3, hVar, bVar);
    }

    public zg.v<Bitmap> g(ByteBuffer byteBuffer, int i2, int i3, xg.h hVar) throws IOException {
        return e(new t.a(byteBuffer, this.d, this.c), i2, i3, hVar, l);
    }

    public boolean o(ParcelFileDescriptor parcelFileDescriptor) {
        return ParcelFileDescriptorRewinder.c();
    }

    public boolean p(InputStream inputStream) {
        return true;
    }

    public boolean q(ByteBuffer byteBuffer) {
        return true;
    }
}
