package cucumber.runner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface TimeService {
    public static final TimeService SYSTEM = new TimeService() { // from class: cucumber.runner.TimeService.1
        @Override // cucumber.runner.TimeService
        public long time() {
            return System.nanoTime();
        }

        @Override // cucumber.runner.TimeService
        public long timeMillis() {
            return System.currentTimeMillis();
        }
    };

    long time();

    long timeMillis();
}
