package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import java.io.Closeable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class PendingIntentCompat {

    private static class Api26Impl {
        private Api26Impl() {
        }

        public static PendingIntent getForegroundService(Context context, int i6, Intent intent, int i7) {
            return PendingIntent.getForegroundService(context, i6, intent, i7);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class GatedCallback implements Closeable {
        private PendingIntent.OnFinished mCallback;
        private final CountDownLatch mComplete = new CountDownLatch(1);
        private boolean mSuccess = false;

        GatedCallback(PendingIntent.OnFinished onFinished) {
            this.mCallback = onFinished;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onSendFinished(PendingIntent pendingIntent, Intent intent, int i6, String str, Bundle bundle) {
            boolean z5 = false;
            while (true) {
                try {
                    this.mComplete.await();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                    pendingIntent = pendingIntent;
                    intent = intent;
                    i6 = i6;
                    str = str;
                    bundle = bundle;
                } catch (Throwable th) {
                    if (!z5) {
                        throw th;
                    }
                    Thread.currentThread().interrupt();
                    throw th;
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            PendingIntent.OnFinished onFinished = this.mCallback;
            if (onFinished != null) {
                onFinished.onSendFinished(pendingIntent, intent, i6, str, bundle);
                this.mCallback = null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!this.mSuccess) {
                this.mCallback = null;
            }
            this.mComplete.countDown();
        }

        public void complete() {
            this.mSuccess = true;
        }

        public PendingIntent.OnFinished getCallback() {
            if (this.mCallback == null) {
                return null;
            }
            return new PendingIntent.OnFinished() { // from class: androidx.core.app.d
                @Override // android.app.PendingIntent.OnFinished
                public final void onSendFinished(PendingIntent pendingIntent, Intent intent, int i6, String str, Bundle bundle) {
                    this.f7272a.onSendFinished(pendingIntent, intent, i6, str, bundle);
                }
            };
        }
    }

    private PendingIntentCompat() {
    }

    static int addMutabilityFlags(boolean z5, int i6) {
        int i7;
        if (!z5) {
            i7 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i6;
            }
            i7 = 33554432;
        }
        return i7 | i6;
    }

    public static PendingIntent getActivities(Context context, int i6, @SuppressLint({"ArrayReturn"}) Intent[] intentArr, int i7, Bundle bundle, boolean z5) {
        return PendingIntent.getActivities(context, i6, intentArr, addMutabilityFlags(z5, i7), bundle);
    }

    public static PendingIntent getActivity(Context context, int i6, Intent intent, int i7, boolean z5) {
        return PendingIntent.getActivity(context, i6, intent, addMutabilityFlags(z5, i7));
    }

    public static PendingIntent getBroadcast(Context context, int i6, Intent intent, int i7, boolean z5) {
        return PendingIntent.getBroadcast(context, i6, intent, addMutabilityFlags(z5, i7));
    }

    public static PendingIntent getForegroundService(Context context, int i6, Intent intent, int i7, boolean z5) {
        return Api26Impl.getForegroundService(context, i6, intent, addMutabilityFlags(z5, i7));
    }

    public static PendingIntent getService(Context context, int i6, Intent intent, int i7, boolean z5) {
        return PendingIntent.getService(context, i6, intent, addMutabilityFlags(z5, i7));
    }

    @SuppressLint({"LambdaLast"})
    public static void send(PendingIntent pendingIntent, int i6, PendingIntent.OnFinished onFinished, Handler handler) throws PendingIntent.CanceledException {
        GatedCallback gatedCallback = new GatedCallback(onFinished);
        try {
            pendingIntent.send(i6, gatedCallback.getCallback(), handler);
            gatedCallback.complete();
            gatedCallback.close();
        } catch (Throwable th) {
            try {
                gatedCallback.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static PendingIntent getActivities(Context context, int i6, @SuppressLint({"ArrayReturn"}) Intent[] intentArr, int i7, boolean z5) {
        return PendingIntent.getActivities(context, i6, intentArr, addMutabilityFlags(z5, i7));
    }

    public static PendingIntent getActivity(Context context, int i6, Intent intent, int i7, Bundle bundle, boolean z5) {
        return PendingIntent.getActivity(context, i6, intent, addMutabilityFlags(z5, i7), bundle);
    }

    @SuppressLint({"LambdaLast"})
    public static void send(PendingIntent pendingIntent, @SuppressLint({"ContextFirst"}) Context context, int i6, Intent intent, PendingIntent.OnFinished onFinished, Handler handler) throws PendingIntent.CanceledException {
        send(pendingIntent, context, i6, intent, onFinished, handler, null, null);
    }

    @SuppressLint({"LambdaLast"})
    public static void send(PendingIntent pendingIntent, @SuppressLint({"ContextFirst"}) Context context, int i6, Intent intent, PendingIntent.OnFinished onFinished, Handler handler, String str, Bundle bundle) throws PendingIntent.CanceledException {
        GatedCallback gatedCallback = new GatedCallback(onFinished);
        try {
            pendingIntent.send(context, i6, intent, onFinished, handler, str, bundle);
            gatedCallback.complete();
            gatedCallback.close();
        } catch (Throwable th) {
            try {
                gatedCallback.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
