package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.persistence.EventStore;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
final /* synthetic */ class Uploader$$Lambda$4 implements SynchronizationGuard.CriticalSection {
    private final EventStore arg$1;

    private Uploader$$Lambda$4(EventStore eventStore) {
        this.arg$1 = eventStore;
    }

    public static SynchronizationGuard.CriticalSection lambdaFactory$(EventStore eventStore) {
        return new Uploader$$Lambda$4(eventStore);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return Integer.valueOf(this.arg$1.cleanUp());
    }
}
