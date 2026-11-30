package com.disney.wdpro.commons.livedata;

import androidx.lifecycle.m0;
import androidx.lifecycle.p0;
import androidx.lifecycle.q1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JQ\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00052\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00070\u00062\u001a\u0010\n\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/commons/livedata/j;", "", "<init>", "()V", "I", "R", "", "Landroidx/lifecycle/m0;", "sources", "Lkotlin/Function1;", "combine", "c", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/m0;", "T", "source", "", "initial", "Lcom/disney/wdpro/commons/livedata/g;", "f", "(Landroidx/lifecycle/m0;Z)Lcom/disney/wdpro/commons/livedata/g;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformations.kt\ncom/disney/wdpro/commons/livedata/Transformations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,344:1\n1878#2,3:345\n1634#2,3:349\n1#3:348\n*S KotlinDebug\n*F\n+ 1 Transformations.kt\ncom/disney/wdpro/commons/livedata/Transformations\n*L\n174#1:345,3\n180#1:349,3\n*E\n"})
public final class j {

    @NotNull
    public static final j INSTANCE = new j();

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(Map map, int i, List list, p0 p0Var, Object obj) {
        map.put(Integer.valueOf(i), obj);
        if (map.size() == list.size()) {
            IntRange intRangeUntil = RangesKt.until(0, list.size());
            ArrayList arrayList = new ArrayList();
            IntIterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(map.get(Integer.valueOf(it.nextInt())));
            }
            p0Var.setValue(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object e(Function1 function1, List list) {
        Intrinsics.checkNotNull(list);
        return function1.invoke(list);
    }

    @NotNull
    public final <I, R> m0<R> c(@NotNull final List<? extends m0<? extends I>> sources, @NotNull final Function1<? super List<? extends I>, ? extends R> combine) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(combine, "combine");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final p0 p0Var = new p0();
        final int i = 0;
        for (Object obj : sources) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            p0Var.addSource((m0) obj, new k.a(new Function1() { // from class: com.disney.wdpro.commons.livedata.h
                public final Object invoke(Object obj2) {
                    return j.d(linkedHashMap, i, sources, p0Var, obj2);
                }
            }));
            i = i2;
        }
        return q1.g(p0Var, new Function1() { // from class: com.disney.wdpro.commons.livedata.i
            public final Object invoke(Object obj2) {
                return j.e(combine, (List) obj2);
            }
        });
    }

    @NotNull
    public final <T> g<T> f(@NotNull m0<T> source, boolean initial) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new g<>(source, initial);
    }
}
