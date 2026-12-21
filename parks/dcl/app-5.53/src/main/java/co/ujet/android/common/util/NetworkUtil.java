package co.ujet.android.common.util;

import android.os.Handler;
import android.os.Looper;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.HttpCallback;
import co.ujet.android.api.lib.HttpProcessor;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.HttpResponse;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.commons.util.FileUtil;
import co.ujet.android.commons.util.IOUtil;
import co.ujet.android.libs.logger.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class NetworkUtil {
    public static void a(final String str, final String str2, int i, final TaskCallback taskCallback) {
        final File file = new File(str2);
        if (file.isFile() && file.exists() && file.length() > 0) {
            taskCallback.onTaskSuccess(str2);
            return;
        }
        if (str == null) {
            taskCallback.onTaskFailure();
            return;
        }
        HttpRequest.Builder builder = new HttpRequest.Builder(str, null, HttpMethod.Get);
        builder.i = i;
        HttpRequest httpRequestA = builder.a();
        HttpCallback httpCallback = new HttpCallback() { // from class: co.ujet.android.common.util.NetworkUtil.1

            /* JADX INFO: renamed from: co.ujet.android.common.util.NetworkUtil$1$2, reason: invalid class name */
            class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    taskCallback.onTaskFailure();
                }
            }

            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest, IOException iOException) {
                Logger.b(iOException, "Failed to download %s", str);
                new Handler(Looper.getMainLooper()).post(new AnonymousClass2());
            }

            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest, HttpResponse httpResponse) {
                int i2 = httpResponse.a;
                if (i2 != 200) {
                    Logger.f("Failed to download %s with code %d", str, Integer.valueOf(i2));
                    new Handler(Looper.getMainLooper()).post(new AnonymousClass2());
                    return;
                }
                InputStream inputStream = httpResponse.c;
                try {
                    try {
                        FileUtil.copyInputStreamToFile(inputStream, file);
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: co.ujet.android.common.util.NetworkUtil.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                taskCallback.onTaskSuccess(str2);
                            }
                        });
                    } catch (Exception e) {
                        Logger.b(e, "Failed to write file %s", str2);
                        new Handler(Looper.getMainLooper()).post(new AnonymousClass2());
                    }
                } finally {
                    IOUtil.closeQuietly(inputStream);
                }
            }
        };
        Intrinsics.checkNotNullParameter(httpRequestA, "httpRequest");
        HttpProcessor httpProcessor = new HttpProcessor(httpRequestA, true, httpCallback);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.execute(httpProcessor);
        executorServiceNewSingleThreadExecutor.shutdown();
    }
}
