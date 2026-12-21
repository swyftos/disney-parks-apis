package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class IncomingMessageManager_Factory implements Factory<IncomingMessageManager> {
    private final Provider<ChatAnalytics> chatAnalyticsProvider;
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<ChatNotificationsManager> chatNotificationsManagerProvider;
    private final Provider<ContactRepository> contactRepositoryProvider;
    private final Provider<ConversationUseCasesImpl> conversationUseCasesProvider;
    private final Provider<DeskSelectionRepository> deskSelectionRepositoryProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private IncomingMessageManager_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.contactRepositoryProvider = contactRepositoryProvider;
        this.deskSelectionRepositoryProvider = deskSelectionRepositoryProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatNotificationsManagerProvider = chatNotificationsManagerProvider;
        this.conversationUseCasesProvider = conversationUseCasesProvider;
        this.chatAnalyticsProvider = chatAnalyticsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IncomingMessageManager m591get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (ContactRepository) this.contactRepositoryProvider.get(), (DeskSelectionRepository) this.deskSelectionRepositoryProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatNotificationsManager) this.chatNotificationsManagerProvider.get(), (ConversationUseCasesImpl) this.conversationUseCasesProvider.get(), (ChatAnalytics) this.chatAnalyticsProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static IncomingMessageManager_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<ContactRepository> contactRepositoryProvider, Provider<DeskSelectionRepository> deskSelectionRepositoryProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatNotificationsManager> chatNotificationsManagerProvider, Provider<ConversationUseCasesImpl> conversationUseCasesProvider, Provider<ChatAnalytics> chatAnalyticsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new IncomingMessageManager_Factory(chatMessageRepositoryProvider, contactRepositoryProvider, deskSelectionRepositoryProvider, chatMarkerManagerProvider, smackUtilsProvider, chatNotificationsManagerProvider, conversationUseCasesProvider, chatAnalyticsProvider, chatMetricsAnalyticsProvider);
    }

    public static IncomingMessageManager newInstance(ChatMessageRepository chatMessageRepository, ContactRepository contactRepository, DeskSelectionRepository deskSelectionRepository, ChatMarkerManager chatMarkerManager, SmackUtils smackUtils, ChatNotificationsManager chatNotificationsManager, ConversationUseCasesImpl conversationUseCases, ChatAnalytics chatAnalytics, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new IncomingMessageManager(chatMessageRepository, contactRepository, deskSelectionRepository, chatMarkerManager, smackUtils, chatNotificationsManager, conversationUseCases, chatAnalytics, chatMetricsAnalytics);
    }
}
