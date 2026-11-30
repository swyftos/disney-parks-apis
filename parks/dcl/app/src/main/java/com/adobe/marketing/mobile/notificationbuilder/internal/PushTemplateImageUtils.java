package com.adobe.marketing.mobile.notificationbuilder.internal;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.DeviceInforming;
import com.adobe.marketing.mobile.services.HttpConnecting;
import com.adobe.marketing.mobile.services.HttpMethod;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.NetworkCallback;
import com.adobe.marketing.mobile.services.NetworkRequest;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.util.UrlUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.twilio.voice.EventGroupType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushTemplateImageUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0007H\u0002J\u001d\u0010\u0012\u001a\u00020\u00042\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0014H\u0000¢\u0006\u0002\b\u0015J&\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\u0014\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\r0\u0019H\u0002J\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\u001eJ\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/adobe/marketing/mobile/notificationbuilder/internal/PushTemplateImageUtils;", "", "()V", "DOWNLOAD_TIMEOUT_SECS", "", "FULL_BITMAP_QUALITY", "SELF_TAG", "", "bitmapToInputStream", "Ljava/io/InputStream;", "bitmap", "Landroid/graphics/Bitmap;", "cacheBitmapInputStream", "", "cacheService", "Lcom/adobe/marketing/mobile/services/caching/CacheService;", "bitmapInputStream", "imageUrl", "cacheImages", "urlList", "", "cacheImages$notificationbuilder_phoneRelease", "downloadImage", "url", "completionCallback", "Lkotlin/Function1;", "Lcom/adobe/marketing/mobile/services/HttpConnecting;", "getAssetCacheLocation", "getAssetCacheLocation$notificationbuilder_phoneRelease", "getCachedImage", "getCachedImage$notificationbuilder_phoneRelease", "handleDownloadResponse", EventGroupType.CONNECTION_EVENT_GROUP, "scaleBitmap", "downloadedBitmap", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
public final class PushTemplateImageUtils {
    private static final int DOWNLOAD_TIMEOUT_SECS = 10;
    private static final int FULL_BITMAP_QUALITY = 100;
    public static final PushTemplateImageUtils INSTANCE = new PushTemplateImageUtils();
    private static final String SELF_TAG = "PushTemplateImageUtil";

    private PushTemplateImageUtils() {
    }

    public final int cacheImages$notificationbuilder_phoneRelease(List<String> urlList) {
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        String assetCacheLocation$notificationbuilder_phoneRelease = getAssetCacheLocation$notificationbuilder_phoneRelease();
        if (urlList.isEmpty() || assetCacheLocation$notificationbuilder_phoneRelease == null || assetCacheLocation$notificationbuilder_phoneRelease.length() == 0) {
            return 0;
        }
        final CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final CountDownLatch countDownLatch = new CountDownLatch(urlList.size());
        for (final String str : urlList) {
            if (str == null || !UrlUtils.isValidUrl(str)) {
                countDownLatch.countDown();
            } else if (cacheService.get(assetCacheLocation$notificationbuilder_phoneRelease, str) != null) {
                Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Found cached image for " + str, new Object[0]);
                atomicInteger.incrementAndGet();
                countDownLatch.countDown();
            } else {
                downloadImage(str, new Function1<HttpConnecting, Unit>() { // from class: com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils$cacheImages$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HttpConnecting httpConnecting) {
                        invoke2(httpConnecting);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(HttpConnecting httpConnecting) {
                        if (!atomicBoolean.get()) {
                            PushTemplateImageUtils pushTemplateImageUtils = PushTemplateImageUtils.INSTANCE;
                            Bitmap bitmapHandleDownloadResponse = pushTemplateImageUtils.handleDownloadResponse(str, httpConnecting);
                            if (bitmapHandleDownloadResponse != null) {
                                AtomicInteger atomicInteger2 = atomicInteger;
                                String str2 = str;
                                CacheService cacheService2 = cacheService;
                                try {
                                    InputStream inputStreamBitmapToInputStream = pushTemplateImageUtils.bitmapToInputStream(pushTemplateImageUtils.scaleBitmap(bitmapHandleDownloadResponse));
                                    try {
                                        Intrinsics.checkNotNullExpressionValue(cacheService2, "cacheService");
                                        pushTemplateImageUtils.cacheBitmapInputStream(cacheService2, inputStreamBitmapToInputStream, str2);
                                        Unit unit = Unit.INSTANCE;
                                        CloseableKt.closeFinally(inputStreamBitmapToInputStream, null);
                                        atomicInteger2.incrementAndGet();
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            CloseableKt.closeFinally(inputStreamBitmapToInputStream, th);
                                            throw th2;
                                        }
                                    }
                                } catch (IOException e) {
                                    Log.warning(PushTemplateConstants.LOG_TAG, "PushTemplateImageUtil", "Exception occurred creating an input stream from a bitmap for {" + str2 + "}: " + e.getLocalizedMessage() + '.', new Object[0]);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                            }
                            countDownLatch.countDown();
                        }
                        if (httpConnecting != null) {
                            httpConnecting.close();
                        }
                    }
                });
            }
        }
        try {
            if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "All image downloads have completed.", new Object[0]);
            } else {
                Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Timed out waiting for image downloads to complete.", new Object[0]);
                atomicBoolean.set(true);
            }
        } catch (InterruptedException e) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Interrupted while waiting for image downloads to complete: " + e.getLocalizedMessage(), new Object[0]);
            atomicBoolean.set(true);
        }
        return atomicInteger.get();
    }

    private final void downloadImage(String url, final Function1<? super HttpConnecting, Unit> completionCallback) {
        ServiceProvider.getInstance().getNetworkService().connectAsync(new NetworkRequest(url, HttpMethod.GET, null, null, 10, 10), new NetworkCallback() { // from class: com.adobe.marketing.mobile.notificationbuilder.internal.PushTemplateImageUtils$$ExternalSyntheticLambda0
            @Override // com.adobe.marketing.mobile.services.NetworkCallback
            public final void call(HttpConnecting httpConnecting) {
                PushTemplateImageUtils.downloadImage$lambda$0(completionCallback, httpConnecting);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void downloadImage$lambda$0(Function1 completionCallback, HttpConnecting httpConnecting) {
        Intrinsics.checkNotNullParameter(completionCallback, "$completionCallback");
        completionCallback.invoke(httpConnecting);
    }

    public final Bitmap getCachedImage$notificationbuilder_phoneRelease(String url) {
        String assetCacheLocation$notificationbuilder_phoneRelease = getAssetCacheLocation$notificationbuilder_phoneRelease();
        if (url == null || !UrlUtils.isValidUrl(url) || assetCacheLocation$notificationbuilder_phoneRelease == null || assetCacheLocation$notificationbuilder_phoneRelease.length() == 0) {
            return null;
        }
        CacheResult cacheResult = ServiceProvider.getInstance().getCacheService().get(assetCacheLocation$notificationbuilder_phoneRelease, url);
        if (cacheResult == null) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Image not found in cache for " + url, new Object[0]);
            return null;
        }
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Found cached image for " + url, new Object[0]);
        return BitmapFactoryInstrumentation.decodeStream(cacheResult.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap handleDownloadResponse(String url, HttpConnecting connection) {
        if (connection == null) {
            Log.warning(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to download push notification image from url (" + url + "), received a null connection.", new Object[0]);
            return null;
        }
        if (connection.getResponseCode() != 200) {
            Log.debug(PushTemplateConstants.LOG_TAG, SELF_TAG, "Failed to download push notification image from url (" + url + "). Response code was: " + connection.getResponseCode() + '.', new Object[0]);
            return null;
        }
        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(connection.getInputStream());
        if (bitmapDecodeStream != null) {
            Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Downloaded push notification image from url (" + url + ')', new Object[0]);
        }
        return bitmapDecodeStream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream bitmapToInputStream(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            CloseableKt.closeFinally(byteArrayOutputStream, null);
            return byteArrayInputStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheBitmapInputStream(CacheService cacheService, InputStream bitmapInputStream, String imageUrl) {
        Log.trace(PushTemplateConstants.LOG_TAG, SELF_TAG, "Caching image downloaded from " + imageUrl + '.', new Object[0]);
        String assetCacheLocation$notificationbuilder_phoneRelease = getAssetCacheLocation$notificationbuilder_phoneRelease();
        if (assetCacheLocation$notificationbuilder_phoneRelease != null) {
            cacheService.set(assetCacheLocation$notificationbuilder_phoneRelease, imageUrl, new CacheEntry(bitmapInputStream, CacheExpiry.after(PushTemplateConstants.DefaultValues.INSTANCE.getPUSH_NOTIFICATION_IMAGE_CACHE_EXPIRY_IN_MILLISECONDS$notificationbuilder_phoneRelease()), null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap scaleBitmap(Bitmap downloadedBitmap) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, downloadedBitmap.getWidth(), downloadedBitmap.getHeight()), new RectF(0.0f, 0.0f, 300.0f, 200.0f), Matrix.ScaleToFit.CENTER);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(downloadedBitmap, 0, 0, downloadedBitmap.getWidth(), downloadedBitmap.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …           true\n        )");
        return bitmapCreateBitmap;
    }

    public final String getAssetCacheLocation$notificationbuilder_phoneRelease() {
        File applicationCacheDir;
        DeviceInforming deviceInfoService = ServiceProvider.getInstance().getDeviceInfoService();
        if (deviceInfoService == null || (applicationCacheDir = deviceInfoService.getApplicationCacheDir()) == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(applicationCacheDir.toString());
        String str = File.separator;
        sb.append(str);
        sb.append(PushTemplateConstants.CACHE_BASE_DIR);
        sb.append(str);
        sb.append(PushTemplateConstants.PUSH_IMAGE_CACHE);
        return sb.toString();
    }
}
