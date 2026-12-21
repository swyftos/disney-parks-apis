package apptentive.com.android.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: TimeSource.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00060\u0004j\u0002`\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/core/DefaultTimeSource;", "Lapptentive/com/android/core/TimeSource;", "()V", "getTimeSeconds", "", "Lapptentive/com/android/core/TimeInterval;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DefaultTimeSource implements TimeSource {
    public static final DefaultTimeSource INSTANCE = new DefaultTimeSource();

    private DefaultTimeSource() {
    }

    @Override // apptentive.com.android.core.TimeSource
    public double getTimeSeconds() {
        return TypeAliasesKt.toSeconds(System.currentTimeMillis());
    }
}
