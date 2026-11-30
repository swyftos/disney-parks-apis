package ak;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.TimeSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nViewToBitmapConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewToBitmapConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewToBitmapConverter\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,173:1\n18#2,4:174\n50#2,7:178\n*S KotlinDebug\n*F\n+ 1 ViewToBitmapConverter.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewToBitmapConverter\n*L\n129#1:174,4\n129#1:178,7\n*E\n"})
public final class z1 {

    @NotNull
    public final WeakReference<View> a;

    @NotNull
    public final cj.c b;
    public boolean c;
    public final long d;
    public final float e;

    @Nullable
    public final int f;
    public final long g;

    @NotNull
    public final yi.a h;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            System.arraycopy(q4.a, 0, new int[4], 0, 4);
            int[] iArr = new int[4];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public z1() {
        throw null;
    }

    public static final void a(z1 z1Var, HandlerThread handlerThread, int i) {
        Intrinsics.checkNotNullParameter(z1Var, "this$0");
        Intrinsics.checkNotNullParameter(handlerThread, "$thread");
        if (i == 0) {
            z1Var.b.f("Successfully copied surface view to bitmap");
        } else {
            z1Var.b.h("Failed to copy surface view to bitmap: " + i);
        }
        handlerThread.quitSafely();
    }

    public static final void b(Surface surface, z1 z1Var, HandlerThread handlerThread, int i) {
        Intrinsics.checkNotNullParameter(surface, "$surface");
        Intrinsics.checkNotNullParameter(z1Var, "this$0");
        Intrinsics.checkNotNullParameter(handlerThread, "$thread");
        surface.release();
        if (i == 0) {
            z1Var.b.f("Successfully copied texture view to bitmap");
        } else {
            z1Var.b.h("Failed to copy texture view to bitmap: " + i);
        }
        handlerThread.quitSafely();
    }

    public final void c(SurfaceView surfaceView) {
        int width = (int) (surfaceView.getWidth() * this.e);
        int height = (int) (surfaceView.getHeight() * this.e);
        if (width <= 0 || height <= 0) {
            return;
        }
        this.h.l(width, height);
        Bitmap bitmap = this.h.getBitmap();
        final HandlerThread handlerThread = new HandlerThread("CSSurfaceScreenshot");
        handlerThread.start();
        PixelCopy.request(surfaceView, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ak.x1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                z1.a(this.a, handlerThread, i);
            }
        }, new Handler(handlerThread.getLooper()));
    }

    public final void d(TextureView textureView) {
        int width = (int) (textureView.getWidth() * this.e);
        int height = (int) (textureView.getHeight() * this.e);
        if (width <= 0 || height <= 0) {
            return;
        }
        final Surface surface = new Surface(textureView.getSurfaceTexture());
        this.h.l(width, height);
        Bitmap bitmap = this.h.getBitmap();
        final HandlerThread handlerThread = new HandlerThread("CSTextureScreenshot");
        handlerThread.start();
        PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ak.y1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                z1.b(surface, this, handlerThread, i);
            }
        }, new Handler(handlerThread.getLooper()));
    }

    public z1(WeakReference weakReference, cj.c cVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(weakReference, "viewRef");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = weakReference;
        this.b = cVar;
        this.c = false;
        this.d = jCurrentTimeMillis;
        this.e = 1.0f;
        View view = (View) weakReference.get();
        if (view != null) {
            view.getWidth();
        }
        View view2 = (View) weakReference.get();
        if (view2 != null) {
            view2.getHeight();
        }
        this.g = 1000L;
        yi.a aVar = new yi.a(1, 1, null, null, 12, null);
        this.h = aVar;
        View view3 = (View) weakReference.get();
        if (view3 != null) {
            if (view3 instanceof ViewGroup) {
                this.f = 1;
                long j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                aVar.g(view3, 1.0f);
                long j2 = Duration.getInWholeMilliseconds-impl(TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j));
                this.g = RangesKt.coerceIn(j2 * 1000, 1000L, Math.max(j2, 1000L) * 1000);
                return;
            }
            if (view3 instanceof TextureView) {
                this.f = 2;
                d((TextureView) view3);
            } else if (view3 instanceof SurfaceView) {
                this.f = 3;
                c((SurfaceView) view3);
            } else {
                this.f = 4;
                aVar.d(view3, 1.0f);
            }
        }
    }
}
