package com.go.disney.disneycruise.chat.data.database.entities;

import com.go.disney.disneycruise.chat.data.remote.smack.chat_markers.ChatMarkersState;
import java.util.Locale;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PendingAckMessages {
    private ChatMarkersState ackType;
    private String fromLocalPartJid;
    private String stanzaId;
    private Message.Type type;

    public static String chatMarkerStateToString(ChatMarkersState chatMarkersState) {
        return chatMarkersState.name();
    }

    public static ChatMarkersState stringToChatMarkerState(String ackValue) {
        if ("Read".equals(ackValue)) {
            return ChatMarkersState.displayed;
        }
        if ("Sent".equals(ackValue) || "Failed".equals(ackValue)) {
            return ChatMarkersState.markable;
        }
        return ChatMarkersState.valueOf(ackValue.toLowerCase(Locale.US));
    }

    public static String messageTypeToString(Message.Type type) {
        return type.name();
    }

    public static Message.Type stringToType(String typeValue) {
        return Message.Type.fromString(typeValue);
    }

    public String getStanzaId() {
        return this.stanzaId;
    }

    public void setStanzaId(String stanzaId) {
        this.stanzaId = stanzaId;
    }

    public String getFromLocalPartJid() {
        return this.fromLocalPartJid;
    }

    public void setFromLocalPartJid(String fromLocalPartJid) {
        this.fromLocalPartJid = fromLocalPartJid;
    }

    public Message.Type getType() {
        return this.type;
    }

    public void setType(Message.Type type) {
        this.type = type;
    }

    public ChatMarkersState getAckType() {
        return this.ackType;
    }

    public void setAckType(ChatMarkersState ackType) {
        this.ackType = ackType;
    }
}
