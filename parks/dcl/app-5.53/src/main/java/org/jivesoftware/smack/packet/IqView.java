package org.jivesoftware.smack.packet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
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
