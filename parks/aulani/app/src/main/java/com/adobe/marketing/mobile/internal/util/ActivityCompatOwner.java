package com.adobe.marketing.mobile.internal.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityCompatOwner.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0017\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\u000bH\u0000¢\u0006\u0002\b)J\u0017\u0010*\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0002\b+J\r\u0010,\u001a\u00020#H\u0000¢\u0006\u0002\b-J\r\u0010.\u001a\u00020#H\u0000¢\u0006\u0002\b/J\r\u00100\u001a\u000201H\u0000¢\u0006\u0002\b2J\r\u00103\u001a\u00020#H\u0000¢\u0006\u0002\b4R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/adobe/marketing/mobile/internal/util/ActivityCompatOwner;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/savedstate/SavedStateRegistryOwner;", "Landroidx/activity/OnBackPressedDispatcherOwner;", "()V", "attachCount", "", "dispatcher", "Landroidx/activity/OnBackPressedDispatcher;", "hostActivity", "Landroid/app/Activity;", "hostLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "onBackPressedDispatcher", "getOnBackPressedDispatcher", "()Landroidx/activity/OnBackPressedDispatcher;", "savedStateRegistry", "Landroidx/savedstate/SavedStateRegistry;", "getSavedStateRegistry", "()Landroidx/savedstate/SavedStateRegistry;", "savedStateRegistryController", "Landroidx/savedstate/SavedStateRegistryController;", "store", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "attachToView", "", "view", "Landroid/view/View;", "attachToView$core_phoneRelease", "bindToHostLifecycle", "activity", "bindToHostLifecycle$core_phoneRelease", "detachFromView", "detachFromView$core_phoneRelease", "onCreate", "onCreate$core_phoneRelease", "onDestroy", "onDestroy$core_phoneRelease", "release", "", "release$core_phoneRelease", "retain", "retain$core_phoneRelease", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ActivityCompatOwner implements LifecycleOwner, ViewModelStoreOwner, SavedStateRegistryOwner, OnBackPressedDispatcherOwner {
    private int attachCount;
    private Activity hostActivity;
    private Application.ActivityLifecycleCallbacks hostLifecycleCallbacks;
    private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
    private final ViewModelStore store = new ViewModelStore();
    private final SavedStateRegistryController savedStateRegistryController = SavedStateRegistryController.Companion.create(this);
    private final OnBackPressedDispatcher dispatcher = new OnBackPressedDispatcher(new Runnable() { // from class: com.adobe.marketing.mobile.internal.util.ActivityCompatOwner$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            ActivityCompatOwner.dispatcher$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatcher$lambda$0() {
    }

    public Lifecycle getLifecycle() {
        return this.lifecycleRegistry;
    }

    /* JADX INFO: renamed from: getViewModelStore, reason: from getter */
    public ViewModelStore getStore() {
        return this.store;
    }

    public SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistryController.getSavedStateRegistry();
    }

    /* JADX INFO: renamed from: getOnBackPressedDispatcher, reason: from getter */
    public OnBackPressedDispatcher getDispatcher() {
        return this.dispatcher;
    }

    public final void retain$core_phoneRelease() {
        this.attachCount++;
    }

    public final boolean release$core_phoneRelease() {
        int i = this.attachCount - 1;
        this.attachCount = i;
        return i <= 0;
    }

    public final void onCreate$core_phoneRelease() {
        this.savedStateRegistryController.performRestore((Bundle) null);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public final void bindToHostLifecycle$core_phoneRelease(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.hostActivity = activity;
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: com.adobe.marketing.mobile.internal.util.ActivityCompatOwner$bindToHostLifecycle$callbacks$1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity2, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity2, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 == this.this$0.hostActivity) {
                    this.this$0.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 == this.this$0.hostActivity) {
                    this.this$0.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 == this.this$0.hostActivity) {
                    this.this$0.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity2) {
                Intrinsics.checkNotNullParameter(activity2, "activity");
                if (activity2 == this.this$0.hostActivity) {
                    this.this$0.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                }
            }
        };
        Application application = activity.getApplication();
        if (application != null) {
            application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        this.hostLifecycleCallbacks = activityLifecycleCallbacks;
    }

    public final void onDestroy$core_phoneRelease() {
        Activity activity;
        Application application;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.hostLifecycleCallbacks;
        if (activityLifecycleCallbacks != null && (activity = this.hostActivity) != null && (application = activity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
        this.hostLifecycleCallbacks = null;
        this.hostActivity = null;
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.store.clear();
    }

    public final void attachToView$core_phoneRelease(View view) {
        if (view != null) {
            ViewTreeLifecycleOwner.set(view, this);
            ViewTreeViewModelStoreOwner.set(view, this);
            ViewTreeSavedStateRegistryOwner.set(view, this);
            ViewTreeOnBackPressedDispatcherOwner.set(view, this);
        }
    }

    public final void detachFromView$core_phoneRelease(View view) {
        if (view != null) {
            ViewTreeLifecycleOwner.set(view, (LifecycleOwner) null);
            ViewTreeViewModelStoreOwner.set(view, (ViewModelStoreOwner) null);
            ViewTreeSavedStateRegistryOwner.set(view, (SavedStateRegistryOwner) null);
        }
    }
}
