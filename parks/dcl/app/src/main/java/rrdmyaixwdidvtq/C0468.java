package rrdmyaixwdidvtq;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.twilio.voice.EventKeys;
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
import org.jivesoftware.smackx.jingle_filetransfer.element.JingleFileTransferChild;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζπζπ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001+B\u0007\b\u0016¢\u0006\u0002\u0010\u0004B'\b\u0016\u0012\u001e\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u00070\u0006¢\u0006\u0002\u0010\tJ\u001d\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001cJ#\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0016¢\u0006\u0002\u0010\u001fJ\u001c\u0010\u001d\u001a\u00020\u00192\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\u0015\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010%J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u0006\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010'J\b\u0010(\u001a\u00020$H\u0016J\u001d\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010'J\u001d\u0010)\u001a\u00020$2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010*R \u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/inmobile/sse/utilities/SimpleMultiMap;", "K", "V", "Lcom/inmobile/sse/utilities/MutableMultiMap;", "()V", "pairs", "", "Lkotlin/Pair;", "", "(Ljava/util/Collection;)V", "backingMap", "", "", "entries", "", "Lcom/inmobile/sse/utilities/MultiMap$Entry;", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", JingleFileTransferChild.ELEM_SIZE, "", "getSize", "()I", ProductAction.ACTION_ADD, "", "key", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "addAll", EventKeys.VALUES_KEY, "(Ljava/lang/Object;Ljava/util/Collection;)V", "other", "Lcom/inmobile/sse/utilities/MultiMap;", FasteningElement.ATTR_CLEAR, "containsKey", "", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/util/List;", "isEmpty", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Entry", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/SimpleMultiMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,138:1\n1855#2,2:139\n1549#2:141\n1620#2,3:142\n1855#2,2:152\n361#3,7:145\n*S KotlinDebug\n*F\n+ 1 MultiMap.kt\ncom/inmobile/sse/utilities/SimpleMultiMap\n*L\n45#1:139,2\n77#1:141\n77#1:142,3\n92#1:152,2\n87#1:145,7\n*E\n"})
public final class C0468<K, V> implements InterfaceC0719<K, V> {

    /* JADX INFO: renamed from: ђ0452ђђђђ0452, reason: contains not printable characters */
    public static int f355804520452 = 1;

    /* JADX INFO: renamed from: ђђ0452ђђђ0452, reason: contains not printable characters */
    public static int f355904520452 = 2;

    /* JADX INFO: renamed from: ђђђ0452ђђ0452, reason: contains not printable characters */
    public static int f356004520452 = 0;

    /* JADX INFO: renamed from: ђђђђђђ0452, reason: contains not printable characters */
    public static int f35610452 = 48;

    /* JADX INFO: renamed from: ннн043Dн043D043D, reason: contains not printable characters */
    private final Map<K, List<V>> f3562043D043D043D;

    /* JADX INFO: renamed from: rrdmyaixwdidvtq.πζπζπζπ$ππζζπζπ, reason: contains not printable characters and from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006HÆ\u0003J4\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0016\u0010\u0004\u001a\u00028\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00030\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/utilities/SimpleMultiMap$Entry;", "K", "V", "Lcom/inmobile/sse/utilities/MultiMap$Entry;", "key", EventKeys.VALUES_KEY, "", "(Ljava/lang/Object;Ljava/util/List;)V", "getKey", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getValues", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/inmobile/sse/utilities/SimpleMultiMap$Entry;", "equals", "", "other", "", "hashCode", "", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final /* data */ class Entry<K, V> implements InterfaceC0677.InterfaceC0678<K, V> {

        /* JADX INFO: renamed from: ђ04520452ђ0452ђ0452, reason: contains not printable characters */
        public static int f35630452045204520452 = 2;

        /* JADX INFO: renamed from: ђ0452ђђ0452ђ0452, reason: contains not printable characters */
        public static int f3564045204520452 = 0;

        /* JADX INFO: renamed from: ђђ0452ђ0452ђ0452, reason: contains not printable characters */
        public static int f3565045204520452 = 1;

        /* JADX INFO: renamed from: ђђђђ0452ђ0452, reason: contains not printable characters */
        public static int f356604520452 = 62;

        /* JADX INFO: renamed from: н043Dн043Dн043D043D, reason: contains not printable characters */
        private final K f3567043D043D043D043D;

        /* JADX INFO: renamed from: нн043D043Dн043D043D, reason: contains not printable characters */
        private final List<V> f3568043D043D043D043D;

        /* JADX WARN: Multi-variable type inference failed */
        public Entry(K k, List<? extends V> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            this.f3567043D043D043D043D = k;
            this.f3568043D043D043D043D = values;
        }

        /* JADX INFO: renamed from: ђ0452045204520452ђ0452, reason: contains not printable characters */
        public static int m1009904520452045204520452() {
            return 2;
        }

        /* JADX INFO: renamed from: ђђђ04520452ђ0452, reason: contains not printable characters */
        public static int m10100045204520452() {
            return 36;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            if (!Intrinsics.areEqual(mo1010104030403(), entry.mo1010104030403())) {
                return false;
            }
            if (!Intrinsics.areEqual(mo1010204030403(), entry.mo1010204030403())) {
                if (((m10100045204520452() + f3565045204520452) * m10100045204520452()) % f35630452045204520452 != f3564045204520452) {
                    f356604520452 = 72;
                    f3564045204520452 = 60;
                }
                return false;
            }
            int iM10100045204520452 = m10100045204520452();
            if ((iM10100045204520452 * (f3565045204520452 + iM10100045204520452)) % f35630452045204520452 != 0) {
                f356604520452 = 82;
                f3564045204520452 = 5;
            }
            return true;
        }

        public int hashCode() {
            int iHashCode;
            if (mo1010104030403() == null) {
                int i = f356604520452;
                if ((i * (f3565045204520452 + i)) % m1009904520452045204520452() != 0) {
                    f356604520452 = 65;
                    f3564045204520452 = m10100045204520452();
                }
                iHashCode = 0;
            } else {
                iHashCode = mo1010104030403().hashCode();
            }
            int iHashCode2 = (iHashCode * 31) + mo1010204030403().hashCode();
            int i2 = f356604520452;
            if (((f3565045204520452 + i2) * i2) % f35630452045204520452 != f3564045204520452) {
                f356604520452 = 71;
                f3564045204520452 = m10100045204520452();
            }
            return iHashCode2;
        }

        public String toString() {
            String str = "Entry(key=" + mo1010104030403() + ", values=" + mo1010204030403() + ")";
            int i = f356604520452;
            if (((f3565045204520452 + i) * i) % f35630452045204520452 != f3564045204520452) {
                f356604520452 = 9;
                int iM10100045204520452 = m10100045204520452();
                f3564045204520452 = iM10100045204520452;
                int i2 = f356604520452;
                if (((f3565045204520452 + i2) * i2) % f35630452045204520452 != iM10100045204520452) {
                    f356604520452 = m10100045204520452();
                    f3564045204520452 = 60;
                }
            }
            return str;
        }

        @Override // rrdmyaixwdidvtq.InterfaceC0677.InterfaceC0678
        /* JADX INFO: renamed from: Ѓ0403ЃЃЃЃ0403, reason: contains not printable characters */
        public K mo1010104030403() {
            K k = this.f3567043D043D043D043D;
            int i = f356604520452;
            if (((f3565045204520452 + i) * i) % f35630452045204520452 != f3564045204520452) {
                f356604520452 = 58;
                f3564045204520452 = 54;
                int iM10100045204520452 = m10100045204520452();
                if ((iM10100045204520452 * (f3565045204520452 + iM10100045204520452)) % f35630452045204520452 != 0) {
                    f356604520452 = 77;
                    f3564045204520452 = m10100045204520452();
                }
            }
            return k;
        }

        @Override // rrdmyaixwdidvtq.InterfaceC0677.InterfaceC0678
        /* JADX INFO: renamed from: ЃЃ0403ЃЃЃ0403, reason: contains not printable characters */
        public List<V> mo1010204030403() {
            int i = f356604520452;
            int i2 = f3565045204520452;
            int i3 = (i + i2) * i;
            int i4 = f35630452045204520452;
            if (i3 % i4 != f3564045204520452) {
                f356604520452 = 64;
                f3564045204520452 = 92;
                if ((64 * (i2 + 64)) % i4 != 0) {
                    f356604520452 = 32;
                    f3564045204520452 = 73;
                }
            }
            return this.f3568043D043D043D043D;
        }
    }

    public C0468() {
        this.f3562043D043D043D = new LinkedHashMap();
    }

    public C0468(Collection<? extends Pair<? extends K, ? extends List<? extends V>>> pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        this.f3562043D043D043D = new LinkedHashMap();
        Iterator<T> it = pairs.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object objComponent1 = pair.component1();
            List list = (List) pair.component2();
            List<V> list2 = this.f3562043D043D043D.get(objComponent1);
            if (list2 == null) {
                this.f3562043D043D043D.put((K) objComponent1, CollectionsKt.toMutableList((Collection) list));
            } else {
                list2.addAll(list);
            }
        }
    }

    /* JADX INFO: renamed from: ђ045204520452ђђ0452, reason: contains not printable characters */
    public static int m100920452045204520452() {
        return 1;
    }

    /* JADX INFO: renamed from: ђ04520452ђђђ0452, reason: contains not printable characters */
    public static int m10093045204520452() {
        return 81;
    }

    /* JADX INFO: renamed from: ђ0452ђ0452ђђ0452, reason: contains not printable characters */
    public static int m10094045204520452() {
        return 2;
    }

    /* JADX INFO: renamed from: Ѓ0403040304030403Ѓ0403, reason: contains not printable characters */
    public void m1009504030403040304030403(K k, Collection<? extends V> values) {
        Intrinsics.checkNotNullParameter(values, "values");
        Map<K, List<V>> map = this.f3562043D043D043D;
        List<V> arrayList = map.get(k);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(k, arrayList);
        } else {
            int i = f35610452;
            if ((i * (f355804520452 + i)) % f355904520452 != 0) {
                f35610452 = m10093045204520452();
                f356004520452 = 80;
            }
        }
        arrayList.addAll(values);
    }

    /* JADX INFO: renamed from: Ѓ0403Ѓ04030403Ѓ0403, reason: contains not printable characters */
    public void m100960403040304030403(K k, V v) {
        if (((f35610452 + m100920452045204520452()) * f35610452) % f355904520452 != f356004520452) {
            f35610452 = 2;
            f356004520452 = m10093045204520452();
        }
        m1009504030403040304030403(k, CollectionsKt.listOf(v));
        if (((f35610452 + m100920452045204520452()) * f35610452) % f355904520452 != f356004520452) {
            f35610452 = 82;
            f356004520452 = 10;
        }
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0677
    /* JADX INFO: renamed from: Ѓ0403Ѓ0403ЃЃ0403, reason: contains not printable characters */
    public Set<InterfaceC0677.InterfaceC0678<K, V>> mo10097040304030403() {
        Set<Map.Entry<K, List<V>>> setEntrySet = this.f3562043D043D043D.entrySet();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Entry entry2 = new Entry(entry.getKey(), (List) entry.getValue());
            int i = f35610452;
            if (((f355804520452 + i) * i) % m10094045204520452() != f356004520452) {
                int iM10093045204520452 = m10093045204520452();
                f35610452 = iM10093045204520452;
                f356004520452 = 27;
                if (((f355804520452 + iM10093045204520452) * iM10093045204520452) % f355904520452 != 27) {
                    f35610452 = 70;
                    f356004520452 = m10093045204520452();
                }
            }
            arrayList.add(entry2);
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Override // rrdmyaixwdidvtq.InterfaceC0677
    /* JADX INFO: renamed from: ЃЃЃ0403ЃЃ0403, reason: contains not printable characters */
    public List<V> mo1009804030403(K k) {
        List<V> list = this.f3562043D043D043D.get(k);
        if (list != null) {
            return list;
        }
        int i = f35610452;
        int i2 = f355804520452;
        int i3 = f355904520452;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f356004520452;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f35610452 = 92;
                f356004520452 = m10093045204520452();
            }
            f35610452 = m10093045204520452();
            f356004520452 = 71;
        }
        return CollectionsKt.emptyList();
    }
}
