package androidx.test.services.events;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class TestEventException extends Exception {
    public TestEventException(@NonNull String str) {
        super(str);
    }

    public TestEventException(@NonNull String str, @NonNull Throwable th) {
        super(str, th);
    }
}
