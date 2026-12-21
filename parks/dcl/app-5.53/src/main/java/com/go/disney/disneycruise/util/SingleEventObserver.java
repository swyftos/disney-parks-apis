package com.go.disney.disneycruise.util;

import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public abstract class SingleEventObserver<T> implements Observer<SingleEvent<T>> {
    public abstract void onUnhandledEvent(T t);

    public void onChanged(SingleEvent<T> singleEvent) {
        T contentIfNotHandled;
        if (singleEvent == null || (contentIfNotHandled = singleEvent.getContentIfNotHandled()) == null) {
            return;
        }
        onUnhandledEvent(contentIfNotHandled);
    }
}
