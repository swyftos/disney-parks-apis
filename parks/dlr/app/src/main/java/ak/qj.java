package ak;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class qj implements w6 {

    @NotNull
    public final mk a;

    @NotNull
    public final Handler b;
    public d5 c;
    public boolean d;

    public qj(@NotNull mk mkVar, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(mkVar, "animationSupervisor");
        Intrinsics.checkNotNullParameter(handler, "uiHandler");
        this.a = mkVar;
        this.b = handler;
    }

    @Override // ak.w6
    public final void a(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        boolean z = this.d;
        boolean zB = this.a.b(decorView);
        this.d = zB;
        if (!z || zB) {
            return;
        }
        Handler handler = this.b;
        d5 d5Var = this.c;
        if (d5Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onDrawRunnable");
            d5Var = null;
        }
        handler.post(d5Var);
    }
}
