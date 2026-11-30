package xg0;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class r3 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public r3(k5 k5Var, Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new File(this.a.getFilesDir(), "microblink_intent_data/" + this.b).delete();
    }
}
