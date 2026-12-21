package androidx.test.internal.runner.tracker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public interface UsageTracker {

    public static class NoOpUsageTracker implements UsageTracker {
        @Override // androidx.test.internal.runner.tracker.UsageTracker
        public void sendUsages() {
        }

        @Override // androidx.test.internal.runner.tracker.UsageTracker
        public void trackUsage(String str, String str2) {
        }
    }

    void sendUsages();

    void trackUsage(String str, String str2);
}
