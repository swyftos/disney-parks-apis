package org.jivesoftware.smack.packet.id;

import org.jivesoftware.smack.util.StringUtils;

/* JADX INFO: loaded from: classes7.dex */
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
