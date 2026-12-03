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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p116x3.g<p116x3.b> f15944f = p116x3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", p116x3.b.f21379c);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p116x3.g<p116x3.i> f15945g = p116x3.g.e("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final p116x3.g<l> f15946h = l.f15939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p116x3.g<Boolean> f15947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p116x3.g<Boolean> f15948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set<String> f15949k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f15950l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<ImageHeaderParser.ImageType> f15951m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Queue<BitmapFactory.Options> f15952n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A3.d f15953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DisplayMetrics f15954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A3.b f15955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ImageHeaderParser> f15956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f15957e = r.b();

    /* JADX INFO: compiled from: Downsampler.java */
    public interface b {
        void a(A3.d dVar, Bitmap bitmap) throws IOException;

        void b();
    }

    static {
        Boolean bool = Boolean.FALSE;
        f15947i = p116x3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", bool);
        f15948j = p116x3.g.f("com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", bool);
        f15949k = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        f15950l = new a();
        f15951m = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser.ImageType.JPEG, ImageHeaderParser.ImageType.PNG_A, ImageHeaderParser.ImageType.PNG));
        f15952n = R3.l.g(0);
    }

    public m(List<ImageHeaderParser> list, DisplayMetrics displayMetrics, A3.d dVar, A3.b bVar) {
        this.f15956d = list;
        this.f15954b = (DisplayMetrics) R3.k.d(displayMetrics);
        this.f15953a = (A3.d) R3.k.d(dVar);
        this.f15955c = (A3.b) R3.k.d(bVar);
    }

    private static int a(double d5) {
        int iL = l(d5);
        int iX = x(((double) iL) * d5);
        return x((d5 / ((double) (iX / iL))) * ((double) iX));
    }

    private void b(s sVar, p116x3.b bVar, boolean z4, boolean z5, BitmapFactory.Options options, int i5, int i6) {
        boolean zHasAlpha;
        if (this.f15957e.g(i5, i6, options, z4, z5)) {
            return;
        }
        if (bVar == p116x3.b.PREFER_ARGB_8888) {
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return;
        }
        try {
            zHasAlpha = sVar.d().hasAlpha();
        } catch (IOException e5) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar, e5);
            }
            zHasAlpha = false;
        }
        Bitmap.Config config = zHasAlpha ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
        options.inPreferredConfig = config;
        if (config == Bitmap.Config.RGB_565) {
            options.inDither = true;
        }
    }

    private static void c(ImageHeaderParser.ImageType imageType, s sVar, b bVar, A3.d dVar, l lVar, int i5, int i6, int i7, int i8, int i9, BitmapFactory.Options options) throws IOException {
        int i10;
        int i11;
        int i12;
        int iFloor;
        int iFloor2;
        if (i6 <= 0 || i7 <= 0) {
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + imageType + " with target [" + i8 + "x" + i9 + "]");
                return;
            }
            return;
        }
        if (r(i5)) {
            i11 = i6;
            i10 = i7;
        } else {
            i10 = i6;
            i11 = i7;
        }
        float fB = lVar.b(i10, i11, i8, i9);
        if (fB <= 0.0f) {
            throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + lVar + ", source: [" + i6 + "x" + i7 + "], target: [" + i8 + "x" + i9 + "]");
        }
        l.g gVarA = lVar.a(i10, i11, i8, i9);
        if (gVarA == null) {
            throw new IllegalArgumentException("Cannot round with null rounding");
        }
        float f5 = i10;
        float f6 = i11;
        int i13 = i10;
        int i14 = i11;
        int iX = i13 / x(fB * f5);
        int iX2 = i14 / x(fB * f6);
        l.g gVar = l.g.MEMORY;
        int iMax = Math.max(1, Integer.highestOneBit(gVarA == gVar ? Math.max(iX, iX2) : Math.min(iX, iX2)));
        if (gVarA == gVar && iMax < 1.0f / fB) {
            iMax <<= 1;
        }
        options.inSampleSize = iMax;
        if (imageType == ImageHeaderParser.ImageType.JPEG) {
            float fMin = Math.min(iMax, 8);
            i12 = 0;
            iFloor = (int) Math.ceil(f5 / fMin);
            iFloor2 = (int) Math.ceil(f6 / fMin);
            int i15 = iMax / 8;
            if (i15 > 0) {
                iFloor /= i15;
                iFloor2 /= i15;
            }
        } else {
            i12 = 0;
            if (imageType == ImageHeaderParser.ImageType.PNG || imageType == ImageHeaderParser.ImageType.PNG_A) {
                float f7 = iMax;
                iFloor = (int) Math.floor(f5 / f7);
                iFloor2 = (int) Math.floor(f6 / f7);
            } else if (imageType.isWebp()) {
                float f8 = iMax;
                iFloor = Math.round(f5 / f8);
                iFloor2 = Math.round(f6 / f8);
            } else if (i13 % iMax == 0 && i14 % iMax == 0) {
                iFloor = i13 / iMax;
                iFloor2 = i14 / iMax;
            } else {
                int[] iArrM = m(sVar, options, bVar, dVar);
                iFloor = iArrM[0];
                iFloor2 = iArrM[1];
            }
        }
        double dB = lVar.b(iFloor, iFloor2, i8, i9);
        options.inTargetDensity = a(dB);
        options.inDensity = l(dB);
        if (s(options)) {
            options.inScaled = true;
        } else {
            int i16 = i12;
            options.inTargetDensity = i16;
            options.inDensity = i16;
        }
        if (Log.isLoggable("Downsampler", 2)) {
            Log.v("Downsampler", "Calculate scaling, source: [" + i6 + "x" + i7 + "], degreesToRotate: " + i5 + ", target: [" + i8 + "x" + i9 + "], power of two scaled: [" + iFloor + "x" + iFloor2 + "], exact scale factor: " + fB + ", power of 2 sample size: " + iMax + ", adjusted scale factor: " + dB + ", target density: " + options.inTargetDensity + ", density: " + options.inDensity);
        }
    }

    private p126z3.c<Bitmap> e(s sVar, int i5, int i6, p116x3.h hVar, b bVar) throws IOException {
        byte[] bArr = (byte[]) this.f15955c.c(65536, byte[].class);
        BitmapFactory.Options optionsK = k();
        optionsK.inTempStorage = bArr;
        p116x3.b bVar2 = (p116x3.b) hVar.c(f15944f);
        p116x3.i iVar = (p116x3.i) hVar.c(f15945g);
        l lVar = (l) hVar.c(l.f15939h);
        boolean zBooleanValue = ((Boolean) hVar.c(f15947i)).booleanValue();
        p116x3.g<Boolean> gVar = f15948j;
        try {
            return e.f(h(sVar, optionsK, lVar, bVar2, iVar, hVar.c(gVar) != null && ((Boolean) hVar.c(gVar)).booleanValue(), i5, i6, zBooleanValue, bVar), this.f15953a);
        } finally {
            v(optionsK);
            this.f15955c.e(bArr);
        }
    }

    private Bitmap h(s sVar, BitmapFactory.Options options, l lVar, p116x3.b bVar, p116x3.i iVar, boolean z4, int i5, int i6, boolean z5, b bVar2) throws IOException {
        String str;
        ColorSpace colorSpace;
        int iRound;
        long jB = R3.g.b();
        int[] iArrM = m(sVar, options, bVar2, this.f15953a);
        int i7 = iArrM[0];
        int i8 = iArrM[1];
        String str2 = options.outMimeType;
        boolean z6 = (i7 == -1 || i8 == -1) ? false : z4;
        int iC = sVar.c();
        int iJ = A.j(iC);
        boolean zM = A.m(iC);
        int i9 = i5;
        if (i9 == Integer.MIN_VALUE) {
            i9 = r(iJ) ? i8 : i7;
        }
        if (i6 == -2147483648) {
            i6 = r(iJ) ? i7 : i8;
        }
        ImageHeaderParser.ImageType imageTypeD = sVar.d();
        c(imageTypeD, sVar, bVar2, this.f15953a, lVar, iJ, i7, i8, i9, i6, options);
        int i10 = i9;
        int i11 = i6;
        b(sVar, bVar, z6, zM, options, i10, i11);
        if (z(imageTypeD)) {
            if (i7 < 0 || i8 < 0 || !z5) {
                float f5 = s(options) ? options.inTargetDensity / options.inDensity : 1.0f;
                int i12 = options.inSampleSize;
                float f6 = i7;
                float f7 = i12;
                int iCeil = (int) Math.ceil(f6 / f7);
                int iCeil2 = (int) Math.ceil(i8 / f7);
                int iRound2 = Math.round(iCeil * f5);
                iRound = Math.round(iCeil2 * f5);
                str = "Downsampler";
                if (Log.isLoggable(str, 2)) {
                    Log.v(str, "Calculated target [" + iRound2 + "x" + iRound + "] for source [" + i7 + "x" + i8 + "], sampleSize: " + i12 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f5);
                }
                i10 = iRound2;
            } else {
                str = "Downsampler";
                iRound = i11;
            }
            if (i10 > 0 && iRound > 0) {
                y(options, this.f15953a, i10, iRound);
            }
        } else {
            str = "Downsampler";
        }
        if (iVar != null) {
            options.inPreferredColorSpace = ColorSpace.get((iVar == p116x3.i.DISPLAY_P3 && (colorSpace = options.outColorSpace) != null && colorSpace.isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB);
        }
        Bitmap bitmapI = i(sVar, options, bVar2, this.f15953a);
        bVar2.a(this.f15953a, bitmapI);
        if (Log.isLoggable(str, 2)) {
            t(i7, i8, str2, options, bitmapI, i5, i6, jB);
        }
        if (bitmapI == null) {
            return null;
        }
        bitmapI.setDensity(this.f15954b.densityDpi);
        Bitmap bitmapN = A.n(this.f15953a, bitmapI, iC);
        if (!bitmapI.equals(bitmapN)) {
            this.f15953a.c(bitmapI);
        }
        return bitmapN;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Bitmap i(s sVar, BitmapFactory.Options options, b bVar, A3.d dVar) throws IOException {
        Bitmap bitmapI;
        if (!options.inJustDecodeBounds) {
            bVar.b();
            sVar.b();
        }
        int i5 = options.outWidth;
        int i6 = options.outHeight;
        String str = options.outMimeType;
        A.i().lock();
        try {
            try {
                bitmapI = sVar.a(options);
            } catch (IllegalArgumentException e5) {
                IOException iOExceptionU = u(e5, i5, i6, str, options);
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
        Queue<BitmapFactory.Options> queue = f15952n;
        synchronized (queue) {
            optionsPoll = queue.poll();
        }
        if (optionsPoll == null) {
            optionsPoll = new BitmapFactory.Options();
            w(optionsPoll);
        }
        return optionsPoll;
    }

    private static int l(double d5) {
        if (d5 > 1.0d) {
            d5 = 1.0d / d5;
        }
        return (int) Math.round(d5 * 2.147483647E9d);
    }

    private static int[] m(s sVar, BitmapFactory.Options options, b bVar, A3.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        i(sVar, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    private static String n(BitmapFactory.Options options) {
        return j(options.inBitmap);
    }

    private static boolean r(int i5) {
        return i5 == 90 || i5 == 270;
    }

    private static boolean s(BitmapFactory.Options options) {
        int i5;
        int i6 = options.inTargetDensity;
        return i6 > 0 && (i5 = options.inDensity) > 0 && i6 != i5;
    }

    private static void t(int i5, int i6, String str, BitmapFactory.Options options, Bitmap bitmap, int i7, int i8, long j5) {
        Log.v("Downsampler", "Decoded " + j(bitmap) + " from [" + i5 + "x" + i6 + "] " + str + " with inBitmap " + n(options) + " for [" + i7 + "x" + i8 + "], sample size: " + options.inSampleSize + ", density: " + options.inDensity + ", target density: " + options.inTargetDensity + ", thread: " + Thread.currentThread().getName() + ", duration: " + R3.g.a(j5));
    }

    private static IOException u(IllegalArgumentException illegalArgumentException, int i5, int i6, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i5 + ", outHeight: " + i6 + ", outMimeType: " + str + ", inBitmap: " + n(options), illegalArgumentException);
    }

    private static void v(BitmapFactory.Options options) {
        w(options);
        Queue<BitmapFactory.Options> queue = f15952n;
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

    private static int x(double d5) {
        return (int) (d5 + 0.5d);
    }

    @TargetApi(26)
    private static void y(BitmapFactory.Options options, A3.d dVar, int i5, int i6) {
        Bitmap.Config config = options.inPreferredConfig;
        if (config == Bitmap.Config.HARDWARE) {
            return;
        }
        Bitmap.Config config2 = options.outConfig;
        if (config2 != null) {
            config = config2;
        }
        options.inBitmap = dVar.e(i5, i6, config);
    }

    private boolean z(ImageHeaderParser.ImageType imageType) {
        return true;
    }

    public p126z3.c<Bitmap> d(ParcelFileDescriptor parcelFileDescriptor, int i5, int i6, p116x3.h hVar) throws IOException {
        return e(new s.c(parcelFileDescriptor, this.f15956d, this.f15955c), i5, i6, hVar, f15950l);
    }

    public p126z3.c<Bitmap> f(InputStream inputStream, int i5, int i6, p116x3.h hVar, b bVar) throws IOException {
        return e(new s.b(inputStream, this.f15956d, this.f15955c), i5, i6, hVar, bVar);
    }

    public p126z3.c<Bitmap> g(ByteBuffer byteBuffer, int i5, int i6, p116x3.h hVar) throws IOException {
        return e(new s.a(byteBuffer, this.f15956d, this.f15955c), i5, i6, hVar, f15950l);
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
        public void a(A3.d dVar, Bitmap bitmap) {
        }
    }
}
