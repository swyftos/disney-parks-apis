package org.picocontainer;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class PicoVerificationException extends PicoException {
    private final List nestedExceptions;

    public PicoVerificationException(List<? extends Throwable> list) {
        ArrayList arrayList = new ArrayList();
        this.nestedExceptions = arrayList;
        arrayList.addAll(list);
    }

    public List<Throwable> getNestedExceptions() {
        return this.nestedExceptions;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.nestedExceptions.toString();
    }
}
