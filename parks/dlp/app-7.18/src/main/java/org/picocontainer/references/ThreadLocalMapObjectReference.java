package org.picocontainer.references;

import java.util.Map;
import org.picocontainer.ObjectReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public class ThreadLocalMapObjectReference<T> implements ObjectReference<T> {
    private final Object componentKey;
    private final ThreadLocal threadLocal;

    public ThreadLocalMapObjectReference(ThreadLocal<Map<Object, T>> threadLocal, Object obj) {
        this.threadLocal = threadLocal;
        this.componentKey = obj;
    }

    @Override // org.picocontainer.ObjectReference
    public T get() {
        return (T) ((Map) this.threadLocal.get()).get(this.componentKey);
    }

    @Override // org.picocontainer.ObjectReference
    public void set(T t) {
        ((Map) this.threadLocal.get()).put(this.componentKey, t);
    }
}
