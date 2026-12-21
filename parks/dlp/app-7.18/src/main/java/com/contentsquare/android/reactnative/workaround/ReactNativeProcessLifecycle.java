package com.contentsquare.android.reactnative.workaround;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.sdk.Q2;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/contentsquare/android/reactnative/workaround/ReactNativeProcessLifecycle;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "a", "b", "c", "library_release"}, k = 1, mv = {1, 8, 0})
public final class ReactNativeProcessLifecycle implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    @NotNull
    public static final Logger d = new Logger("ReactNativeProcessLifecycle");

    @NotNull
    public final c a;

    @NotNull
    public final b b;

    @NotNull
    public final ArrayList c;

    public static final class a {

        @NotNull
        public final Application a;

        public a(@NotNull Application application) {
            Intrinsics.checkNotNullParameter(application, "application");
            this.a = application;
        }
    }

    public static final class b {
    }

    public interface c {
        void a();
    }

    public ReactNativeProcessLifecycle(@NotNull Application application, @NotNull LifecycleOwner lifecycleOwner, @NotNull c cVar, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cVar, "listener");
        Intrinsics.checkNotNullParameter(bVar, "reactNativeActivity");
        this.a = cVar;
        this.b = bVar;
        this.c = new ArrayList();
        application.registerActivityLifecycleCallbacks(this);
        lifecycleOwner.getLifecycle().addObserver(this);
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
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.c.size() < 2) {
            ArrayList arrayList = this.c;
            this.b.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                Type genericSuperclass = activity.getClass().getGenericSuperclass();
                z = genericSuperclass != null && (Intrinsics.areEqual("class com.facebook.react.ReactActivity", genericSuperclass.toString()) || Intrinsics.areEqual("class io.flutter.embedding.android.FlutterActivity", genericSuperclass.toString()));
            } catch (Exception e) {
                Q2.a(d, "Cannot get generic super class", e);
            }
            arrayList.add(Boolean.valueOf(z));
            if (this.c.size() == 2 && ((Boolean) this.c.get(0)).booleanValue() && ((Boolean) this.c.get(1)).booleanValue()) {
                this.a.a();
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

    public final void onPause(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        this.c.clear();
    }

    public final void onResume(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        if (this.c.size() < 2) {
            this.c.add(Boolean.TRUE);
            if (this.c.size() == 2 && ((Boolean) this.c.get(0)).booleanValue() && ((Boolean) this.c.get(1)).booleanValue()) {
                this.a.a();
            }
        }
    }
}
