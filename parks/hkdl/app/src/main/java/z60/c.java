package z60;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import ce0.m;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import vd0.k;
import vd0.n;
import vd0.p;
import vd0.q;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
final class c extends Handler {
    private static final String TAG = "c";
    private final c70.a captureFragment;
    private int frameIndex;
    private final k multiFormatReader;
    private boolean running = true;
    private final int FRAME_PROCESSING_RATE = 2;

    c(c70.a aVar, Map<vd0.e, Object> map) {
        k kVar = new k();
        this.multiFormatReader = kVar;
        kVar.e(map);
        this.captureFragment = aVar;
    }

    private static void a(n nVar, Bundle bundle) {
        int[] iArrJ = nVar.j();
        int i = nVar.i();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArrJ, 0, i, i, nVar.h(), Bitmap.Config.ARGB_8888);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 50, byteArrayOutputStream);
        bundle.putByteArray("barcode_bitmap", byteArrayOutputStream.toByteArray());
        bundle.putFloat("barcode_scaled_factor", i / nVar.d());
    }

    private void b(byte[] bArr, int i, int i2) {
        q qVarD;
        Handler handler = this.captureFragment.getHandler();
        if (this.frameIndex != 2) {
            if (handler != null) {
                Message.obtain(handler, ae0.c.c).sendToTarget();
            }
            this.frameIndex++;
            return;
        }
        this.frameIndex = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            n nVarA = this.captureFragment.getCameraManager().a(bArr, i, i2);
            if (nVarA != null) {
                try {
                    qVarD = this.multiFormatReader.d(new vd0.c(new m(nVarA)));
                    this.multiFormatReader.reset();
                } catch (p unused) {
                    this.multiFormatReader.reset();
                    qVarD = null;
                } catch (Throwable th) {
                    this.multiFormatReader.reset();
                    throw th;
                }
            } else {
                qVarD = null;
            }
            if (qVarD == null) {
                if (handler != null) {
                    Message.obtain(handler, ae0.c.c).sendToTarget();
                    return;
                }
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LogInstrumentation.d(TAG, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (handler != null) {
                Message messageObtain = Message.obtain(handler, ae0.c.d, qVarD);
                Bundle bundle = new Bundle();
                a(nVarA, bundle);
                messageObtain.setData(bundle);
                messageObtain.sendToTarget();
            }
        } catch (Exception e) {
            LogInstrumentation.e(TAG, "Unknown error! this may be a bug: %s", e);
            c(e);
        }
    }

    private void c(Throwable th) {
        Handler handler = this.captureFragment.getHandler();
        if (handler != null) {
            Message messageObtain = Message.obtain(handler, ae0.c.a);
            Bundle bundle = new Bundle();
            bundle.putSerializable("EXCEPTION", th);
            messageObtain.setData(bundle);
            messageObtain.sendToTarget();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.running) {
            int i = message.what;
            if (i == ae0.c.b) {
                b((byte[]) message.obj, message.arg1, message.arg2);
            } else if (i == ae0.c.g) {
                this.running = false;
                Looper.myLooper().quit();
            }
        }
    }
}
