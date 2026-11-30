package jq0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\u0007\u001aQ\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\t\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00060\u0005\"\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0006H\u0000¢\u0006\u0002\u0010\n\u001a0\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000\u001a0\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\u0000¨\u0006\r"}, d2 = {"multimapOf", "Lcom/inmobile/sse/utilities/MultiMap;", "K", "V", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lcom/inmobile/sse/utilities/MultiMap;", "mutableMultimapOf", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "([Lkotlin/Pair;)Lcom/inmobile/sse/utilities/MutableMultiMap;", "toMultimap", "toMutableMultiMap", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/MultiMapKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,138:1\n13579#2,2:139\n13579#2,2:141\n1549#3:143\n1620#3,3:144\n*S KotlinDebug\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/MultiMapKt\n*L\n121#1:139,2\n127#1:141,2\n136#1:143\n136#1:144,3\n*E\n"})
public final class x0 {
    public static int a = 20;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    @NotNull
    public static final <K, V> a1<K, V> a(@NotNull a1<K, ? extends V> a1Var) {
        Intrinsics.checkNotNullParameter(a1Var, "<this>");
        return c(a1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <K, V> o1<K, V> b(@NotNull Pair<? extends K, ? extends V>... pairArr) {
        Intrinsics.checkNotNullParameter(pairArr, "pairs");
        b0 b0Var = new b0();
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            Object objComponent1 = pair.component1();
            int i = a;
            if ((i * (g() + i)) % d != 0) {
                a = f();
                b = 61;
            }
            Object objComponent2 = pair.component2();
            if (((f() + c) * f()) % d != b) {
                a = f();
                b = f();
            }
            b0Var.d(objComponent1, objComponent2);
        }
        return b0Var;
    }

    @NotNull
    public static final <K, V> a1<K, V> c(@NotNull a1<K, ? extends V> a1Var) {
        Intrinsics.checkNotNullParameter(a1Var, "<this>");
        Set<a1.a<K, ? extends V>> setB = a1Var.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setB, 10));
        Iterator<T> it = setB.iterator();
        while (it.hasNext()) {
            a1.a aVar = (a1.a) it.next();
            arrayList.add(TuplesKt.to(aVar.a(), aVar.b()));
            int i = a;
            int i2 = i * (c + i);
            int iD = d();
            int i3 = a;
            if (((c + i3) * i3) % d != e()) {
                a = 62;
                b = 22;
            }
            if (i2 % iD != 0) {
                a = 87;
                b = 82;
            }
        }
        return new b0(arrayList);
    }

    public static int d() {
        return 2;
    }

    public static int e() {
        return 0;
    }

    public static int f() {
        return 54;
    }

    public static int g() {
        return 1;
    }
}
