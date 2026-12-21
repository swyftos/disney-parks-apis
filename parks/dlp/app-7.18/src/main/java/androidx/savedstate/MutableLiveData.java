package androidx.savedstate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
public class MutableLiveData<T> extends LiveData<T> {
    public MutableLiveData(T t) {
        super(t);
    }

    public MutableLiveData() {
    }

    @Override // androidx.savedstate.LiveData
    public void postValue(T t) {
        super.postValue(t);
    }

    @Override // androidx.savedstate.LiveData
    public void setValue(T t) {
        super.setValue(t);
    }
}
