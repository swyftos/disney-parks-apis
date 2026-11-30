package ak;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class tk {
    public static void a(@NotNull SurfaceView surfaceView, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(surfaceView, "source");
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("surface is not drawn yet");
        }
        PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
    }

    public static void b(@NotNull Window window, @NotNull Bitmap bitmap, @NotNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @Nullable Handler handler) {
        Intrinsics.checkNotNullParameter(window, "source");
        Intrinsics.checkNotNullParameter(bitmap, "dest");
        Intrinsics.checkNotNullParameter(onPixelCopyFinishedListener, "listener");
        if (handler == null) {
            throw new IllegalArgumentException("window is not drawn yet");
        }
        PixelCopy.request(window, (Rect) null, bitmap, onPixelCopyFinishedListener, handler);
    }
}
