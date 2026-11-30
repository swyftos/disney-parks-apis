package lh0;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class s3 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public s3(l5 l5Var, Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        new File(this.a.getFilesDir(), "microblink_intent_data/" + this.b).delete();
    }
}
