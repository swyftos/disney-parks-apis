package com.disney.wdpro.commons.livedata;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00070\u00062\u001a\u0010\n\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u001c\u0010\u0016\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u00192\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001d0\u0007\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\r2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J5\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b$\u0010\u001cJ'\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b%\u0010\u001f¨\u0006&"}, d2 = {"Lcom/disney/wdpro/commons/livedata/Transformations;", "", "<init>", "()V", "I", "R", "", "Landroidx/lifecycle/LiveData;", "sources", "Lkotlin/Function1;", "combine", "combineLatest", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", "T", FacialPassConstants.KEY_REQUEST_SOURCE, "", "nullable", "Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "triggerable", "(Landroidx/lifecycle/LiveData;Z)Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "Lkotlin/Function2;", "", "function", "spy", "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function2;)Landroidx/lifecycle/LiveData;", "U", "dest", "propagateLifecycleTo", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", "Lkotlin/Pair;", "diff", "(Landroidx/lifecycle/LiveData;)Landroidx/lifecycle/LiveData;", MapController.ITEM_LAYER_TAG, "immediately", "(Ljava/lang/Object;)Landroidx/lifecycle/LiveData;", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "immediatelyOr", "oneshot", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Transformations {
    public static final Transformations INSTANCE = new Transformations();

    private Transformations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$2(Function1 function1, List list) {
        Intrinsics.checkNotNull(list);
        return function1.invoke(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit diff$lambda$11(MediatorLiveData mediatorLiveData, Object obj) {
        Pair pair = (Pair) mediatorLiveData.getValue();
        mediatorLiveData.setValue(pair != null ? new Pair(pair.getSecond(), obj) : new Pair(null, obj));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void propagateLifecycleTo$lambda$7(Object obj) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit propagateLifecycleTo$lambda$8(Transformations$propagateLifecycleTo$notifier$1 transformations$propagateLifecycleTo$notifier$1, Object obj) {
        transformations$propagateLifecycleTo$notifier$1.setValue(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit spy$lambda$5(Function2 function2, MediatorLiveData mediatorLiveData, Object obj) {
        function2.invoke(mediatorLiveData.getValue(), obj);
        mediatorLiveData.setValue(obj);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ TriggerableLiveData triggerable$default(Transformations transformations, LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return transformations.triggerable(liveData, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit triggerable$lambda$3(TriggerableLiveData triggerableLiveData, Object obj) {
        triggerableLiveData.setValue(obj);
        return Unit.INSTANCE;
    }

    public final <I, R> LiveData combineLatest(final List<? extends LiveData> sources, final Function1 combine) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(combine, "combine");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final int i = 0;
        for (Object obj : sources) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$combineLatest$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m1771invoke(obj2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1771invoke(I i3) {
                    linkedHashMap.put(Integer.valueOf(i), i3);
                    if (linkedHashMap.size() == sources.size()) {
                        MediatorLiveData mediatorLiveData2 = mediatorLiveData;
                        IntRange intRangeUntil = RangesKt.until(0, sources.size());
                        ArrayList arrayList = new ArrayList();
                        Map<Integer, I> map = linkedHashMap;
                        Iterator it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            arrayList.add(map.get(Integer.valueOf(((IntIterator) it).nextInt())));
                        }
                        mediatorLiveData2.setValue(arrayList);
                    }
                }
            };
            mediatorLiveData.addSource((LiveData) obj, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    function1.invoke(obj2);
                }
            });
            i = i2;
        }
        LiveData map = androidx.lifecycle.Transformations.map(mediatorLiveData, new Function() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda1
            @Override // androidx.arch.core.util.Function
            public final Object apply(Object obj2) {
                return Transformations.combineLatest$lambda$2(combine, (List) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final <T> LiveData diff(LiveData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Transformations.diff$lambda$11(mediatorLiveData, obj);
            }
        };
        mediatorLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
        return mediatorLiveData;
    }

    public final <T> LiveData immediately(T item) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.setValue(item);
        return mediatorLiveData;
    }

    public final <T> LiveData immediatelyOr(LiveData source, LiveData other) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(other, "other");
        return new ImmediatelyOrLiveData(source, other);
    }

    public final <T> LiveData oneshot(LiveData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new OneShotLiveData(source);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.lifecycle.LiveData, androidx.lifecycle.MediatorLiveData, com.disney.wdpro.commons.livedata.Transformations$propagateLifecycleTo$notifier$1] */
    public final <T, U> LiveData propagateLifecycleTo(LiveData source, final LiveData dest) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        final Observer observer = new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Transformations.propagateLifecycleTo$lambda$7(obj);
            }
        };
        final ?? r0 = new MediatorLiveData() { // from class: com.disney.wdpro.commons.livedata.Transformations$propagateLifecycleTo$notifier$1
            @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
            protected void onActive() {
                super.onActive();
                dest.observeForever(observer);
            }

            @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
            protected void onInactive() {
                dest.removeObserver(observer);
                super.onInactive();
            }
        };
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Transformations.propagateLifecycleTo$lambda$8(r0, obj);
            }
        };
        r0.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda10
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
        return r0;
    }

    public final <T> LiveData spy(LiveData source, final Function2 function) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(function, "function");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Transformations.spy$lambda$5(function, mediatorLiveData, obj);
            }
        };
        mediatorLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
        return mediatorLiveData;
    }

    public final <T> TriggerableLiveData<T> triggerable(LiveData source, boolean nullable) {
        Intrinsics.checkNotNullParameter(source, "source");
        final TriggerableLiveData<T> triggerableLiveData = new TriggerableLiveData<>(nullable);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Transformations.triggerable$lambda$3(triggerableLiveData, obj);
            }
        };
        triggerableLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                function1.invoke(obj);
            }
        });
        return triggerableLiveData;
    }
}
