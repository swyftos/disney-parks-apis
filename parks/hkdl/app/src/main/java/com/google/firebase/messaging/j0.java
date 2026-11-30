package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.newrelic.agent.android.instrumentation.BitmapFactoryInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Instrumented
public class j0 implements Closeable {
    private final URL a;
    private volatile Future<?> b;
    private Task<Bitmap> c;

    private j0(URL url) {
        this.a = url;
    }

    public static /* synthetic */ void a(j0 j0Var, TaskCompletionSource taskCompletionSource) {
        j0Var.getClass();
        try {
            taskCompletionSource.setResult(j0Var.b());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    private byte[] f() throws IOException {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(this.a.openConnection());
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = b.d(b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                LogInstrumentation.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.a);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static j0 i(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new j0(new URL(str));
        } catch (MalformedURLException unused) {
            LogInstrumentation.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public Bitmap b() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            LogInstrumentation.i("FirebaseMessaging", "Starting download of: " + this.a);
        }
        byte[] bArrF = f();
        Bitmap bitmapDecodeByteArray = BitmapFactoryInstrumentation.decodeByteArray(bArrF, 0, bArrF.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.a);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            LogInstrumentation.d("FirebaseMessaging", "Successfully downloaded image: " + this.a);
        }
        return bitmapDecodeByteArray;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.cancel(true);
    }

    public Task<Bitmap> k() {
        return (Task) Preconditions.checkNotNull(this.c);
    }

    public void l(ExecutorService executorService) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.b = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.i0
            @Override // java.lang.Runnable
            public final void run() {
                j0.a(this.a, taskCompletionSource);
            }
        });
        this.c = taskCompletionSource.getTask();
    }
}
