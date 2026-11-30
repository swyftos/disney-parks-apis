package ak;

import android.view.Window;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public abstract class x5 implements Runnable {

    @NotNull
    public WeakReference<Window> a = new WeakReference<>(null);

    public abstract void b(@NotNull Window window);

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.a.get();
        if (window != null) {
            b(window);
        }
    }
}
