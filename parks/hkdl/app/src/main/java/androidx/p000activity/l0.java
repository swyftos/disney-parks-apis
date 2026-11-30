package androidx.p000activity;

import android.content.res.TypedArray;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final /* synthetic */ class l0 {
    public static /* synthetic */ void a(Object obj) throws Exception {
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (obj instanceof ExecutorService) {
            m0.a((ExecutorService) obj);
        } else if (obj instanceof TypedArray) {
            ((TypedArray) obj).recycle();
        } else {
            n0.a(obj);
        }
    }
}
