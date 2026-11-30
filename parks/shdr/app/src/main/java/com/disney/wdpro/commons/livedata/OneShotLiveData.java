package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.disney.wdpro.facialpass.FacialPassConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/commons/livedata/OneShotLiveData;", "T", "Landroidx/lifecycle/LiveData;", FacialPassConstants.KEY_REQUEST_SOURCE, "<init>", "(Landroidx/lifecycle/LiveData;)V", "observer", "Landroidx/lifecycle/Observer;", "onActive", "", "onInactive", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OneShotLiveData<T> extends LiveData {
    private final Observer observer;
    private final LiveData source;

    public OneShotLiveData(LiveData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.observer = new Observer(this) { // from class: com.disney.wdpro.commons.livedata.OneShotLiveData$observer$1
            final /* synthetic */ OneShotLiveData<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(T t) {
                this.this$0.setValue(t);
                ((OneShotLiveData) this.this$0).source.removeObserver(this);
            }
        };
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        this.source.observeForever(this.observer);
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        super.onInactive();
        this.source.removeObserver(this.observer);
    }
}
