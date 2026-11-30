package com.disney.cruise.disneycruise.feature.more.di;

import android.content.Context;
import android.net.Uri;
import com.disney.cruise.disneycruise.activities.ContactCrewMemberActivity;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.cruise.disneycruise.feature.dmuster.MusterLandingFragment;
import com.disney.cruise.disneycruise.feature.futurecruise.ui.VacationPlanningFragment;
import com.disney.cruise.disneycruise.feature.mobilestreaming.MobileStreamingActivity;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDao;
import com.disney.cruise.disneycruise.feature.more.data.db.MoreScreenDatabase;
import com.disney.cruise.disneycruise.fragments.DiningRotationFragment;
import com.disney.cruise.disneycruise.fragments.MyAccountFragment;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment;
import com.go.disney.disneycruise.flutter.EngineType;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.content.feature.connectatsea.ui.ConnectAtSeaFragment;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.DebarkationInfoFragment;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalFragment;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.ShipTipsFragment;
import com.go.disney.disneycruise.onboard.folio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.unity.presentation.view.DuaInterstitialActivity;
import com.go.disney.disneycruise.util.encrypt.EncryptedDatabase;
import com.go.disney.disneycruise.util.encrypt.EncryptedRoomDatabaseBuilder;
import com.go.disney.flutter.view.DclFlutterOnboardSDUIFragment;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: MoreScreenModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/more/di/MoreScreenModule;", "", "<init>", "()V", "provideMoreScreenDatabase", "Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDatabase;", "context", "Landroid/content/Context;", "provideMoreScreenDao", "Lcom/disney/cruise/disneycruise/feature/more/data/db/MoreScreenDao;", "moreScreenDatabase", "provideDclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "newRelicDeepLinkHandler", "Lcom/go/disney/disneycruise/analytics/NewRelicDeepLinkHandler;", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Module
public final class MoreScreenModule {
    @Provides
    public final MoreScreenDatabase provideMoreScreenDatabase(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (MoreScreenDatabase) EncryptedRoomDatabaseBuilder.build$default(context, MoreScreenDatabase.DATABASE_NAME, EncryptedDatabase.MoreScreenDatabase.INSTANCE, Reflection.getOrCreateKotlinClass(MoreScreenDatabase.class), false, null, 48, null);
    }

    @Provides
    public final MoreScreenDao provideMoreScreenDao(MoreScreenDatabase moreScreenDatabase) {
        Intrinsics.checkNotNullParameter(moreScreenDatabase, "moreScreenDatabase");
        return moreScreenDatabase.moreScreenDao();
    }

    @Provides
    public final DclRouter provideDclRouter(final Context context, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(newRelicDeepLinkHandler, "newRelicDeepLinkHandler");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        DclRouter dclRouter = new DclRouter(null, Long.valueOf(guestData.getStateroom()), newRelicDeepLinkHandler, 1, null);
        dclRouter.addRoute("more/my_account", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$0((Uri) obj);
            }
        });
        dclRouter.addRoute("more/ship_tips", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$1((Uri) obj);
            }
        });
        dclRouter.addRoute("more/debarkation", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$2((Uri) obj);
            }
        });
        dclRouter.addRoute("more/help", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$3((Uri) obj);
            }
        });
        dclRouter.addRoute("more/privacy_legal", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$4((Uri) obj);
            }
        });
        dclRouter.addRoute("more/connect_at_sea", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$5((Uri) obj);
            }
        });
        dclRouter.addRoute("more/future_cruise", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$6((Uri) obj);
            }
        });
        dclRouter.addRoute("more/dining_schedule", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$7((Uri) obj);
            }
        });
        dclRouter.addRoute("chat/inbox", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$8(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("more/crew_halfstack", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$9(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("more/muster-drill/landing", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$10((Uri) obj);
            }
        });
        dclRouter.addRoute("magic-bands/details", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$11((Uri) obj);
            }
        });
        dclRouter.addRoute("more/cruise-folio", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$12(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("more/mobile_streaming", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$13(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("unity-game", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$14(context, (Uri) obj);
            }
        });
        dclRouter.addRoute("screens/page", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$15((Uri) obj);
            }
        });
        dclRouter.addRoute("chat-bot", new Function1() { // from class: com.disney.cruise.disneycruise.feature.more.di.MoreScreenModule$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MoreScreenModule.provideDclRouter$lambda$16(context, (Uri) obj);
            }
        });
        return dclRouter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$0(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavigationEntry navigationEntry = MyAccountFragment.getNavigationEntry();
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$1(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ShipTipsFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$2(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return DebarkationInfoFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$3(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return HelpCenterFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$4(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return PrivacyLegalFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$5(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ConnectAtSeaFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$6(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavigationEntry navigationEntry = VacationPlanningFragment.getNavigationEntry();
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$7(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        NavigationEntry navigationEntry = DiningRotationFragment.getNavigationEntry();
        Intrinsics.checkNotNullExpressionValue(navigationEntry, "getNavigationEntry(...)");
        return navigationEntry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$8(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ChatInboxActivity.Companion companion = ChatInboxActivity.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getNavigationEntry(applicationContext, ChatInboxActivity.ChatScreen.CHAT_INBOX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$9(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ContactCrewMemberActivity.Companion companion = ContactCrewMemberActivity.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getNavigationEntry(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$10(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MusterLandingFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$11(Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MagicbandLandingFragment.INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$12(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FolioActivity.Companion companion = FolioActivity.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getNavigationEntry(applicationContext, it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$13(Context context, Uri it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return MobileStreamingActivity.INSTANCE.getNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$14(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        DuaInterstitialActivity.Companion companion = DuaInterstitialActivity.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return companion.getNavigationEntry(applicationContext, uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$15(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return DclFlutterOnboardSDUIFragment.INSTANCE.getNavigationEntry(EngineType.ONBOARDSDUI, uri.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NavigationEntry provideDclRouter$lambda$16(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        DclFoundationParentActivity.Companion companion = DclFoundationParentActivity.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.getNavigationEntry(context, string);
    }
}
