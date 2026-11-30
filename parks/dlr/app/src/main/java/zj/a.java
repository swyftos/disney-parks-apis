package zj;

import ak.b3;
import ak.o5;
import ak.t6;
import ak.wa;
import ak.wd;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.e0;
import cj.c;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lzj/a;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "a", "b", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    @NotNull
    public static final c b = new c("ReactNativeProcessLifecycle");

    @NotNull
    public final ArrayList a;

    /* JADX INFO: renamed from: zj.a$a, reason: collision with other inner class name */
    public static final class C0343a {

        @NotNull
        public final Application a;

        public C0343a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }
    }

    public static final class b {
    }

    public a(@NotNull Application application, @NotNull e0 e0Var, @NotNull zj.b bVar, @NotNull b bVar2) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(bVar, "listener");
        Intrinsics.checkNotNullParameter(bVar2, "reactNativeActivity");
        this.a = new ArrayList();
        application.registerActivityLifecycleCallbacks(this);
        e0Var.getLifecycle().a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        boolean z;
        o5 o5Var;
        b3.a aVar;
        wa waVarE;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.a.size() < 2) {
            ArrayList arrayList = this.a;
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                Type genericSuperclass = activity.getClass().getGenericSuperclass();
                z = genericSuperclass != null && (Intrinsics.areEqual("class com.facebook.react.ReactActivity", genericSuperclass.toString()) || Intrinsics.areEqual("class io.flutter.embedding.android.FlutterActivity", genericSuperclass.toString()));
            } catch (Exception e) {
                wd.a(b, "Cannot get generic super class", e);
            }
            arrayList.add(Boolean.valueOf(z));
            if (this.a.size() == 2 && ((Boolean) this.a.get(0)).booleanValue() && ((Boolean) this.a.get(1)).booleanValue()) {
                wj.c cVarC = wj.c.c();
                t6 t6Var = (cVarC == null || (waVarE = cVarC.e()) == null) ? null : waVarE.j;
                if (t6Var == null || (aVar = (o5Var = t6Var.h).e) == null) {
                    return;
                }
                o5Var.a.a(aVar);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onPause(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.a.clear();
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(@NotNull e0 e0Var) {
        o5 o5Var;
        b3.a aVar;
        wa waVarE;
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        if (this.a.size() < 2) {
            this.a.add(Boolean.TRUE);
            if (this.a.size() == 2 && ((Boolean) this.a.get(0)).booleanValue() && ((Boolean) this.a.get(1)).booleanValue()) {
                wj.c cVarC = wj.c.c();
                t6 t6Var = (cVarC == null || (waVarE = cVarC.e()) == null) ? null : waVarE.j;
                if (t6Var == null || (aVar = (o5Var = t6Var.h).e) == null) {
                    return;
                }
                o5Var.a.a(aVar);
            }
        }
    }
}
