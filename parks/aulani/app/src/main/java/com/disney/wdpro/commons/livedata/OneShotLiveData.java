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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/livedata/OneShotLiveData;", "T", "Landroidx/lifecycle/LiveData;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "(Landroidx/lifecycle/LiveData;)V", "observer", "Landroidx/lifecycle/Observer;", "onActive", "", "onInactive", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OneShotLiveData<T> extends LiveData<T> {
    private final Observer<T> observer;
    private final LiveData<T> source;

    public OneShotLiveData(LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(liveData, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        this.source = liveData;
        this.observer = new Observer<T>(this) { // from class: com.disney.wdpro.commons.livedata.OneShotLiveData$observer$1
            final /* synthetic */ OneShotLiveData<T> this$0;

            {
                this.this$0 = this;
            }

            public void onChanged(T t) {
                this.this$0.setValue(t);
                ((OneShotLiveData) this.this$0).source.removeObserver(this);
            }
        };
    }

    protected void onActive() {
        super.onActive();
        this.source.observeForever(this.observer);
    }

    protected void onInactive() {
        super.onInactive();
        this.source.removeObserver(this.observer);
    }
}
