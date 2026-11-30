package wg;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
class y {
    private boolean a;
    private final Handler b = new Handler(Looper.getMainLooper(), new a());

    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((v) message.obj).a();
            return true;
        }
    }

    y() {
    }

    synchronized void a(v<?> vVar, boolean z) {
        try {
            if (this.a || z) {
                this.b.obtainMessage(1, vVar).sendToTarget();
            } else {
                this.a = true;
                vVar.a();
                this.a = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
