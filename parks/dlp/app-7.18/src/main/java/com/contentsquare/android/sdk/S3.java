package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.media3.ui.DefaultTimeBar;
import com.amplitude.core.events.Plan;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class S3 {
    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public static void a(@NotNull SurfaceView surfaceView, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(surfaceView, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("surface is not drawn yet");
        }
        PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public static void a(@NotNull Window window, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(window, Plan.AMP_PLAN_SOURCE);
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("window is not drawn yet");
        }
        PixelCopy.request(window, (Rect) null, bitmap, onPixelCopyFinishedListener, handler);
    }
}
