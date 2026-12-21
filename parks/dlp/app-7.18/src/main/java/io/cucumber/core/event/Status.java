package io.cucumber.core.event;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public enum Status {
    PASSED,
    SKIPPED,
    PENDING,
    UNDEFINED,
    AMBIGUOUS,
    FAILED,
    UNUSED;

    public boolean is(Status status) {
        return this == status;
    }

    public boolean isOk(boolean z) {
        return hasAlwaysOkStatus() || (!z && hasOkWhenNotStrictStatus());
    }

    private boolean hasAlwaysOkStatus() {
        return is(PASSED) || is(SKIPPED);
    }

    private boolean hasOkWhenNotStrictStatus() {
        return is(UNDEFINED) || is(PENDING);
    }
}
