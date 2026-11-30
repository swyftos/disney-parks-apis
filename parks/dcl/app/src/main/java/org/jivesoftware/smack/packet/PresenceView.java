package org.jivesoftware.smack.packet;

/* JADX INFO: loaded from: classes7.dex */
public interface PresenceView extends StanzaView {
    Presence.Mode getMode();

    int getPriority();

    byte getPriorityByte();

    String getStatus();

    Presence.Type getType();
}
