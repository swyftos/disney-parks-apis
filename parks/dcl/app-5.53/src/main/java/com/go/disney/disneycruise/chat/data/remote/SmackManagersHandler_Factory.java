package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.IncomingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.NickNameManager;
import com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupChatStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class SmackManagersHandler_Factory implements Factory<SmackManagersHandler> {
    private final Provider<ChatMarkerManager> chatMarkerManagerProvider;
    private final Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider;
    private final Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider;
    private final Provider<GroupChatManager> groupChatManagerProvider;
    private final Provider<IncomingMessageManager> incomingMessageManagerProvider;
    private final Provider<MinorDeactivationManager> minorDeactivationManagerProvider;
    private final Provider<NickNameManager> nickNameManagerProvider;
    private final Provider<OutGoingMessageManager> outGoingMessageManagerProvider;
    private final Provider<RosterManager> rosterManagerProvider;
    private final Provider<SmackUtils> smackUtilsProvider;
    private final Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider;
    private final Provider<WorkgroupManager> workgroupManagerProvider;

    private SmackManagersHandler_Factory(Provider<RosterManager> rosterManagerProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<IncomingMessageManager> incomingMessageManagerProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<NickNameManager> nickNameManagerProvider, Provider<MinorDeactivationManager> minorDeactivationManagerProvider, Provider<WorkgroupManager> workgroupManagerProvider, Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        this.rosterManagerProvider = rosterManagerProvider;
        this.groupChatManagerProvider = groupChatManagerProvider;
        this.incomingMessageManagerProvider = incomingMessageManagerProvider;
        this.outGoingMessageManagerProvider = outGoingMessageManagerProvider;
        this.chatMessagesStateManagerProvider = chatMessagesStateManagerProvider;
        this.chatMarkerManagerProvider = chatMarkerManagerProvider;
        this.nickNameManagerProvider = nickNameManagerProvider;
        this.minorDeactivationManagerProvider = minorDeactivationManagerProvider;
        this.workgroupManagerProvider = workgroupManagerProvider;
        this.workgroupChatStateManagerProvider = workgroupChatStateManagerProvider;
        this.smackUtilsProvider = smackUtilsProvider;
        this.chatMetricsAnalyticsProvider = chatMetricsAnalyticsProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SmackManagersHandler m581get() {
        return newInstance((RosterManager) this.rosterManagerProvider.get(), (GroupChatManager) this.groupChatManagerProvider.get(), (IncomingMessageManager) this.incomingMessageManagerProvider.get(), (OutGoingMessageManager) this.outGoingMessageManagerProvider.get(), (ChatMessagesStateManager) this.chatMessagesStateManagerProvider.get(), (ChatMarkerManager) this.chatMarkerManagerProvider.get(), (NickNameManager) this.nickNameManagerProvider.get(), (MinorDeactivationManager) this.minorDeactivationManagerProvider.get(), (WorkgroupManager) this.workgroupManagerProvider.get(), (WorkgroupChatStateManager) this.workgroupChatStateManagerProvider.get(), (SmackUtils) this.smackUtilsProvider.get(), (ChatMetricsAnalytics) this.chatMetricsAnalyticsProvider.get());
    }

    public static SmackManagersHandler_Factory create(Provider<RosterManager> rosterManagerProvider, Provider<GroupChatManager> groupChatManagerProvider, Provider<IncomingMessageManager> incomingMessageManagerProvider, Provider<OutGoingMessageManager> outGoingMessageManagerProvider, Provider<ChatMessagesStateManager> chatMessagesStateManagerProvider, Provider<ChatMarkerManager> chatMarkerManagerProvider, Provider<NickNameManager> nickNameManagerProvider, Provider<MinorDeactivationManager> minorDeactivationManagerProvider, Provider<WorkgroupManager> workgroupManagerProvider, Provider<WorkgroupChatStateManager> workgroupChatStateManagerProvider, Provider<SmackUtils> smackUtilsProvider, Provider<ChatMetricsAnalytics> chatMetricsAnalyticsProvider) {
        return new SmackManagersHandler_Factory(rosterManagerProvider, groupChatManagerProvider, incomingMessageManagerProvider, outGoingMessageManagerProvider, chatMessagesStateManagerProvider, chatMarkerManagerProvider, nickNameManagerProvider, minorDeactivationManagerProvider, workgroupManagerProvider, workgroupChatStateManagerProvider, smackUtilsProvider, chatMetricsAnalyticsProvider);
    }

    public static SmackManagersHandler newInstance(RosterManager rosterManager, GroupChatManager groupChatManager, IncomingMessageManager incomingMessageManager, OutGoingMessageManager outGoingMessageManager, ChatMessagesStateManager chatMessagesStateManager, ChatMarkerManager chatMarkerManager, NickNameManager nickNameManager, MinorDeactivationManager minorDeactivationManager, WorkgroupManager workgroupManager, WorkgroupChatStateManager workgroupChatStateManager, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        return new SmackManagersHandler(rosterManager, groupChatManager, incomingMessageManager, outGoingMessageManager, chatMessagesStateManager, chatMarkerManager, nickNameManager, minorDeactivationManager, workgroupManager, workgroupChatStateManager, smackUtils, chatMetricsAnalytics);
    }
}
