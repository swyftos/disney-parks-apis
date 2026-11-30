package com.disney.wdpro.commons.livedata;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001aF\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0006*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00010\u00072\u001a\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0007\u0012\u0004\u0012\u0002H\u00060\t\u001a,\u0010\n\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u000b0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a*\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a6\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00060\t\u001a\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a0\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\u001a:\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u001c\u0010\u000f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00150\u0014\u001a<\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00010\t\u001a&\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0018\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u001a$\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001c\"\u0004\b\u0000\u0010\u001d*\b\u0012\u0004\u0012\u0002H\u001d0\u00012\u0006\u0010\u001e\u001a\u00020\u001f\u001a&\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020!\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\u001a¨\u0006#"}, d2 = {"immediately", "Landroidx/lifecycle/LiveData;", CoreConstants.Wrapper.Type.XAMARIN, "item", "(Ljava/lang/Object;)Landroidx/lifecycle/LiveData;", "combineLatest", "Y", "", "combine", "Lkotlin/Function1;", "diff", "Lkotlin/Pair;", "immediatelyOr", "other", "map", "function", "oneshot", "propagateLifecycleTo", "dest", "spy", "Lkotlin/Function2;", "", "switchMap", "throttle", "Lcom/disney/wdpro/commons/livedata/ThrottleLiveData;", "initial", "", "throttleLast", "Lcom/disney/wdpro/commons/livedata/ThrottleLastLiveData;", "E", "delayMillis", "", "triggerable", "Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "nullable", "android-ref-commons_release"}, k = 2, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class TransformationsKt {
    public static final <X, Y> LiveData<Y> combineLatest(List<? extends LiveData<? extends X>> list, Function1<? super List<? extends X>, ? extends Y> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "combine");
        return Transformations.INSTANCE.combineLatest(list, function1);
    }

    public static /* synthetic */ TriggerableLiveData triggerable$default(LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return triggerable(liveData, z);
    }

    public static final <X> TriggerableLiveData<X> triggerable(LiveData<X> liveData, boolean z) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.triggerable(liveData, z);
    }

    public static final <X> LiveData<X> spy(LiveData<X> liveData, Function2<? super X, ? super X, Unit> function2) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function2, "function");
        return Transformations.INSTANCE.spy(liveData, function2);
    }

    public static final <X> LiveData<Pair<X, X>> diff(LiveData<X> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.diff(liveData);
    }

    public static final <X, Y> LiveData<Y> switchMap(LiveData<X> liveData, final Function1<? super X, ? extends LiveData<Y>> function1) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "function");
        LiveData<Y> liveDataSwitchMap = androidx.lifecycle.Transformations.switchMap(liveData, new Function() { // from class: com.disney.wdpro.commons.livedata.TransformationsKt$$ExternalSyntheticLambda1
            public final Object apply(Object obj) {
                return TransformationsKt.switchMap$lambda$0(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(liveDataSwitchMap, "switchMap(this, function)");
        return liveDataSwitchMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData switchMap$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return (LiveData) function1.invoke(obj);
    }

    public static final <X, Y> LiveData<Y> map(LiveData<X> liveData, final Function1<? super X, ? extends Y> function1) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function1, "function");
        LiveData<Y> map = androidx.lifecycle.Transformations.map(liveData, new Function() { // from class: com.disney.wdpro.commons.livedata.TransformationsKt$$ExternalSyntheticLambda0
            public final Object apply(Object obj) {
                return TransformationsKt.map$lambda$1(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(this, function)");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object map$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return function1.invoke(obj);
    }

    public static final <X, Y> LiveData<X> propagateLifecycleTo(LiveData<X> liveData, LiveData<Y> liveData2) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(liveData2, "dest");
        return Transformations.INSTANCE.propagateLifecycleTo(liveData, liveData2);
    }

    public static final <X> LiveData<X> immediately(X x) {
        LiveData<X> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.setValue(x);
        return mediatorLiveData;
    }

    public static final <X> LiveData<X> immediatelyOr(LiveData<X> liveData, LiveData<X> liveData2) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(liveData2, "other");
        return Transformations.INSTANCE.immediatelyOr(liveData, liveData2);
    }

    public static final <X> LiveData<X> oneshot(LiveData<X> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.oneshot(liveData);
    }

    public static final <X> ThrottleLiveData<X> throttle(LiveData<X> liveData, boolean z) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.throttle(liveData, z);
    }

    public static /* synthetic */ ThrottleLiveData throttle$default(LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return throttle(liveData, z);
    }

    public static final <E> ThrottleLastLiveData<E> throttleLast(LiveData<E> liveData, long j) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.throttleLast(liveData, j);
    }
}
