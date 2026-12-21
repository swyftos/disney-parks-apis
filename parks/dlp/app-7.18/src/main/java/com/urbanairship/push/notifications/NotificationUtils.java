package com.urbanairship.push.notifications;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.UALog;
import com.urbanairship.util.ImageUtils;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NotificationUtils {
    @Nullable
    public static Bitmap fetchBigImage(@NonNull final Context context, @NonNull final URL url) {
        UALog.d("Fetching notification image at URL: %s", new Object[]{url});
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        final int iMax = (int) (((double) Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels)) * 0.75d);
        final int iApplyDimension = (int) TypedValue.applyDimension(1, 240.0f, displayMetrics);
        Future futureSubmit = AirshipExecutors.threadPoolExecutor().submit(new Callable() { // from class: com.urbanairship.push.notifications.NotificationUtils.1
            @Override // java.util.concurrent.Callable
            public Bitmap call() {
                return ImageUtils.fetchScaledBitmap(context, url, iMax, iApplyDimension);
            }
        });
        try {
            return (Bitmap) futureSubmit.get(7L, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException e) {
            UALog.e("Failed to create big picture style, unable to fetch image: %s", new Object[]{e});
            return null;
        } catch (TimeoutException unused) {
            futureSubmit.cancel(true);
            UALog.e("Big picture took longer than %s seconds to fetch.", new Object[]{7L});
            return null;
        }
    }
}
