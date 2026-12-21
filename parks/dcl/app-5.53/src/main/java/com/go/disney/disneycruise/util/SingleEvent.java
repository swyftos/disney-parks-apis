package com.go.disney.disneycruise.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SingleEvent<T> {
    private T content;
    private boolean eventHandled = false;

    public SingleEvent(T t) {
        this.content = t;
    }

    public T getContentIfNotHandled() {
        if (this.eventHandled) {
            return null;
        }
        this.eventHandled = true;
        return this.content;
    }
}
