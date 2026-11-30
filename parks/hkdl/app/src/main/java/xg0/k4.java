package xg0;

import java.util.TimerTask;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class k4 extends TimerTask {
    public final float[] a = {0.0f, 0.0f, 0.0f};
    public final /* synthetic */ q1 b;

    public k4(q1 q1Var) {
        this.b = q1Var;
    }

    public final /* synthetic */ void a() {
        this.b.b(this.a);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.b.i.post(new Runnable() { // from class: xg0.j4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        });
    }
}
