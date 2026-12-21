package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingleLiveEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007J \u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0017J\u0018\u0010\u000e\u001a\u00020\t2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006H\u0017J\u0017\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0002\u0010\u0011R\"\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "T", "Landroidx/lifecycle/MutableLiveData;", "()V", "mPendingObservers", "", "Landroidx/lifecycle/Observer;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "call", "", "observe", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "removeObserver", "setValue", Constants.BRAZE_PUSH_TITLE_KEY, "(Ljava/lang/Object;)V", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SingleLiveEvent<T> extends MutableLiveData<T> {
    private final Map<Observer<? super T>, AtomicBoolean> mPendingObservers = new LinkedHashMap();

    public void observe(LifecycleOwner owner, final Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer<T> observer2 = new Observer<T>(this) { // from class: com.disney.wdpro.commons.livedata.SingleLiveEvent$observe$interceptor$1
            final /* synthetic */ SingleLiveEvent<T> this$0;

            {
                this.this$0 = this;
            }

            public void onChanged(T t) {
                Map map = ((SingleLiveEvent) this.this$0).mPendingObservers;
                SingleLiveEvent<T> singleLiveEvent = this.this$0;
                Observer<? super T> observer3 = observer;
                synchronized (map) {
                    try {
                        AtomicBoolean atomicBoolean = (AtomicBoolean) ((SingleLiveEvent) singleLiveEvent).mPendingObservers.get(this);
                        if (atomicBoolean != null) {
                            if (atomicBoolean.compareAndSet(true, false)) {
                                observer3.onChanged(t);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        synchronized (this.mPendingObservers) {
            this.mPendingObservers.put(observer2, new AtomicBoolean(false));
            super/*androidx.lifecycle.LiveData*/.observe(owner, observer2);
            Unit unit = Unit.INSTANCE;
        }
    }

    public void removeObserver(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<Observer<? super T>, AtomicBoolean> map = this.mPendingObservers;
        if (map != null) {
            synchronized (map) {
                this.mPendingObservers.remove(observer);
                super/*androidx.lifecycle.LiveData*/.removeObserver(observer);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public void setValue(T t) {
        synchronized (this.mPendingObservers) {
            try {
                Iterator<AtomicBoolean> it = this.mPendingObservers.values().iterator();
                while (it.hasNext()) {
                    it.next().set(true);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        super.setValue(t);
    }

    public final void call() {
        setValue(null);
    }
}
