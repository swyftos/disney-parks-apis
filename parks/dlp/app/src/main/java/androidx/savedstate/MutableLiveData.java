package androidx.savedstate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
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
