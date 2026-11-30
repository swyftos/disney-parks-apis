package com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedFlutterApi;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedHostApi;
import com.disney.wdpro.family_and_friends_ui.flutter.ProfileEmbedPigeonError;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.activity.FamilyAndFriendsEmbedFlutterActivity;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfEmbedLaunchQueue;
import com.disney.wdpro.family_and_friends_ui.flutter.util.FnfFlutterLog;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.FlutterFragmentActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugins.GeneratedPluginRegistrant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0016J\u001b\u0010\u000b\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rH\u0002¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\u0007H\u0002J\b\u0010\u0010\u001a\u00020\u0007H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FamilyAndFriendsEmbedFlutterFragment;", "Lio/flutter/embedding/android/FlutterFragment;", "<init>", "()V", "launchQueue", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueue;", "onDestroyView", "", "configureFlutterEngine", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "logPigeonResult", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "scheduleDismiss", "performDismiss", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFamilyAndFriendsEmbedFlutterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FamilyAndFriendsEmbedFlutterFragment.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FamilyAndFriendsEmbedFlutterFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class FamilyAndFriendsEmbedFlutterFragment extends FlutterFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PROFILE_DART_ENTRYPOINT = "profile";

    @NotNull
    private static final String PROFILE_INITIAL_ROUTE = "/";

    @Nullable
    private FnfEmbedLaunchQueue launchQueue;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FamilyAndFriendsEmbedFlutterFragment$Companion;", "", "<init>", "()V", "PROFILE_DART_ENTRYPOINT", "", "PROFILE_INITIAL_ROUTE", "newInstanceForIntent", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FamilyAndFriendsEmbedFlutterFragment;", "intent", "Landroid/content/Intent;", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFamilyAndFriendsEmbedFlutterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FamilyAndFriendsEmbedFlutterFragment.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ui/fragment/FamilyAndFriendsEmbedFlutterFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FamilyAndFriendsEmbedFlutterFragment newInstanceForIntent(@Nullable Intent intent) {
            Bundle bundleBundleFromIntent$family_and_friends_flutter_release = FamilyAndFriendsEmbedFlutterActivity.INSTANCE.bundleFromIntent$family_and_friends_flutter_release(intent);
            FlutterFragment flutterFragmentBuild = new FlutterFragment.NewEngineFragmentBuilder(FamilyAndFriendsEmbedFlutterFragment.class).dartEntrypoint(FamilyAndFriendsEmbedFlutterFragment.PROFILE_DART_ENTRYPOINT).initialRoute(FamilyAndFriendsEmbedFlutterFragment.PROFILE_INITIAL_ROUTE).build();
            Intrinsics.checkNotNull(flutterFragmentBuild, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.FamilyAndFriendsEmbedFlutterFragment");
            FamilyAndFriendsEmbedFlutterFragment familyAndFriendsEmbedFlutterFragment = (FamilyAndFriendsEmbedFlutterFragment) flutterFragmentBuild;
            Bundle bundle = new Bundle();
            Bundle arguments = familyAndFriendsEmbedFlutterFragment.getArguments();
            if (arguments != null) {
                bundle.putAll(arguments);
            }
            bundle.putAll(bundleBundleFromIntent$family_and_friends_flutter_release);
            familyAndFriendsEmbedFlutterFragment.setArguments(bundle);
            return familyAndFriendsEmbedFlutterFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureFlutterEngine$lambda$0(FamilyAndFriendsEmbedFlutterFragment familyAndFriendsEmbedFlutterFragment) {
        FnfFlutterLog.INSTANCE.w("FnfEmbedLaunchQueue: failed to launch, dismissing");
        familyAndFriendsEmbedFlutterFragment.scheduleDismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureFlutterEngine$lambda$2(FnfEmbedFlowDispatcher fnfEmbedFlowDispatcher, String str, Bundle bundle) {
        fnfEmbedFlowDispatcher.dispatch(str, bundle);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logPigeonResult(Object result) {
        String message;
        Throwable th = Result.exceptionOrNull-impl(result);
        if (th == null) {
            FnfFlutterLog.INSTANCE.d("Pigeon launch completed");
            FnfEmbedLaunchQueue fnfEmbedLaunchQueue = this.launchQueue;
            if (fnfEmbedLaunchQueue != null) {
                fnfEmbedLaunchQueue.markDelivered();
                return;
            }
            return;
        }
        ProfileEmbedPigeonError profileEmbedPigeonError = th instanceof ProfileEmbedPigeonError ? (ProfileEmbedPigeonError) th : null;
        if (profileEmbedPigeonError == null || (message = profileEmbedPigeonError.getMessage()) == null) {
            message = th.getMessage();
        }
        FnfFlutterLog.INSTANCE.w("Pigeon launch error: " + message);
    }

    @JvmStatic
    @NotNull
    public static final FamilyAndFriendsEmbedFlutterFragment newInstanceForIntent(@Nullable Intent intent) {
        return INSTANCE.newInstanceForIntent(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performDismiss() {
        if (isAdded()) {
            FlutterFragmentActivity flutterFragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(flutterFragmentActivityRequireActivity, "requireActivity(...)");
            if (!(flutterFragmentActivityRequireActivity instanceof FamilyAndFriendsEmbedFlutterActivity) || ((FamilyAndFriendsEmbedFlutterActivity) flutterFragmentActivityRequireActivity).isFinishing()) {
                return;
            }
            flutterFragmentActivityRequireActivity.finish();
        }
    }

    private final void scheduleDismiss() {
        Looper mainLooper = Looper.getMainLooper();
        if (Intrinsics.areEqual(Looper.myLooper(), mainLooper)) {
            performDismiss();
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.performDismiss();
                }
            });
        }
    }

    public void configureFlutterEngine(@NotNull FlutterEngine flutterEngine) {
        Intrinsics.checkNotNullParameter(flutterEngine, "flutterEngine");
        super.configureFlutterEngine(flutterEngine);
        GeneratedPluginRegistrant.registerWith(flutterEngine);
        FnfFlutterLog.INSTANCE.d("configureFlutterEngine");
        BinaryMessenger binaryMessenger = flutterEngine.getDartExecutor().getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        ProfileEmbedFlutterApi profileEmbedFlutterApi = new ProfileEmbedFlutterApi(binaryMessenger, null, 2, null);
        FnfEmbedLaunchQueue fnfEmbedLaunchQueue = new FnfEmbedLaunchQueue(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.b
            public final Object invoke() {
                return FamilyAndFriendsEmbedFlutterFragment.configureFlutterEngine$lambda$0(this.a);
            }
        });
        this.launchQueue = fnfEmbedLaunchQueue;
        ProfileEmbedHostApi.Companion.setUp$default(ProfileEmbedHostApi.INSTANCE, binaryMessenger, new FnfEmbedHostHandler(this, fnfEmbedLaunchQueue), null, 4, null);
        final Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        final String string = arguments.getString(FamilyAndFriendsEmbedFlutterActivity.EXTRA_LAUNCH_KIND);
        if (string == null) {
            string = FamilyAndFriendsEmbedFlutterActivity.LAUNCH_HUB;
        }
        final FnfEmbedFlowDispatcher fnfEmbedFlowDispatcher = new FnfEmbedFlowDispatcher(profileEmbedFlutterApi, new FamilyAndFriendsEmbedFlutterFragment$configureFlutterEngine$dispatcher$1(this));
        fnfEmbedLaunchQueue.enqueueAndAttempt(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.flutter.ui.fragment.c
            public final Object invoke() {
                return FamilyAndFriendsEmbedFlutterFragment.configureFlutterEngine$lambda$2(fnfEmbedFlowDispatcher, string, arguments);
            }
        });
    }

    public void onDestroyView() {
        DartExecutor dartExecutor;
        BinaryMessenger binaryMessenger;
        FnfEmbedLaunchQueue fnfEmbedLaunchQueue = this.launchQueue;
        if (fnfEmbedLaunchQueue != null) {
            fnfEmbedLaunchQueue.dispose();
        }
        this.launchQueue = null;
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null && (dartExecutor = flutterEngine.getDartExecutor()) != null && (binaryMessenger = dartExecutor.getBinaryMessenger()) != null) {
            ProfileEmbedHostApi.Companion.setUp$default(ProfileEmbedHostApi.INSTANCE, binaryMessenger, null, null, 4, null);
        }
        super.onDestroyView();
    }
}
