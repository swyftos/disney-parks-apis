package com.go.disney.disneycruise.chat.di;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.work.ListenableWorker;
import androidx.work.WorkManager;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.DclFragment_MembersInjector;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity_MembersInjector;
import com.go.disney.disneycruise.authentication.AuthenticationListener;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics_Factory;
import com.go.disney.disneycruise.chat.analytics.ChatContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatContactDetailsAnalytics_Factory;
import com.go.disney.disneycruise.chat.analytics.ChatGroupContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatGroupContactDetailsAnalytics_Factory;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics_Factory;
import com.go.disney.disneycruise.chat.analytics.PushNotificationsAnalytics;
import com.go.disney.disneycruise.chat.analytics.PushNotificationsAnalytics_Factory;
import com.go.disney.disneycruise.chat.cache.ChatMetricsAnalitycsLocalData;
import com.go.disney.disneycruise.chat.cache.ChatMetricsAnalitycsLocalData_Factory;
import com.go.disney.disneycruise.chat.cache.QueuePositionTimestampsSharedPreferences;
import com.go.disney.disneycruise.chat.cache.QueuePositionTimestampsSharedPreferences_Factory;
import com.go.disney.disneycruise.chat.data.database.ChatDatabase;
import com.go.disney.disneycruise.chat.data.managers.GetGuestsManager;
import com.go.disney.disneycruise.chat.data.managers.GetGuestsManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager;
import com.go.disney.disneycruise.chat.data.remote.ShipMessagesManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.SmackManagersHandler;
import com.go.disney.disneycruise.chat.data.remote.SmackManagersHandler_Factory;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues_Factory;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatSyncManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem;
import com.go.disney.disneycruise.chat.data.remote.smack.MessageRetrySystem_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.ReconnectionManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ReconnectionManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.XMPPConnectionHelper;
import com.go.disney.disneycruise.chat.data.remote.smack.XMPPConnectionHelper_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusManager_Factory;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager_Factory;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository_Factory;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository_Factory;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository_Factory;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository_Factory;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatConversationLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatInboxLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ChatMessageLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ShipMessagesLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.WorkgroupQueueLocalDataSource_Factory;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl_Factory;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepositoryImpl;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepositoryImpl_Factory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideApiHeaderProviderPreferencesFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideChatDatabaseFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideDeskSelectionRepositoryFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideEditNicknameIntentFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideExecutorServiceFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideIoDispatcherFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideLongFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideOnBoardEntryPointIntentFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideQueuePositionTimestampsSharedPreferencesFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideResourcesFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideSharedPreferencesFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideVersionNameFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideVirtualEntryChatRepositoryFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideWorkManagerFactory;
import com.go.disney.disneycruise.chat.di.modules.ChatModule_ProvideWorkgroupQueueRepositoryFactory;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule_ProvideDeskSelectionCategoryFactory;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl_Factory;
import com.go.disney.disneycruise.chat.presentation.activities.ChatActivity;
import com.go.disney.disneycruise.chat.presentation.activities.ChatActivity_MembersInjector;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity;
import com.go.disney.disneycruise.chat.presentation.activities.ChatInboxActivity_MembersInjector;
import com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity;
import com.go.disney.disneycruise.chat.presentation.activities.DclChatActivity_MembersInjector;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatFragment_MembersInjector;
import com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment;
import com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment_MembersInjector;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.DeskSelectionAdapter;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.DeskSelectionAdapter_Factory;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager_Factory;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatUnreadMessageNotifier;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatUnreadMessageNotifier_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatAddContactsViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatAddContactsViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatContactDetailViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.DeskSelectionViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.GuestServicesErrorViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.GuestServicesErrorViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModelFactory;
import com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModelFactory_Factory;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus_Factory;
import com.go.disney.disneycruise.chat.workers.ChatWorker;
import com.go.disney.disneycruise.chat.workers.ChatWorker_Factory_Factory;
import com.go.disney.disneycruise.chat.workers.factories.ChatWorkerFactory;
import com.go.disney.disneycruise.disneyunchartedadventure.data.DuaAssetManager;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.network.RetrofitHelper;
import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity_MembersInjector;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.config.ConfigBaseProxy;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.guest.GuestRepository;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.embarking.AtHomeToOnboardEmbarking;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.remote.xcontrol.repository.XControlRepository;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.settings.NotificationsSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings_Factory;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.ResourceProvider;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.encrypt.CryptoSecurityUtils;
import com.google.common.collect.ImmutableMap;
import dagger.internal.DoubleCheck;
import dagger.internal.MapFactory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DaggerChatComponent {
    private DaggerChatComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private ChatModule chatModule;
        private DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

        private Builder() {
        }

        public Builder chatModule(ChatModule chatModule) {
            this.chatModule = (ChatModule) Preconditions.checkNotNull(chatModule);
            return this;
        }

        public Builder dclOnBoardCommonsComponent(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
            this.dclOnBoardCommonsComponent = (DclOnBoardCommonsComponent) Preconditions.checkNotNull(dclOnBoardCommonsComponent);
            return this;
        }

        public ChatComponent build() {
            Preconditions.checkBuilderRequirement(this.chatModule, ChatModule.class);
            Preconditions.checkBuilderRequirement(this.dclOnBoardCommonsComponent, DclOnBoardCommonsComponent.class);
            return new ChatComponentImpl(this.chatModule, this.dclOnBoardCommonsComponent);
        }
    }

    private static final class DeskSelectionSubComponentImpl implements DeskSelectionSubComponent {
        private final ChatComponentImpl chatComponentImpl;
        Provider<DeskSelectionAdapter> deskSelectionAdapterProvider;
        private final DeskSelectionSubComponentImpl deskSelectionSubComponentImpl = this;
        Provider<Map<Integer, DelegateAdapter<?, ?>>> namedMapOfIntegerAndDelegateAdapterOfAndProvider;
        Provider<DelegateAdapter<?, ?>> provideDeskSelectionCategoryProvider;
        Provider<DeskSelectionCategoryDelegate.OnItemListener> provideSelectionCategoryDelegateActionsListenerProvider;

        DeskSelectionSubComponentImpl(ChatComponentImpl chatComponentImpl, DeskSelectionModule deskSelectionModuleParam) {
            this.chatComponentImpl = chatComponentImpl;
            initialize(deskSelectionModuleParam);
        }

        private void initialize(final DeskSelectionModule deskSelectionModuleParam) {
            Provider<DeskSelectionCategoryDelegate.OnItemListener> provider = DoubleCheck.provider(DeskSelectionModule_ProvideSelectionCategoryDelegateActionsListenerFactory.create(deskSelectionModuleParam));
            this.provideSelectionCategoryDelegateActionsListenerProvider = provider;
            this.provideDeskSelectionCategoryProvider = DoubleCheck.provider(DeskSelectionModule_ProvideDeskSelectionCategoryFactory.create(deskSelectionModuleParam, provider));
            MapFactory<Integer, DelegateAdapter<?, ?>> mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder = namedMapOfIntegerAndDelegateAdapterOfAndBuilder(deskSelectionModuleParam);
            this.namedMapOfIntegerAndDelegateAdapterOfAndProvider = mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder;
            this.deskSelectionAdapterProvider = DoubleCheck.provider(DeskSelectionAdapter_Factory.create(mapFactoryNamedMapOfIntegerAndDelegateAdapterOfAndBuilder, this.chatComponentImpl.provideApplicationContextProvider));
        }

        MapFactory<Integer, DelegateAdapter<?, ?>> namedMapOfIntegerAndDelegateAdapterOfAndBuilder(DeskSelectionModule deskSelectionModuleParam) {
            MapFactory.Builder builder = MapFactory.builder(1);
            builder.put(129, this.provideDeskSelectionCategoryProvider);
            return builder.build();
        }

        @Override // com.go.disney.disneycruise.chat.di.DeskSelectionSubComponent
        public void inject(DeskSelectionFragment deskSelectionFragment) {
            injectDeskSelectionFragment(deskSelectionFragment);
        }

        private DeskSelectionFragment injectDeskSelectionFragment(DeskSelectionFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.chatComponentImpl.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.chatComponentImpl.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.chatComponentImpl.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.chatComponentImpl.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.chatComponentImpl.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            DeskSelectionFragment_MembersInjector.injectDeskSelectionAdapter(instance, (DeskSelectionAdapter) this.deskSelectionAdapterProvider.get());
            return instance;
        }
    }

    private static final class ChatComponentImpl implements ChatComponent {
        Provider<ChatAddContactsViewModelFactory> chatAddContactsViewModelFactoryProvider;
        Provider<ChatAnalytics> chatAnalyticsProvider;
        Provider<ChatClient> chatClientProvider;
        private final ChatComponentImpl chatComponentImpl = this;
        Provider<ChatConnectionStatus> chatConnectionStatusProvider;
        Provider<ChatContactDetailViewModelFactory> chatContactDetailViewModelFactoryProvider;
        Provider<ChatContactDetailsAnalytics> chatContactDetailsAnalyticsProvider;
        Provider<ChatConversationLocalDataSource> chatConversationLocalDataSourceProvider;
        Provider<ChatConversationRepository> chatConversationRepositoryProvider;
        Provider<ChatGroupContactDetailsAnalytics> chatGroupContactDetailsAnalyticsProvider;
        Provider<ChatGroupDetailViewModelFactory> chatGroupDetailViewModelFactoryProvider;
        Provider<ChatInboxLocalDataSource> chatInboxLocalDataSourceProvider;
        Provider<ChatInboxRepository> chatInboxRepositoryProvider;
        Provider<ChatInboxViewModelFactory> chatInboxViewModelFactoryProvider;
        Provider<ChatMarkerManager> chatMarkerManagerProvider;
        Provider<ChatMessageLocalDataSource> chatMessageLocalDataSourceProvider;
        Provider<ChatMessageRepository> chatMessageRepositoryProvider;
        Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider;
        Provider<ChatMetricsAnalitycsLocalData> chatMetricsAnalitycsLocalDataProvider;
        Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
        private final ChatModule chatModule;
        Provider<ChatNotificationsManager> chatNotificationsManagerProvider;
        Provider<ChatSyncManager> chatSyncManagerProvider;
        Provider<ChatUnreadMessageNotifier> chatUnreadMessageNotifierProvider;
        Provider<ChatViewModelFactory> chatViewModelFactoryProvider;
        Provider<ContactLocalDataSource> contactLocalDataSourceProvider;
        Provider<ContactRemoteDataSource> contactRemoteDataSourceProvider;
        Provider<ContactRepository> contactRepositoryProvider;
        Provider<ConversationUseCasesImpl> conversationUseCasesImplProvider;
        private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;
        Provider<DeskSelectionRepositoryImpl> deskSelectionRepositoryImplProvider;
        Provider<ChatWorker.Factory> factoryProvider;
        Provider<GetGuestsManager> getGuestsManagerProvider;
        Provider<GroupChatManager> groupChatManagerProvider;
        Provider<GuestServicesErrorViewModelFactory> guestServicesErrorViewModelFactoryProvider;
        Provider<IncomingMessageManager> incomingMessageManagerProvider;
        Provider<InterstitialQueueViewModelFactory> interstitialQueueViewModelFactoryProvider;
        Provider<MessageRetrySystem> messageRetrySystemProvider;
        Provider<MinorDeactivationManager> minorDeactivationManagerProvider;
        Provider<NickNameManager> nickNameManagerProvider;
        Provider<OutGoingMessageManager> outGoingMessageManagerProvider;
        Provider<AcceptanceServiceManager> provideAcceptanceServiceManagerProvider;
        Provider<AppMetricsHelper> provideAppMetricsHelperProvider;
        Provider<ParkAppConfiguration> provideApplicationConfigurationProvider;
        Provider<Context> provideApplicationContextProvider;
        Provider<Application> provideApplicationProvider;
        Provider<ChatDatabase> provideChatDatabaseProvider;
        Provider<SharedPreferences> provideChatMetricsAnalitycsLocalDataSharedPreferencesProvider;
        Provider<ChildPermissionManager> provideChildPermissionManagerProvider;
        Provider<ConfigBaseProxy> provideConfigProxyProvider;
        Provider<DclDataStorage> provideDclDataStorageProvider;
        Provider<DclOnBoardAnalyticsHelper> provideDclOnBoardAnalyticsHelperProvider;
        Provider<DeskSelectionRepository> provideDeskSelectionRepositoryProvider;
        Provider<EntryPointPreferences> provideEntryPointPreferencesProvider;
        Provider<Executor> provideExecutorProvider;
        Provider<ExecutorService> provideExecutorServiceProvider;
        Provider<FcmTokenData> provideFcmTokenDataProvider;
        Provider<GlobalEagleRepository> provideGlobalEagleRepositoryProvider;
        Provider<GtmConfig> provideGtmConfigProvider;
        Provider<GuestApiClient> provideGuestApiClientProvider;
        Provider<GuestData> provideGuestDataProvider;
        Provider<CoroutineDispatcher> provideIoDispatcherProvider;
        Provider<Long> provideLongProvider;
        Provider<MinorPermissionsSettings> provideMinorPermissionsSettingsProvider;
        Provider<NotificationsSettings> provideNotificationsSettingsProvider;
        Provider<OnBoardDclRouter> provideOnBoardDclRouterProvider;
        Provider<Intent> provideOnBoardEntryPointIntentProvider;
        Provider<SharedPreferences> provideQueuePositionTimestampsSharedPreferencesProvider;
        Provider<RemoteConfig> provideRemoteConfigProvider;
        Provider<Resources> provideResourcesProvider;
        Provider<RetrofitHelper> provideRetrofitHelperProvider;
        Provider<SharedPreferences> provideSharedPreferencesProvider;
        Provider<ShipConnectivityLiveData> provideShipConnectivityLiveDataProvider;
        Provider<String> provideVersionNameProvider;
        Provider<VirtualEntryChatRepository> provideVirtualEntryChatRepositoryProvider;
        Provider<VirtualGuestServicesManager> provideVirtualGuestServicesManagerProvider;
        Provider<VoyageShipData> provideVoyageShipDataProvider;
        Provider<WorkgroupQueueRepository> provideWorkgroupQueueRepositoryProvider;
        Provider<PushNotificationsAnalytics> pushNotificationsAnalyticsProvider;
        Provider<QueuePositionTimestampsSharedPreferences> queuePositionTimestampsSharedPreferencesProvider;
        Provider<ReconnectionManager> reconnectionManagerProvider;
        Provider<RosterManager> rosterManagerProvider;
        Provider<ShipMessagesLocalDataSource> shipMessagesLocalDataSourceProvider;
        Provider<ShipMessagesManager> shipMessagesManagerProvider;
        Provider<SmackConfigValues> smackConfigValuesProvider;
        Provider<SmackGroupChatHelper> smackGroupChatHelperProvider;
        Provider<SmackManagersHandler> smackManagersHandlerProvider;
        Provider<SmackUtils> smackUtilsProvider;
        Provider<UserDataValues> userDataValuesProvider;
        Provider<VirtualEntryChatRepositoryImpl> virtualEntryChatRepositoryImplProvider;
        Provider<VirtualGuestServicesChatSettings> virtualGuestServicesChatSettingsProvider;
        Provider<VirtualGuestServicesLocalDataSource> virtualGuestServicesLocalDataSourceProvider;
        Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider;
        Provider<WorkgroupManager> workgroupManagerProvider;
        Provider<WorkgroupQueueLocalDataSource> workgroupQueueLocalDataSourceProvider;
        Provider<WorkgroupQueueRepositoryImpl> workgroupQueueRepositoryImplProvider;
        Provider<XMPPConnectionHelper> xMPPConnectionHelperProvider;

        ChatComponentImpl(ChatModule chatModuleParam, DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponentParam;
            this.chatModule = chatModuleParam;
            initialize(chatModuleParam, dclOnBoardCommonsComponentParam);
            initialize2(chatModuleParam, dclOnBoardCommonsComponentParam);
            initialize3(chatModuleParam, dclOnBoardCommonsComponentParam);
            initialize4(chatModuleParam, dclOnBoardCommonsComponentParam);
        }

        WorkManager workManager() {
            return ChatModule_ProvideWorkManagerFactory.provideWorkManager(this.chatModule, (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication()));
        }

        ChatInboxNavigationViewModelFactory chatInboxNavigationViewModelFactory() {
            return new ChatInboxNavigationViewModelFactory((DeskSelectionRepository) this.provideDeskSelectionRepositoryProvider.get(), (WorkgroupQueueRepository) this.provideWorkgroupQueueRepositoryProvider.get(), (SmackGroupChatHelper) this.smackGroupChatHelperProvider.get());
        }

        Map<Class<? extends ListenableWorker>, javax.inject.Provider<ListenableWorkerFactory>> mapOfClassOfAndProviderOfListenableWorkerFactory() {
            return ImmutableMap.of(ChatWorker.class, this.factoryProvider);
        }

        private void initialize(final ChatModule chatModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.provideRemoteConfigProvider = new ProvideRemoteConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideConfigProxyProvider = new ProvideConfigProxyProvider(dclOnBoardCommonsComponentParam);
            this.provideRetrofitHelperProvider = new ProvideRetrofitHelperProvider(dclOnBoardCommonsComponentParam);
            ProvideGuestDataProvider provideGuestDataProvider = new ProvideGuestDataProvider(dclOnBoardCommonsComponentParam);
            this.provideGuestDataProvider = provideGuestDataProvider;
            this.chatClientProvider = DoubleCheck.provider(ChatClient_Factory.create(this.provideRemoteConfigProvider, this.provideConfigProxyProvider, this.provideRetrofitHelperProvider, provideGuestDataProvider));
            ProvideApplicationContextProvider provideApplicationContextProvider = new ProvideApplicationContextProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationContextProvider = provideApplicationContextProvider;
            this.provideSharedPreferencesProvider = SingleCheck.provider(ChatModule_ProvideSharedPreferencesFactory.create(chatModuleParam, provideApplicationContextProvider));
            this.provideVersionNameProvider = DoubleCheck.provider(ChatModule_ProvideVersionNameFactory.create(chatModuleParam, this.provideApplicationContextProvider));
            ProvideGtmConfigProvider provideGtmConfigProvider = new ProvideGtmConfigProvider(dclOnBoardCommonsComponentParam);
            this.provideGtmConfigProvider = provideGtmConfigProvider;
            this.smackConfigValuesProvider = DoubleCheck.provider(SmackConfigValues_Factory.create(this.provideSharedPreferencesProvider, this.provideVersionNameProvider, provideGtmConfigProvider, this.provideRemoteConfigProvider, this.provideGuestDataProvider));
            this.provideChatDatabaseProvider = DoubleCheck.provider(ChatModule_ProvideChatDatabaseFactory.create(chatModuleParam, this.provideApplicationContextProvider));
            ProvideVoyageShipDataProvider provideVoyageShipDataProvider = new ProvideVoyageShipDataProvider(dclOnBoardCommonsComponentParam);
            this.provideVoyageShipDataProvider = provideVoyageShipDataProvider;
            this.userDataValuesProvider = DoubleCheck.provider(UserDataValues_Factory.create(this.provideGuestDataProvider, provideVoyageShipDataProvider));
            this.provideAppMetricsHelperProvider = new ProvideAppMetricsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideShipConnectivityLiveDataProvider = new ProvideShipConnectivityLiveDataProvider(dclOnBoardCommonsComponentParam);
            this.chatConnectionStatusProvider = DoubleCheck.provider(ChatConnectionStatus_Factory.create());
            this.provideFcmTokenDataProvider = new ProvideFcmTokenDataProvider(dclOnBoardCommonsComponentParam);
            this.provideGlobalEagleRepositoryProvider = new ProvideGlobalEagleRepositoryProvider(dclOnBoardCommonsComponentParam);
            Provider<SharedPreferences> provider = SingleCheck.provider(ChatModule_ProvideChatMetricsAnalitycsLocalDataSharedPreferencesFactory.create(chatModuleParam, this.provideApplicationContextProvider));
            this.provideChatMetricsAnalitycsLocalDataSharedPreferencesProvider = provider;
            this.chatMetricsAnalitycsLocalDataProvider = DoubleCheck.provider(ChatMetricsAnalitycsLocalData_Factory.create(provider));
            Provider<SharedPreferences> provider2 = SingleCheck.provider(ChatModule_ProvideQueuePositionTimestampsSharedPreferencesFactory.create(chatModuleParam, this.provideApplicationContextProvider));
            this.provideQueuePositionTimestampsSharedPreferencesProvider = provider2;
            Provider<QueuePositionTimestampsSharedPreferences> provider3 = DoubleCheck.provider(QueuePositionTimestampsSharedPreferences_Factory.create(provider2));
            this.queuePositionTimestampsSharedPreferencesProvider = provider3;
            Provider<ChatMetricsAnalytics> provider4 = DoubleCheck.provider(ChatMetricsAnalytics_Factory.create(this.provideAppMetricsHelperProvider, this.smackConfigValuesProvider, this.provideVoyageShipDataProvider, this.provideShipConnectivityLiveDataProvider, this.chatConnectionStatusProvider, this.provideGuestDataProvider, this.provideFcmTokenDataProvider, this.provideGlobalEagleRepositoryProvider, this.chatMetricsAnalitycsLocalDataProvider, provider3));
            this.chatMetricsAnalyticsProvider = provider4;
            this.contactLocalDataSourceProvider = DoubleCheck.provider(ContactLocalDataSource_Factory.create(this.provideChatDatabaseProvider, this.userDataValuesProvider, provider4));
            this.provideGuestApiClientProvider = new ProvideGuestApiClientProvider(dclOnBoardCommonsComponentParam);
        }

        private void initialize2(final ChatModule chatModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.contactRemoteDataSourceProvider = DoubleCheck.provider(ContactRemoteDataSource_Factory.create(this.chatClientProvider, this.provideGuestApiClientProvider, this.userDataValuesProvider));
            Provider<SmackUtils> provider = DoubleCheck.provider(SmackUtils_Factory.create(this.smackConfigValuesProvider, this.chatMetricsAnalyticsProvider));
            this.smackUtilsProvider = provider;
            Provider<ShipMessagesLocalDataSource> provider2 = DoubleCheck.provider(ShipMessagesLocalDataSource_Factory.create(this.provideRemoteConfigProvider, provider));
            this.shipMessagesLocalDataSourceProvider = provider2;
            this.contactRepositoryProvider = DoubleCheck.provider(ContactRepository_Factory.create(this.contactLocalDataSourceProvider, this.contactRemoteDataSourceProvider, provider2, this.userDataValuesProvider, this.smackConfigValuesProvider, this.provideVoyageShipDataProvider, this.provideGuestDataProvider, this.provideRemoteConfigProvider, this.chatMetricsAnalyticsProvider));
            Provider<ChatMessageLocalDataSource> provider3 = DoubleCheck.provider(ChatMessageLocalDataSource_Factory.create(this.provideGuestDataProvider, this.provideChatDatabaseProvider, this.smackUtilsProvider, this.chatMetricsAnalyticsProvider));
            this.chatMessageLocalDataSourceProvider = provider3;
            this.chatMessageRepositoryProvider = DoubleCheck.provider(ChatMessageRepository_Factory.create(provider3, this.chatClientProvider));
            ProvideDclOnBoardAnalyticsHelperProvider provideDclOnBoardAnalyticsHelperProvider = new ProvideDclOnBoardAnalyticsHelperProvider(dclOnBoardCommonsComponentParam);
            this.provideDclOnBoardAnalyticsHelperProvider = provideDclOnBoardAnalyticsHelperProvider;
            Provider<ChatAnalytics> provider4 = DoubleCheck.provider(ChatAnalytics_Factory.create(provideDclOnBoardAnalyticsHelperProvider));
            this.chatAnalyticsProvider = provider4;
            this.outGoingMessageManagerProvider = DoubleCheck.provider(OutGoingMessageManager_Factory.create(this.chatMessageRepositoryProvider, this.smackUtilsProvider, this.chatConnectionStatusProvider, this.chatMetricsAnalyticsProvider, provider4));
            this.chatMarkerManagerProvider = DoubleCheck.provider(ChatMarkerManager_Factory.create(this.chatMessageRepositoryProvider, this.chatConnectionStatusProvider, this.smackUtilsProvider, this.chatMetricsAnalyticsProvider));
            Provider<ChatConversationLocalDataSource> provider5 = DoubleCheck.provider(ChatConversationLocalDataSource_Factory.create(this.provideChatDatabaseProvider, this.chatMetricsAnalyticsProvider));
            this.chatConversationLocalDataSourceProvider = provider5;
            this.chatConversationRepositoryProvider = DoubleCheck.provider(ChatConversationRepository_Factory.create(provider5));
            Provider<WorkgroupQueueLocalDataSource> provider6 = DoubleCheck.provider(WorkgroupQueueLocalDataSource_Factory.create(this.provideChatDatabaseProvider, this.chatMetricsAnalyticsProvider));
            this.workgroupQueueLocalDataSourceProvider = provider6;
            Provider<WorkgroupQueueRepositoryImpl> provider7 = DoubleCheck.provider(WorkgroupQueueRepositoryImpl_Factory.create(provider6));
            this.workgroupQueueRepositoryImplProvider = provider7;
            Provider<WorkgroupQueueRepository> provider8 = DoubleCheck.provider(ChatModule_ProvideWorkgroupQueueRepositoryFactory.create(chatModuleParam, provider7));
            this.provideWorkgroupQueueRepositoryProvider = provider8;
            this.smackGroupChatHelperProvider = DoubleCheck.provider(SmackGroupChatHelper_Factory.create(this.smackConfigValuesProvider, this.smackUtilsProvider, this.chatConnectionStatusProvider, this.chatMessageRepositoryProvider, this.chatMetricsAnalyticsProvider, this.chatConversationRepositoryProvider, provider8));
            this.provideResourcesProvider = ChatModule_ProvideResourcesFactory.create(chatModuleParam, this.provideApplicationContextProvider);
            Provider<NickNameManager> provider9 = DoubleCheck.provider(NickNameManager_Factory.create(this.contactRepositoryProvider, this.smackUtilsProvider, this.chatMessageRepositoryProvider, this.chatMarkerManagerProvider, this.chatMetricsAnalyticsProvider));
            this.nickNameManagerProvider = provider9;
            Provider<MessageRetrySystem> provider10 = DoubleCheck.provider(MessageRetrySystem_Factory.create(this.chatMessageRepositoryProvider, this.outGoingMessageManagerProvider, this.chatMarkerManagerProvider, this.smackGroupChatHelperProvider, this.smackUtilsProvider, this.provideResourcesProvider, provider9, this.chatMetricsAnalyticsProvider));
            this.messageRetrySystemProvider = provider10;
            this.rosterManagerProvider = DoubleCheck.provider(RosterManager_Factory.create(this.contactRepositoryProvider, this.smackUtilsProvider, this.chatConnectionStatusProvider, provider10, this.chatMetricsAnalyticsProvider));
            this.virtualGuestServicesLocalDataSourceProvider = DoubleCheck.provider(VirtualGuestServicesLocalDataSource_Factory.create(this.provideChatDatabaseProvider, this.chatMetricsAnalyticsProvider));
            ProvideVirtualGuestServicesManagerProvider provideVirtualGuestServicesManagerProvider = new ProvideVirtualGuestServicesManagerProvider(dclOnBoardCommonsComponentParam);
            this.provideVirtualGuestServicesManagerProvider = provideVirtualGuestServicesManagerProvider;
            Provider<DeskSelectionRepositoryImpl> provider11 = DoubleCheck.provider(DeskSelectionRepositoryImpl_Factory.create(this.virtualGuestServicesLocalDataSourceProvider, provideVirtualGuestServicesManagerProvider));
            this.deskSelectionRepositoryImplProvider = provider11;
            this.provideDeskSelectionRepositoryProvider = DoubleCheck.provider(ChatModule_ProvideDeskSelectionRepositoryFactory.create(chatModuleParam, provider11));
            this.provideApplicationProvider = new ProvideApplicationProvider(dclOnBoardCommonsComponentParam);
        }

        private void initialize3(final ChatModule chatModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            ChatModule_ProvideOnBoardEntryPointIntentFactory chatModule_ProvideOnBoardEntryPointIntentFactoryCreate = ChatModule_ProvideOnBoardEntryPointIntentFactory.create(chatModuleParam);
            this.provideOnBoardEntryPointIntentProvider = chatModule_ProvideOnBoardEntryPointIntentFactoryCreate;
            Provider<ChatUnreadMessageNotifier> provider = DoubleCheck.provider(ChatUnreadMessageNotifier_Factory.create(this.provideApplicationProvider, this.provideResourcesProvider, this.chatMessageRepositoryProvider, this.provideGuestDataProvider, chatModule_ProvideOnBoardEntryPointIntentFactoryCreate));
            this.chatUnreadMessageNotifierProvider = provider;
            this.chatNotificationsManagerProvider = DoubleCheck.provider(ChatNotificationsManager_Factory.create(this.chatMessageRepositoryProvider, this.provideDeskSelectionRepositoryProvider, provider, this.userDataValuesProvider, this.smackUtilsProvider, this.smackConfigValuesProvider, this.provideGtmConfigProvider, this.chatMetricsAnalyticsProvider, this.chatMarkerManagerProvider));
            Provider<ConversationUseCasesImpl> provider2 = DoubleCheck.provider(ConversationUseCasesImpl_Factory.create(this.contactRepositoryProvider, this.smackUtilsProvider, this.chatMetricsAnalyticsProvider));
            this.conversationUseCasesImplProvider = provider2;
            Provider<IncomingMessageManager> provider3 = DoubleCheck.provider(IncomingMessageManager_Factory.create(this.chatMessageRepositoryProvider, this.contactRepositoryProvider, this.provideDeskSelectionRepositoryProvider, this.chatMarkerManagerProvider, this.smackUtilsProvider, this.chatNotificationsManagerProvider, provider2, this.chatAnalyticsProvider, this.chatMetricsAnalyticsProvider));
            this.incomingMessageManagerProvider = provider3;
            this.groupChatManagerProvider = DoubleCheck.provider(GroupChatManager_Factory.create(this.smackGroupChatHelperProvider, provider3, this.chatMessageRepositoryProvider, this.contactRepositoryProvider, this.provideResourcesProvider, this.smackUtilsProvider, this.chatConversationRepositoryProvider, this.provideDeskSelectionRepositoryProvider, this.messageRetrySystemProvider, this.chatMetricsAnalyticsProvider, this.chatAnalyticsProvider));
            ProvideApplicationConfigurationProvider provideApplicationConfigurationProvider = new ProvideApplicationConfigurationProvider(dclOnBoardCommonsComponentParam);
            this.provideApplicationConfigurationProvider = provideApplicationConfigurationProvider;
            this.xMPPConnectionHelperProvider = DoubleCheck.provider(XMPPConnectionHelper_Factory.create(this.userDataValuesProvider, this.smackConfigValuesProvider, this.chatMetricsAnalyticsProvider, provideApplicationConfigurationProvider));
            Provider<WorkgroupChatStateManager> provider4 = DoubleCheck.provider(WorkgroupChatStateManager_Factory.create());
            this.workgroupChatStateManagerProvider = provider4;
            this.chatMessagesStateManagerProvider = DoubleCheck.provider(ChatMessagesStateManager_Factory.create(this.smackUtilsProvider, this.chatConnectionStatusProvider, this.provideShipConnectivityLiveDataProvider, this.contactRepositoryProvider, this.chatMetricsAnalyticsProvider, provider4));
            this.minorDeactivationManagerProvider = DoubleCheck.provider(MinorDeactivationManager_Factory.create(this.provideGuestDataProvider, this.chatMetricsAnalyticsProvider));
            Provider<WorkgroupManager> provider5 = DoubleCheck.provider(WorkgroupManager_Factory.create(this.smackConfigValuesProvider, this.provideWorkgroupQueueRepositoryProvider, WorkgroupStatusManager_Factory.create(), this.contactRepositoryProvider, this.provideGuestDataProvider, this.chatMetricsAnalyticsProvider));
            this.workgroupManagerProvider = provider5;
            this.smackManagersHandlerProvider = DoubleCheck.provider(SmackManagersHandler_Factory.create(this.rosterManagerProvider, this.groupChatManagerProvider, this.incomingMessageManagerProvider, this.outGoingMessageManagerProvider, this.chatMessagesStateManagerProvider, this.chatMarkerManagerProvider, this.nickNameManagerProvider, this.minorDeactivationManagerProvider, provider5, this.workgroupChatStateManagerProvider, this.smackUtilsProvider, this.chatMetricsAnalyticsProvider));
            Provider<Long> provider6 = DoubleCheck.provider(ChatModule_ProvideLongFactory.create(chatModuleParam, this.smackConfigValuesProvider));
            this.provideLongProvider = provider6;
            this.reconnectionManagerProvider = DoubleCheck.provider(ReconnectionManager_Factory.create(provider6, this.chatMetricsAnalyticsProvider));
            ChatModule_ProvideExecutorServiceFactory chatModule_ProvideExecutorServiceFactoryCreate = ChatModule_ProvideExecutorServiceFactory.create(chatModuleParam);
            this.provideExecutorServiceProvider = chatModule_ProvideExecutorServiceFactoryCreate;
            this.chatSyncManagerProvider = DoubleCheck.provider(ChatSyncManager_Factory.create(this.userDataValuesProvider, this.xMPPConnectionHelperProvider, this.provideShipConnectivityLiveDataProvider, this.smackManagersHandlerProvider, this.chatConnectionStatusProvider, this.minorDeactivationManagerProvider, this.messageRetrySystemProvider, this.reconnectionManagerProvider, chatModule_ProvideExecutorServiceFactoryCreate, this.chatMetricsAnalyticsProvider));
            ChatInboxLocalDataSource_Factory chatInboxLocalDataSource_FactoryCreate = ChatInboxLocalDataSource_Factory.create(this.provideGuestDataProvider, this.provideChatDatabaseProvider, this.chatMetricsAnalyticsProvider);
            this.chatInboxLocalDataSourceProvider = chatInboxLocalDataSource_FactoryCreate;
            this.chatInboxRepositoryProvider = DoubleCheck.provider(ChatInboxRepository_Factory.create(chatInboxLocalDataSource_FactoryCreate));
            Provider<VirtualEntryChatRepositoryImpl> provider7 = DoubleCheck.provider(VirtualEntryChatRepositoryImpl_Factory.create(this.virtualGuestServicesLocalDataSourceProvider));
            this.virtualEntryChatRepositoryImplProvider = provider7;
            this.provideVirtualEntryChatRepositoryProvider = DoubleCheck.provider(ChatModule_ProvideVirtualEntryChatRepositoryFactory.create(chatModuleParam, provider7));
            this.virtualGuestServicesChatSettingsProvider = VirtualGuestServicesChatSettings_Factory.create(this.provideRemoteConfigProvider, this.provideApplicationConfigurationProvider);
            this.provideEntryPointPreferencesProvider = new ProvideEntryPointPreferencesProvider(dclOnBoardCommonsComponentParam);
            this.provideOnBoardDclRouterProvider = new ProvideOnBoardDclRouterProvider(dclOnBoardCommonsComponentParam);
            this.provideDclDataStorageProvider = new ProvideDclDataStorageProvider(dclOnBoardCommonsComponentParam);
        }

        private void initialize4(final ChatModule chatModuleParam, final DclOnBoardCommonsComponent dclOnBoardCommonsComponentParam) {
            this.chatInboxViewModelFactoryProvider = DoubleCheck.provider(ChatInboxViewModelFactory_Factory.create(this.chatInboxRepositoryProvider, this.provideWorkgroupQueueRepositoryProvider, this.provideVirtualEntryChatRepositoryProvider, this.virtualGuestServicesChatSettingsProvider, this.provideEntryPointPreferencesProvider, this.chatAnalyticsProvider, this.provideOnBoardDclRouterProvider, this.provideDclDataStorageProvider));
            this.chatViewModelFactoryProvider = DoubleCheck.provider(ChatViewModelFactory_Factory.create(this.chatMessageRepositoryProvider, this.contactRepositoryProvider, this.outGoingMessageManagerProvider, this.groupChatManagerProvider, this.rosterManagerProvider, this.chatMarkerManagerProvider, this.provideRemoteConfigProvider, this.chatMessagesStateManagerProvider, this.chatNotificationsManagerProvider, this.conversationUseCasesImplProvider, this.chatMetricsAnalyticsProvider, this.userDataValuesProvider));
            this.provideExecutorProvider = new ProvideExecutorProvider(dclOnBoardCommonsComponentParam);
            this.provideNotificationsSettingsProvider = new ProvideNotificationsSettingsProvider(dclOnBoardCommonsComponentParam);
            this.provideAcceptanceServiceManagerProvider = new ProvideAcceptanceServiceManagerProvider(dclOnBoardCommonsComponentParam);
            this.provideChildPermissionManagerProvider = new ProvideChildPermissionManagerProvider(dclOnBoardCommonsComponentParam);
            this.provideMinorPermissionsSettingsProvider = new ProvideMinorPermissionsSettingsProvider(dclOnBoardCommonsComponentParam);
            ChatContactDetailsAnalytics_Factory chatContactDetailsAnalytics_FactoryCreate = ChatContactDetailsAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.chatContactDetailsAnalyticsProvider = chatContactDetailsAnalytics_FactoryCreate;
            this.chatContactDetailViewModelFactoryProvider = DoubleCheck.provider(ChatContactDetailViewModelFactory_Factory.create(this.contactRepositoryProvider, this.chatMessageRepositoryProvider, this.provideShipConnectivityLiveDataProvider, this.rosterManagerProvider, this.provideExecutorProvider, this.provideNotificationsSettingsProvider, this.chatMetricsAnalyticsProvider, this.provideAcceptanceServiceManagerProvider, this.provideChildPermissionManagerProvider, this.provideMinorPermissionsSettingsProvider, chatContactDetailsAnalytics_FactoryCreate));
            ChatGroupContactDetailsAnalytics_Factory chatGroupContactDetailsAnalytics_FactoryCreate = ChatGroupContactDetailsAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider);
            this.chatGroupContactDetailsAnalyticsProvider = chatGroupContactDetailsAnalytics_FactoryCreate;
            this.chatGroupDetailViewModelFactoryProvider = DoubleCheck.provider(ChatGroupDetailViewModelFactory_Factory.create(this.provideApplicationProvider, this.contactRepositoryProvider, this.chatMessageRepositoryProvider, this.chatConversationRepositoryProvider, this.groupChatManagerProvider, this.provideShipConnectivityLiveDataProvider, this.chatMetricsAnalyticsProvider, chatGroupContactDetailsAnalytics_FactoryCreate));
            this.chatAddContactsViewModelFactoryProvider = DoubleCheck.provider(ChatAddContactsViewModelFactory_Factory.create(this.contactRepositoryProvider, this.conversationUseCasesImplProvider));
            this.shipMessagesManagerProvider = DoubleCheck.provider(ShipMessagesManager_Factory.create(this.shipMessagesLocalDataSourceProvider, this.chatMessageRepositoryProvider, this.contactRepositoryProvider, this.chatNotificationsManagerProvider));
            this.interstitialQueueViewModelFactoryProvider = DoubleCheck.provider(InterstitialQueueViewModelFactory_Factory.create(this.workgroupManagerProvider, this.provideShipConnectivityLiveDataProvider, this.provideDeskSelectionRepositoryProvider, this.chatAnalyticsProvider, this.chatMetricsAnalyticsProvider));
            this.guestServicesErrorViewModelFactoryProvider = DoubleCheck.provider(GuestServicesErrorViewModelFactory_Factory.create(this.chatAnalyticsProvider));
            this.pushNotificationsAnalyticsProvider = DoubleCheck.provider(PushNotificationsAnalytics_Factory.create(this.provideDclOnBoardAnalyticsHelperProvider));
            this.factoryProvider = ChatWorker_Factory_Factory.create(this.chatSyncManagerProvider);
            ChatModule_ProvideIoDispatcherFactory chatModule_ProvideIoDispatcherFactoryCreate = ChatModule_ProvideIoDispatcherFactory.create(chatModuleParam);
            this.provideIoDispatcherProvider = chatModule_ProvideIoDispatcherFactoryCreate;
            this.getGuestsManagerProvider = DoubleCheck.provider(GetGuestsManager_Factory.create(this.contactLocalDataSourceProvider, this.contactRemoteDataSourceProvider, this.provideGuestDataProvider, chatModule_ProvideIoDispatcherFactoryCreate));
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public AppMetricsHelper provideAppMetricsHelper() {
            return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ShipConnectivityLiveData provideShipConnectivityLiveData() {
            return (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public Application provideApplication() {
            return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatClient provideChatClient() {
            return (ChatClient) this.chatClientProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public SmackConfigValues provideSmackConfigValues() {
            return (SmackConfigValues) this.smackConfigValuesProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public NickNameManager provideNicknameManager() {
            return (NickNameManager) this.nickNameManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatDatabase provideChatDatabase() {
            return (ChatDatabase) this.provideChatDatabaseProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ContactRepository provideContactRepository() {
            return (ContactRepository) this.contactRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatMessageRepository provideChatMessageRepository() {
            return (ChatMessageRepository) this.chatMessageRepositoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatSyncManager provideChatManager() {
            return (ChatSyncManager) this.chatSyncManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatInboxViewModelFactory provideChatInboxViewModelFactory() {
            return (ChatInboxViewModelFactory) this.chatInboxViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatConversationsListViewModelFactory provideChatConversationsListViewModelFactory() {
            return new ChatConversationsListViewModelFactory((ChatInboxRepository) this.chatInboxRepositoryProvider.get(), (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()), (WorkgroupQueueRepository) this.provideWorkgroupQueueRepositoryProvider.get(), (DeskSelectionRepository) this.provideDeskSelectionRepositoryProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (AcceptanceServiceManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAcceptanceServiceManager()), (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideChildPermissionManager()), (MinorPermissionsSettings) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideMinorPermissionsSettings()), (ContactRepository) this.contactRepositoryProvider.get());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatContactDetailViewModelFactory provideChatContactDetailViewModelFactory() {
            return (ChatContactDetailViewModelFactory) this.chatContactDetailViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatGroupDetailViewModelFactory provideChatGroupDetailViewModelFactory() {
            return (ChatGroupDetailViewModelFactory) this.chatGroupDetailViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatAddContactsViewModelFactory provideChatAddContactsViewModelFactory() {
            return (ChatAddContactsViewModelFactory) this.chatAddContactsViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatConnectionStatus provideChatConnectionStatusLiveData() {
            return (ChatConnectionStatus) this.chatConnectionStatusProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GuestData provideGuestData() {
            return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public RemoteConfig provideRemoteConfig() {
            return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GuestApiClient provideGuestApiClient() {
            return (GuestApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestApiClient());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GuestRepository provideGuestRepository() {
            return (GuestRepository) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestRepository());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatNotificationsManager provideChatNotificationManager() {
            return (ChatNotificationsManager) this.chatNotificationsManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public FcmTokenData provideFcmTokenData() {
            return (FcmTokenData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideFcmTokenData());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ShipMessagesManager provideShipMessagesManager() {
            return (ShipMessagesManager) this.shipMessagesManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatAnalytics provideChatAnalytics() {
            return (ChatAnalytics) this.chatAnalyticsProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public DclOnBoardAnalyticsHelper provideDclOnBoardAnalyticsHelper() {
            return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public OnBoardMetricsAnalyticsHelper provideOnBoardMetricsAnalyticsHelper() {
            return (OnBoardMetricsAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public OneTrustHelper provideOneTrustHelper() {
            return (OneTrustHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOneTrustHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatMetricsAnalytics provideChatMetricsAnalytics() {
            return (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public NotificationsSettings provideNotificationsSettings() {
            return (NotificationsSettings) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNotificationsSettings());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public BannerHelper provideBannerHelper() {
            return (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public DeskSelectionViewModelFactory provideDeskSelectionViewModelFactory() {
            return new DeskSelectionViewModelFactory((DeskSelectionRepository) this.provideDeskSelectionRepositoryProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter()), (ResourceProvider) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideResourcesProvider()), (ChatAnalytics) this.chatAnalyticsProvider.get(), (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public InterstitialQueueViewModelFactory provideInterstitialQueueViewModelFactory() {
            return (InterstitialQueueViewModelFactory) this.interstitialQueueViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GuestServicesErrorViewModelFactory provideGuestServicesErrorViewModelFactory() {
            return (GuestServicesErrorViewModelFactory) this.guestServicesErrorViewModelFactoryProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public Intent provideEditNicknameIntent() {
            return ChatModule_ProvideEditNicknameIntentFactory.provideEditNicknameIntent(this.chatModule);
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public AuthenticationListener provideNotificationAuthenticationListener() {
            return (AuthenticationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNotificationAuthenticationListener());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public void inject(ChatFragment chatFragment) {
            injectChatFragment(chatFragment);
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public void inject(ChatActivity chatActivity) {
            injectChatActivity(chatActivity);
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public void inject(DclChatActivity dclChatActivity) {
            injectDclChatActivity(dclChatActivity);
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public void inject(ChatInboxActivity chatInboxActivity) {
            injectChatInboxActivity(chatInboxActivity);
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChatWorkerFactory provideChatWorkerFactory() {
            return new ChatWorkerFactory(mapOfClassOfAndProviderOfListenableWorkerFactory());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ChildPermissionManager provideChildPermissionManager() {
            return (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideChildPermissionManager());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public MinorPermissionsSettings provideMinorPermissionsSettings() {
            return (MinorPermissionsSettings) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideMinorPermissionsSettings());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public AcceptanceServiceManager provideAcceptanceServiceManager() {
            return (AcceptanceServiceManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAcceptanceServiceManager());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public CryptoSecurityUtils provideCryptoSecurityUtils() {
            return (CryptoSecurityUtils) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideCryptoSecurityUtils());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public AtHomeToOnboardEmbarking provideAtHomeToOnboardEmbarking() {
            return (AtHomeToOnboardEmbarking) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAtHomeToOnboardEmbarking());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public DuaAssetManager provideDuaAssetManager() {
            return (DuaAssetManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDuaAssetManager());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public UnauthorizedHelper provideUnauthorizedHelper() {
            return (UnauthorizedHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideUnauthorizedHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public VoyageStateManager provideVoyageStateManager() {
            return (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public VoyageShipData provideVoyageShipData() {
            return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public AdobeAnalyticsHelper provideAdobeAnalyticsHelper() {
            return (AdobeAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAdobeAnalyticsHelper());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GetGuestsManager provideGetGuestManager() {
            return (GetGuestsManager) this.getGuestsManagerProvider.get();
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public GtmConfig provideGtmConfig() {
            return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public ParkAppConfiguration provideParkAppConfiguration() {
            return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public SharedPreferences provideApiHeaderSharedPreferences() {
            return ChatModule_ProvideApiHeaderProviderPreferencesFactory.provideApiHeaderProviderPreferences(this.chatModule, (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication()));
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public XControlRepository provideXControlRepository() {
            return (XControlRepository) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideXControlRepository());
        }

        @Override // com.go.disney.disneycruise.chat.di.ChatComponent
        public DeskSelectionSubComponent plus(DeskSelectionModule deskSelectionModule) {
            Preconditions.checkNotNull(deskSelectionModule);
            return new DeskSelectionSubComponentImpl(this.chatComponentImpl, deskSelectionModule);
        }

        private ChatFragment injectChatFragment(ChatFragment instance) {
            DclFragment_MembersInjector.injectBannerHelper(instance, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclFragment_MembersInjector.injectNavigationListener(instance, (Navigator.NavigationListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNavigationListener()));
            DclFragment_MembersInjector.injectVoyageShipData(instance, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclFragment_MembersInjector.injectGuestData(instance, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclFragment_MembersInjector.injectAppMetricsHelper(instance, (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper()));
            ChatFragment_MembersInjector.injectChatViewModelFactory(instance, (ChatViewModelFactory) this.chatViewModelFactoryProvider.get());
            ChatFragment_MembersInjector.injectChatAnalytics(instance, (ChatAnalytics) this.chatAnalyticsProvider.get());
            return instance;
        }

        private ChatActivity injectChatActivity(ChatActivity instance2) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance2, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance2, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance2, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance2, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance2, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance2, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            DclChatActivity_MembersInjector.injectWorkManager(instance2, workManager());
            ChatActivity_MembersInjector.injectChatViewModelFactory(instance2, (ChatViewModelFactory) this.chatViewModelFactoryProvider.get());
            ChatActivity_MembersInjector.injectChatAnalytics(instance2, (ChatAnalytics) this.chatAnalyticsProvider.get());
            ChatActivity_MembersInjector.injectPushNotificationsAnalytics(instance2, (PushNotificationsAnalytics) this.pushNotificationsAnalyticsProvider.get());
            ChatActivity_MembersInjector.injectGuestData(instance2, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            return instance2;
        }

        private DclChatActivity injectDclChatActivity(DclChatActivity instance3) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance3, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance3, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance3, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(instance3, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance3, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance3, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance3, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            DclChatActivity_MembersInjector.injectWorkManager(instance3, workManager());
            return instance3;
        }

        private ChatInboxActivity injectChatInboxActivity(ChatInboxActivity instance4) {
            DclBaseActivity_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectBannerHelper(instance4, (BannerHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideBannerHelper()));
            DclOnBoardActivity_MembersInjector.injectConnectivityLiveData(instance4, (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData()));
            DclOnBoardActivity_MembersInjector.injectStateManager(instance4, (VoyageStateManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageStateManager()));
            DclOnBoardActivity_MembersInjector.injectGuestData(instance4, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            DclOnBoardActivity_MembersInjector.injectGlobalEagleViewModelFactory(instance4, (GlobalEagleViewModelFactory) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()));
            DclOnBoardActivity_MembersInjector.injectVoyageShipData(instance4, (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData()));
            DclOnBoardActivity_MembersInjector.injectDclApplicationGlobalActionListener(instance4, (DclApplicationGlobalActionListener) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclApplicationGlobalActionListener()));
            DclChatActivity_MembersInjector.injectWorkManager(instance4, workManager());
            ChatActivity_MembersInjector.injectChatViewModelFactory(instance4, (ChatViewModelFactory) this.chatViewModelFactoryProvider.get());
            ChatActivity_MembersInjector.injectChatAnalytics(instance4, (ChatAnalytics) this.chatAnalyticsProvider.get());
            ChatActivity_MembersInjector.injectPushNotificationsAnalytics(instance4, (PushNotificationsAnalytics) this.pushNotificationsAnalyticsProvider.get());
            ChatActivity_MembersInjector.injectGuestData(instance4, (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData()));
            ChatInboxActivity_MembersInjector.injectChatInboxNavigationViewModelFactory(instance4, chatInboxNavigationViewModelFactory());
            return instance4;
        }

        private static final class ProvideRemoteConfigProvider implements Provider<RemoteConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRemoteConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RemoteConfig m694get() {
                return (RemoteConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRemoteConfig());
            }
        }

        private static final class ProvideConfigProxyProvider implements Provider<ConfigBaseProxy> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideConfigProxyProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ConfigBaseProxy m681get() {
                return (ConfigBaseProxy) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideConfigProxy());
            }
        }

        private static final class ProvideRetrofitHelperProvider implements Provider<RetrofitHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideRetrofitHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public RetrofitHelper m695get() {
                return (RetrofitHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideRetrofitHelper());
            }
        }

        private static final class ProvideGuestDataProvider implements Provider<GuestData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestData m690get() {
                return (GuestData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestData());
            }
        }

        private static final class ProvideApplicationContextProvider implements Provider<Context> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationContextProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Context m678get() {
                return (Context) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationContext());
            }
        }

        private static final class ProvideGtmConfigProvider implements Provider<GtmConfig> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGtmConfigProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GtmConfig m688get() {
                return (GtmConfig) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGtmConfig());
            }
        }

        private static final class ProvideVoyageShipDataProvider implements Provider<VoyageShipData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideVoyageShipDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public VoyageShipData m698get() {
                return (VoyageShipData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVoyageShipData());
            }
        }

        private static final class ProvideAppMetricsHelperProvider implements Provider<AppMetricsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAppMetricsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AppMetricsHelper m676get() {
                return (AppMetricsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAppMetricsHelper());
            }
        }

        private static final class ProvideShipConnectivityLiveDataProvider implements Provider<ShipConnectivityLiveData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideShipConnectivityLiveDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ShipConnectivityLiveData m696get() {
                return (ShipConnectivityLiveData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideShipConnectivityLiveData());
            }
        }

        private static final class ProvideFcmTokenDataProvider implements Provider<FcmTokenData> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideFcmTokenDataProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public FcmTokenData m686get() {
                return (FcmTokenData) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideFcmTokenData());
            }
        }

        private static final class ProvideGlobalEagleRepositoryProvider implements Provider<GlobalEagleRepository> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGlobalEagleRepositoryProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GlobalEagleRepository m687get() {
                return (GlobalEagleRepository) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGlobalEagleRepository());
            }
        }

        private static final class ProvideGuestApiClientProvider implements Provider<GuestApiClient> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideGuestApiClientProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public GuestApiClient m689get() {
                return (GuestApiClient) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideGuestApiClient());
            }
        }

        private static final class ProvideDclOnBoardAnalyticsHelperProvider implements Provider<DclOnBoardAnalyticsHelper> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclOnBoardAnalyticsHelperProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclOnBoardAnalyticsHelper m683get() {
                return (DclOnBoardAnalyticsHelper) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
            }
        }

        private static final class ProvideVirtualGuestServicesManagerProvider implements Provider<VirtualGuestServicesManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideVirtualGuestServicesManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public VirtualGuestServicesManager m697get() {
                return (VirtualGuestServicesManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideVirtualGuestServicesManager());
            }
        }

        private static final class ProvideApplicationProvider implements Provider<Application> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public Application m679get() {
                return (Application) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplication());
            }
        }

        private static final class ProvideApplicationConfigurationProvider implements Provider<ParkAppConfiguration> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideApplicationConfigurationProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ParkAppConfiguration m677get() {
                return (ParkAppConfiguration) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideApplicationConfiguration());
            }
        }

        private static final class ProvideEntryPointPreferencesProvider implements Provider<EntryPointPreferences> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideEntryPointPreferencesProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public EntryPointPreferences m684get() {
                return (EntryPointPreferences) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideEntryPointPreferences());
            }
        }

        private static final class ProvideOnBoardDclRouterProvider implements Provider<OnBoardDclRouter> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideOnBoardDclRouterProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public OnBoardDclRouter m693get() {
                return (OnBoardDclRouter) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideOnBoardDclRouter());
            }
        }

        private static final class ProvideDclDataStorageProvider implements Provider<DclDataStorage> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideDclDataStorageProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public DclDataStorage m682get() {
                return (DclDataStorage) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideDclDataStorage());
            }
        }

        private static final class ProvideExecutorProvider implements Provider<Executor> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideExecutorProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            public Executor get() {
                return (Executor) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideExecutor());
            }
        }

        private static final class ProvideNotificationsSettingsProvider implements Provider<NotificationsSettings> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideNotificationsSettingsProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public NotificationsSettings m692get() {
                return (NotificationsSettings) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideNotificationsSettings());
            }
        }

        private static final class ProvideAcceptanceServiceManagerProvider implements Provider<AcceptanceServiceManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideAcceptanceServiceManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public AcceptanceServiceManager m675get() {
                return (AcceptanceServiceManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideAcceptanceServiceManager());
            }
        }

        private static final class ProvideChildPermissionManagerProvider implements Provider<ChildPermissionManager> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideChildPermissionManagerProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public ChildPermissionManager m680get() {
                return (ChildPermissionManager) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideChildPermissionManager());
            }
        }

        private static final class ProvideMinorPermissionsSettingsProvider implements Provider<MinorPermissionsSettings> {
            private final DclOnBoardCommonsComponent dclOnBoardCommonsComponent;

            ProvideMinorPermissionsSettingsProvider(DclOnBoardCommonsComponent dclOnBoardCommonsComponent) {
                this.dclOnBoardCommonsComponent = dclOnBoardCommonsComponent;
            }

            /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
            public MinorPermissionsSettings m691get() {
                return (MinorPermissionsSettings) Preconditions.checkNotNullFromComponent(this.dclOnBoardCommonsComponent.provideMinorPermissionsSettings());
            }
        }
    }
}
