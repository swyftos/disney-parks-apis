package com.go.disney.disneycruise.chat.data.remote.smack;

import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.connection.ConnectionSecurityUtils;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.remote.smack.unexpected_disc.UnexpectedDisconnectionFilter;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.DelayTimestampProvider;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ResentProvider;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerReceivedTimestampProvider;
import com.go.disney.disneycruise.chat.data.remote.smack.xepd001.ServerSentTimestampProvider;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jivesoftware.smack.ConnectionConfiguration;
import org.jivesoftware.smack.ConnectionListener;
import org.jivesoftware.smack.SmackConfiguration;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.parsing.ExceptionLoggingCallback;
import org.jivesoftware.smack.provider.ProviderManager;
import org.jivesoftware.smack.roster.Roster;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smack.tcp.XMPPTCPConnectionConfiguration;
import org.jivesoftware.smackx.ping.PingManager;
import org.jivesoftware.smackx.ping.android.ServerPingWithAlarmManager;
import org.jivesoftware.smackx.time.EntityTimeManager;
import org.jivesoftware.smackx.xhtmlim.provider.XHTMLExtensionProvider;
import org.jxmpp.stringprep.XmppStringprepException;

/* JADX INFO: compiled from: XMPPConnectionHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R(\u0010\"\u001a\u0004\u0018\u00010\f2\b\u0010!\u001a\u0004\u0018\u00010\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000eR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/XMPPConnectionHelper;", "Lorg/jivesoftware/smack/StanzaListener;", "Lcom/go/disney/disneycruise/chat/data/remote/UserDataValues;", "userDataValues", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "smackConfigValues", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatMetricsAnalytics", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "appConfiguration", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/UserDataValues;Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;Lcom/disney/wdpro/commons/ParkAppConfiguration;)V", "Lorg/jivesoftware/smack/tcp/XMPPTCPConnection;", "initializeConnectionValues", "()Lorg/jivesoftware/smack/tcp/XMPPTCPConnection;", "", "isConnectionHealthy", "()Z", "Lorg/jivesoftware/smack/ConnectionListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "connectToOF", "(Lorg/jivesoftware/smack/ConnectionListener;)V", "Lorg/jivesoftware/smack/packet/Stanza;", "packet", "processStanza", "(Lorg/jivesoftware/smack/packet/Stanza;)V", "instantDisconnect", "()V", "Lcom/go/disney/disneycruise/chat/data/remote/UserDataValues;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "value", "connection", "Lorg/jivesoftware/smack/tcp/XMPPTCPConnection;", "getConnection", "Lcom/go/disney/disneycruise/chat/data/remote/smack/unexpected_disc/UnexpectedDisconnectionFilter;", "unexpectedDisconnectionFilter", "Lcom/go/disney/disneycruise/chat/data/remote/smack/unexpected_disc/UnexpectedDisconnectionFilter;", "connectionListener", "Lorg/jivesoftware/smack/ConnectionListener;", "Lorg/jivesoftware/smackx/ping/PingManager;", "pingManager", "Lorg/jivesoftware/smackx/ping/PingManager;", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nXMPPConnectionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XMPPConnectionHelper.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/XMPPConnectionHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n1#2:230\n*E\n"})
public final class XMPPConnectionHelper implements StanzaListener {
    private static final String DEBUG_TAG = "smack-" + XMPPConnectionHelper.class.getSimpleName();
    private final ParkAppConfiguration appConfiguration;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private volatile XMPPTCPConnection connection;
    private ConnectionListener connectionListener;
    private PingManager pingManager;
    private final SmackConfigValues smackConfigValues;
    private final UnexpectedDisconnectionFilter unexpectedDisconnectionFilter;
    private final UserDataValues userDataValues;

    @Inject
    public XMPPConnectionHelper(UserDataValues userDataValues, SmackConfigValues smackConfigValues, ChatMetricsAnalytics chatMetricsAnalytics, ParkAppConfiguration parkAppConfiguration) {
        Intrinsics.checkNotNullParameter(userDataValues, "userDataValues");
        Intrinsics.checkNotNullParameter(smackConfigValues, "smackConfigValues");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "appConfiguration");
        this.userDataValues = userDataValues;
        this.smackConfigValues = smackConfigValues;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.appConfiguration = parkAppConfiguration;
        String userLocalpart = smackConfigValues.getUserLocalpart();
        Intrinsics.checkNotNullExpressionValue(userLocalpart, "getUserLocalpart(...)");
        this.unexpectedDisconnectionFilter = new UnexpectedDisconnectionFilter(userLocalpart);
    }

    public final synchronized boolean isConnectionHealthy() {
        boolean zPingMyServer;
        zPingMyServer = false;
        try {
            String str = DEBUG_TAG;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("checking connection with OF (sending a ping with timeout: %d)", Arrays.copyOf(new Object[]{3000L}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            LogInstrumentation.d(str, str2);
            PingManager pingManager = this.pingManager;
            Intrinsics.checkNotNull(pingManager);
            zPingMyServer = pingManager.pingMyServer(false, 3000L);
        } catch (Exception e) {
            this.chatMetricsAnalytics.recordHandledException(e);
        }
        return zPingMyServer;
    }

    public final void connectToOF(ConnectionListener listener) throws Exception {
        Intrinsics.checkNotNullParameter(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.connection = initializeConnectionValues();
        this.connectionListener = listener;
        XMPPTCPConnection xMPPTCPConnection = this.connection;
        Intrinsics.checkNotNull(xMPPTCPConnection);
        xMPPTCPConnection.addConnectionListener(listener);
        String str = DEBUG_TAG;
        LogInstrumentation.d(str, "connecting to OF...");
        XMPPTCPConnection xMPPTCPConnection2 = this.connection;
        Intrinsics.checkNotNull(xMPPTCPConnection2);
        xMPPTCPConnection2.connect();
        LogInstrumentation.d(str, "authenticating...");
        XMPPTCPConnection xMPPTCPConnection3 = this.connection;
        Intrinsics.checkNotNull(xMPPTCPConnection3);
        xMPPTCPConnection3.login();
        XMPPTCPConnection xMPPTCPConnection4 = this.connection;
        Intrinsics.checkNotNull(xMPPTCPConnection4);
        xMPPTCPConnection4.addSyncStanzaListener(this, this.unexpectedDisconnectionFilter);
    }

    public void processStanza(Stanza packet) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        instantDisconnect();
    }

    public final void instantDisconnect() {
        try {
            XMPPTCPConnection xMPPTCPConnection = this.connection;
            if (xMPPTCPConnection != null) {
                ConnectionListener connectionListener = this.connectionListener;
                if (connectionListener != null) {
                    xMPPTCPConnection.removeConnectionListener(connectionListener);
                }
                xMPPTCPConnection.removeAllRequestAckPredicates();
                xMPPTCPConnection.removeAllStanzaAcknowledgedListeners();
                xMPPTCPConnection.removeAllStanzaIdAcknowledgedListeners();
                String str = DEBUG_TAG;
                LogInstrumentation.d(str, "disconnecting (instant shutdown)...");
                xMPPTCPConnection.instantShutdown();
                LogInstrumentation.d(str, "instant shutdown rdy.");
            }
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "exception on instantDisconnect(): " + e);
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    private final XMPPTCPConnection initializeConnectionValues() throws IllegalStateException, XmppStringprepException, NoSuchAlgorithmException, KeyManagementException {
        LogInstrumentation.d(DEBUG_TAG, "initializing OF connection values");
        String domain = this.smackConfigValues.getDomain();
        Intrinsics.checkNotNullExpressionValue(domain, "getDomain(...)");
        String host = this.smackConfigValues.getHost();
        Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
        Integer port = this.smackConfigValues.getPort();
        Intrinsics.checkNotNullExpressionValue(port, "getPort(...)");
        int iIntValue = port.intValue();
        String chatNumber = this.smackConfigValues.getChatNumber();
        Intrinsics.checkNotNullExpressionValue(chatNumber, "getChatNumber(...)");
        String resource = this.smackConfigValues.getResource();
        Intrinsics.checkNotNullExpressionValue(resource, "getResource(...)");
        String openfireToken = this.userDataValues.getOpenfireToken();
        XMPPTCPConnectionConfiguration.Builder builder = XMPPTCPConnectionConfiguration.builder();
        builder.setUsernameAndPassword(chatNumber, openfireToken);
        if (!this.appConfiguration.isRelease()) {
            SmackConfiguration.DEBUG = true;
            builder.enableDefaultDebugger();
            builder.setXmppDomain(domain);
        } else {
            builder.setXmppDomain(host);
        }
        builder.setHost(host);
        builder.setPort(iIntValue);
        try {
            builder.setHostAddress(InetAddress.getByName(host));
        } catch (UnknownHostException e) {
            this.chatMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
        }
        builder.setResource(resource);
        builder.setSendPresence(false);
        Integer connectTimeOut = this.smackConfigValues.getConnectTimeOut();
        Intrinsics.checkNotNullExpressionValue(connectTimeOut, "getConnectTimeOut(...)");
        builder.setConnectTimeout(connectTimeOut.intValue());
        Roster.setRosterLoadedAtLoginDefault(false);
        Integer replyTimeOut = this.smackConfigValues.getReplyTimeOut();
        Intrinsics.checkNotNullExpressionValue(replyTimeOut, "getReplyTimeOut(...)");
        SmackConfiguration.setDefaultReplyTimeout(replyTimeOut.intValue());
        builder.setSecurityMode(ConnectionConfiguration.SecurityMode.required);
        ConnectionSecurityUtils connectionSecurityUtils = ConnectionSecurityUtils.INSTANCE;
        Intrinsics.checkNotNull(builder);
        connectionSecurityUtils.setConnection(builder);
        EntityTimeManager.setAutoEnable(true);
        ProviderManager.addExtensionProvider("serverReceived", "com.disney.cruise", new ServerReceivedTimestampProvider());
        ProviderManager.addExtensionProvider("delay", "urn:xmpp:delay", new DelayTimestampProvider());
        ProviderManager.addExtensionProvider("serverSent", "com.disney.cruise", new ServerSentTimestampProvider());
        ProviderManager.addExtensionProvider("resent", "com.disney.cruise", new ResentProvider());
        ProviderManager.addExtensionProvider("html", "http://jabber.org/protocol/xhtml-im", new XHTMLExtensionProvider());
        XMPPTCPConnection xMPPTCPConnection = new XMPPTCPConnection(builder.build());
        xMPPTCPConnection.setParsingExceptionCallback(new ExceptionLoggingCallback());
        xMPPTCPConnection.setUseStreamManagement(true);
        xMPPTCPConnection.setUseStreamManagementResumption(false);
        ServerPingWithAlarmManager.getInstanceFor(xMPPTCPConnection).setEnabled(true);
        PingManager instanceFor = PingManager.getInstanceFor(xMPPTCPConnection);
        this.pingManager = instanceFor;
        if (instanceFor != null) {
            instanceFor.setPingInterval(this.smackConfigValues.getPingInterval().intValue());
        }
        org.jivesoftware.smack.ReconnectionManager.getInstanceFor(xMPPTCPConnection);
        org.jivesoftware.smack.ReconnectionManager.setEnabledPerDefault(false);
        return xMPPTCPConnection;
    }
}
