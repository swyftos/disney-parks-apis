package com.adobe.marketing.mobile.rulesengine;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class RulesResult {
    public static final RulesResult SUCCESS = new RulesResult(true);
    private final String failureMessage;
    private final FailureType failureType;
    private final boolean isSuccess;

    public enum FailureType {
        UNKNOWN,
        CONDITION_FAILED,
        TYPE_MISMATCHED,
        MISSING_OPERATOR,
        INVALID_OPERAND
    }

    public RulesResult(FailureType failureType, String str) {
        this.isSuccess = false;
        this.failureMessage = str;
        this.failureType = failureType;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public String getFailureMessage() {
        return this.failureMessage;
    }

    public FailureType getFailureType() {
        return this.failureType;
    }

    private RulesResult(boolean z) {
        this.isSuccess = z;
        this.failureMessage = null;
        this.failureType = null;
    }
}
