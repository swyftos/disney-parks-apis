package yj;

import android.view.Window;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class x5 implements Runnable {
    public WeakReference<Window> a = new WeakReference<>(null);

    public abstract void a(Window window);

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.a.get();
        if (window != null) {
            a(window);
        }
    }
}
