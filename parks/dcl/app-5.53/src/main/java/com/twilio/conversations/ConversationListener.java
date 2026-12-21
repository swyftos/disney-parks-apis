package com.twilio.conversations;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public interface ConversationListener {
    void onMessageAdded(Message message);

    void onMessageDeleted(Message message);

    void onMessageUpdated(Message message, Message.UpdateReason updateReason);

    void onParticipantAdded(Participant participant);

    void onParticipantDeleted(Participant participant);

    void onParticipantUpdated(Participant participant, Participant.UpdateReason updateReason);

    void onSynchronizationChanged(Conversation conversation);

    void onTypingEnded(Conversation conversation, Participant participant);

    void onTypingStarted(Conversation conversation, Participant participant);
}
