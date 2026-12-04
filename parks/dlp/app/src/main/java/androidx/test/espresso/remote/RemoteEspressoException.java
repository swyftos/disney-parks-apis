package androidx.test.espresso.remote;

import androidx.test.espresso.EspressoException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class RemoteEspressoException extends RuntimeException implements EspressoException {
    public RemoteEspressoException(String str) {
        super(str);
    }

    public RemoteEspressoException(String str, Throwable th) {
        super(str, th);
    }
}
