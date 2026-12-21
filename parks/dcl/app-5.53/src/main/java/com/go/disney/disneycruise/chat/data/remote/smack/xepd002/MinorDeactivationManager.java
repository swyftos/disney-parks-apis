package com.go.disney.disneycruise.chat.data.remote.smack.xepd002;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import javax.inject.Inject;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.StanzaListener;
import org.jivesoftware.smack.filter.AndFilter;
import org.jivesoftware.smack.filter.NotFilter;
import org.jivesoftware.smack.filter.StanzaExtensionFilter;
import org.jivesoftware.smack.filter.StanzaFilter;
import org.jivesoftware.smack.packet.Stanza;
import org.jivesoftware.smack.sasl.SASLErrorException;
import org.jivesoftware.smack.tcp.XMPPTCPConnection;
import org.jivesoftware.smackx.offline.packet.OfflineMessageInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class MinorDeactivationManager {
    private static final String DEBUG_TAG = "smack - " + MinorDeactivationManager.class.getSimpleName();
    private ChatMetricsAnalytics chatMetricsAnalytics;
    private XMPPTCPConnection connection;
    private GuestData guestData;
    private StanzaFilter packetFilter = new AndFilter(new StanzaFilter[]{MinorDeactivationMessageFilter.INSTANCE, new NotFilter(new StanzaExtensionFilter(new OfflineMessageInfo()))});
    private final StanzaListener stanzaListener = new StanzaListener() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.xepd002.MinorDeactivationManager$$ExternalSyntheticLambda0
        /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
        public final void processStanza(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
            this.f$0.lambda$new$0(stanza);
        }
    };

    @Inject
    public MinorDeactivationManager(GuestData guestData, ChatMetricsAnalytics chatMetricsAnalytics) {
        this.guestData = guestData;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Stanza stanza) throws SmackException.NotConnectedException, InterruptedException, SmackException.NotLoggedInException {
        processMinorDeactivation();
    }

    public void setXmppTcpConnection(final XMPPTCPConnection connection) {
        this.connection = connection;
        connection.addAsyncStanzaListener(this.stanzaListener, this.packetFilter);
    }

    public void shutdown() {
        try {
            XMPPTCPConnection xMPPTCPConnection = this.connection;
            if (xMPPTCPConnection != null) {
                xMPPTCPConnection.removeAsyncStanzaListener(this.stanzaListener);
            }
            this.connection = null;
        } catch (Exception e) {
            LogInstrumentation.e(DEBUG_TAG, "error on shutdown(): " + e.toString());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    private void processMinorDeactivation() {
        if (this.guestData.isDeactivated()) {
            return;
        }
        LogInstrumentation.d("SMACK", "message of type Deactivation.");
        this.guestData.deactivate();
    }

    public void connectionClosedOnError(final Exception e) {
        if (e != null && (e instanceof SASLErrorException) && "account-disabled".equals(((SASLErrorException) e).getSASLFailure().getSASLError().toString())) {
            processMinorDeactivation();
        }
    }
}
