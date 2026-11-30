package com.go.disney.disneycruise.athome;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SingleLiveEvent<T> extends MutableLiveData<T> {
    private Map<String, Boolean> observers = new HashMap();

    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner owner, final Observer<? super T> observer) {
        final String simpleName = owner.getClass().getSimpleName();
        if (!this.observers.containsKey(simpleName)) {
            this.observers.put(simpleName, Boolean.TRUE);
        }
        super.observe(owner, new Observer<T>() { // from class: com.go.disney.disneycruise.athome.SingleLiveEvent.1
            @Override // androidx.lifecycle.Observer
            public void onChanged(T t) {
                if (SingleLiveEvent.this.hasNotified(simpleName)) {
                    return;
                }
                observer.onChanged(t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasNotified(String name) {
        Boolean bool = this.observers.get(name);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void postValue(T t) {
        updateObservers();
        super.postValue(t);
    }

    private void updateObservers() {
        Iterator<String> it = this.observers.keySet().iterator();
        while (it.hasNext()) {
            this.observers.put(it.next(), Boolean.FALSE);
        }
    }

    public void removeListener(LifecycleOwner owner) {
        this.observers.remove(owner.getClass().getSimpleName());
    }
}
