package xj;

import aj.c;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yj.b3;
import yj.o5;
import yj.t6;
import yj.wa;
import yj.wd;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lxj/a;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "a", "b", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
    public static final c b = new c("ReactNativeProcessLifecycle");
    public final ArrayList a;

    /* JADX INFO: renamed from: xj.a$a, reason: collision with other inner class name */
    public static final class C0307a {
        public final Application a;

        public C0307a(Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }
    }

    public static final class b {
    }

    public a(Application application, e0 e0Var, xj.b bVar, b bVar2) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(bVar, "listener");
        Intrinsics.checkNotNullParameter(bVar2, "reactNativeActivity");
        this.a = new ArrayList();
        application.registerActivityLifecycleCallbacks(this);
        e0Var.getLifecycle().a(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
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
                uj.c cVarC = uj.c.c();
                t6 t6Var = (cVarC == null || (waVarE = cVarC.e()) == null) ? null : waVarE.j;
                if (t6Var == null || (aVar = (o5Var = t6Var.h).e) == null) {
                    return;
                }
                o5Var.a.b(aVar);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void onPause(e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        this.a.clear();
    }

    public final void onResume(e0 e0Var) {
        o5 o5Var;
        b3.a aVar;
        wa waVarE;
        Intrinsics.checkNotNullParameter(e0Var, "owner");
        if (this.a.size() < 2) {
            this.a.add(Boolean.TRUE);
            if (this.a.size() == 2 && ((Boolean) this.a.get(0)).booleanValue() && ((Boolean) this.a.get(1)).booleanValue()) {
                uj.c cVarC = uj.c.c();
                t6 t6Var = (cVarC == null || (waVarE = cVarC.e()) == null) ? null : waVarE.j;
                if (t6Var == null || (aVar = (o5Var = t6Var.h).e) == null) {
                    return;
                }
                o5Var.a.b(aVar);
            }
        }
    }
}
