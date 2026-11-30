package com.go.disney.disneycruise.util;

/* JADX INFO: loaded from: classes5.dex */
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
