package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\nH\u0014R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/commons/livedata/ImmediatelyOrLiveData;", "T", "Landroidx/lifecycle/LiveData;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "other", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)V", "emptyObserver", "Landroidx/lifecycle/Observer;", "observer", "onActive", "", "onInactive", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ImmediatelyOrLiveData<T> extends LiveData<T> {
    private final Observer<T> emptyObserver;
    private final Observer<T> observer;
    private final LiveData<T> other;
    private final LiveData<T> source;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emptyObserver$lambda$1(Object obj) {
    }

    public ImmediatelyOrLiveData(LiveData<T> liveData, LiveData<T> liveData2) {
        Intrinsics.checkNotNullParameter(liveData, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(liveData2, "other");
        this.source = liveData;
        this.other = liveData2;
        this.observer = new Observer() { // from class: com.disney.wdpro.commons.livedata.ImmediatelyOrLiveData$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ImmediatelyOrLiveData.observer$lambda$0(this.f$0, obj);
            }
        };
        this.emptyObserver = new Observer() { // from class: com.disney.wdpro.commons.livedata.ImmediatelyOrLiveData$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                ImmediatelyOrLiveData.emptyObserver$lambda$1(obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(ImmediatelyOrLiveData immediatelyOrLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(immediatelyOrLiveData, "this$0");
        immediatelyOrLiveData.setValue(obj);
    }

    protected void onActive() {
        super.onActive();
        if (this.source.getValue() != null) {
            this.source.observeForever(this.observer);
        } else {
            this.other.observeForever(this.observer);
            this.source.observeForever(this.emptyObserver);
        }
    }

    protected void onInactive() {
        this.source.removeObserver(this.observer);
        this.source.removeObserver(this.emptyObserver);
        this.other.removeObserver(this.observer);
        super.onInactive();
    }
}
