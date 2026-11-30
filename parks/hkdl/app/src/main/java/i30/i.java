package i30;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public class i {
    private static final String TAG = "i";
    private j30.g cameraInstance;
    private Rect cropRect;
    private f decoder;
    private Handler handler;
    private Handler resultHandler;
    private HandlerThread thread;
    private boolean running = false;
    private final Object LOCK = new Object();
    private final Handler.Callback callback = new a();
    private final j30.p previewCallback = new b();

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == pm.f.zxing_decode) {
                i.this.g((l) message.obj);
                return true;
            }
            if (i != pm.f.zxing_preview_failed) {
                return true;
            }
            i.this.h();
            return true;
        }
    }

    class b implements j30.p {
        b() {
        }

        @Override // j30.p
        public void a(l lVar) {
            synchronized (i.this.LOCK) {
                try {
                    if (i.this.running) {
                        i.this.handler.obtainMessage(pm.f.zxing_decode, lVar).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // j30.p
        public void b(Exception exc) {
            synchronized (i.this.LOCK) {
                try {
                    if (i.this.running) {
                        i.this.handler.obtainMessage(pm.f.zxing_preview_failed).sendToTarget();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public i(j30.g gVar, f fVar, Handler handler) {
        m.a();
        this.cameraInstance = gVar;
        this.decoder = fVar;
        this.resultHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(l lVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        lVar.d(this.cropRect);
        vd0.j jVarF = f(lVar);
        vd0.q qVarC = jVarF != null ? this.decoder.c(jVarF) : null;
        if (qVarC != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            LogInstrumentation.d(TAG, "Found barcode in " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
            if (this.resultHandler != null) {
                Message messageObtain = Message.obtain(this.resultHandler, pm.f.zxing_decode_succeeded, new i30.b(qVarC, lVar));
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
            }
        } else {
            Handler handler = this.resultHandler;
            if (handler != null) {
                Message.obtain(handler, pm.f.zxing_decode_failed).sendToTarget();
            }
        }
        if (this.resultHandler != null) {
            Message.obtain(this.resultHandler, pm.f.zxing_possible_result_points, i30.b.e(this.decoder.d(), lVar)).sendToTarget();
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.cameraInstance.v(this.previewCallback);
    }

    protected vd0.j f(l lVar) {
        if (this.cropRect == null) {
            return null;
        }
        return lVar.a();
    }

    public void i(Rect rect) {
        this.cropRect = rect;
    }

    public void j(f fVar) {
        this.decoder = fVar;
    }

    public void k() {
        m.a();
        HandlerThread handlerThread = new HandlerThread(TAG);
        this.thread = handlerThread;
        handlerThread.start();
        this.handler = new Handler(this.thread.getLooper(), this.callback);
        this.running = true;
        h();
    }

    public void l() {
        m.a();
        synchronized (this.LOCK) {
            this.running = false;
            this.handler.removeCallbacksAndMessages(null);
            this.thread.quit();
        }
    }
}
