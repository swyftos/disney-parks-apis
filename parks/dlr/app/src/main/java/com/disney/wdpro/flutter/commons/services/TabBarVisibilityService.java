package com.disney.wdpro.flutter.commons.services;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.support.activities.a;
import com.disney.wdpro.support.activities.b;
import com.disney.wdpro.support.activities.f;
import com.google.android.exoplayer2.util.MimeTypes;
import h70.g;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bJ\u0018\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u001a\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0018\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/flutter/commons/services/TabBarVisibilityService;", "Landroid/app/Application$ActivityLifecycleCallbacks;", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "currentActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activityVisibilityState", "Ljava/util/WeakHashMap;", "", "setBottomBarVisible", "", "visible", "applyVisibilityToActivity", "activity", "getBottomBarContainer", "Landroid/widget/FrameLayout;", "onActivityResumed", "onActivityPaused", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "Companion", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TabBarVisibilityService implements Application.ActivityLifecycleCallbacks {

    @NotNull
    private static final String TAG = "TabBarVisibilityService";

    @NotNull
    private final WeakHashMap<Activity, Boolean> activityVisibilityState;

    @Nullable
    private WeakReference<Activity> currentActivity;

    @Inject
    public TabBarVisibilityService(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.activityVisibilityState = new WeakHashMap<>();
        application.registerActivityLifecycleCallbacks(this);
    }

    private final void applyVisibilityToActivity(Activity activity, boolean visible) {
        FrameLayout bottomBarContainer = getBottomBarContainer(activity);
        if (bottomBarContainer == null) {
            String simpleName = activity.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder();
            sb.append("applyVisibilityToActivity: No bottom bar found for ");
            sb.append(simpleName);
            return;
        }
        int i = visible ? 0 : 8;
        bottomBarContainer.setVisibility(i);
        String simpleName2 = activity.getClass().getSimpleName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("applyVisibilityToActivity: Applied visibility=");
        sb2.append(i);
        sb2.append(" to ");
        sb2.append(simpleName2);
    }

    private final FrameLayout getBottomBarContainer(Activity activity) {
        if (activity instanceof f) {
            try {
                if (((f) activity).getType() == d.FOUNDATION) {
                    return ((f) activity).getBottomBar();
                }
                return null;
            } catch (UnsupportedOperationException unused) {
                return null;
            }
        }
        if (activity instanceof com.disney.wdpro.support.activities.d) {
            return ((com.disney.wdpro.support.activities.d) activity).getBottomBar();
        }
        if (activity instanceof a) {
            return ((a) activity).getBottomBar();
        }
        return activity instanceof b ? (FrameLayout) activity.findViewById(g.tabContainer) : (FrameLayout) activity.findViewById(g.tabContainer);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("onActivityPaused: ");
        sb.append(simpleName);
        WeakReference<Activity> weakReference = this.currentActivity;
        if ((weakReference != null ? weakReference.get() : null) == activity) {
            this.currentActivity = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String simpleName = activity.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("onActivityResumed: ");
        sb.append(simpleName);
        this.currentActivity = new WeakReference<>(activity);
        Boolean bool = this.activityVisibilityState.get(activity);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            String simpleName2 = activity.getClass().getSimpleName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onActivityResumed: Restoring visibility=");
            sb2.append(zBooleanValue);
            sb2.append(" for ");
            sb2.append(simpleName2);
            applyVisibilityToActivity(activity, zBooleanValue);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void setBottomBarVisible(boolean visible) {
        WeakReference<Activity> weakReference = this.currentActivity;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null) {
            return;
        }
        String simpleName = activity.getClass().getSimpleName();
        StringBuilder sb = new StringBuilder();
        sb.append("setBottomBarVisible: visible=");
        sb.append(visible);
        sb.append(" for ");
        sb.append(simpleName);
        this.activityVisibilityState.put(activity, Boolean.valueOf(visible));
        applyVisibilityToActivity(activity, visible);
    }
}
