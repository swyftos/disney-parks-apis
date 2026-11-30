package com.disney.wdpro.commons.livedata;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017J\u0018\u0010\u000e\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017J\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\nH\u0007R\"\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "T", "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "mPendingObservers", "", "Landroidx/lifecycle/Observer;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "observe", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "removeObserver", "setValue", "t", "(Ljava/lang/Object;)V", NotificationCompat.CATEGORY_CALL, "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SingleLiveEvent<T> extends MutableLiveData {
    private final Map<Observer, AtomicBoolean> mPendingObservers = new LinkedHashMap();

    public final void call() {
        NBSRunnableInstrumentation.preRunMethod(this);
        setValue(null);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner owner, final Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Observer observer2 = new Observer(this) { // from class: com.disney.wdpro.commons.livedata.SingleLiveEvent$observe$interceptor$1
            final /* synthetic */ SingleLiveEvent<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(T t) {
                Map map = ((SingleLiveEvent) this.this$0).mPendingObservers;
                SingleLiveEvent<T> singleLiveEvent = this.this$0;
                Observer observer3 = observer;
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
            super.observe(owner, observer2);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Map<Observer, AtomicBoolean> map = this.mPendingObservers;
        if (map != null) {
            synchronized (map) {
                this.mPendingObservers.remove(observer);
                super.removeObserver(observer);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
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
}
