package com.disney.cruise.disneycruise.di;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.activities.FinderDetailsActivity;
import com.disney.cruise.disneycruise.activities.OnboardBookablesActivity;
import com.disney.cruise.disneycruise.activities.mble.ui.MBleLandingActivity;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingActivity;
import com.disney.cruise.disneycruise.feature.dmuster.VideoActivity;
import com.disney.cruise.disneycruise.feature.dmuster.map.MusterMapActivity;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningDetailsActivity;
import com.disney.cruise.disneycruise.onboard.deckplans.ui.DeckPlansActivity;
import com.disney.cruise.disneycruise.onboard.explore.ExploreNavigation;
import com.disney.cruise.disneycruise.onboard.explore.ExploreNavigationFactory;
import com.disney.cruise.disneycruise.onboard.explore.ExploreType;
import com.disney.cruise.disneycruise.onboard.portmap.ui.PortMapActivity;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.app.navigation.TabValue;
import com.go.disney.disneycruise.athome.activity.AtHomeExploreContentPageActivity;
import com.go.disney.disneycruise.athome.activity.AtHomePreferenceCenterActivity;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.activity.DclWebViewActivity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.deeplink.DeepLinkDispatcher;
import com.go.disney.disneycruise.deeplink.DeepLinkVideo;
import com.go.disney.disneycruise.deeplink.config.BaseDeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.config.DeepLinkConfig;
import com.go.disney.disneycruise.deeplink.config.DeepLinkData;
import com.go.disney.disneycruise.deeplink.config.DeepLinkNavigationProvider;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManager;
import com.go.disney.disneycruise.deeplink.manager.DeepLinkManagerImpl;
import com.go.disney.disneycruise.di.video.DclVideoPlayerActivity;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.settings.DclSettings;
import com.go.disney.flutter.view.DclFlutterActivity;
import com.twilio.voice.EventGroupType;
import dagger.Module;
import dagger.Provides;
import dagger.Reusable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DCLDeepLinksModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¨\u0006\u001b"}, d2 = {"Lcom/disney/cruise/disneycruise/di/DCLDeepLinksModule;", "", "<init>", "()V", "provideNavigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "deepLinkDispatcher", "Lcom/go/disney/disneycruise/deeplink/DeepLinkDispatcher;", "provideDeepLinkConfig", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkConfig;", "defaultProvider", "Lcom/go/disney/disneycruise/deeplink/config/DeepLinkNavigationProvider;", "provideDefaultNavigationProvider", "context", "Landroid/content/Context;", EventGroupType.SETTINGS_GROUP, "Lcom/go/disney/disneycruise/settings/DclSettings;", "getVideoPlayerNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "uri", "Landroid/net/Uri;", "provideDeepLinkManager", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManager;", "factory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "managerImpl", "Lcom/go/disney/disneycruise/deeplink/manager/DeepLinkManagerImpl;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class DCLDeepLinksModule {
    public static final DCLDeepLinksModule INSTANCE = new DCLDeepLinksModule();

    private DCLDeepLinksModule() {
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final Navigator.NavigationListener provideNavigationListener(final DeepLinkDispatcher deepLinkDispatcher) {
        Intrinsics.checkNotNullParameter(deepLinkDispatcher, "deepLinkDispatcher");
        return new Navigator.NavigationListener() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule.provideNavigationListener.1
            @Override // com.disney.wdpro.aligator.Navigator.NavigationListener
            public boolean onNavigate(Navigator navigator, NavigationEntry<?> navigationEntry) {
                Intrinsics.checkNotNullParameter(navigator, "navigator");
                Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
                if (!(navigationEntry instanceof DeepLinkNavigationEntry)) {
                    return false;
                }
                DeepLinkNavigationEntry deepLinkNavigationEntry = (DeepLinkNavigationEntry) navigationEntry;
                if (deepLinkNavigationEntry.willLaunchWithImplicitIntent()) {
                    return false;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("is_deep_link_flag", true);
                Uri target = deepLinkNavigationEntry.getTarget();
                Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
                DeepLinkData deepLinkData = new DeepLinkData(target, bundle);
                DeepLinkDispatcher deepLinkDispatcher2 = deepLinkDispatcher;
                Activity activity = navigator.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                deepLinkDispatcher2.handle(activity, deepLinkData);
                return true;
            }
        };
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final DeepLinkConfig provideDeepLinkConfig(DeepLinkNavigationProvider defaultProvider) {
        Intrinsics.checkNotNullParameter(defaultProvider, "defaultProvider");
        return new DeepLinkConfig(defaultProvider, null, 2, null);
    }

    @Provides
    @Singleton
    @JvmStatic
    public static final DeepLinkNavigationProvider provideDefaultNavigationProvider(final Context context, DclSettings settings) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        BaseDeepLinkNavigationProvider baseDeepLinkNavigationProvider = new BaseDeepLinkNavigationProvider();
        baseDeepLinkNavigationProvider.register("explore/venue_detail", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$0(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("explore/activity_detail", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$1(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/future_cruise", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$2(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("preference_center", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda29
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$3(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register(DeepLinkVideo.FULLSCREEN.getLink(), new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$4(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("nativeVideoPlayer", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$5(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/cruise-folio/detail", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$6(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/cruise-folio", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$7(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/cruise-folio/error", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda34
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$8(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/muster-drill/landing", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda35
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$9(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/magicBLE", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$10(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("screens/content", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$11(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register(AnalyticsConstants.ABOUT_ACTION, new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$12(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("any/onboardhybridflow", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$17(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("athome/hybridflow/bookables", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$18(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("athome/hybridflow", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$19(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("destination_info/port_map", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$20(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("explore/daily_activities", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$21(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("myplans", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$22(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("explore/deck_plans", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$23(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("journey-dashboard", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$24(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("contextual-dashboard/content", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$25(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("finder/search", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$26(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("destination_info", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$27(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("spotlight-at-sea/details", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$28(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("menu", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$29(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("chat-bot", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$30(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/my_account", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$31(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/dining_schedule", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$32(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/ship_tips", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$33(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/debarkation", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$34(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/connect_at_sea", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$35(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/muster-drill/checkInFlow/mapScreen", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$36(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("explore/venuedetail", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$37(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("more/connectatsea", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$38(context, (Uri) obj);
            }
        });
        baseDeepLinkNavigationProvider.register("openExternalUrl", new Function1() { // from class: com.disney.cruise.disneycruise.di.DCLDeepLinksModule$$ExternalSyntheticLambda28
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCLDeepLinksModule.provideDefaultNavigationProvider$lambda$39(context, (Uri) obj);
            }
        });
        return baseDeepLinkNavigationProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreVenueDetail.INSTANCE, uri);
        String presentation = exploreDetail.getPresentation();
        if (Intrinsics.areEqual(exploreDetail.getSource(), "vga")) {
            presentation = "stepToRight";
        }
        IntentNavigationEntry navigationEntry = FinderDetailsActivity.getNavigationEntry(context, exploreDetail.getFinderList(), presentation, exploreDetail.getSource());
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$1(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreActivityDetail.INSTANCE, uri);
        IntentNavigationEntry navigationEntry = FinderDetailsActivity.getNavigationEntry(context, exploreDetail.getFinderList(), exploreDetail.getPresentation(), exploreDetail.getSource());
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$2(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IntentNavigationEntry navigatorEntry = VacationPlanningDetailsActivity.getNavigatorEntry(context, uri);
        Intrinsics.checkNotNullExpressionValue(navigatorEntry, "getNavigatorEntry(...)");
        return navigatorEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$3(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AtHomePreferenceCenterActivity.INSTANCE.getNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$4(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return INSTANCE.getVideoPlayerNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$5(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return VideoActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$6(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return FolioActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$7(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return FolioActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$8(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return FolioActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$9(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return MusterLandingActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$10(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MBleLandingActivity.INSTANCE.getNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$11(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return AtHomeExploreContentPageActivity.INSTANCE.getNavigationEntry(context, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$12(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IntentNavigationEntry navigationEntry = AboutAppActivity.getNavigationEntry(context);
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$17(Context context, Uri uri) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter2 = uri.getQueryParameter("bookablesTitles") != null ? uri.getQueryParameter("bookablesTitles") : "";
        int i = -1;
        if (uri.getQueryParameter("requestCode") != null && (queryParameter = uri.getQueryParameter("requestCode")) != null) {
            i = Integer.parseInt(queryParameter);
        }
        int i2 = i;
        return OnboardBookablesActivity.INSTANCE.getNavigationEntry(context, queryParameter2, uri.getQueryParameter("dayOfVoyage") != null ? uri.getQueryParameter("dayOfVoyage") : "", uri.getQueryParameter("url") != null ? uri.getQueryParameter("url") : "", i2, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$18(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclWebViewActivity.INSTANCE.getHybridBookableNavigationEntry(context, "", uri.getQueryParameter("activity-type"), WebConstants.ENTRY_POINT_ID_EXPLORE_ACTIVITIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$19(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclWebViewActivity.INSTANCE.getAnyHybridNavigationEntry(context, WebConstants.ENTRY_POINT_ID_ANY_HYBRID, uri.getQueryParameter("url"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$20(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        PortMapActivity.Companion companion = PortMapActivity.INSTANCE;
        String queryParameter = uri.getQueryParameter("port");
        String queryParameter2 = uri.getQueryParameter("presentation");
        if (queryParameter2 == null) {
            queryParameter2 = "stack";
        }
        return companion.getNavigationEntry(context, queryParameter, queryParameter2, uri.getQueryParameter(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CAMPAIGN_ID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$21(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String queryParameter = it.getQueryParameter("presentation");
        if (queryParameter == null) {
            queryParameter = "stack";
        }
        if (Intrinsics.areEqual(it.getQueryParameter("source"), "vga")) {
            queryParameter = "stepToRight";
        }
        return DclFoundationParentActivity.INSTANCE.getNavigationEntry(context, TabValue.EXPLORE, it.getQueryParameter(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CAMPAIGN_ID), queryParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$22(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String queryParameter = it.getQueryParameter("presentation");
        if (queryParameter == null) {
            queryParameter = "stack";
        }
        if (Intrinsics.areEqual(it.getQueryParameter("source"), "vga")) {
            queryParameter = "stepToRight";
        }
        return DclFoundationParentActivity.INSTANCE.getNavigationEntry(context, TabValue.MY_PLANS, null, queryParameter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$23(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("source");
        String queryParameter2 = uri.getQueryParameter("presentation");
        if (queryParameter2 == null) {
            queryParameter2 = "stack";
        }
        if (Intrinsics.areEqual(queryParameter, "vga")) {
            queryParameter2 = "stepToRight";
        }
        return DeckPlansActivity.INSTANCE.getNavigationEntry(context, uri.getQueryParameter("deck"), queryParameter2, uri.getQueryParameter(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.CAMPAIGN_ID));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$24(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclFlutterActivity.INSTANCE.getNavigationEntry(context, "dcl-journey-dashboard", "", EngineType.JOURNEYDASHBOARD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$25(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DclFlutterActivity.INSTANCE.getNavigationEntry(context, "dcl-contextual-dashboard", "", EngineType.CONTEXTUALDASHBOARD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$26(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DclFlutterActivity.INSTANCE.getNavigationEntry(context, "finder/search", "", EngineType.FINDERSEARCH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$27(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$28(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$29(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$30(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider");
        if (((DclOnBoardCommonsComponentProvider) context).getDclOnBoardCommonsComponent().provideVoyageStateManager().isStateInVoyage()) {
            DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
            String string = it.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return companion.getNavigationEntry(context, string);
        }
        IntentNavigationEntry navigationEntry = DclFoundationAtHomeActivity.getNavigationEntry(context, it.toString());
        Intrinsics.checkNotNull(navigationEntry);
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$31(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$32(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$33(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$34(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$35(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$36(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MusterMapActivity.INSTANCE.getNavigationEntry(context, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$37(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        ExploreNavigation exploreDetail = ExploreNavigationFactory.INSTANCE.getExploreDetail(ExploreType.ExploreVenueDetail.INSTANCE, uri);
        String presentation = exploreDetail.getPresentation();
        if (Intrinsics.areEqual(exploreDetail.getSource(), "vga")) {
            presentation = "stepToRight";
        }
        IntentNavigationEntry navigationEntry = FinderDetailsActivity.getNavigationEntry(context, exploreDetail.getFinderList(), presentation, exploreDetail.getSource());
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$38(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry provideDefaultNavigationProvider$lambda$39(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
    private final IntentNavigationEntry getVideoPlayerNavigationEntry(Context context, Uri uri) {
        String queryParameter = uri.getQueryParameter("content");
        Intent intent = DclVideoPlayerActivity.INSTANCE.getIntent(context);
        if (queryParameter != null) {
            try {
                Intrinsics.checkNotNull(intent.putExtra("actionContentKey", URLDecoder.decode(queryParameter, StandardCharsets.UTF_8.name())));
            } catch (UnsupportedEncodingException e) {
                DLog.e("Error decoding video URL", new Exception("Error decoding video URL: " + queryParameter, e));
            }
        }
        ?? Build2 = new IntentNavigationEntry.Builder(intent).singleTop().build2();
        Intrinsics.checkNotNullExpressionValue(Build2, "build(...)");
        return Build2;
    }

    @Provides
    @JvmStatic
    @Reusable
    public static final DeepLinkManager provideDeepLinkManager(ProxyFactory factory, DeepLinkManagerImpl managerImpl) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(managerImpl, "managerImpl");
        Object objCreateProxy = factory.createProxy(managerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (DeepLinkManager) objCreateProxy;
    }
}
