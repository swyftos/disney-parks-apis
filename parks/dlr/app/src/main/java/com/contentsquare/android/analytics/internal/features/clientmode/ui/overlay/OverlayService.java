package com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay;

import ak.aa;
import ak.e7;
import ak.hj;
import ak.mg;
import ak.r2;
import ak.s7;
import ak.xd;
import android.app.Application;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import cj.c;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/OverlayService;", "Landroid/app/Service;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayService.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/OverlayService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class OverlayService extends Service {

    @NotNull
    public final c a = new c("OverlayService");
    public xd b;
    public s7 c;

    public final void a() {
        hj hjVar;
        hj hjVar2;
        s7 s7Var = this.c;
        if (s7Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
            s7Var = null;
        }
        if (s7Var.a().getWindowToken() != null) {
            s7Var.c.removeView(s7Var.a());
        }
        mg mgVar = s7Var.i;
        if (mgVar != null && (hjVar2 = mgVar.d) != null) {
            hjVar2.dismiss();
        }
        s7Var.i = null;
        r2 r2Var = s7Var.h;
        if (r2Var != null && (hjVar = r2Var.c) != null) {
            hjVar.dismiss();
        }
        s7Var.h = null;
        s7 s7Var2 = this.c;
        if (s7Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("overlayLayoutManager");
            s7Var2 = null;
        }
        s7Var2.l = null;
        f2 f2Var = s7Var2.m;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        s7Var2.m = null;
        xd xdVar = this.b;
        if (xdVar != null) {
            i2.i(xdVar.k, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Object systemService = getApplication().getSystemService("window");
        if ((systemService instanceof WindowManager ? (WindowManager) systemService : null) == null) {
            stopSelf();
            return;
        }
        c cVar = e7.e;
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "this.application");
        this.b = e7.a.a(application).d;
        Application application2 = getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        s7 s7Var = e7.a.a(application2).a;
        s7Var.d();
        Intrinsics.checkNotNullParameter(s7Var, "<set-?>");
        this.c = s7Var;
        View viewA = s7Var.a();
        if (viewA != null) {
            viewA.setVisibility(0);
        }
        s7Var.e();
        s7Var.l = new aa(this);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.a.l("OnDestroy : ClientModeService is being destroyed");
        a();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onTaskRemoved(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "rootIntent");
        a();
        stopSelf();
        super.onTaskRemoved(intent);
    }
}
