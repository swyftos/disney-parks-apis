package com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smack.packet.Stanza;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class GroupInvitationStanzaListener extends GroupChatStanzaListener {
    private final GroupInvitationAckFromServer groupInvitationAckFromServer;

    public GroupInvitationStanzaListener(final GroupInvitationAckFromServer groupInvitationAckFromServer, final Message message) {
        super(message);
        this.groupInvitationAckFromServer = groupInvitationAckFromServer;
    }

    public void processStanza(Stanza packet) {
        Message message = (Message) packet;
        if (message.getError() != null) {
            LogInstrumentation.d("smack", "something went wrong processing ack from group invitation message: " + message.getError().getConditionText());
            this.groupInvitationAckFromServer.groupInvitationSentFailed(this.message.getStanzaId());
            return;
        }
        this.groupInvitationAckFromServer.groupInvitationSentSuccessfully(this.message.getStanzaId());
    }
}
