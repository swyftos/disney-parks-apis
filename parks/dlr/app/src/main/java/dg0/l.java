package dg0;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ a2 b;

    public l(a2 a2Var, Context context) {
        this.b = a2Var;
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
