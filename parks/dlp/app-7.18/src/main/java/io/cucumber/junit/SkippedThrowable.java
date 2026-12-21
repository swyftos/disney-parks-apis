package io.cucumber.junit;

import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class SkippedThrowable extends Throwable {
    private static final long serialVersionUID = 1;

    SkippedThrowable(NotificationLevel notificationLevel) {
        super(String.format("This %s is skipped", notificationLevel.lowerCaseName()), null, false, false);
    }

    enum NotificationLevel {
        SCENARIO,
        STEP;

        String lowerCaseName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
