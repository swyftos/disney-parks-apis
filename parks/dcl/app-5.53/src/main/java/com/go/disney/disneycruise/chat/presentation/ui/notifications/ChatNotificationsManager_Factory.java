package com.go.disney.disneycruise.chat.presentation.ui.notifications;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.settings.GtmConfig;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ChatNotificationsManager_Factory implements Factory<ChatNotificationsManager> {
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ChatUnreadMessageNotifier> chatUnreadMessageNotifierProvider;
    private final Provider<DeskSelectionRepository> deskSelectionRepositoryProvider;
    private final Provider<GtmConfig> gtmConfigProvider;
    private final Provider<SmackUtils> smackUtilsProvider;
    private final Provider<SmackConfigValues> smackValuesProvider;
    private final Provider<UserDataValues> userDataValuesProvider;

    private ChatNotificationsManager_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatUnreadMessageNotifier> chatUnreadMessageNotifierProvider, Provider<UserDataValues> userDataValuesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<SmackConfigValues> smackValuesProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.deskSelectionRepositoryProvider = deskSelectionRepositoryProvider;
        this.chatUnreadMessageNotifierProvider = chatUnreadMessageNotifierProvider;
        this.userDataValuesProvider = userDataValuesProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.smackValuesProvider = smackValuesProvider;
        this.gtmConfigProvider = gtmConfigProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ChatNotificationsManager m817get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (DeskSelectionRepository) this.deskSelectionRepositoryProvider.get(), (ChatUnreadMessageNotifier) this.chatUnreadMessageNotifierProvider.get(), (UserDataValues) this.userDataValuesProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (SmackConfigValues) this.smackValuesProvider.get(), (GtmConfig) this.gtmConfigProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get());
    }

    public static ChatNotificationsManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatUnreadMessageNotifier> chatUnreadMessageNotifierProvider, Provider<UserDataValues> userDataValuesProvider, Provider<SmackUtils> smackUtilsProvider, Provider<SmackConfigValues> smackValuesProvider, Provider<GtmConfig> gtmConfigProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider) {
        return new ChatNotificationsManager_Factory(chatMessageRepositoryProvider, deskSelectionRepositoryProvider, chatUnreadMessageNotifierProvider, userDataValuesProvider, smackUtilsProvider, smackValuesProvider, gtmConfigProvider, chatMetricsAnalyticsProvider, chatMarkerManagerProvider);
    }

    public static ChatNotificationsManager newInstance(ChatMessageRepository chatMessageRepository, DeskSelectionRepository deskSelectionRepository, ChatUnreadMessageNotifier chatUnreadMessageNotifier, UserDataValues userDataValues, SmackUtils smackUtils, SmackConfigValues smackValues, GtmConfig gtmConfig, ChatMetricsAnalytics chatMetricsAnalytics, ChatMarkerManager chatMarkerManager) {
        return new ChatNotificationsManager(chatMessageRepository, deskSelectionRepository, chatUnreadMessageNotifier, userDataValues, smackUtils, smackValues, gtmConfig, chatMetricsAnalytics, chatMarkerManager);
    }
}
