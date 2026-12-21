package com.go.disney.disneycruise.chat.di;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.managers.GetGuestsManager;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.di.modules.ChatModule;
import com.go.disney.disneycruise.chat.di.modules.ChatWorkerModule;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule;
import com.go.disney.disneycruise.chat.presentation.activities.ChatActivity;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatAddContactsViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.GuestServicesErrorViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModelFactory;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.chat.workers.factories.ChatWorkerFactory;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.feature.disneyUnchartedAdventure.OnboardDuaAssetManager;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import dagger.Component;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {ChatModule.class, ChatWorkerModule.class})
public interface ChatComponent {
    void inject(ChatActivity chatActivity);

    void inject(ChatInboxActivity chatInboxActivity);

    void inject(DclChatActivity dclChatActivity);

    void inject(ChatFragment chatFragment);

    DeskSelectionSubComponent plus(DeskSelectionModule deskSelectionModule);

    AcceptanceServiceManager provideAcceptanceServiceManager();

    AdobeAnalyticsHelper provideAdobeAnalyticsHelper();

    @Named("conversationId")
    SharedPreferences provideApiHeaderSharedPreferences();

    AppMetricsHelper provideAppMetricsHelper();

    Application provideApplication();

    AtHomeToOnboardEmbarking provideAtHomeToOnboardEmbarking();

    BannerHelper provideBannerHelper();

    ChatAddContactsViewModelFactory provideChatAddContactsViewModelFactory();

    ChatAnalytics provideChatAnalytics();

    ChatClient provideChatClient();

    ChatConnectionStatus provideChatConnectionStatusLiveData();

    ChatContactDetailViewModelFactory provideChatContactDetailViewModelFactory();

    ChatConversationsListViewModelFactory provideChatConversationsListViewModelFactory();

    ChatDatabase provideChatDatabase();

    ChatGroupDetailViewModelFactory provideChatGroupDetailViewModelFactory();

    ChatInboxViewModelFactory provideChatInboxViewModelFactory();

    ChatSyncManager provideChatManager();

    ChatMessageRepository provideChatMessageRepository();

    ChatMetricsAnalytics provideChatMetricsAnalytics();

    ChatNotificationsManager provideChatNotificationManager();

    ChatWorkerFactory provideChatWorkerFactory();

    ChildPermissionManager provideChildPermissionManager();

    ContactRepository provideContactRepository();

    CryptoSecurityUtils provideCryptoSecurityUtils();

    DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper();

    DeskSelectionViewModelFactory provideDeskSelectionViewModelFactory();

    @Named(OnboardDuaAssetManager.NAME)
    DuaAssetManager provideDuaAssetManager();

    @Named("EditNicknameIntent")
    Intent provideEditNicknameIntent();

    FcmTokenData provideFcmTokenData();

    GetGuestsManager provideGetGuestManager();

    GtmConfig provideGtmConfig();

    GuestApiClient provideGuestApiClient();

    GuestData provideGuestData();

    GuestRepository provideGuestRepository();

    GuestServicesErrorViewModelFactory provideGuestServicesErrorViewModelFactory();

    InterstitialQueueViewModelFactory provideInterstitialQueueViewModelFactory();

    MinorPermissionsSettings provideMinorPermissionsSettings();

    NickNameManager provideNicknameManager();

    @Named("NotificationAuthenticationListener")
    AuthenticationListener provideNotificationAuthenticationListener();

    NotificationsSettings provideNotificationsSettings();

    OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper();

    OneTrustHelper provideOneTrustHelper();

    ParkAppConfiguration provideParkAppConfiguration();

    RemoteConfig provideRemoteConfig();

    ShipConnectivityLiveData provideShipConnectivityLiveData();

    ShipMessagesManager provideShipMessagesManager();

    SmackConfigValues provideSmackConfigValues();

    UnauthorizedHelper provideUnauthorizedHelper();

    VoyageShipData provideVoyageShipData();

    VoyageStateManager provideVoyageStateManager();

    XControlRepository provideXControlRepository();
}
