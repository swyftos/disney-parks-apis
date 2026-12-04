package androidx.test.internal.events.client;

import androidx.annotation.NonNull;
import androidx.test.services.events.run.TestRunEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface TestRunEventService {
    void send(@NonNull TestRunEvent testRunEvent) throws TestEventClientException;
}
