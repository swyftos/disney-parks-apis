package dg0;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes8.dex */
public final class w1 extends TimerTask {
    public final /* synthetic */ g3 a;

    public w1(g3 g3Var) {
        this.a = g3Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.j();
    }
}
