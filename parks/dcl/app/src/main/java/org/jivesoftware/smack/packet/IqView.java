package org.jivesoftware.smack.packet;

/* JADX INFO: loaded from: classes7.dex */
public interface IqView extends StanzaView {
    IQ.Type getType();

    default boolean isRequestIQ() {
        IQ.Type type = getType();
        return type == IQ.Type.get || type == IQ.Type.set;
    }

    default boolean isResponseIQ() {
        return !isRequestIQ();
    }
}
