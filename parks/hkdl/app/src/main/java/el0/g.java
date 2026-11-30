package el0;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.PixelCopy;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.android.FlutterView;
import io.flutter.plugin.common.MethodChannel;
import io.heap.core.common.proto.TrackProtos$Message;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@TargetApi(TrackProtos$Message.IDENTITY_FIELD_NUMBER)
class g {
    private static boolean a = false;
    private static Handler b;
    private static Handler c;

    class a implements Choreographer.FrameCallback {
        final /* synthetic */ Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.a.run();
        }
    }

    public static /* synthetic */ void b(Bitmap bitmap, final MethodChannel.Result result, final int i) {
        Handler handler = new Handler(Looper.getMainLooper());
        if (i != 0) {
            handler.post(new Runnable() { // from class: el0.f
                @Override // java.lang.Runnable
                public final void run() {
                    result.error("Could not copy the pixels", "result was " + i, null);
                }
            });
            return;
        }
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        handler.post(new Runnable() { // from class: el0.e
            @Override // java.lang.Runnable
            public final void run() {
                result.success(byteArrayOutputStream.toByteArray());
            }
        });
    }

    public static /* synthetic */ void f(boolean z, FlutterView flutterView, MethodChannel.Result result, Handler handler, Handler handler2) {
        if (z) {
            j(flutterView, result, handler);
        } else {
            n(handler, handler2, flutterView, result);
        }
    }

    static void g(Activity activity, MethodChannel methodChannel, MethodChannel.Result result) {
        FlutterView flutterViewK = k(activity);
        if (flutterViewK == null) {
            result.error("Could not copy the pixels", "FlutterView is null", null);
            return;
        }
        if (!a) {
            result.error("Could not copy the pixels", "Flutter surface must be converted to image first", null);
            return;
        }
        methodChannel.invokeMethod("scheduleFrame", null);
        if (b == null) {
            HandlerThread handlerThread = new HandlerThread("screenshot");
            handlerThread.start();
            b = new Handler(handlerThread.getLooper());
        }
        if (c == null) {
            c = new Handler(Looper.getMainLooper());
        }
        n(b, c, flutterViewK, result);
    }

    static byte[] h() throws IOException {
        return new byte[0];
    }

    static void i(Activity activity) {
        FlutterView flutterViewK = k(activity);
        if (flutterViewK == null || a) {
            return;
        }
        flutterViewK.convertToImageView();
        a = true;
    }

    private static void j(FlutterView flutterView, final MethodChannel.Result result, Handler handler) {
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(flutterView.getWidth(), flutterView.getHeight(), Bitmap.Config.ARGB_8888);
        int[] iArr = new int[2];
        flutterView.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        PixelCopy.request(((Activity) flutterView.getContext()).getWindow(), new Rect(i, i2, flutterView.getWidth() + i, flutterView.getHeight() + i2), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: el0.d
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i3) {
                g.b(bitmapCreateBitmap, result, i3);
            }
        }, handler);
    }

    public static FlutterView k(Activity activity) {
        if (activity instanceof FlutterActivity) {
            return (FlutterView) activity.findViewById(FlutterActivity.FLUTTER_VIEW_ID);
        }
        if (activity instanceof FlutterFragmentActivity) {
            return (FlutterView) activity.findViewById(FlutterFragment.FLUTTER_VIEW_ID);
        }
        return null;
    }

    static boolean l() {
        return false;
    }

    static void m(Activity activity) {
        FlutterView flutterViewK = k(activity);
        if (flutterViewK == null || !a) {
            return;
        }
        flutterViewK.revertImageView(new Runnable() { // from class: el0.b
            @Override // java.lang.Runnable
            public final void run() {
                g.a = false;
            }
        });
    }

    private static void n(final Handler handler, final Handler handler2, final FlutterView flutterView, final MethodChannel.Result result) {
        final boolean zAcquireLatestImageViewFrame = flutterView.acquireLatestImageViewFrame();
        o(new Runnable() { // from class: el0.a
            @Override // java.lang.Runnable
            public final void run() {
                g.o(new Runnable() { // from class: el0.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        g.f(z, flutterView, result, handler, handler);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(Runnable runnable) {
        Choreographer.getInstance().postFrameCallback(new a(runnable));
    }
}
