package com.disney.wdpro.recommender.core.analytics;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a]\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u0005\"\u0004\b\u0000\u0010\u0006\"\u0004\b\u0001\u0010\u0007*\u0010\u0012\u0006\b\u0001\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u00052\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\t\"\u0002H\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u0002H\u0006\u0012\u0004\u0012\u0002H\u00070\u000b¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"getRandomString", "", "length", "", "copyOrDefault", "", "K", "V", "args", "", "defaultValue", "Lkotlin/Function1;", "(Ljava/util/Map;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AnalyticsUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <K, V> Map<K, V> copyOrDefault(@NotNull Map<? extends K, ? extends V> map, @NotNull K[] kArr, @NotNull Function1<? super K, ? extends V> function1) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(kArr, "args");
        Intrinsics.checkNotNullParameter(function1, "defaultValue");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : SetsKt.setOf(Arrays.copyOf(kArr, kArr.length))) {
            V v = map.get(obj);
            if (v == false) {
                v = (V) function1.invoke(obj);
            }
            linkedHashMap.put(obj, v);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final String getRandomString(int i) {
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(new CharRange('A', 'Z'), new CharRange('a', 'z')), new CharRange('0', '9'));
        Character[] chArr = new Character[i];
        for (int i2 = 0; i2 < i; i2++) {
            chArr[i2] = CollectionsKt.random(listPlus, Random.Default);
        }
        return ArraysKt.joinToString$default(chArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static /* synthetic */ String getRandomString$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        return getRandomString(i);
    }
}
