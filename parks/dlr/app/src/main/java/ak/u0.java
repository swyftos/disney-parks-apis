package ak;

import android.app.Application;
import android.content.Intent;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class u0 {

    @NotNull
    public final Application a;

    @NotNull
    public final s7 b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final cl d;

    @NotNull
    public final cj.c e;
    public int f;

    public u0(@NotNull Application application, @NotNull s7 s7Var, @NotNull dj.d dVar, @NotNull cl clVar) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        Intrinsics.checkNotNullParameter(s7Var, "overlayLayoutManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(clVar, "drawOverlaysChecker");
        this.a = application;
        this.b = s7Var;
        this.c = dVar;
        this.d = clVar;
        this.e = new cj.c("ClientModeNavigator");
    }

    public final boolean a() {
        if (!this.d.a(this.a)) {
            this.e.f("Cannot enable cs-in-app, permission not granted.");
            return false;
        }
        this.e.j("Client mode enabled");
        wj.b.j(this.a).l().a();
        gj.g.m(this.a, new Intent(this.a, (Class<?>) OverlayService.class));
        this.f = 1;
        return true;
    }
}
