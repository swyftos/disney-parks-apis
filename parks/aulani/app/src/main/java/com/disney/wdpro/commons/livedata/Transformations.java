package com.disney.wdpro.commons.livedata;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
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
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Transformations.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u00052\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\u00040\b2\u001a\u0010\t\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00060\b\u0012\u0004\u0012\u0002H\u00050\nJ0\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\r\u0012\u0006\u0012\u0004\u0018\u0001H\r0\f0\u0004\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004\"\u0004\b\u0000\u0010\r2\u0006\u0010\u0010\u001a\u0002H\r¢\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004J \u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004J4\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u00162\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0004J\\\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\r0\u0004\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00042:\u0010\u0019\u001a6\u0012\u0015\u0012\u0013\u0018\u0001H\r¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0015\u0012\u0013\u0018\u0001H\r¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u001f0\u001aJ*\u0010 \u001a\b\u0012\u0004\u0012\u0002H\r0!\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00042\b\b\u0002\u0010\"\u001a\u00020#J(\u0010$\u001a\b\u0012\u0004\u0012\u0002H&0%\"\u0004\b\u0000\u0010&2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H&0\u00042\u0006\u0010'\u001a\u00020(J*\u0010)\u001a\b\u0012\u0004\u0012\u0002H\r0*\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00042\b\b\u0002\u0010+\u001a\u00020#¨\u0006,"}, d2 = {"Lcom/disney/wdpro/commons/livedata/Transformations;", "", "()V", "combineLatest", "Landroidx/lifecycle/LiveData;", CoreConstants.Wrapper.Type.REACT_NATIVE, "I", "sources", "", "combine", "Lkotlin/Function1;", "diff", "Lkotlin/Pair;", "T", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "immediately", "item", "(Ljava/lang/Object;)Landroidx/lifecycle/LiveData;", "immediatelyOr", "other", "oneshot", "propagateLifecycleTo", CoreConstants.Wrapper.Type.UNITY, "dest", "spy", "function", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "old", "new", "", "throttle", "Lcom/disney/wdpro/commons/livedata/ThrottleLiveData;", "initial", "", "throttleLast", "Lcom/disney/wdpro/commons/livedata/ThrottleLastLiveData;", "E", "delayMillis", "", "triggerable", "Lcom/disney/wdpro/commons/livedata/TriggerableLiveData;", "nullable", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class Transformations {
    public static final Transformations INSTANCE = new Transformations();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void propagateLifecycleTo$lambda$5(Object obj) {
    }

    private Transformations() {
    }

    public final <I, R> LiveData<R> combineLatest(final List<? extends LiveData<? extends I>> sources, final Function1<? super List<? extends I>, ? extends R> combine) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(combine, "combine");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LiveData mediatorLiveData = new MediatorLiveData();
        final int i = 0;
        for (Object obj : sources) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.commons.livedata.Transformations$combineLatest$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m445invoke(obj2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m445invoke(I i3) {
                    linkedHashMap.put(Integer.valueOf(i), i3);
                    if (linkedHashMap.size() == sources.size()) {
                        MediatorLiveData<List<I>> mediatorLiveData2 = mediatorLiveData;
                        Iterable iterable = (Iterable) RangesKt.until(0, sources.size());
                        ArrayList arrayList = new ArrayList();
                        Map<Integer, I> map = linkedHashMap;
                        Iterator it = iterable.iterator();
                        while (it.hasNext()) {
                            arrayList.add(map.get(Integer.valueOf(((IntIterator) it).nextInt())));
                        }
                        mediatorLiveData2.setValue(arrayList);
                    }
                }
            };
            mediatorLiveData.addSource((LiveData) obj, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda0
                public final void onChanged(Object obj2) {
                    Transformations.combineLatest$lambda$1$lambda$0(function1, obj2);
                }
            });
            i = i2;
        }
        LiveData<R> map = androidx.lifecycle.Transformations.map(mediatorLiveData, new Function() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda1
            public final Object apply(Object obj2) {
                return Transformations.combineLatest$lambda$2(combine, (List) obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(result) { i -> combine(i) }");
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void combineLatest$lambda$1$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object combineLatest$lambda$2(Function1 function1, List list) {
        Intrinsics.checkNotNullParameter(function1, "$combine");
        Intrinsics.checkNotNullExpressionValue(list, "i");
        return function1.invoke(list);
    }

    public static /* synthetic */ TriggerableLiveData triggerable$default(Transformations transformations, LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return transformations.triggerable(liveData, z);
    }

    public final <T> TriggerableLiveData<T> triggerable(LiveData<T> source, boolean nullable) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        final TriggerableLiveData<T> triggerableLiveData = new TriggerableLiveData<>(nullable);
        final Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.disney.wdpro.commons.livedata.Transformations.triggerable.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m449invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m449invoke(T t) {
                triggerableLiveData.setValue(t);
            }
        };
        triggerableLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                Transformations.triggerable$lambda$3(function1, obj);
            }
        });
        return triggerableLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void triggerable$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public final <T> LiveData<T> spy(LiveData<T> source, final Function2<? super T, ? super T, Unit> function) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(function, "function");
        final LiveData<T> mediatorLiveData = new MediatorLiveData<>();
        final Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.disney.wdpro.commons.livedata.Transformations.spy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m448invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m448invoke(T t) {
                function.invoke(mediatorLiveData.getValue(), t);
                mediatorLiveData.setValue(t);
            }
        };
        mediatorLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                Transformations.spy$lambda$4(function1, obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void spy$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public final <T, U> LiveData<T> propagateLifecycleTo(LiveData<T> source, final LiveData<U> dest) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(dest, "dest");
        final Observer observer = new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                Transformations.propagateLifecycleTo$lambda$5(obj);
            }
        };
        final LiveData<T> liveData = new MediatorLiveData<T>() { // from class: com.disney.wdpro.commons.livedata.Transformations$propagateLifecycleTo$notifier$1
            protected void onActive() {
                super.onActive();
                dest.observeForever(observer);
            }

            protected void onInactive() {
                dest.removeObserver(observer);
                super.onInactive();
            }
        };
        final Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.disney.wdpro.commons.livedata.Transformations.propagateLifecycleTo.1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m447invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m447invoke(T t) {
                setValue(t);
            }
        };
        liveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                Transformations.propagateLifecycleTo$lambda$6(function1, obj);
            }
        });
        return liveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void propagateLifecycleTo$lambda$6(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public final <T> LiveData<Pair<T, T>> diff(LiveData<T> source) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        final LiveData<Pair<T, T>> mediatorLiveData = new MediatorLiveData<>();
        final Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.disney.wdpro.commons.livedata.Transformations.diff.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m446invoke(obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m446invoke(T t) {
                MediatorLiveData<Pair<T, T>> mediatorLiveData2 = mediatorLiveData;
                Pair pair = (Pair) mediatorLiveData2.getValue();
                mediatorLiveData2.setValue(pair != null ? new Pair(pair.getSecond(), t) : new Pair((Object) null, t));
            }
        };
        mediatorLiveData.addSource(source, new Observer() { // from class: com.disney.wdpro.commons.livedata.Transformations$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                Transformations.diff$lambda$7(function1, obj);
            }
        });
        return mediatorLiveData;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void diff$lambda$7(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    public final <T> LiveData<T> immediately(T item) {
        LiveData<T> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.setValue(item);
        return mediatorLiveData;
    }

    public final <T> LiveData<T> immediatelyOr(LiveData<T> source, LiveData<T> other) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        Intrinsics.checkNotNullParameter(other, "other");
        return new ImmediatelyOrLiveData(source, other);
    }

    public final <T> LiveData<T> oneshot(LiveData<T> source) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        return new OneShotLiveData(source);
    }

    public static /* synthetic */ ThrottleLiveData throttle$default(Transformations transformations, LiveData liveData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return transformations.throttle(liveData, z);
    }

    public final <T> ThrottleLiveData<T> throttle(LiveData<T> source, boolean initial) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        return new ThrottleLiveData<>(source, initial);
    }

    public final <E> ThrottleLastLiveData<E> throttleLast(LiveData<E> source, long delayMillis) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        return new ThrottleLastLiveData<>(source, delayMillis);
    }
}
