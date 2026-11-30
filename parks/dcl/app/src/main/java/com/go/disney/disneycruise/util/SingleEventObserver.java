package com.go.disney.disneycruise.util;

import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SingleEventObserver<T> implements Observer<SingleEvent<T>> {
    public abstract void onUnhandledEvent(T t);

    @Override // androidx.lifecycle.Observer
    public void onChanged(SingleEvent<T> singleEvent) {
        T contentIfNotHandled;
        if (singleEvent == null || (contentIfNotHandled = singleEvent.getContentIfNotHandled()) == null) {
            return;
        }
        onUnhandledEvent(contentIfNotHandled);
    }
}
