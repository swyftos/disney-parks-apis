package a70;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class e implements Camera.PreviewCallback {
    private static final String TAG = "e";
    private final b configManager;
    private Handler previewHandler;
    private int previewMessage;
    private boolean toInvert;

    e(b bVar) {
        this.configManager = bVar;
    }

    void a(Handler handler, int i) {
        this.previewHandler = handler;
        this.previewMessage = i;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        boolean z = this.toInvert;
        this.toInvert = !z;
        if (!z) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (255 - bArr[i]);
            }
        }
        Point pointE = this.configManager.e();
        Handler handler = this.previewHandler;
        if (pointE == null || handler == null) {
            LogInstrumentation.d(TAG, "Got preview callback, but no handler or resolution available");
        } else {
            handler.obtainMessage(this.previewMessage, pointE.x, pointE.y, bArr).sendToTarget();
            this.previewHandler = null;
        }
    }
}
