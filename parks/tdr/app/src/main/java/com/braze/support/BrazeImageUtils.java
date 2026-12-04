package com.braze.support;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.TrafficStats;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import com.braze.Braze;
import com.braze.communication.g;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeImageUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.M;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a'\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a'\u0010$\u001a\u00020#2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%\u001a'\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'\u001a'\u0010(\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)\u001a3\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010*\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,\u001a+\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/\u001a#\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b0\u00101\"\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Landroid/content/Context;", "context", "", "getDisplayWidthPixels", "(Landroid/content/Context;)I", "getDensityDpi", "dpi", "dp", "getPixelsFromDensityAndDp", "(II)I", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/widget/ImageView;", "imageView", "Lza/G;", "resizeImageViewToBitmapDimensions", "(Landroid/graphics/Bitmap;Landroid/widget/ImageView;)V", "resizeToBitmapDimensions", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V", "getImageLoaderCacheSize", "()I", "Ljava/io/InputStream;", "inputStream", "Landroid/graphics/BitmapFactory$Options;", "getBitmapMetadataFromStream", "(Ljava/io/InputStream;)Landroid/graphics/BitmapFactory$Options;", "options", "destinationWidth", "destinationHeight", "calculateInSampleSize", "(Landroid/graphics/BitmapFactory$Options;II)I", "Landroid/net/Uri;", "uri", "Lcom/braze/enums/BrazeViewBounds;", "viewBounds", "Lcom/braze/support/a;", "getBitmap", "(Landroid/content/Context;Landroid/net/Uri;Lcom/braze/enums/BrazeViewBounds;)Lcom/braze/support/a;", "getLocalBitmap", "(Landroid/net/Uri;II)Landroid/graphics/Bitmap;", "getRemoteBitmap", "(Landroid/net/Uri;II)Lcom/braze/support/a;", "imageMetadata", "decodeSampledBitmapFromStream", "(Ljava/io/InputStream;Landroid/graphics/BitmapFactory$Options;II)Landroid/graphics/Bitmap;", "Lza/q;", "getDestinationHeightAndWidthPixels", "(Landroid/content/Context;Lcom/braze/enums/BrazeViewBounds;)Lza/q;", "getDisplayHeightAndWidthPixels", "(Landroid/content/Context;)Lza/q;", "", "TAG", "Ljava/lang/String;", "android-sdk-base_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BrazeImageUtils {
    private static final String TAG = BrazeLogger.INSTANCE.getBrazeLogTag("BrazeImageUtils");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final int calculateInSampleSize(final BitmapFactory.Options options, int i5, final int i6) throws NoWhenBranchMatchedException {
        final int i7 = i5;
        t.f(options, "options");
        if (i6 == 0 || i7 == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.x
                public final Object invoke() {
                    return BrazeImageUtils.calculateInSampleSize$lambda$4();
                }
            }, 14, (Object) null);
            return 1;
        }
        final long j5 = options.outHeight;
        final long j6 = options.outWidth;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.v
            public final Object invoke() {
                return BrazeImageUtils.calculateInSampleSize$lambda$5(options, i7, i6);
            }
        }, 14, (Object) null);
        final M m5 = new M();
        m5.a = 1;
        long j7 = i6;
        if (j5 > j7 || j6 > i7) {
            long j8 = 2;
            long j9 = j5 / j8;
            long j10 = j6 / j8;
            while (true) {
                int i8 = m5.a;
                long j11 = i8;
                if (j9 / j11 < j7 && j10 / j11 < i7) {
                    if ((j6 * j5) / ((long) (i8 * i8)) <= 4194304) {
                        break;
                    }
                }
                m5.a = i8 * 2;
                i7 = i5;
            }
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.w
            public final Object invoke() {
                return BrazeImageUtils.calculateInSampleSize$lambda$6(m5, j6, j5);
            }
        }, 14, (Object) null);
        return m5.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String calculateInSampleSize$lambda$4() {
        return "Not sampling on 0 destination width or height";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String calculateInSampleSize$lambda$5(BitmapFactory.Options options, int i5, int i6) {
        return "Calculating sample size for source image bounds: (width " + options.outWidth + " height " + options.outHeight + ") and destination image bounds: (width " + i5 + " height " + i6 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String calculateInSampleSize$lambda$6(M m5, long j5, long j6) {
        int i5 = m5.a;
        long j7 = i5;
        return "Using image sample size of " + i5 + ". Image will be scaled to width: " + (j5 / j7) + " and height: " + (j6 / j7);
    }

    private static final Bitmap decodeSampledBitmapFromStream(InputStream inputStream, BitmapFactory.Options options, int i5, int i6) {
        options.inSampleSize = calculateInSampleSize(options, i5, i6);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeStream(inputStream, null, options);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final a getBitmap(Context context, final Uri uri, BrazeViewBounds brazeViewBounds) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(uri, "uri");
        t.f(brazeViewBounds, "viewBounds");
        za.q<Integer, Integer> destinationHeightAndWidthPixels = getDestinationHeightAndWidthPixels(context, brazeViewBounds);
        int iIntValue = ((Number) destinationHeightAndWidthPixels.a()).intValue();
        int iIntValue2 = ((Number) destinationHeightAndWidthPixels.b()).intValue();
        if (BrazeFileUtils.isLocalUri(uri)) {
            return new a(getLocalBitmap(uri, iIntValue2, iIntValue), null);
        }
        if (BrazeFileUtils.isRemoteUri(uri)) {
            return getRemoteBitmap(uri, iIntValue2, iIntValue);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.A
            public final Object invoke() {
                return BrazeImageUtils.getBitmap$lambda$7(uri);
            }
        }, 12, (Object) null);
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getBitmap$lambda$7(Uri uri) {
        return "Uri with unknown scheme received. Not getting image. Uri: " + uri;
    }

    public static final BitmapFactory.Options getBitmapMetadataFromStream(InputStream inputStream) {
        t.f(inputStream, "inputStream");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        return options;
    }

    public static final int getDensityDpi(Context context) {
        t.f(context, "context");
        return context.getResources().getConfiguration().densityDpi;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final za.q<Integer, Integer> getDestinationHeightAndWidthPixels(Context context, BrazeViewBounds brazeViewBounds) throws NoWhenBranchMatchedException {
        za.q<Integer, Integer> displayHeightAndWidthPixels = getDisplayHeightAndWidthPixels(context);
        final int iIntValue = ((Number) displayHeightAndWidthPixels.a()).intValue();
        final int iIntValue2 = ((Number) displayHeightAndWidthPixels.b()).intValue();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: c3.B
            public final Object invoke() {
                return BrazeImageUtils.getDestinationHeightAndWidthPixels$lambda$23(iIntValue2, iIntValue);
            }
        }, 12, (Object) null);
        if (BrazeViewBounds.NO_BOUNDS == brazeViewBounds) {
            return new za.q<>(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
        }
        int densityDpi = getDensityDpi(context);
        return new za.q<>(Integer.valueOf(Math.min(iIntValue, getPixelsFromDensityAndDp(densityDpi, brazeViewBounds.getHeightDp()))), Integer.valueOf(Math.min(iIntValue2, getPixelsFromDensityAndDp(densityDpi, brazeViewBounds.getWidthDp()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getDestinationHeightAndWidthPixels$lambda$23(int i5, int i6) {
        return "Display width: " + i5 + " and height " + i6;
    }

    public static final za.q<Integer, Integer> getDisplayHeightAndWidthPixels(Context context) {
        t.f(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return new za.q<>(Integer.valueOf(displayMetrics.heightPixels), Integer.valueOf(displayMetrics.widthPixels));
    }

    public static final int getDisplayWidthPixels(Context context) {
        t.f(context, "context");
        return ((Number) getDisplayHeightAndWidthPixels(context).d()).intValue();
    }

    public static final int getImageLoaderCacheSize() {
        return Math.max(1024, Math.min((int) Math.min(Runtime.getRuntime().maxMemory() / ((long) 8), 2147483647L), 33554432));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:73:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[SYNTHETIC] */
    public static final Bitmap getLocalBitmap(final Uri uri, final int i5, final int i6) throws Throwable {
        final Exception exc;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th;
        Bitmap bitmapDecodeFile;
        t.f(uri, "uri");
        FileInputStream fileInputStream3 = null;
        try {
            String path = uri.getPath();
            if (path != null && path.length() != 0) {
                final File file = new File(path);
                if (!file.exists()) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.C
                        public final Object invoke() {
                            return BrazeImageUtils.getLocalBitmap$lambda$9(uri);
                        }
                    }, 14, (Object) null);
                    return null;
                }
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                String str = TAG;
                BrazeLogger.brazelog$default(brazeLogger, str, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: c3.E
                    public final Object invoke() {
                        return BrazeImageUtils.getLocalBitmap$lambda$10(file);
                    }
                }, 12, (Object) null);
                if (i5 > 0 && i6 > 0) {
                    fileInputStream2 = new FileInputStream(file);
                    try {
                        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.F
                            public final Object invoke() {
                                return BrazeImageUtils.getLocalBitmap$lambda$12(i5, i6);
                            }
                        }, 14, (Object) null);
                        final BitmapFactory.Options bitmapMetadataFromStream = getBitmapMetadataFromStream(fileInputStream2);
                        fileInputStream2.close();
                        fileInputStream = new FileInputStream(file);
                        try {
                            if (bitmapMetadataFromStream.outHeight == 0 || bitmapMetadataFromStream.outWidth == 0) {
                                BrazeLogger.brazelog$default(brazeLogger, str, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.k
                                    public final Object invoke() {
                                        return BrazeImageUtils.getLocalBitmap$lambda$13(uri, bitmapMetadataFromStream);
                                    }
                                }, 12, (Object) null);
                                bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                            } else {
                                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.j
                                    public final Object invoke() {
                                        return BrazeImageUtils.getLocalBitmap$lambda$14();
                                    }
                                }, 14, (Object) null);
                                bitmapDecodeFile = decodeSampledBitmapFromStream(fileInputStream, bitmapMetadataFromStream, i5, i6);
                            }
                            Bitmap bitmap = bitmapDecodeFile;
                            try {
                                fileInputStream.close();
                                return bitmap;
                            } catch (IOException e5) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.D
                                    public final Object invoke() {
                                        return BrazeImageUtils.getLocalBitmap$lambda$16();
                                    }
                                }, 8, (Object) null);
                                return bitmap;
                            }
                        } catch (Exception e6) {
                            exc = e6;
                            try {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: c3.n
                                    public final Object invoke() {
                                        return BrazeImageUtils.getLocalBitmap$lambda$15(exc);
                                    }
                                }, 8, (Object) null);
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e7) {
                                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: c3.D
                                            public final Object invoke() {
                                                return BrazeImageUtils.getLocalBitmap$lambda$16();
                                            }
                                        }, 8, (Object) null);
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream3 = fileInputStream;
                                th = th;
                                fileInputStream2 = fileInputStream3;
                                if (fileInputStream2 == null) {
                                    throw th;
                                }
                                try {
                                    fileInputStream2.close();
                                    throw th;
                                } catch (IOException e8) {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e8, false, new Ka.a() { // from class: c3.D
                                        public final Object invoke() {
                                            return BrazeImageUtils.getLocalBitmap$lambda$16();
                                        }
                                    }, 8, (Object) null);
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 == null) {
                                throw th;
                            }
                            fileInputStream2.close();
                            throw th;
                        }
                    } catch (Exception e9) {
                        exc = e9;
                        fileInputStream = fileInputStream2;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.l
                    public final Object invoke() {
                        return BrazeImageUtils.getLocalBitmap$lambda$11();
                    }
                }, 14, (Object) null);
                return BitmapFactory.decodeFile(file.getAbsolutePath());
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.m
                public final Object invoke() {
                    return BrazeImageUtils.getLocalBitmap$lambda$8(uri);
                }
            }, 14, (Object) null);
            return null;
        } catch (Exception e10) {
            exc = e10;
            fileInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            th = th;
            fileInputStream2 = fileInputStream3;
            if (fileInputStream2 == null) {
                throw th;
            }
            fileInputStream2.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$10(File file) {
        return "Retrieving image from local path: " + file.getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$11() {
        return "Destination bounds unset. Loading entire bitmap into memory.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$12(int i5, int i6) {
        return "Sampling bitmap with destination image bounds: (width " + i5 + " height " + i6 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$13(Uri uri, BitmapFactory.Options options) {
        return "The bitmap metadata with image uri " + uri + " had bounds: (height " + options.outHeight + " width " + options.outWidth + "). Returning a bitmap with no sampling.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$14() {
        return "Decoding sampled bitmap";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$15(Exception exc) {
        return "Exception occurred when attempting to retrieve local bitmap. " + exc.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$16() {
        return "IOException during closing of bitmap metadata image stream.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$8(Uri uri) {
        return "Local bitmap path is null. URI: " + uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getLocalBitmap$lambda$9(Uri uri) {
        return "Local bitmap file does not exist. URI: " + uri;
    }

    public static final int getPixelsFromDensityAndDp(int i5, int i6) {
        return Math.abs((i5 * i6) / 160);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[SYNTHETIC] */
    private static final a getRemoteBitmap(Uri uri, final int i5, final int i6) throws Throwable {
        Throwable th;
        InputStream inputStream;
        final Exception exc;
        InputStream inputStream2;
        a aVar;
        TrafficStats.setThreadStatsTag(1337);
        final String string = uri.toString();
        t.e(string, "toString(...)");
        if (Braze.INSTANCE.getOutboundNetworkRequestsOffline()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: c3.o
                public final Object invoke() {
                    return BrazeImageUtils.getRemoteBitmap$lambda$17(string);
                }
            }, 12, (Object) null);
            return new a();
        }
        HttpURLConnection httpURLConnection = null;
        try {
            final URL url = new URL(string);
            g gVar = g.f14307a;
            HttpURLConnection httpURLConnectionA = gVar.a(url);
            try {
                final int responseCode = httpURLConnectionA.getResponseCode();
                if (responseCode != 200) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.p
                        public final Object invoke() {
                            return BrazeImageUtils.getRemoteBitmap$lambda$18(responseCode, url);
                        }
                    }, 12, (Object) null);
                    a aVar2 = new a();
                    httpURLConnectionA.disconnect();
                    return aVar2;
                }
                InputStream inputStream3 = httpURLConnectionA.getInputStream();
                if (i5 == 0 || i6 == 0) {
                    aVar = new a(BitmapFactory.decodeStream(inputStream3), httpURLConnectionA.getHeaderFields());
                } else {
                    BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                    String str = TAG;
                    BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.q
                        public final Object invoke() {
                            return BrazeImageUtils.getRemoteBitmap$lambda$19(i6, i5);
                        }
                    }, 14, (Object) null);
                    t.c(inputStream3);
                    final BitmapFactory.Options bitmapMetadataFromStream = getBitmapMetadataFromStream(inputStream3);
                    httpURLConnectionA.disconnect();
                    HttpURLConnection httpURLConnectionA2 = gVar.a(url);
                    try {
                        inputStream3 = httpURLConnectionA2.getInputStream();
                        if (bitmapMetadataFromStream.outHeight == 0 || bitmapMetadataFromStream.outWidth == 0) {
                            BrazeLogger.brazelog$default(brazeLogger, str, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.r
                                public final Object invoke() {
                                    return BrazeImageUtils.getRemoteBitmap$lambda$20(url, bitmapMetadataFromStream);
                                }
                            }, 12, (Object) null);
                            aVar = new a(BitmapFactory.decodeStream(inputStream3), httpURLConnectionA2.getHeaderFields());
                        } else {
                            aVar = new a(decodeSampledBitmapFromStream(inputStream3, bitmapMetadataFromStream, i5, i6), httpURLConnectionA2.getHeaderFields());
                        }
                        httpURLConnectionA = httpURLConnectionA2;
                    } catch (Exception e5) {
                        exc = e5;
                        inputStream2 = inputStream3;
                        httpURLConnection = httpURLConnectionA2;
                        try {
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) exc, false, new Ka.a() { // from class: c3.u
                                public final Object invoke() {
                                    return BrazeImageUtils.getRemoteBitmap$lambda$21(string, exc);
                                }
                            }, 8, (Object) null);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream2 != null) {
                                try {
                                    inputStream2.close();
                                } catch (IOException e6) {
                                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: c3.s
                                        public final Object invoke() {
                                            return BrazeImageUtils.getRemoteBitmap$lambda$22();
                                        }
                                    }, 8, (Object) null);
                                }
                            }
                            return new a();
                        } catch (Throwable th2) {
                            InputStream inputStream4 = inputStream2;
                            th = th2;
                            inputStream = inputStream4;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            if (inputStream != null) {
                                throw th;
                            }
                            try {
                                inputStream.close();
                                throw th;
                            } catch (IOException e7) {
                                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e7, false, new Ka.a() { // from class: c3.s
                                    public final Object invoke() {
                                        return BrazeImageUtils.getRemoteBitmap$lambda$22();
                                    }
                                }, 8, (Object) null);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStream3;
                        httpURLConnection = httpURLConnectionA2;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (inputStream != null) {
                            throw th;
                        }
                        inputStream.close();
                        throw th;
                    }
                }
                httpURLConnectionA.disconnect();
                if (inputStream3 != null) {
                    try {
                        inputStream3.close();
                        return aVar;
                    } catch (IOException e8) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.E, (Throwable) e8, false, new Ka.a() { // from class: c3.s
                            public final Object invoke() {
                                return BrazeImageUtils.getRemoteBitmap$lambda$22();
                            }
                        }, 8, (Object) null);
                    }
                }
                return aVar;
            } catch (Exception e9) {
                exc = e9;
                inputStream2 = null;
                httpURLConnection = httpURLConnectionA;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                httpURLConnection = httpURLConnectionA;
            }
        } catch (Exception e10) {
            exc = e10;
            inputStream2 = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$17(String str) {
        return "SDK is in offline mode, not downloading remote bitmap with uri: " + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$18(int i5, URL url) {
        return "HTTP response code was " + i5 + ". Bitmap with url " + url + " could not be downloaded.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$19(int i5, int i6) {
        return "Sampling bitmap with destination image bounds: (height " + i5 + " width " + i6 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$20(URL url, BitmapFactory.Options options) {
        return "The bitmap metadata with image url " + url + " had bounds: (height " + options.outHeight + " width " + options.outWidth + "). Returning a bitmap with no sampling.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$21(String str, Exception exc) {
        return "Exception in image bitmap download for Uri: " + str + " " + exc.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getRemoteBitmap$lambda$22() {
        return "IOException during closing of bitmap metadata download stream.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void resizeImageViewToBitmapDimensions(Bitmap bitmap, ImageView imageView) throws NoWhenBranchMatchedException {
        t.f(imageView, "imageView");
        resizeToBitmapDimensions(imageView, bitmap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void resizeToBitmapDimensions(final ImageView imageView, Bitmap bitmap) throws NoWhenBranchMatchedException {
        t.f(imageView, "<this>");
        if (bitmap == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.i
                public final Object invoke() {
                    return BrazeImageUtils.resizeToBitmapDimensions$lambda$0();
                }
            }, 12, (Object) null);
            return;
        }
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.z
                public final Object invoke() {
                    return BrazeImageUtils.resizeToBitmapDimensions$lambda$1(imageView);
                }
            }, 12, (Object) null);
            return;
        }
        if (imageView.getWidth() == 0 || imageView.getHeight() == 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.y
                public final Object invoke() {
                    return BrazeImageUtils.resizeToBitmapDimensions$lambda$2(imageView);
                }
            }, 12, (Object) null);
            return;
        }
        final float width = bitmap.getWidth() / bitmap.getHeight();
        imageView.getLayoutParams().height = (int) (imageView.getWidth() / width);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, TAG, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: c3.t
            public final Object invoke() {
                return BrazeImageUtils.resizeToBitmapDimensions$lambda$3(width, imageView);
            }
        }, 12, (Object) null);
        imageView.setLayoutParams(imageView.getLayoutParams());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resizeToBitmapDimensions$lambda$0() {
        return "Neither source bitmap nor ImageView may be null. Not resizing ImageView";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resizeToBitmapDimensions$lambda$1(ImageView imageView) {
        return "Bitmap dimensions cannot be 0. Not resizing ImageView " + imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resizeToBitmapDimensions$lambda$2(ImageView imageView) {
        return "ImageView dimensions cannot be 0. Not resizing ImageView " + imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String resizeToBitmapDimensions$lambda$3(float f5, ImageView imageView) {
        return "Resizing ImageView to aspect ratio " + f5 + " based on width: " + imageView.getWidth() + " trueWidth: " + imageView.getLayoutParams().width + " height: " + imageView.getLayoutParams().height + " layoutParams: " + imageView.getLayoutParams() + " " + imageView;
    }
}
