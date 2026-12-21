package org.jivesoftware.smack.packet.id;

import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class UuidStanzaIdSource implements StanzaIdSource {
    public static final UuidStanzaIdSource INSTANCE = new UuidStanzaIdSource();

    private UuidStanzaIdSource() {
    }

    @Override // org.jivesoftware.smack.packet.id.StanzaIdSource
    public String getNewStanzaId() {
        return UUID.randomUUID().toString();
    }

    public static class Factory implements StanzaIdSourceFactory {
        @Override // org.jivesoftware.smack.packet.id.StanzaIdSourceFactory
        public UuidStanzaIdSource constructStanzaIdSource() {
            return UuidStanzaIdSource.INSTANCE;
        }
    }
}
