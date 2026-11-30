package com.disney.wdpro.commons.livedata;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00030\u00010\u00042\u001a\u0010\u0005\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u0004\u0012\u0004\u0012\u0002H\u00020\u0006\u001a&\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00030\b\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00012\b\b\u0002\u0010\t\u001a\u00020\n\u001a:\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u001c\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0004\u0012\u00020\u000e0\r\u001a,\u0010\u000f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0006\u0012\u0004\u0018\u0001H\u00030\u00100\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001\u001a<\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u0006\u001a6\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00020\u0006\u001a0\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0016\u001a\u0002H\u0003¢\u0006\u0002\u0010\u0017\u001a*\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\u001a\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0001¨\u0006\u001b"}, d2 = {"combineLatest", "Landroidx/lifecycle/LiveData;", "Y", "X", "", "combine", "Lkotlin/Function1;", "triggerable", "Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "nullable", "", "spy", "function", "Lkotlin/Function2;", "", "diff", "Lkotlin/Pair;", "switchMap", "map", "propagateLifecycleTo", "dest", "immediately", MapController.ITEM_LAYER_TAG, "(Ljava/lang/Object;)Landroidx/lifecycle/LiveData;", "immediatelyOr", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "oneshot", "android-ref-commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransformationsKt {
    public static final <X, Y> LiveData combineLatest(List<? extends LiveData> list, Function1 combine) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(combine, "combine");
        return Transformations.INSTANCE.combineLatest(list, combine);
    }

    public static final <X> LiveData diff(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.diff(liveData);
    }

    public static final <X> LiveData immediately(X x) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.setValue(x);
        return mediatorLiveData;
    }

    public static final <X> LiveData immediatelyOr(LiveData liveData, LiveData other) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return Transformations.INSTANCE.immediatelyOr(liveData, other);
    }

    public static final <X, Y> LiveData map(LiveData liveData, final Function1 function) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        LiveData map = androidx.lifecycle.Transformations.map(liveData, new Function() { // from class: com.disney.wdpro.commons.livedata.TransformationsKt$$ExternalSyntheticLambda0
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return function.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public static final <X> LiveData oneshot(LiveData liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.oneshot(liveData);
    }

    public static final <X, Y> LiveData propagateLifecycleTo(LiveData liveData, LiveData dest) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(dest, "dest");
        return Transformations.INSTANCE.propagateLifecycleTo(liveData, dest);
    }

    public static final <X> LiveData spy(LiveData liveData, Function2 function) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        return Transformations.INSTANCE.spy(liveData, function);
    }

    public static final <X, Y> LiveData switchMap(LiveData liveData, final Function1 function) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(function, "function");
        LiveData liveDataSwitchMap = androidx.lifecycle.Transformations.switchMap(liveData, new Function() { // from class: com.disney.wdpro.commons.livedata.TransformationsKt$$ExternalSyntheticLambda1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj) {
                return TransformationsKt.switchMap$lambda$0(function, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(liveDataSwitchMap, "switchMap(...)");
        return liveDataSwitchMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData switchMap$lambda$0(Function1 function1, Object obj) {
        return (LiveData) function1.invoke(obj);
    }

    public static final <X> TriggerableLiveData<X> triggerable(LiveData liveData, boolean z) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        return Transformations.INSTANCE.triggerable(liveData, z);
    }

    public static /* synthetic */ TriggerableLiveData triggerable$default(LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return triggerable(liveData, z);
    }
}
