package xg0;

import java.util.TimerTask;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class w1 extends TimerTask {
    public final /* synthetic */ f3 a;

    public w1(f3 f3Var) {
        this.a = f3Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.j();
    }
}
