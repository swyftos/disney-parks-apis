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
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.offline.OfflineMessageManager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class SmackManagersHandler {
    private static final String TAG = "smack-" + SmackManagersHandler.class.getSimpleName();
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessagesStateManager chatMessagesStateManager;
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private final GroupChatManager groupChatManager;
    private final IncomingMessageManager incomingMessageManager;
    private MinorDeactivationManager minorDeactivationManager;
    private final NickNameManager nickNameManager;
    private final OutGoingMessageManager outGoingMessageManager;
    private final RosterManager rosterManager;
    private SmackUtils smackUtils;
    private WorkgroupChatStateManager workgroupChatStateManager;
    private WorkgroupManager workgroupManager;

    @Inject
    public SmackManagersHandler(RosterManager rosterManager, GroupChatManager groupChatManager, IncomingMessageManager incomingMessageManager, OutGoingMessageManager outGoingMessageManager, ChatMessagesStateManager chatMessagesStateManager, ChatMarkerManager chatMarkerManager, NickNameManager nickNameManager, MinorDeactivationManager minorDeactivationManager, WorkgroupManager workgroupManager, WorkgroupChatStateManager workgroupChatStateManager, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.rosterManager = rosterManager;
        this.groupChatManager = groupChatManager;
        this.incomingMessageManager = incomingMessageManager;
        this.outGoingMessageManager = outGoingMessageManager;
        this.chatMessagesStateManager = chatMessagesStateManager;
        this.chatMarkerManager = chatMarkerManager;
        this.nickNameManager = nickNameManager;
        this.minorDeactivationManager = minorDeactivationManager;
        this.workgroupManager = workgroupManager;
        this.workgroupChatStateManager = workgroupChatStateManager;
        this.smackUtils = smackUtils;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    public void setXmppTcpConnection(XMPPTCPConnection connection) {
        this.rosterManager.setXmppTcpConnection(connection);
        this.incomingMessageManager.setXmppTcpConnection(connection);
        this.outGoingMessageManager.setXmppTcpConnection(connection);
        this.chatMessagesStateManager.setXmppTcpConnection(connection);
        this.chatMarkerManager.setXmppTcpConnection(connection);
        this.groupChatManager.setXmppTcpConnection(connection);
        this.nickNameManager.setXmppTcpConnection(connection);
        this.minorDeactivationManager.setXmppTcpConnection(connection);
        this.workgroupManager.setXmppConnection(connection);
        this.workgroupChatStateManager.setXmppConnection(connection);
    }

    public void shutdownManagers() {
        this.rosterManager.shutdown();
        this.incomingMessageManager.shutdown();
        this.outGoingMessageManager.shutdown();
        this.chatMessagesStateManager.shutdown();
        this.chatMarkerManager.shutdown();
        this.groupChatManager.shutdown();
        this.nickNameManager.shutdown();
        this.minorDeactivationManager.shutdown();
        this.workgroupManager.shutdown();
        this.workgroupChatStateManager.shutdown();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    public void setOnline(XMPPConnection connection) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException, SmackException.NotLoggedInException {
        String str = TAG;
        LogInstrumentation.i(str, "setChatOnline");
        if (connection == null) {
            LogInstrumentation.i(str, "something went wrong in SmackManagersHandler: connection is null");
            return;
        }
        try {
            this.rosterManager.fetchRoster();
        } catch (SmackException.NotLoggedInException | InterruptedException | SmackException.NotConnectedException | IOException e) {
            LogInstrumentation.e(TAG, "something went wrong in fetchRoster()");
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
        try {
            processOffLineMessages(connection);
        } catch (XMPPException.XMPPErrorException | SmackException.NotConnectedException | SmackException.NoResponseException e2) {
            LogInstrumentation.e(TAG, "something went wrong in processOffLineMessages()");
            this.chatMetricsAnalytics.recordHandledException(e2);
            e2.printStackTrace();
        }
        try {
            this.groupChatManager.rejoinRooms();
        } catch (SmackException.NotConnectedException | InterruptedException | XMPPException.XMPPErrorException | SmackException.NoResponseException | SmackException.NotLoggedInException e3) {
            LogInstrumentation.e(TAG, "something went wrong in rejoinRooms()");
            this.chatMetricsAnalytics.recordHandledException(e3);
            e3.printStackTrace();
        }
        this.workgroupManager.rejoinWorkgroups();
    }

    private void processOffLineMessages(XMPPConnection connection) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        OfflineMessageManager instanceFor = OfflineMessageManager.getInstanceFor(connection);
        List messages = instanceFor.getMessages();
        LogInstrumentation.i(TAG, "MessageOfflineSize: " + messages.size());
        instanceFor.deleteMessages();
    }
}
