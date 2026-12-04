package com.contentsquare.android.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.media3.ui.DefaultTimeBar;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class S3 {
    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public static void a(@NotNull SurfaceView surfaceView, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(surfaceView, "source");
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("surface is not drawn yet");
        }
        PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public static void a(@NotNull Window window, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(window, "source");
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("window is not drawn yet");
        }
        PixelCopy.request(window, (Rect) null, bitmap, onPixelCopyFinishedListener, handler);
    }
}
