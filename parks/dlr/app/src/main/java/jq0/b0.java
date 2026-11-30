package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001/B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0016\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u00070\u0006¢\u0006\u0004\b\u0004\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0011\u001a\u00020\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR&\u0010\"\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/inmobile/sse/utilities/SimpleMultiMap;", "K", "V", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "<init>", "()V", "", "Lkotlin/Pair;", "", "pairs", "(Ljava/util/Collection;)V", "key", ServicesConstants.VALUE, "", "add", "(Ljava/lang/Object;Ljava/lang/Object;)V", "values", "addAll", "(Ljava/lang/Object;Ljava/util/Collection;)V", "Lcom/inmobile/sse/utilities/MultiMap;", "other", "(Lcom/inmobile/sse/utilities/MultiMap;)V", "clear", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/util/List;", "isEmpty", "()Z", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "", "backingMap", "Ljava/util/Map;", "", "Lcom/inmobile/sse/utilities/MultiMap$Entry;", "getEntries", "()Ljava/util/Set;", "entries", "getKeys", "keys", "", "getSize", "()I", "size", "Entry", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/SimpleMultiMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,138:1\n1855#2,2:139\n1549#2:141\n1620#2,3:142\n1855#2,2:152\n361#3,7:145\n*S KotlinDebug\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/SimpleMultiMap\n*L\n45#1:139,2\n77#1:141\n77#1:142,3\n92#1:152,2\n87#1:145,7\n*E\n"})
public final class b0<K, V> implements o1<K, V> {
    public static int b = 48;
    public static int c = 1;
    public static int d = 2;
    public static int e;

    @NotNull
    private final Map<K, List<V>> a;

    /* JADX INFO: renamed from: jq0.b0$a, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00028\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00030\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J6\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00030\u0005HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/inmobile/sse/utilities/SimpleMultiMap$Entry;", "K", "V", "Lcom/inmobile/sse/utilities/MultiMap$Entry;", "key", "", "values", "<init>", "(Ljava/lang/Object;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/Object;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/inmobile/sse/utilities/SimpleMultiMap$Entry;", "Ljava/lang/Object;", "getKey", "Ljava/util/List;", "getValues", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final /* data */ class Entry<K, V> implements a1.a<K, V> {
        public static int c = 62;
        public static int d = 0;
        public static int e = 1;
        public static int f = 2;
        private final K a;

        @NotNull
        private final List<V> b;

        /* JADX WARN: Multi-variable type inference failed */
        public Entry(K k, @NotNull List<? extends V> list) {
            Intrinsics.checkNotNullParameter(list, "values");
            this.a = k;
            this.b = list;
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 36;
        }

        @Override // jq0.a1.a
        public K a() {
            K k = this.a;
            int i = c;
            if (((e + i) * i) % f != d) {
                c = 58;
                d = 54;
                int iD = d();
                if ((iD * (e + iD)) % f != 0) {
                    c = 77;
                    d = d();
                }
            }
            return k;
        }

        @Override // jq0.a1.a
        @NotNull
        public List<V> b() {
            int i = c;
            int i2 = e;
            int i3 = (i + i2) * i;
            int i4 = f;
            if (i3 % i4 != d) {
                c = 64;
                d = 92;
                if ((64 * (i2 + 64)) % i4 != 0) {
                    c = 32;
                    d = 73;
                }
            }
            return this.b;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            if (!Intrinsics.areEqual(a(), entry.a())) {
                return false;
            }
            if (!Intrinsics.areEqual(b(), entry.b())) {
                if (((d() + e) * d()) % f != d) {
                    c = 72;
                    d = 60;
                }
                return false;
            }
            int iD = d();
            if ((iD * (e + iD)) % f != 0) {
                c = 82;
                d = 5;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode;
            if (a() == null) {
                int i = c;
                if ((i * (e + i)) % c() != 0) {
                    c = 65;
                    d = d();
                }
                iHashCode = 0;
            } else {
                iHashCode = a().hashCode();
            }
            int iHashCode2 = (iHashCode * 31) + b().hashCode();
            int i2 = c;
            if (((e + i2) * i2) % f != d) {
                c = 71;
                d = d();
            }
            return iHashCode2;
        }

        @NotNull
        public String toString() {
            String str = "Entry(key=" + a() + ", values=" + b() + ")";
            int i = c;
            if (((e + i) * i) % f != d) {
                c = 9;
                int iD = d();
                d = iD;
                int i2 = c;
                if (((e + i2) * i2) % f != iD) {
                    c = d();
                    d = 60;
                }
            }
            return str;
        }
    }

    public b0() {
        this.a = new LinkedHashMap();
    }

    public static int e() {
        return 1;
    }

    public static int f() {
        return 81;
    }

    public static int g() {
        return 2;
    }

    @Override // jq0.a1
    @NotNull
    public List<V> a(K k) {
        List<V> list = this.a.get(k);
        if (list != null) {
            return list;
        }
        int i = b;
        int i2 = c;
        int i3 = d;
        int i4 = ((i + i2) * i) % i3;
        int i5 = e;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                b = 92;
                e = f();
            }
            b = f();
            e = 71;
        }
        return CollectionsKt.emptyList();
    }

    @Override // jq0.a1
    @NotNull
    public Set<a1.a<K, V>> b() {
        Set<Map.Entry<K, List<V>>> setEntrySet = this.a.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Entry entry2 = new Entry(entry.getKey(), (List) entry.getValue());
            int i = b;
            if (((c + i) * i) % g() != e) {
                int iF = f();
                b = iF;
                e = 27;
                if (((c + iF) * iF) % d != 27) {
                    b = 70;
                    e = f();
                }
            }
            arrayList.add(entry2);
        }
        return CollectionsKt.toSet(arrayList);
    }

    public void c(K k, @NotNull Collection<? extends V> collection) {
        Intrinsics.checkNotNullParameter(collection, "values");
        Map<K, List<V>> map = this.a;
        List<V> arrayList = map.get(k);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(k, arrayList);
        } else {
            int i = b;
            if ((i * (c + i)) % d != 0) {
                b = f();
                e = 80;
            }
        }
        arrayList.addAll(collection);
    }

    public void d(K k, V v) {
        if (((b + e()) * b) % d != e) {
            b = 2;
            e = f();
        }
        c(k, CollectionsKt.listOf(v));
        if (((b + e()) * b) % d != e) {
            b = 82;
            e = 10;
        }
    }

    public b0(@NotNull Collection<? extends Pair<? extends K, ? extends List<? extends V>>> collection) {
        Intrinsics.checkNotNullParameter(collection, "pairs");
        this.a = new LinkedHashMap();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object objComponent1 = pair.component1();
            List list = (List) pair.component2();
            List<V> list2 = this.a.get(objComponent1);
            if (list2 == null) {
                this.a.put((K) objComponent1, CollectionsKt.toMutableList(list));
            } else {
                list2.addAll(list);
            }
        }
    }
}
