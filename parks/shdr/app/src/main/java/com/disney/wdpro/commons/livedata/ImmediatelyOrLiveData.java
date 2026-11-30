package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\n\u001a\u00020\u000bH\u0014J\b\u0010\f\u001a\u00020\u000bH\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/commons/livedata/ImmediatelyOrLiveData;", "T", "Landroidx/lifecycle/LiveData;", FacialPassConstants.KEY_REQUEST_SOURCE, FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "<init>", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)V", "observer", "Landroidx/lifecycle/Observer;", "emptyObserver", "onActive", "", "onInactive", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImmediatelyOrLiveData<T> extends LiveData {
    private final Observer emptyObserver;
    private final Observer observer;
    private final LiveData other;
    private final LiveData source;

    public ImmediatelyOrLiveData(LiveData source, LiveData other) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(other, "other");
        this.source = source;
        this.other = other;
        this.observer = new Observer() { // from class: com.disney.wdpro.commons.livedata.ImmediatelyOrLiveData$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.setValue(obj);
            }
        };
        this.emptyObserver = new Observer() { // from class: com.disney.wdpro.commons.livedata.ImmediatelyOrLiveData$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ImmediatelyOrLiveData.emptyObserver$lambda$1(obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emptyObserver$lambda$1(Object obj) {
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        if (this.source.getValue() != null) {
            this.source.observeForever(this.observer);
        } else {
            this.other.observeForever(this.observer);
            this.source.observeForever(this.emptyObserver);
        }
    }

    @Override // androidx.lifecycle.LiveData
    protected void onInactive() {
        this.source.removeObserver(this.observer);
        this.source.removeObserver(this.emptyObserver);
        this.other.removeObserver(this.observer);
        super.onInactive();
    }
}
