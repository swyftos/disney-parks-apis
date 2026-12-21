package androidx.test.espresso.remote;

import androidx.test.espresso.EspressoException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public class RemoteEspressoException extends RuntimeException implements EspressoException {
    public RemoteEspressoException(String str) {
        super(str);
    }

    public RemoteEspressoException(String str, Throwable th) {
        super(str, th);
    }
}
