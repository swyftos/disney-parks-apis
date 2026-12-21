package com.onetrust.otpublishers.headless.Public.DataModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OTRenameProfileParams {
    public final String a;
    public final String b;
    public final String c;

    public static class OTRenameProfileParamsBuilder {
        public String a;
        public String b;
        public String c;

        public static OTRenameProfileParamsBuilder newInstance() {
            return new OTRenameProfileParamsBuilder();
        }

        public OTRenameProfileParams build() {
            return new OTRenameProfileParams(this);
        }

        public OTRenameProfileParamsBuilder setIdentifierType(String str) {
            this.c = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setNewProfileID(String str) {
            this.b = str;
            return this;
        }

        public OTRenameProfileParamsBuilder setOldProfileID(String str) {
            this.a = str;
            return this;
        }
    }

    public OTRenameProfileParams(OTRenameProfileParamsBuilder oTRenameProfileParamsBuilder) {
        this.a = oTRenameProfileParamsBuilder.a;
        this.b = oTRenameProfileParamsBuilder.b;
        this.c = oTRenameProfileParamsBuilder.c;
    }

    public String getIdentifierType() {
        return this.c;
    }

    public String getNewProfileID() {
        return this.b;
    }

    public String getOldProfileID() {
        return this.a;
    }

    public String toString() {
        return "OTProfileSyncParams{oldProfileID=" + this.a + ", newProfileID='" + this.b + "', identifierType='" + this.c + "'}";
    }
}
