package apptentive.com.android.core;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Observable.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004J)\u0010\u000e\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bJ\u001a\u0010\u0014\u001a\u00020\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\bR\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005R \u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00008V@TX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/core/Observable;", "T", "", "_value", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "observers", "", "Lkotlin/Function1;", "", "value", "getValue", "()Ljava/lang/Object;", "setValue", "notifyObserver", "observer", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "notifyObservers", "observe", "Lapptentive/com/android/core/Subscription;", "removeObserver", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class Observable<T> {
    private T _value;
    private final Set<Function1<T, Unit>> observers = new LinkedHashSet();

    public Observable(T t) {
        this._value = t;
    }

    public T getValue() {
        return this._value;
    }

    protected void setValue(T t) {
        this._value = t;
        notifyObservers(t);
    }

    public final Subscription observe(final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
        notifyObserver(observer, getValue());
        return new Subscription(this) { // from class: apptentive.com.android.core.Observable.observe.1
            final /* synthetic */ Observable<T> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = this;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // apptentive.com.android.core.Subscription
            public void unsubscribe() {
                this.this$0.removeObserver((Function1<? super T, Unit>) observer);
            }
        };
    }

    public final void removeObserver(Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.remove(observer);
    }

    private final void notifyObservers(T value) {
        Iterator it = CollectionsKt.toList(this.observers).iterator();
        while (it.hasNext()) {
            notifyObserver((Function1) it.next(), value);
        }
    }

    private final void notifyObserver(Function1<? super T, Unit> observer, T value) {
        observer.invoke(value);
    }
}
