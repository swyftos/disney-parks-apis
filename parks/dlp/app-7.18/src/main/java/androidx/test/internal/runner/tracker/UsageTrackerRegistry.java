package androidx.test.internal.runner.tracker;

import androidx.test.internal.util.Checks;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class UsageTrackerRegistry {
    private static volatile UsageTracker instance = new UsageTracker.NoOpUsageTracker();

    public interface AxtVersions {
        public static final String ESPRESSO_VERSION = "3.4.0";
        public static final String RUNNER_VERSION = "1.4.0";
        public static final String SERVICES_VERSION = "1.4.0";
    }

    public static void registerInstance(UsageTracker usageTracker) {
        instance = (UsageTracker) Checks.checkNotNull(usageTracker);
    }

    public static UsageTracker getInstance() {
        return instance;
    }
}
