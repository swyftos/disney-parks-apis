package com.onetrust.otpublishers.headless.Public.DataModel;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class OTCache {
    public final String a;

    public static class OTCacheBuilder {
        public String a;

        public static OTCacheBuilder newInstance() {
            return new OTCacheBuilder();
        }

        public OTCache build() {
            return new OTCache(this);
        }

        @Deprecated
        public OTCacheBuilder setDataSubjectIdentifier(String str) {
            this.a = str;
            return this;
        }
    }

    public OTCache(OTCacheBuilder oTCacheBuilder) {
        this.a = oTCacheBuilder.a;
    }

    public String getDataSubjectIdentifier() {
        return this.a;
    }

    public String toString() {
        return "OTCache{dataSubjectIdentifier='" + this.a + "'}";
    }
}
