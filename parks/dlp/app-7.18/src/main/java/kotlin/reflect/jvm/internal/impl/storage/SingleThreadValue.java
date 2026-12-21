package kotlin.reflect.jvm.internal.impl.storage;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes6.dex */
class SingleThreadValue {
    private final Thread thread = Thread.currentThread();
    private final Object value;

    SingleThreadValue(Object obj) {
        this.value = obj;
    }

    public boolean hasValue() {
        return this.thread == Thread.currentThread();
    }

    public Object getValue() {
        if (!hasValue()) {
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
        return this.value;
    }
}
