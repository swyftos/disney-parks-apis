package com.go.disney.disneycruise.chat.data.remote.smack;

import android.content.res.Resources;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MessageRetrySystem_Factory implements Factory<MessageRetrySystem> {
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessageRepository> chatMessageRepositoryProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<NickNameManager> nickNameManagerProvider;
    private final Provider<OutGoingMessageManager> outGoingMessageManagerProvider;
    private final Provider<Resources> resourcesProvider;
    private final Provider<SmackGroupChatHelper> smackGroupChatHelperProvider;
    private final Provider<SmackUtils> smackUtilsProvider;

    private MessageRetrySystem_Factory(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<SmackGroupChatHelper> smackGroupChatHelperProvider, Provider<SmackUtils> smackUtilsProvider, Provider<Resources> resourcesProvider, Provider<NickNameManager> nickNameManagerProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.chatMessageRepositoryProvider = chatMessageRepositoryProvider;
        this.outGoingMessageManagerProvider = outGoingMessageManagerProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
        this.smackGroupChatHelperProvider = smackGroupChatHelperProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.resourcesProvider = resourcesProvider;
        this.nickNameManagerProvider = nickNameManagerProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MessageRetrySystem m594get() {
        return newInstance((ChatMessageRepository) this.chatMessageRepositoryProvider.get(), (OutGoingMessageManager) this.outGoingMessageManagerProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get(), (SmackGroupChatHelper) this.smackGroupChatHelperProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (Resources) this.resourcesProvider.get(), (NickNameManager) this.nickNameManagerProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static MessageRetrySystem_Factory create(Provider<ChatMessageRepository> chatMessageRepositoryProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<SmackGroupChatHelper> smackGroupChatHelperProvider, Provider<SmackUtils> smackUtilsProvider, Provider<Resources> resourcesProvider, Provider<NickNameManager> nickNameManagerProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new MessageRetrySystem_Factory(chatMessageRepositoryProvider, outGoingMessageManagerProvider, chatMarkerManagerProvider, smackGroupChatHelperProvider, smackUtilsProvider, resourcesProvider, nickNameManagerProvider, chatMetricsAnalyticsProvider);
    }

    public static MessageRetrySystem newInstance(ChatMessageRepository chatMessageRepository, OutGoingMessageManager outGoingMessageManager, ChatMarkerManager chatMarkerManager, SmackGroupChatHelper smackGroupChatHelper, SmackUtils smackUtils, Resources resources, NickNameManager nickNameManager, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new MessageRetrySystem(chatMessageRepository, outGoingMessageManager, chatMarkerManager, smackGroupChatHelper, smackUtils, resources, nickNameManager, chatMetricsAnalytics);
    }
}
