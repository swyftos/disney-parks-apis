package apptentive.com.android.feedback.message;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: PollingScheduler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u0006\u001a\u00020\u00052\n\u0010\u0007\u001a\u00060\bj\u0002`\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\u00050\fj\u0002`\rH&J\b\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/message/PollingScheduler;", "", "isPolling", "", "onFetchFinish", "", "startPolling", "delay", "", "Lapptentive/com/android/core/TimeInterval;", "resetInterval", "task", "Lkotlin/Function0;", "Lapptentive/com/android/feedback/message/PollingTask;", "stopPolling", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PollingScheduler {
    boolean isPolling();

    void onFetchFinish();

    void startPolling(double delay, boolean resetInterval, Function0<Unit> task);

    void stopPolling();

    /* JADX INFO: compiled from: PollingScheduler.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void startPolling$default(PollingScheduler pollingScheduler, double d, boolean z, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPolling");
            }
            if ((i & 2) != 0) {
                z = false;
            }
            pollingScheduler.startPolling(d, z, function0);
        }
    }
}
