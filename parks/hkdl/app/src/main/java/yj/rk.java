package yj;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nMultiWindowCapturer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWindowCapturer.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/windows/MultiWindowCapturer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,192:1\n1855#2,2:193\n1855#2,2:195\n*S KotlinDebug\n*F\n+ 1 MultiWindowCapturer.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/windows/MultiWindowCapturer\n*L\n84#1:193,2\n99#1:195,2\n*E\n"})
public final class rk {
    public final ah a;
    public final in b;
    public final aj.c c;
    public final ng d;
    public final gn.c e;
    public final a f;

    public interface a {
        CountDownLatch a(gn.c cVar, View view, int i, int i2, float f);

        void a();
    }

    public rk(ah ahVar, in inVar) {
        Intrinsics.checkNotNullParameter(ahVar, "sessionReplayConfiguration");
        Intrinsics.checkNotNullParameter(inVar, "treeLogger");
        this.a = ahVar;
        this.b = inVar;
        this.c = new aj.c("MultiWindowCapturer");
        this.d = new ng();
        this.e = new gn.c();
        this.f = new b();
    }

    public static final class b implements a {
        public final HandlerThread a;

        public b() {
            HandlerThread handlerThread = new HandlerThread("HardwareRenderer");
            this.a = handlerThread;
            handlerThread.start();
        }

        public static final void b(gn.c cVar, Bitmap bitmap, int i, float f, int i2, CountDownLatch countDownLatch, int i3) {
            Intrinsics.checkNotNullParameter(cVar, "$screenCaptureResult");
            Intrinsics.checkNotNullParameter(bitmap, "$bitmap");
            Intrinsics.checkNotNullParameter(countDownLatch, "$latch");
            if (i3 == 0) {
                cVar.getClass();
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                cVar.a.h(bitmap, (int) (i / f), (int) (i2 / f));
            }
            countDownLatch.countDown();
        }

        @Override // yj.rk.a
        @SuppressLint({"UseKtx"})
        public final CountDownLatch a(final gn.c cVar, View view, final int i, final int i2, final float f) {
            Intrinsics.checkNotNullParameter(cVar, "screenCaptureResult");
            Intrinsics.checkNotNullParameter(view, "view");
            Handler handler = new Handler(this.a.getLooper());
            Window windowA = zk0.i.a(view);
            if (windowA == null) {
                return null;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (view.getWidth() / f), (int) (view.getHeight() / f), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(\n          …GB_8888\n                )");
            PixelCopy.request(windowA, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: yj.sk
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i3) {
                    rk.b.b(cVar, bitmapCreateBitmap, i, f, i2, countDownLatch, i3);
                }
            }, handler);
            return countDownLatch;
        }

        @Override // yj.rk.a
        public final void a() {
            this.a.interrupt();
        }
    }
}
