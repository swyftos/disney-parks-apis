package ak;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class kf implements ViewTreeObserver.OnGlobalLayoutListener {

    @NotNull
    public final sd.b a;

    @NotNull
    public final cj.c b;

    @NotNull
    public WeakReference<Window> c;

    public kf(sd.b bVar) {
        cj.c cVar = new cj.c("DecorViewTreeObserver");
        Intrinsics.checkNotNullParameter(bVar, "windowCallbackWrapper");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = bVar;
        this.b = cVar;
        this.c = new WeakReference<>(null);
    }

    public final void a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        View view = null;
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView instanceof ViewGroup) {
            view = decorView;
        } else {
            this.b.f("Cannot get decor view from activity.");
        }
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                this.b.f("Listener to DecorView global layout removed.");
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Window window = this.c.get();
        if (window != null) {
            sd.b bVar = this.a;
            sd.c cVar = sd.c;
            bVar.getClass();
            sd.b.a(window);
        }
    }
}
