package xg0;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class l implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ z1 b;

    public l(z1 z1Var, Context context) {
        this.b = z1Var;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.e(this.a, true);
        } catch (Exception unused) {
        }
    }
}
