package lh0;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l5 d;

    public b(l5 l5Var, Context context, boolean z, String str) {
        this.d = l5Var;
        this.a = context;
        this.b = z;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = new File(this.a.getFilesDir(), "microblink_intent_data");
        if (!this.b) {
            File file2 = new File(file, this.c);
            if (file2.exists()) {
                file2.delete();
                return;
            }
            return;
        }
        for (File file3 : file.listFiles()) {
            if (!this.d.b.containsKey(file3.getName())) {
                file3.delete();
            }
        }
    }
}
