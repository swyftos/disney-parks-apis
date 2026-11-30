package com.adobe.marketing.mobile.messaging;

import android.graphics.Bitmap;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.utils.UIUtils;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheEntry;
import com.adobe.marketing.mobile.services.caching.CacheExpiry;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.services.caching.CacheService;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardImageManager.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002J5\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0002ø\u0001\u0000J>\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0000ø\u0001\u0000¢\u0006\u0002\b\u0012J5\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0004\u0012\u00020\f0\u000fH\u0002ø\u0001\u0000J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardImageManager;", "", "()V", "SELF_TAG", "", "cacheImage", "", "imageBitmap", "Landroid/graphics/Bitmap;", "imageName", "cacheName", "downloadAndCacheImageBitmap", "", "imageUrl", "completion", "Lkotlin/Function1;", "Lkotlin/Result;", "getContentCardImageBitmap", "getContentCardImageBitmap$messaging_phoneRelease", "getImageBitmapFromCache", "isImageCached", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardImageManager {
    public static final int $stable = 0;
    public static final ContentCardImageManager INSTANCE = new ContentCardImageManager();
    private static final String SELF_TAG = "ContentCardManager";

    private ContentCardImageManager() {
    }

    public static /* synthetic */ void getContentCardImageBitmap$messaging_phoneRelease$default(ContentCardImageManager contentCardImageManager, String str, String str2, Function1 function1, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            str2 = "contentCardImages";
        }
        contentCardImageManager.getContentCardImageBitmap$messaging_phoneRelease(str, str2, function1);
    }

    public final void getContentCardImageBitmap$messaging_phoneRelease(String imageUrl, String cacheName, Function1<? super Result<Bitmap>, Unit> completion) throws IOException {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(completion, "completion");
        if (cacheName == null) {
            cacheName = "contentCardImages";
        }
        if (isImageCached(imageUrl, cacheName)) {
            getImageBitmapFromCache(imageUrl, cacheName, completion);
        } else {
            downloadAndCacheImageBitmap(imageUrl, cacheName, completion);
        }
    }

    private final boolean isImageCached(String imageUrl, String cacheName) {
        CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        return (cacheService != null ? cacheService.get(cacheName, imageUrl) : null) != null;
    }

    private final void getImageBitmapFromCache(String imageUrl, String cacheName, Function1<? super Result<Bitmap>, Unit> completion) throws IOException {
        CacheService cacheService = ServiceProvider.getInstance().getCacheService();
        CacheResult cacheResult = cacheService != null ? cacheService.get(cacheName, imageUrl) : null;
        InputStream data = cacheResult != null ? cacheResult.getData() : null;
        if (data == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "getImageBitmapFromCache - Unable to read cached data as the inputStream is null", new Object[0]);
            Result.Companion companion = Result.Companion;
            completion.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Unable to read cached bitmap data as the inputStream is null for the url: " + imageUrl + ", cacheName: " + cacheName)))));
            return;
        }
        Bitmap bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(data);
        data.close();
        if (bitmapDecodeStream == null) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "getImageBitmapFromCache - Unable to convert the cached file input stream into a bitmap for the url: " + imageUrl + '.', new Object[0]);
            Result.Companion companion2 = Result.Companion;
            completion.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Exception("Unable to convert the cached file input stream into a bitmap for the url: " + imageUrl)))));
        } else {
            Log.trace(MessagingConstants.LOG_TAG, SELF_TAG, "getImageBitmapFromCache - Image retrieved from cache for url: " + imageUrl, new Object[0]);
            Result.Companion companion3 = Result.Companion;
            completion.invoke(Result.box-impl(Result.constructor-impl(bitmapDecodeStream)));
        }
    }

    private final void downloadAndCacheImageBitmap(final String imageUrl, final String cacheName, final Function1<? super Result<Bitmap>, Unit> completion) {
        UIUtils.INSTANCE.downloadImage(imageUrl, new Function1<Result<? extends Bitmap>, Unit>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardImageManager.downloadAndCacheImageBitmap.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m131invoke(((Result) obj).unbox-impl());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m131invoke(Object obj) {
                Function1<Result<Bitmap>, Unit> function1 = completion;
                String str = imageUrl;
                String str2 = cacheName;
                if (Result.isSuccess-impl(obj)) {
                    Bitmap bitmap = (Bitmap) obj;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(bitmap)));
                    if (!ContentCardImageManager.INSTANCE.cacheImage(bitmap, str, str2)) {
                        Log.warning(MessagingConstants.LOG_TAG, ContentCardImageManager.SELF_TAG, "downloadAndCacheImageBitmap - Image downloaded but failed to cache the image from url: " + str, new Object[0]);
                    }
                }
                String str3 = imageUrl;
                Function1<Result<Bitmap>, Unit> function2 = completion;
                Throwable th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    Log.warning(MessagingConstants.LOG_TAG, ContentCardImageManager.SELF_TAG, "downloadAndCacheImageBitmap - Unable to download image from url: " + str3, new Object[0]);
                    Result.Companion companion2 = Result.Companion;
                    function2.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(th))));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean cacheImage(Bitmap imageBitmap, String imageName, String cacheName) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        imageBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        try {
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "baos.toByteArray()");
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
            CloseableKt.closeFinally(byteArrayOutputStream2, (Throwable) null);
            CacheEntry cacheEntry = new CacheEntry(byteArrayInputStream, CacheExpiry.after(604800000L), null);
            CacheService cacheService = ServiceProvider.getInstance().getCacheService();
            if (cacheService != null) {
                return cacheService.set(cacheName, imageName, cacheEntry);
            }
            return false;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(byteArrayOutputStream2, th);
                throw th2;
            }
        }
    }
}
