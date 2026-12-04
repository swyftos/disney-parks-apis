package androidx.test.internal.events.client;

import androidx.annotation.NonNull;
import androidx.test.services.events.platform.TestPlatformEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface TestPlatformEventService {
    void send(@NonNull TestPlatformEvent testPlatformEvent) throws TestEventClientException;
}
