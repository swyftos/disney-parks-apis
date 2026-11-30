package p000;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχχχϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractRunnableC0552 implements Runnable {

    /* JADX INFO: renamed from: Ж041604160416Ж0416Ж, reason: contains not printable characters */
    private static final HandlerC0553 f25960416041604160416 = new HandlerC0553();

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχχχϖϖ$ϖϖϖϖϖχϖ, reason: contains not printable characters */
    public private static class HandlerC0553 extends Handler {

        /* JADX INFO: renamed from: ЖЖЖЖ04160416Ж, reason: contains not printable characters */
        private static final int f259704160416 = 0;

        public HandlerC0553() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj = message.obj;
            if (obj instanceof AbstractRunnableC0552) {
                AbstractRunnableC0552 abstractRunnableC0552 = (AbstractRunnableC0552) obj;
                if (message.what != 0) {
                    return;
                }
                abstractRunnableC0552.m214704450445();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2146044504450445();
        HandlerC0553 handlerC0553 = f25960416041604160416;
        handlerC0553.sendMessage(handlerC0553.obtainMessage(0, this));
    }

    /* JADX INFO: renamed from: х04450445х0445хх, reason: contains not printable characters */
    public abstract void m2146044504450445();

    /* JADX INFO: renamed from: ххх04450445хх, reason: contains not printable characters */
    public abstract void m214704450445();
}
