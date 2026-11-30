package ak;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class p7 implements ComponentCallbacks {

    @NotNull
    public final oe a;

    @NotNull
    public final Application b;

    @NotNull
    public final DisplayMetrics c;

    @NotNull
    public final ArrayList d;
    public int e;
    public int f;

    public interface a {
        void n(int i, int i2);
    }

    public p7(@NotNull oe oeVar, @NotNull Application application, @NotNull DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(oeVar, "mSdkManager");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
        this.a = oeVar;
        this.b = application;
        this.c = displayMetrics;
        this.d = new ArrayList();
        Object systemService = application.getSystemService("window");
        Pair pair = null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            pair = TuplesKt.to(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        }
        if (pair != null) {
            this.e = ((Number) pair.getFirst()).intValue();
            this.f = ((Number) pair.getSecond()).intValue();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        if (zi.c.a(pi.a.INSTANCE.a(), "exposure_metrics")) {
            Object systemService = this.b.getSystemService("window");
            Pair pair = null;
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getMetrics(this.c);
                DisplayMetrics displayMetrics = this.c;
                pair = TuplesKt.to(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
            }
            if (pair != null) {
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                if (this.e == iIntValue && this.f == iIntValue2) {
                    return;
                }
                this.e = iIntValue;
                this.f = iIntValue2;
                for (a aVar : this.d) {
                    int i = configuration.orientation;
                    aVar.n(iIntValue, iIntValue2);
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.a.b(false);
    }
}
