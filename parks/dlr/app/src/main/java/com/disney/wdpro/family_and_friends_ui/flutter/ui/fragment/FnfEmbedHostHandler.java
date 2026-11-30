package com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.family_and_friends_ui.flutter.PartyFlowResultPayload;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedHostApi;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedFlowCompletionCoordinator;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.activity.FamilyAndFriendsEmbedFlutterActivity;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfEmbedLaunchQueue;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfFlutterLog;
import io.flutter.embedding.android.FlutterFragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FnfEmbedHostHandler;", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedHostApi;", "fragment", "Landroidx/fragment/app/Fragment;", "launchQueue", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueue;", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueue;)V", "onFlowCompleted", "", "result", "Lcom/disney/wdpro/family_and_friends_ui/flutter/PartyFlowResultPayload;", "onFlowDismissed", "onEmbedReady", "dismissHost", "performDismiss", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfEmbedHostHandler implements ProfileEmbedHostApi {

    @NotNull
    private final Fragment fragment;

    @NotNull
    private final FnfEmbedLaunchQueue launchQueue;

    public FnfEmbedHostHandler(@NotNull Fragment fragment, @NotNull FnfEmbedLaunchQueue fnfEmbedLaunchQueue) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fnfEmbedLaunchQueue, "launchQueue");
        this.fragment = fragment;
        this.launchQueue = fnfEmbedLaunchQueue;
    }

    private final void dismissHost() {
        Looper mainLooper = Looper.getMainLooper();
        if (Intrinsics.areEqual(Looper.myLooper(), mainLooper)) {
            performDismiss();
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.performDismiss();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performDismiss() {
        if (!this.fragment.isAdded()) {
            FnfFlutterLog.INSTANCE.d("dismissHost skipped (fragment not added)");
            return;
        }
        FlutterFragmentActivity flutterFragmentActivityRequireActivity = this.fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(flutterFragmentActivityRequireActivity, "requireActivity(...)");
        if (!(flutterFragmentActivityRequireActivity instanceof FamilyAndFriendsEmbedFlutterActivity) || ((FamilyAndFriendsEmbedFlutterActivity) flutterFragmentActivityRequireActivity).isFinishing()) {
            return;
        }
        FnfFlutterLog.INSTANCE.d("dismissHost: finishing activity");
        flutterFragmentActivityRequireActivity.finish();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedHostApi
    public void onEmbedReady() {
        FnfFlutterLog.INSTANCE.d("onEmbedReady received from Flutter");
        this.launchQueue.onEmbedReady();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedHostApi
    public void onFlowCompleted(@NotNull PartyFlowResultPayload result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Activity activity = this.fragment.getActivity();
        if (activity == null) {
            FnfFlutterLog.INSTANCE.d("onFlowCompleted: fragment detached, ignoring");
            return;
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.app.Application");
        FnfEmbedFlowCompletionCoordinator fnfEmbedFlowCompletionCoordinator = FnfEmbedFlowCompletionCoordinator.INSTANCE;
        FnfEmbedCompletionHandler completionHandler = fnfEmbedFlowCompletionCoordinator.getCompletionHandler();
        Intent intent = activity.getIntent();
        PartyFlowResultPayload partyFlowResultPayloadWithGuestNameFallback = FnfEmbedHostHandlerKt.withGuestNameFallback(result, intent != null ? intent.getStringExtra(FamilyAndFriendsEmbedFlutterActivity.EXTRA_GUEST_NAME) : null);
        if (completionHandler != null) {
            completionHandler.onFlowCompletedPreDismiss(activity, partyFlowResultPayloadWithGuestNameFallback);
        }
        fnfEmbedFlowCompletionCoordinator.prepareCompletionOnNextResume(application, partyFlowResultPayloadWithGuestNameFallback);
        dismissHost();
    }

    @Override // com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedHostApi
    public void onFlowDismissed() {
        if (this.fragment.getActivity() == null) {
            FnfFlutterLog.INSTANCE.d("onFlowDismissed: fragment detached, ignoring");
        } else {
            dismissHost();
        }
    }
}
