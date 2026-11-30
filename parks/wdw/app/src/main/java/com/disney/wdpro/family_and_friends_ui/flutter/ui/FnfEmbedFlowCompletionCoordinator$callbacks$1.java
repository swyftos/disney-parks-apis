package com.disney.wdpro.family_and_friends_ui.flutter.ui;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.disney.wdpro.family_and_friends_ui.flutter.PartyFlowResultPayload;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfFlutterLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/disney/wdpro/family_and_friends_ui/flutter/ui/FnfEmbedFlowCompletionCoordinator$callbacks$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfEmbedFlowCompletionCoordinator$callbacks$1 implements Application.ActivityLifecycleCallbacks {
    FnfEmbedFlowCompletionCoordinator$callbacks$1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResumed$lambda$0(Activity activity, PartyFlowResultPayload partyFlowResultPayload) {
        FnfEmbedCompletionHandler completionHandler = FnfEmbedFlowCompletionCoordinator.INSTANCE.getCompletionHandler();
        if (completionHandler != null) {
            completionHandler.onFlowCompletedPostDismiss(activity, partyFlowResultPayload);
        } else {
            FnfFlutterLog.INSTANCE.d("No FnfEmbedCompletionHandler set; flow result dropped");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        final PartyFlowResultPayload partyFlowResultPayload;
        View decorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt.contains$default((CharSequence) name, (CharSequence) "FamilyAndFriendsEmbedFlutterActivity", false, 2, (Object) null) || (partyFlowResultPayload = FnfEmbedFlowCompletionCoordinator.armed) == null) {
            return;
        }
        FnfEmbedFlowCompletionCoordinator.armed = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.ui.a
            @Override // java.lang.Runnable
            public final void run() {
                FnfEmbedFlowCompletionCoordinator$callbacks$1.onActivityResumed$lambda$0(activity, partyFlowResultPayload);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
