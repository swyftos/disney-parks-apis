package com.onetrust.otpublishers.headless.Public.DataModel;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OTUXParams {
    public final JSONObject a;
    public final String b;
    public final boolean c;

    public static class OTUXParamsBuilder {
        public String a;
        public JSONObject b;
        public boolean c;

        public static OTUXParamsBuilder newInstance() {
            return new OTUXParamsBuilder();
        }

        public OTUXParams build() {
            return new OTUXParams(this);
        }

        public OTUXParamsBuilder setAlwaysOpenUrlsInBrowser(boolean z) {
            this.c = z;
            return this;
        }

        public OTUXParamsBuilder setOTSDKTheme(String str) {
            this.a = str;
            return this;
        }

        public OTUXParamsBuilder setUXParams(JSONObject jSONObject) {
            this.b = jSONObject;
            return this;
        }
    }

    public OTUXParams(OTUXParamsBuilder oTUXParamsBuilder) {
        this.a = oTUXParamsBuilder.b;
        this.b = oTUXParamsBuilder.a;
        this.c = oTUXParamsBuilder.c;
    }

    public boolean getAlwaysOpenUrlsInBrowser() {
        return this.c;
    }

    public String getOTSDKTheme() {
        return this.b;
    }

    public JSONObject getUxParam() {
        return this.a;
    }

    public String toString() {
        return "OTUXParams{uxParam=" + this.a + ", otSDKTheme='" + this.b + "'}";
    }
}
