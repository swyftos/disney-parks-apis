package com.twilio.voice;

import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class CallerInfo {
    private Boolean isVerified;

    CallerInfo(String str) {
        Boolean boolValueOf = null;
        this.isVerified = null;
        if (str != null && !str.equals(SafeJsonPrimitive.NULL_STRING)) {
            boolValueOf = Boolean.valueOf(str.equals(VoiceConstants.TN_VALIDATION_PASSED_A));
        }
        this.isVerified = boolValueOf;
    }

    public Boolean isVerified() {
        return this.isVerified;
    }
}
