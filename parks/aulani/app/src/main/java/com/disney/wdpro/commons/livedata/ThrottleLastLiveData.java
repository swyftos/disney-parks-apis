package com.disney.wdpro.commons.livedata;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.dlog.DLog;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/commons/livedata/ThrottleLastLiveData;", "E", "Landroidx/lifecycle/MediatorLiveData;", "liveData", "Landroidx/lifecycle/LiveData;", "delayMillis", "", "(Landroidx/lifecycle/LiveData;J)V", "lastEvent", "Ljava/lang/Object;", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ThrottleLastLiveData<E> extends MediatorLiveData<E> {
    private final long delayMillis;
    private E lastEvent;
    private final LiveData<E> liveData;

    public ThrottleLastLiveData(LiveData<E> liveData, long j) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        this.liveData = liveData;
        this.delayMillis = j;
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        addSource(liveData, new Observer() { // from class: com.disney.wdpro.commons.livedata.ThrottleLastLiveData$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                ThrottleLastLiveData._init_$lambda$0(anonymousClass1, obj);
            }
        });
    }

    /* JADX INFO: renamed from: com.disney.wdpro.commons.livedata.ThrottleLastLiveData$1, reason: invalid class name */
    /* JADX INFO: compiled from: Transformations.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "E", "event", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    static final class AnonymousClass1 extends Lambda implements Function1<E, Unit> {
        final /* synthetic */ ThrottleLastLiveData<E> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThrottleLastLiveData<E> throttleLastLiveData) {
            super(1);
            this.this$0 = throttleLastLiveData;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m442invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m442invoke(E e) {
            if (((ThrottleLastLiveData) this.this$0).lastEvent == null) {
                ((ThrottleLastLiveData) this.this$0).lastEvent = e;
                Handler handler = new Handler(Looper.getMainLooper());
                final ThrottleLastLiveData<E> throttleLastLiveData = this.this$0;
                handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.commons.livedata.ThrottleLastLiveData$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ThrottleLastLiveData.AnonymousClass1.invoke$lambda$0(throttleLastLiveData);
                    }
                }, ((ThrottleLastLiveData) this.this$0).delayMillis);
                return;
            }
            DLog.w("throttleLast: object=" + this.this$0.hashCode() + ": event swallowed\n", new Object[0]);
            ((ThrottleLastLiveData) this.this$0).lastEvent = e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ThrottleLastLiveData throttleLastLiveData) {
            Intrinsics.checkNotNullParameter(throttleLastLiveData, "this$0");
            throttleLastLiveData.setValue(throttleLastLiveData.lastEvent);
            throttleLastLiveData.lastEvent = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }
}
