package com.onetrust.otpublishers.headless.Public.DataModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Deprecated
public class OTCache {

    public static class OTCacheBuilder {
        public static OTCacheBuilder newInstance() {
            return new OTCacheBuilder();
        }

        public OTCache build() {
            return new OTCache(this);
        }
    }

    public OTCache(OTCacheBuilder oTCacheBuilder) {
        oTCacheBuilder.getClass();
    }

    public String getDataSubjectIdentifier() {
        return null;
    }

    public String toString() {
        return "OTCache{dataSubjectIdentifier='null'}";
    }
}
