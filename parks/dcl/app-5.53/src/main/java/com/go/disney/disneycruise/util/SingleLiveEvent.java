package com.go.disney.disneycruise.util;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class SingleLiveEvent<T> extends MutableLiveData<T> {
    private final AtomicBoolean mPending = new AtomicBoolean(false);

    public void observe(LifecycleOwner lifecycleOwner, final Observer<? super T> observer) {
        super/*androidx.lifecycle.LiveData*/.observe(lifecycleOwner, new Observer<T>() { // from class: com.go.disney.disneycruise.util.SingleLiveEvent.1
            public void onChanged(T t) {
                if (SingleLiveEvent.this.mPending.compareAndSet(true, false)) {
                    observer.onChanged(t);
                }
            }
        });
    }

    public void setValue(T t) {
        this.mPending.set(true);
        super.setValue(t);
    }
}
