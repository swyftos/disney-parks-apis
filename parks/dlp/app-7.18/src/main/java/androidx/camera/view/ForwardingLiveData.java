package androidx.camera.view;

import androidx.savedstate.LiveData;
import androidx.savedstate.MediatorLiveData;
import androidx.savedstate.Observer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
final class ForwardingLiveData extends MediatorLiveData {
    private LiveData mLiveDataSource;

    ForwardingLiveData() {
    }

    void setSource(LiveData liveData) {
        LiveData liveData2 = this.mLiveDataSource;
        if (liveData2 != null) {
            super.removeSource(liveData2);
        }
        this.mLiveDataSource = liveData;
        super.addSource(liveData, new Observer() { // from class: androidx.camera.view.ForwardingLiveData$$ExternalSyntheticLambda0
            @Override // androidx.savedstate.Observer
            public final void onChanged(Object obj) {
                this.f$0.setValue(obj);
            }
        });
    }

    @Override // androidx.savedstate.LiveData
    public Object getValue() {
        LiveData liveData = this.mLiveDataSource;
        if (liveData == null) {
            return null;
        }
        return liveData.getValue();
    }
}
