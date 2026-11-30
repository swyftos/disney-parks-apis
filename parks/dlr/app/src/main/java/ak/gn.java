package ak;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class gn {

    @SuppressLint({"NewApi"})
    @NotNull
    public final a a;

    public interface a {
        @NotNull
        hh<c> a(@NotNull Window window, float f);
    }

    public static final class b implements a {

        @NotNull
        public final tk a;

        public b(@NotNull tk tkVar) {
            Intrinsics.checkNotNullParameter(tkVar, "pixelCopyInstantiable");
            this.a = tkVar;
        }

        public static final void b(hh hhVar, c cVar, int i) {
            Intrinsics.checkNotNullParameter(hhVar, "$screenCaptureDeferredResult");
            Intrinsics.checkNotNullParameter(cVar, "$screenCaptureResult");
            if (i == 0) {
                hhVar.b(cVar);
                return;
            }
            hhVar.c("PixelCopy capture failed: error " + i);
        }

        @Override // ak.gn.a
        @NotNull
        public final hh<c> a(@NotNull Window window, float f) {
            Intrinsics.checkNotNullParameter(window, "window");
            final c cVar = new c();
            final hh<c> hhVar = new hh<>();
            Intrinsics.checkNotNullParameter(window, "window");
            cVar.c = window.getContext().getResources().getDisplayMetrics().density * f;
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            cVar.a.l(MathKt.roundToInt(decorView.getWidth() / cVar.c), MathKt.roundToInt(decorView.getHeight() / cVar.c));
            View decorView2 = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView2, "window.decorView");
            try {
                tk tkVar = this.a;
                Bitmap bitmap = cVar.a.getBitmap();
                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: ak.hn
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        gn.b.b(hhVar, cVar, i);
                    }
                };
                Handler handler = decorView2.getHandler();
                tkVar.getClass();
                tk.b(window, bitmap, onPixelCopyFinishedListener, handler);
                return hhVar;
            } catch (IllegalArgumentException e) {
                hhVar.c("PixelCopy capture failed: window is not drawn yet. " + e);
                return hhVar;
            }
        }
    }

    public static final class c {

        @NotNull
        public final yi.a a = new yi.a(1, 1, null, null, 12, null);

        @NotNull
        public final yi.a b = new yi.a(1, 1, null, null, 12, null);
        public float c;
    }

    public gn() {
        tk tkVar = new tk();
        Intrinsics.checkNotNullParameter(tkVar, "pixelCopyInstantiable");
        this.a = new b(tkVar);
    }
}
