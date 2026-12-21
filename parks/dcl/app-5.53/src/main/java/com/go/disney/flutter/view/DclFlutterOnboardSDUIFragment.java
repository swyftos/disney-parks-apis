package com.go.disney.flutter.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.R;
import com.go.disney.disneycruise.R$anim;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.flutter.EngineType;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.systemchannels.NavigationChannel;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DclFlutterOnboardSDUIFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterOnboardSDUIFragment;", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "<init>", "()V", "isViewCreated", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onBackPressed", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nDclFlutterOnboardSDUIFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DclFlutterOnboardSDUIFragment.kt\ncom/go/disney/flutter/view/DclFlutterOnboardSDUIFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
public final class DclFlutterOnboardSDUIFragment extends DclFlutterBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isViewCreated;

    /* JADX INFO: compiled from: DclFlutterOnboardSDUIFragment.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/flutter/view/DclFlutterOnboardSDUIFragment$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_FRAGMENT_ID", "EXTRA_DEEPLINK_PATH", "DELAY_MILLIS", "", "INITIAL_ALPHA", "", "FINAL_ALPHA", "newInstance", "Lcom/go/disney/flutter/view/DclFlutterOnboardSDUIFragment;", "flutterEngineEnum", "Lcom/go/disney/disneycruise/flutter/EngineType;", "deeplinkPath", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DclFlutterOnboardSDUIFragment newInstance(EngineType flutterEngineEnum, String deeplinkPath) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            DclFlutterOnboardSDUIFragment dclFlutterOnboardSDUIFragment = new DclFlutterOnboardSDUIFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("engineType", flutterEngineEnum);
            bundle.putString("cached_engine_id", "screens/page");
            bundle.putString("deeplink_path", deeplinkPath != null ? StringsKt.removePrefix(deeplinkPath, "dcl://") : null);
            bundle.putString("fragment_id", DclBaseActivity.DCL_FLUTTER_ONBOARD_SDUI_FRAGMENT);
            dclFlutterOnboardSDUIFragment.setArguments(bundle);
            return dclFlutterOnboardSDUIFragment;
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry(EngineType flutterEngineEnum, String deeplinkPath) {
            Intrinsics.checkNotNullParameter(flutterEngineEnum, "flutterEngineEnum");
            FragmentNavigationEntry.Builder builderWithContainerId = new FragmentNavigationEntry.Builder(newInstance(flutterEngineEnum, deeplinkPath)).withContainerId(R$id.fragment_container);
            int i = R$anim.fade_in;
            int i2 = R.anim.fade_out;
            FragmentNavigationEntry fragmentNavigationEntryBuild = builderWithContainerId.withAnimations(new NavigationEntry.CustomAnimations(i, i2, i, i2)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        FlutterEngine engine;
        NavigationChannel navigationChannel;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null) {
            getFlutterView().attachToFlutterEngine(flutterEngine);
        }
        getCustomFlutterView().setVisibility(0);
        getCustomFlutterView().setAlpha(0.0f);
        if (!this.isViewCreated) {
            getFlutterManager().refreshInitialPage();
            this.isViewCreated = true;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("deeplink_path", "screens/page")) != null && (engine = getFlutterManager().getFlutterEngineManager().getEngine()) != null && (navigationChannel = engine.getNavigationChannel()) != null) {
            navigationChannel.pushRoute(string);
        }
        return getCustomFlutterView();
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getCustomFlutterView().postDelayed(new Runnable() { // from class: com.go.disney.flutter.view.DclFlutterOnboardSDUIFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DclFlutterOnboardSDUIFragment.onViewCreated$lambda$3(this.f$0);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(final DclFlutterOnboardSDUIFragment dclFlutterOnboardSDUIFragment) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = dclFlutterOnboardSDUIFragment.getCustomFlutterView().animate();
        if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(300L)) == null || (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: com.go.disney.flutter.view.DclFlutterOnboardSDUIFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DclFlutterOnboardSDUIFragment.onViewCreated$lambda$3$lambda$2(this.f$0);
            }
        })) == null) {
            return;
        }
        viewPropertyAnimatorWithEndAction.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3$lambda$2(DclFlutterOnboardSDUIFragment dclFlutterOnboardSDUIFragment) {
        dclFlutterOnboardSDUIFragment.getCustomFlutterView().setVisibility(0);
    }

    @Override // com.go.disney.flutter.view.DclFlutterBaseFragment, com.go.disney.disneycruise.app.DclFragment, com.go.disney.disneycruise.app.navigation.BackPressHandler
    public void onBackPressed() {
        getParentFragmentManager().popBackStack();
    }
}
