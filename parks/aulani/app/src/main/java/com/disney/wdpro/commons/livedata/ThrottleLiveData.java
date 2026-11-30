package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0002R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR$\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commons/livedata/ThrottleLiveData;", "E", "Landroidx/lifecycle/MediatorLiveData;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "Landroidx/lifecycle/LiveData;", "initial", "", "(Landroidx/lifecycle/LiveData;Z)V", "sticky", "Ljava/lang/Object;", "value", "throttle", "getThrottle", "()Z", "setThrottle", "(Z)V", "emitSticky", "", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ThrottleLiveData<E> extends MediatorLiveData<E> {
    private E sticky;
    private boolean throttle;

    public ThrottleLiveData(LiveData<E> liveData, boolean z) {
        Intrinsics.checkNotNullParameter(liveData, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        this.throttle = z;
        setThrottle(z);
        final Function1<E, Unit> function1 = new Function1<E, Unit>(this) { // from class: com.disney.wdpro.commons.livedata.ThrottleLiveData.1
            final /* synthetic */ ThrottleLiveData<E> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m443invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m443invoke(E e) {
                if (this.this$0.getThrottle()) {
                    ((ThrottleLiveData) this.this$0).sticky = e;
                } else {
                    this.this$0.setValue(e);
                }
            }
        };
        addSource(liveData, new Observer() { // from class: com.disney.wdpro.commons.livedata.ThrottleLiveData$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ThrottleLiveData._init_$lambda$0(function1, obj);
            }
        });
    }

    public /* synthetic */ ThrottleLiveData(LiveData liveData, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(liveData, (i & 2) != 0 ? false : z);
    }

    public final boolean getThrottle() {
        return this.throttle;
    }

    public final void setThrottle(boolean z) {
        this.throttle = z;
        if (z) {
            return;
        }
        emitSticky();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    private final void emitSticky() {
        E e = this.sticky;
        if (e != null) {
            setValue(e);
            this.sticky = null;
        } else if (getValue() != null) {
            setValue(getValue());
        }
    }
}
