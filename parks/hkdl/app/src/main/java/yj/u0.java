package yj;

import android.app.Application;
import android.content.Intent;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u0 {
    public final Application a;
    public final s7 b;
    public final bj.d c;
    public final cl d;
    public final aj.c e;
    public int f;

    public u0(Application application, s7 s7Var, bj.d dVar, cl clVar) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        Intrinsics.checkNotNullParameter(s7Var, "overlayLayoutManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(clVar, "drawOverlaysChecker");
        this.a = application;
        this.b = s7Var;
        this.c = dVar;
        this.d = clVar;
        this.e = new aj.c("ClientModeNavigator");
    }

    public final boolean a() {
        if (!this.d.a(this.a)) {
            this.e.f("Cannot enable cs-in-app, permission not granted.");
            return false;
        }
        this.e.j("Client mode enabled");
        uj.b.j(this.a).l().a();
        ej.g.m(this.a, new Intent(this.a, (Class<?>) OverlayService.class));
        this.f = 1;
        return true;
    }
}
