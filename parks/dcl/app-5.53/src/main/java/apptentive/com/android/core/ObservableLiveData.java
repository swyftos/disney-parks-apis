package apptentive.com.android.core;

import androidx.lifecycle.LiveData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: asLiveData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/core/ObservableLiveData;", "T", "Landroidx/lifecycle/LiveData;", "target", "Lapptentive/com/android/core/Observable;", "(Lapptentive/com/android/core/Observable;)V", "subscription", "Lapptentive/com/android/core/Subscription;", "onActive", "", "onInactive", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class ObservableLiveData<T> extends LiveData<T> {
    private Subscription subscription;
    private final Observable<T> target;

    public ObservableLiveData(Observable<T> observable) {
        Intrinsics.checkNotNullParameter(observable, "target");
        this.target = observable;
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        this.subscription = this.target.observe((Function1<? super T, Unit>) new Function1<T, Unit>(this) { // from class: apptentive.com.android.core.ObservableLiveData.onActive.1
            final /* synthetic */ ObservableLiveData<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m3059invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m3059invoke(T t) {
                this.this$0.postValue(t);
            }
        });
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        Subscription subscription = this.subscription;
        if (subscription != null) {
            subscription.unsubscribe();
        }
        this.subscription = null;
    }
}
