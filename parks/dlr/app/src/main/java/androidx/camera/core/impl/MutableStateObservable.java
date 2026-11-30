package androidx.camera.core.impl;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class MutableStateObservable<T> extends StateObservable<T> {
    private MutableStateObservable(Object obj, boolean z5) {
        super(obj, z5);
    }

    public static <T> MutableStateObservable<T> withInitialError(Throwable th) {
        return new MutableStateObservable<>(th, true);
    }

    public static <T> MutableStateObservable<T> withInitialState(T t5) {
        return new MutableStateObservable<>(t5, false);
    }

    public void setError(Throwable th) {
        updateStateAsError(th);
    }

    public void setState(T t5) {
        updateState(t5);
    }
}
