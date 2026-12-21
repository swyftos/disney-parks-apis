package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.ParcelFileDescriptor;
import android.util.DisplayMetrics;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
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

/* JADX INFO: compiled from: Downsampler.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p291w3.g<p291w3.b> f25422f = p291w3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", p291w3.b.f57955c);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p291w3.g<p291w3.i> f25423g = p291w3.g.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final p291w3.g<l> f25424h = l.f25417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p291w3.g<Boolean> f25425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p291w3.g<Boolean> f25426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set<String> f25427k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f25428l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f25429m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f25430n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p330z3.d f25431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f25432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p330z3.b f25433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f25434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f25435e = r.b();

    /* JADX INFO: compiled from: Downsampler.java */
    public interface b {
        void a(p330z3.d dVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f25425i = p291w3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f25426j = p291w3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f25427k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f25428l = new a();
        f25429m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f25430n = Q3.l.g(0);
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, p330z3.d dVar, p330z3.b bVar) {
        this.f25434d = list;
        this.f25432b = (DisplayMetrics) Q3.k.d(displayMetrics);
        this.f25431a = (p330z3.d) Q3.k.d(dVar);
        this.f25433c = (p330z3.b) Q3.k.d(bVar);
    }

    private static int a(double d10) {
        int iL = l(d10);
        int iX = x(((double) iL) * d10);
        return x((d10 / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(s sVar, p291w3.b bVar, boolean z10, boolean z11, BitmapFactory.Options options, int i10, int i11) {
        boolean zHasAlpha;
        if (this.f25435e.g(i10, i11, options, z10, z11)) {
            return;
        }
        if (bVar == p291w3.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = sVar.d().hasAlpha();
        } catch (IOException e10) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e10);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, s sVar, b bVar, p330z3.d dVar, l lVar, int i10, int i11, int i12, int i13, int i14, BitmapFactory.Options options) throws IOException {
        int i15;
        int i16;
        int i17;
        int iFloor;
        int iFloor2;
        if (i11 <= 0 || i12 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i13 + "x" + i14 + "]");
                return;
            }
            return;
        }
        if (r(i10)) {
            i16 = i11;
            i15 = i12;
        } else {
            i15 = i11;
            i16 = i12;
        }
        float fB = lVar.b(i15, i16, i13, i14);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + lVar + ", source: [" + i11 + "x" + i12 + "], target: [" + i13 + "x" + i14 + "]");
        }
        l.g gVarA = lVar.a(i15, i16, i13, i14);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f10 = i15;
        float f11 = i16;
        int i18 = i15;
        int i19 = i16;
        int iX = i18 / x(fB * f10);
        int iX2 = i19 / x(fB * f11);
        l.g gVar = l.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i17 = 0;
            iFloor = (int) Math.ceil(f10 / fMin);
            iFloor2 = (int) Math.ceil(f11 / fMin);
            int i20 = iMax / 8;
            if (i20 > 0) {
                iFloor /= i20;
                iFloor2 /= i20;
            }
        } else {
            i17 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f12 = iMax;
                iFloor = (int) Math.floor(f10 / f12);
                iFloor2 = (int) Math.floor(f11 / f12);
            } else if (imageType.isWebp()) {
                float f13 = iMax;
                iFloor = Math.round(f10 / f13);
                iFloor2 = Math.round(f11 / f13);
            } else if (i18 % iMax == 0 && i19 % iMax == 0) {
                iFloor = i18 / iMax;
                iFloor2 = i19 / iMax;
            } else {
                int[] iArrM = m(sVar, options, bVar, dVar);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = lVar.b(iFloor, iFloor2, i13, i14);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            int i21 = i17;
            options.inTargetDensity = i21;
            options.inDensity = i21;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i11 + "x" + i12 + "], degreesToRotate: " + i10 + ", target: [" + i13 + "x" + i14 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private p317y3.c<Bitmap> e(s sVar, int i10, int i11, p291w3.h hVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f25433c.c(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        p291w3.b bVar2 = (p291w3.b) hVar.c(f25422f);
        p291w3.i iVar = (p291w3.i) hVar.c(f25423g);
        l lVar = (l) hVar.c(l.f25417h);
        boolean zBooleanValue = ((Boolean) hVar.c(f25425i)).booleanValue();
        p291w3.g<Boolean> gVar = f25426j;
        try {
            return e.f(h(sVar, optionsK, lVar, bVar2, iVar, hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue(), i10, i11, zBooleanValue, bVar), this.f25431a);
        } finally {
            v(optionsK);
            this.f25433c.e(bArr);
        }
    }

    private Bitmap h(s sVar, BitmapFactory.Options options, l lVar, p291w3.b bVar, p291w3.i iVar, boolean z10, int i10, int i11, boolean z11, b bVar2) throws IOException {
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jB = Q3.g.b();
        int[] iArrM = m(sVar, options, bVar2, this.f25431a);
        int i12 = iArrM[0];
        int i13 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z12 = (i12 == -1 || i13 == -1) ? false : z10;
        int iC = sVar.c();
        int iJ = A.j(iC);
        boolean zM = A.m(iC);
        int i14 = i10;
        if (i14 == Integer.MIN_VALUE) {
            i14 = r(iJ) ? i13 : i12;
        }
        if (i11 == -2147483648) {
            i11 = r(iJ) ? i12 : i13;
        }
        ImageHeaderParser.ImageType imageTypeD = sVar.d();
        c(imageTypeD, sVar, bVar2, this.f25431a, lVar, iJ, i12, i13, i14, i11, options);
        int i15 = i14;
        int i16 = i11;
        b(sVar, bVar, z12, zM, options, i15, i16);
        if (z(imageTypeD)) {
            if (i12 < 0 || i13 < 0 || !z11) {
                float f10 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i17 = options.inSampleSize;
                float f11 = i12;
                float f12 = i17;
                int iCeil = (int) Math.ceil(f11 / f12);
                int iCeil2 = (int) Math.ceil(i13 / f12);
                int iRound2 = Math.round(iCeil * f10);
                iRound = Math.round(iCeil2 * f10);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound2 + "x" + iRound + "] for source [" + i12 + "x" + i13 + "], sampleSize: " + i17 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f10);
                }
                i15 = iRound2;
            } else {
                str = "Downsampler";
                iRound = i16;
            }
            if (i15 > 0 && iRound > 0) {
                y(options, this.f25431a, i15, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (iVar != null) {
            options.inPreferredColorSpace = ColorSpace.get((iVar == p291w3.i.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(sVar, options, bVar2, this.f25431a);
        bVar2.a(this.f25431a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i12, i13, str2, options, bitmapI, i10, i11, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f25432b.densityDpi);
        Bitmap bitmapN = A.n(this.f25431a, bitmapI, iC);
        if (!bitmapI.equals(bitmapN)) {
            this.f25431a.c(bitmapI);
        }
        return bitmapN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap i(s sVar, BitmapFactory.Options options, b bVar, p330z3.d dVar) throws IOException {
        Bitmap bitmapI;
        if (!options.inJustDecodeBounds) {
            bVar.b();
            sVar.b();
        }
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        String str = options.outMimeType;
        A.i().lock();
        try {
            try {
                bitmapI = sVar.a(options);
            } catch (IllegalArgumentException e10) {
                IOException iOExceptionU = u(e10, i10, i11, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionU);
                }
                Bitmap bitmap = options.inBitmap;
                if (bitmap == null) {
                    throw iOExceptionU;
                }
                try {
                    dVar.c(bitmap);
                    options.inBitmap = null;
                    bitmapI = i(sVar, options, bVar, dVar);
                } catch (IOException unused) {
                    throw iOExceptionU;
                }
            }
            A.i().unlock();
            return bitmapI;
        } catch (Throwable th) {
            A.i().unlock();
            throw th;
        }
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
        Queue<BitmapFactory.Options> queue = f25430n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d10) {
        if (d10 > 1.0d) {
            d10 = 1.0d / d10;
        }
        return (int) Math.round(d10 * 2.147483647E9d);
    }

    private static int[] m(s sVar, BitmapFactory.Options options, b bVar, p330z3.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(sVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i10) {
        return i10 == 90 || i10 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i10;
        int i11 = options.inTargetDensity;
        return i11 > 0 && (i10 = options.inDensity) > 0 && i11 != i10;
    }

    private static void t(int i10, int i11, String str, BitmapFactory.Options options, Bitmap bitmap, int i12, int i13, long j10) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i10 + "x" + i11 + "] " + str + " with inBitmap " + n(options) + " for [" + i12 + "x" + i13 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + Q3.g.a(j10));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i10, int i11, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i10 + ", outHeight: " + i11 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f25430n;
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

    private static int x(double d10) {
        return (int) (d10 + 0.5d);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, p330z3.d dVar, int i10, int i11) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = dVar.e(i10, i11, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public p317y3.c<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, p291w3.h hVar) throws IOException {
        return e(new s.c(parcelFileDescriptor, this.f25434d, this.f25433c), i10, i11, hVar, f25428l);
    }

    public p317y3.c<Bitmap> f(InputStream inputStream, int i10, int i11, p291w3.h hVar, b bVar) throws IOException {
        return e(new s.b(inputStream, this.f25434d, this.f25433c), i10, i11, hVar, bVar);
    }

    public p317y3.c<Bitmap> g(ByteBuffer byteBuffer, int i10, int i11, p291w3.h hVar) throws IOException {
        return e(new s.a(byteBuffer, this.f25434d, this.f25433c), i10, i11, hVar, f25428l);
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

    /* JADX INFO: compiled from: Downsampler.java */
    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.m.b
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.m.b
        public void a(p330z3.d dVar, Bitmap bitmap) {
        }
    }
}
