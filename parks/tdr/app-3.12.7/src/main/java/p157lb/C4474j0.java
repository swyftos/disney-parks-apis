package p157lb;

import La.a;
import java.util.Map;
import p104hb.b;
import p130jb.f;
import p130jb.l;
import p130jb.n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: lb.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tuples.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003:\u0001\u0017B#\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\n\u001a\u00028\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u00028\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0018"}, d2 = {"Llb/j0;", "K", "V", "Llb/Z;", "", "Lhb/b;", "keySerializer", "valueSerializer", "<init>", "(Lhb/b;Lhb/b;)V", "key", "value", "k", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map$Entry;", "Ljb/f;", "c", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "i", "(Ljava/util/Map$Entry;)Ljava/lang/Object;", "j", "a", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4474j0<K, V> extends Z<K, V, Map.Entry<? extends K, ? extends V>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f descriptor;

    /* JADX INFO: renamed from: lb.j0$a, reason: from toString */
    /* JADX INFO: compiled from: Tuples.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Llb/j0$a;", "K", "V", "", "key", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "getValue", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class MapEntry<K, V> implements Map.Entry<K, V>, a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final K key;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final V value;

        public MapEntry(K k10, V v10) {
            this.key = k10;
            this.value = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapEntry)) {
                return false;
            }
            MapEntry mapEntry = (MapEntry) other;
            return C4448t.a(this.key, mapEntry.key) && C4448t.a(this.value, mapEntry.value);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k10 = this.key;
            int iHashCode = (k10 == null ? 0 : k10.hashCode()) * 31;
            V v10 = this.value;
            return iHashCode + (v10 != null ? v10.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + this.key + ", value=" + this.value + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4474j0(final b<K> keySerializer, final b<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        C4448t.f(keySerializer, "keySerializer");
        C4448t.f(valueSerializer, "valueSerializer");
        this.descriptor = l.d("kotlin.collections.Map.Entry", n.c.f37705a, new f[0], new Ka.l() { // from class: lb.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C4474j0.h(keySerializer, valueSerializer, (p130jb.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h(b bVar, b bVar2, p130jb.a buildSerialDescriptor) {
        C4448t.f(buildSerialDescriptor, "$this$buildSerialDescriptor");
        p130jb.a.b(buildSerialDescriptor, "key", bVar.getDescriptor(), null, false, 12, null);
        p130jb.a.b(buildSerialDescriptor, "value", bVar2.getDescriptor(), null, false, 12, null);
        return G.f62060a;
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return this.descriptor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public K b(Map.Entry<? extends K, ? extends V> entry) {
        C4448t.f(entry, "<this>");
        return entry.getKey();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public V d(Map.Entry<? extends K, ? extends V> entry) {
        C4448t.f(entry, "<this>");
        return entry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.Z
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> f(K key, V value) {
        return new MapEntry(key, value);
    }
}
