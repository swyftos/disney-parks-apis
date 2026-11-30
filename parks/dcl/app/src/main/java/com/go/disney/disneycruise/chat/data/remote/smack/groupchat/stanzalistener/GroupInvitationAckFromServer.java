package com.go.disney.disneycruise.chat.data.remote.smack.groupchat.stanzalistener;

/* JADX INFO: loaded from: classes5.dex */
public interface GroupInvitationAckFromServer {
    void groupInvitationSentFailed(final String stanzaId);

    void groupInvitationSentSuccessfully(final String stanzaId);
}
