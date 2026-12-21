package com.contentsquare.android.sdk;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class L0 implements ComponentCallbacks {

    @NotNull
    public final C0357x5 a;

    @NotNull
    public final Application b;

    @NotNull
    public final DisplayMetrics c;

    @NotNull
    public final ArrayList d;
    public int e;
    public int f;

    public interface a {
        void a(int i, int i2);
    }

    public L0(@NotNull C0357x5 c0357x5, @NotNull Application application, @NotNull DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(c0357x5, "mSdkManager");
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
        this.a = c0357x5;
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
        if (C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.EXPOSURE_METRICS)) {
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
                    aVar.a(iIntValue, iIntValue2);
                }
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.a.a(false);
    }
}
