package com.adobe.marketing.mobile.messaging;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import com.adobe.marketing.mobile.AdobeCallback;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.caching.CacheResult;
import com.adobe.marketing.mobile.util.StringUtils;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class MessagingPushUtils {
    private static final String SELF_TAG = "MessagingPushUtils";

    MessagingPushUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:45:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    static Bitmap download(String str) throws Throwable {
        InputStream inputStream;
        Throwable th;
        HttpURLConnection httpURLConnection;
        Bitmap bitmapDecodeStream = null;
        try {
            httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
            try {
                inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        bitmapDecodeStream = BitmapFactoryInstrumentation.decodeStream(inputStream);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e) {
                                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", str, e.getMessage());
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (IOException e2) {
                        e = e2;
                        Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to download push notification image from url (%s). Exception: %s", str, e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", str, e3.getMessage());
                            }
                        }
                        if (httpURLConnection != null) {
                        }
                        return bitmapDecodeStream;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "IOException during closing Input stream while push notification image from url (%s). Exception: %s ", str, e4.getMessage());
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        throw th;
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                inputStream = null;
            } catch (Throwable th3) {
                inputStream = null;
                th = th3;
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                    throw th;
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            httpURLConnection = null;
            inputStream = null;
        } catch (Throwable th4) {
            inputStream = null;
            th = th4;
            httpURLConnection = null;
        }
        return bitmapDecodeStream;
    }

    static int getDefaultAppIcon(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException e) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Package manager NameNotFoundException while reading default application icon. Exception: %s", e.getMessage());
            return -1;
        }
    }

    static Uri getSoundUriForResourceName(String str, Context context) {
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
    }

    static int getSmallIconWithResourceName(String str, Context context) {
        if (StringUtils.isNullOrEmpty(str)) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
    }

    static Uri getCachedRichMediaFileUri(CacheResult cacheResult) {
        if (cacheResult == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to get cached rich media file Uri. Cache result is null.", new Object[0]);
            return null;
        }
        Map<String, String> metadata = cacheResult.getMetadata();
        if (metadata == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to find metadata in cached rich media cache result.", new Object[0]);
            return null;
        }
        String str = metadata.get("pathToFile");
        if (str == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to find path to file in cached rich media cache result.", new Object[0]);
            return null;
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to get application context. Can't create Uri for cached rich media file.", new Object[0]);
            return null;
        }
        return MessagingFileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".messagingfileprovider", new File(str));
    }

    static boolean isGifContent(String str) {
        return str.endsWith(".gif");
    }

    static CompletableFuture<CacheResult> downloadAndCacheAsset(Executor executor, final String str, final int i) {
        return CompletableFuture.supplyAsync(new Supplier() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushUtils$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                return MessagingPushUtils.lambda$downloadAndCacheAsset$1(str, i);
            }
        }, executor);
    }

    static /* synthetic */ CacheResult lambda$downloadAndCacheAsset$1(String str, int i) {
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new MessageAssetDownloader().downloadAsset(str, new AdobeCallback() { // from class: com.adobe.marketing.mobile.messaging.MessagingPushUtils$$ExternalSyntheticLambda1
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public final void call(Object obj) {
                MessagingPushUtils.lambda$downloadAndCacheAsset$0(atomicReference, countDownLatch, (CacheResult) obj);
            }
        });
        try {
            countDownLatch.await(i, TimeUnit.MILLISECONDS);
            return (CacheResult) atomicReference.get();
        } catch (InterruptedException unused) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "downloadAndCacheAsset - Interrupted while waiting for asset to be downloaded and cached.", new Object[0]);
            return null;
        }
    }

    static /* synthetic */ void lambda$downloadAndCacheAsset$0(AtomicReference atomicReference, CountDownLatch countDownLatch, CacheResult cacheResult) {
        atomicReference.set(cacheResult);
        countDownLatch.countDown();
    }
}
