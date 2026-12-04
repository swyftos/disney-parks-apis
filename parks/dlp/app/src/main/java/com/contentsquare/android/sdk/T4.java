package com.contentsquare.android.sdk;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.annotation.UiThread;
import androidx.core.view.ViewCompat;
import androidx.media3.ui.DefaultTimeBar;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class T4 {

    @SuppressLint({"NewApi"})
    @NotNull
    public final b a;

    public static final class a implements b {
        @Override // com.contentsquare.android.sdk.T4.b
        @UiThread
        @NotNull
        public final C0096a1<d> a(@NotNull Window window, float f) {
            Intrinsics.checkNotNullParameter(window, "window");
            d dVar = new d();
            C0096a1<d> c0096a1 = new C0096a1<>();
            Intrinsics.checkNotNullParameter(window, "window");
            dVar.c = window.getContext().getResources().getDisplayMetrics().density * f;
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            dVar.a.a(MathKt.roundToInt(decorView.getWidth() / dVar.c), MathKt.roundToInt(decorView.getHeight() / dVar.c));
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            if (ViewCompat.isLaidOut(decorView2)) {
                Intrinsics.checkNotNullParameter(decorView2, "view");
                J4 j4 = dVar.a;
                float f2 = dVar.c;
                j4.getClass();
                Intrinsics.checkNotNullParameter(decorView2, "view");
                float f3 = 1.0f / f2;
                Canvas canvas = j4.b;
                canvas.save();
                canvas.translate(decorView2.getScrollX(), decorView2.getScrollY());
                canvas.scale(f3, f3);
                decorView2.draw(canvas);
                canvas.restore();
                c0096a1.a(dVar);
            } else {
                c0096a1.a("CanvasCapturer: root view is not laid out yet.");
            }
            return c0096a1;
        }
    }

    public interface b {
        @UiThread
        @NotNull
        C0096a1<d> a(@NotNull Window window, float f);
    }

    public static final class d {

        @NotNull
        public final J4 a = new J4(1, 1);

        @NotNull
        public final J4 b = new J4(1, 1);
        public float c;

        @UiThread
        public d() {
        }
    }

    public T4() {
        S3 s3 = new S3();
        Intrinsics.checkNotNullParameter(s3, "pixelCopyInstantiable");
        this.a = new c(s3);
    }

    @RequiresApi(api = DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP)
    public static final class c implements b {

        @NotNull
        public final S3 a;

        public c(@NotNull S3 s3) {
            Intrinsics.checkNotNullParameter(s3, "pixelCopyInstantiable");
            this.a = s3;
        }

        @Override // com.contentsquare.android.sdk.T4.b
        @UiThread
        @NotNull
        public final C0096a1<d> a(@NotNull Window window, float f) {
            Intrinsics.checkNotNullParameter(window, "window");
            final d dVar = new d();
            final C0096a1<d> c0096a1 = new C0096a1<>();
            Intrinsics.checkNotNullParameter(window, "window");
            dVar.c = window.getContext().getResources().getDisplayMetrics().density * f;
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            dVar.a.a(MathKt.roundToInt(decorView.getWidth() / dVar.c), MathKt.roundToInt(decorView.getHeight() / dVar.c));
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            try {
                S3 s3 = this.a;
                Bitmap bitmap = dVar.a.c;
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.contentsquare.android.sdk.T4$c$$ExternalSyntheticLambda0
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        T4.c.a(c0096a1, dVar, i);
                    }
                };
                Handler handler = decorView2.getHandler();
                s3.getClass();
                S3.a(window, bitmap, onPixelCopyFinishedListener, handler);
            } catch (IllegalArgumentException e) {
                c0096a1.a("PixelCopy capture failed: window is not drawn yet. " + e);
            }
            return c0096a1;
        }

        public static final void a(C0096a1 c0096a1, d dVar, int i) {
            Intrinsics.checkNotNullParameter(c0096a1, "$screenCaptureDeferredResult");
            Intrinsics.checkNotNullParameter(dVar, "$screenCaptureResult");
            if (i == 0) {
                c0096a1.a(dVar);
                return;
            }
            c0096a1.a("PixelCopy capture failed: error " + i);
        }
    }
}
