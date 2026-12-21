package apptentive.com.android.core;

import kotlin.Metadata;

/* JADX INFO: compiled from: BehaviorSubject.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0002\u0010\u0004R$\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lapptentive/com/android/core/BehaviorSubject;", "T", "Lapptentive/com/android/core/Observable;", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "setValue", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class BehaviorSubject<T> extends Observable<T> {
    public BehaviorSubject(T t) {
        super(t);
    }

    @Override // apptentive.com.android.core.Observable
    public T getValue() {
        return (T) super.getValue();
    }

    @Override // apptentive.com.android.core.Observable
    public void setValue(T t) {
        super.setValue(t);
    }
}
