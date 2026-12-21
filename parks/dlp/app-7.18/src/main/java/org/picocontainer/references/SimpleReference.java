package org.picocontainer.references;

import java.io.Serializable;
import org.picocontainer.ObjectReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class SimpleReference<T> implements ObjectReference<T>, Serializable {
    private Object instance;

    @Override // org.picocontainer.ObjectReference
    public T get() {
        return (T) this.instance;
    }

    @Override // org.picocontainer.ObjectReference
    public void set(T t) {
        this.instance = t;
    }
}
