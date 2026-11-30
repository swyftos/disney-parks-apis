package com.disney.wdpro.flutter.park.fragments;

import android.os.Bundle;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterTabFragment;
import com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.badging.w;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import yo.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/FeatureMenuFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterTabFragment;", "<init>", "()V", "", "refreshBadges", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;", "logoutDataEvent", "onLogoutEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LogoutDataEvent;)V", "Lcom/squareup/otto/Bus;", "bus", "Lcom/squareup/otto/Bus;", "getBus", "()Lcom/squareup/otto/Bus;", "setBus", "(Lcom/squareup/otto/Bus;)V", "Lcom/disney/wdpro/support/badging/u;", "badgeCounterViewModel", "Lcom/disney/wdpro/support/badging/u;", "getBadgeCounterViewModel", "()Lcom/disney/wdpro/support/badging/u;", "setBadgeCounterViewModel", "(Lcom/disney/wdpro/support/badging/u;)V", "Lcom/disney/wdpro/support/badging/w;", "badgeRefreshService", "Lcom/disney/wdpro/support/badging/w;", "getBadgeRefreshService", "()Lcom/disney/wdpro/support/badging/w;", "setBadgeRefreshService", "(Lcom/disney/wdpro/support/badging/w;)V", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FeatureMenuFragment extends BaseFlutterTabFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXPERIENCE_ENTRY_POINT = "experience";

    @NotNull
    public static final String FEATURE_MENU_ROUTE = "feature-menu";

    @Inject
    public u badgeCounterViewModel;

    @Inject
    public w badgeRefreshService;

    @Inject
    public Bus bus;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/FeatureMenuFragment$Companion;", "", "<init>", "()V", "EXPERIENCE_ENTRY_POINT", "", "FEATURE_MENU_ROUTE", "newInstance", "Lcom/disney/wdpro/flutter/park/fragments/FeatureMenuFragment;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit newInstance$lambda$0(Ref.ObjectRef objectRef, String str, String str2, boolean z, FlutterEngine flutterEngine) {
            Intrinsics.checkNotNullParameter(flutterEngine, "engine");
            FlutterFragment flutterFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(FeatureMenuFragment.class, str).renderMode(RenderMode.texture).transparencyMode(TransparencyMode.transparent).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(false).destroyEngineWithFragment(false).shouldAutomaticallyHandleOnBackPressed(true).build();
            Intrinsics.checkNotNullExpressionValue(flutterFragmentBuild, "build(...)");
            objectRef.element = flutterFragmentBuild;
            Bundle arguments = ((FeatureMenuFragment) flutterFragmentBuild).getArguments();
            if (arguments != null) {
                arguments.putString(a.DART_ENTRY_POINT, "experience");
            }
            Bundle arguments2 = ((FeatureMenuFragment) objectRef.element).getArguments();
            if (arguments2 != null) {
                arguments2.putString(a.INITIAL_ROUTE, str2);
            }
            if (!z) {
                flutterEngine.getNavigationChannel().pushRoute(str2);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final FeatureMenuFragment newInstance(@NotNull FlutterParkEngineManager flutterEngineManager) {
            Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
            final String str = "/feature-menu";
            final String strB = a.INSTANCE.b("/feature-menu");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new FeatureMenuFragment();
            final boolean zHasCachedEngine = flutterEngineManager.hasCachedEngine(strB);
            flutterEngineManager.createEngine(strB, "experience", "/feature-menu", new Function1() { // from class: bp.a
                public final Object invoke(Object obj) {
                    return FeatureMenuFragment.Companion.newInstance$lambda$0(objectRef, strB, str, zHasCachedEngine, (FlutterEngine) obj);
                }
            });
            Object obj = objectRef.element;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.flutter.park.fragments.FeatureMenuFragment");
            return (FeatureMenuFragment) obj;
        }

        private Companion() {
        }
    }

    private final void refreshBadges() {
        getBadgeRefreshService().a("BADGE_IN_VPW");
    }

    @NotNull
    public final u getBadgeCounterViewModel() {
        u uVar = this.badgeCounterViewModel;
        if (uVar != null) {
            return uVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("badgeCounterViewModel");
        return null;
    }

    @NotNull
    public final w getBadgeRefreshService() {
        w wVar = this.badgeRefreshService;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("badgeRefreshService");
        return null;
    }

    @NotNull
    public final Bus getBus() {
        Bus bus = this.bus;
        if (bus != null) {
            return bus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @Subscribe
    public final void onLogoutEvent(@NotNull ProfileManager.LogoutDataEvent logoutDataEvent) {
        Intrinsics.checkNotNullParameter(logoutDataEvent, "logoutDataEvent");
        getBadgeCounterViewModel().R();
    }

    public void onPause() {
        super.onPause();
        getBus().unregister(this);
    }

    @Override // com.disney.wdpro.flutter.commons.fragments.BaseFlutterFragment
    public void onResume() {
        super.onResume();
        getBus().register(this);
        refreshBadges();
    }

    public final void setBadgeCounterViewModel(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<set-?>");
        this.badgeCounterViewModel = uVar;
    }

    public final void setBadgeRefreshService(@NotNull w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "<set-?>");
        this.badgeRefreshService = wVar;
    }

    public final void setBus(@NotNull Bus bus) {
        Intrinsics.checkNotNullParameter(bus, "<set-?>");
        this.bus = bus;
    }
}
