package io.cucumber.junit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class JUnitOptions {
    private boolean filenameCompatibleNames = false;
    private boolean stepNotifications = false;
    private boolean strict;

    JUnitOptions() {
    }

    boolean filenameCompatibleNames() {
        return this.filenameCompatibleNames;
    }

    boolean stepNotifications() {
        return this.stepNotifications;
    }

    boolean isStrict() {
        return this.strict;
    }

    void setStrict(boolean z) {
        this.strict = z;
    }

    void setFilenameCompatibleNames(boolean z) {
        this.filenameCompatibleNames = z;
    }

    void setStepNotifications(boolean z) {
        this.stepNotifications = z;
    }
}
