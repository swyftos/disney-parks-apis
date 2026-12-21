package org.jivesoftware.smack.packet.id;

import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public final class RandomStringStanzaIdSource {

    public static class Factory implements StanzaIdSourceFactory {
        private static final int REQUIRED_MIN_LENGTH = 10;
        private final int length;
        private final boolean verySecure;
        public static final Factory VERY_SECURE = new Factory(10, true);
        public static final Factory MEDIUM_SECURE = new Factory(10, false);

        public Factory(int i, boolean z) {
            if (i < 10) {
                throw new IllegalArgumentException("Insufficient length " + i + ", must be at least 10");
            }
            this.length = i;
            this.verySecure = z;
        }

        @Override // org.jivesoftware.smack.packet.id.StanzaIdSourceFactory
        public StanzaIdSource constructStanzaIdSource() {
            if (this.verySecure) {
                return new StanzaIdSource() { // from class: org.jivesoftware.smack.packet.id.RandomStringStanzaIdSource$Factory$$ExternalSyntheticLambda0
                    @Override // org.jivesoftware.smack.packet.id.StanzaIdSource
                    public final String getNewStanzaId() {
                        return StringUtils.randomString(this.f$0.length);
                    }
                };
            }
            return new StanzaIdSource() { // from class: org.jivesoftware.smack.packet.id.RandomStringStanzaIdSource$Factory$$ExternalSyntheticLambda1
                @Override // org.jivesoftware.smack.packet.id.StanzaIdSource
                public final String getNewStanzaId() {
                    return StringUtils.insecureRandomString(this.f$0.length);
                }
            };
        }
    }
}
