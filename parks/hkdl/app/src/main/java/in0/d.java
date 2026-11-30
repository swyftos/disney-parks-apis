package in0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010\"\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010'\u001a\u0004\u0018\u00010\u001a2\b\u0010#\u001a\u0004\u0018\u00010\u001a8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010%R,\u0010/\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010+0*8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u0014\u00101\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001fR&\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000103028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00028\u0000028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00105R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00028\u0001098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lin0/d;", "K", "V", "Lkotlin/collections/AbstractMutableMap;", "Lgn0/e$a;", "Lin0/c;", "map", "<init>", "(Lin0/c;)V", "Lgn0/e;", "build", "()Lgn0/e;", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "clear", "()V", "", "other", "equals", "", "hashCode", "()I", "a", "Lin0/c;", "builtMap", "<set-?>", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "firstKey", "c", "lastKey", "Lhn0/f;", "Lin0/a;", "d", "Lhn0/f;", "()Lhn0/f;", "hashMapBuilder", "getSize", "size", "", "", "getEntries", "()Ljava/util/Set;", "entries", "getKeys", "keys", "", "getValues", "()Ljava/util/Collection;", "values", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d<K, V> extends AbstractMutableMap<K, V> implements gn0.e.a<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private in0.c<K, V> builtMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Object firstKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Object lastKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final hn0.f<K, in0.a<V>> hashMapBuilder;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"K", "V", "Lin0/a;", "a", "", "b", "", "(Lin0/a;Lin0/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function2<in0.a<V>, ?, Boolean> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(in0.a<V> a2, in0.a<? extends Object> b) {
            Intrinsics.checkNotNullParameter(a2, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return Boolean.valueOf(Intrinsics.areEqual(a2.e(), b.e()));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"K", "V", "Lin0/a;", "a", "", "b", "", "(Lin0/a;Lin0/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function2<in0.a<V>, ?, Boolean> {
        public static final b a = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(in0.a<V> a2, in0.a<? extends Object> b) {
            Intrinsics.checkNotNullParameter(a2, "a");
            Intrinsics.checkNotNullParameter(b, "b");
            return Boolean.valueOf(Intrinsics.areEqual(a2.e(), b.e()));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"K", "V", "Lin0/a;", "a", "", "b", "", "(Lin0/a;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function2<in0.a<V>, ?, Boolean> {
        public static final c a = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(in0.a<V> a2, Object obj) {
            Intrinsics.checkNotNullParameter(a2, "a");
            return Boolean.valueOf(Intrinsics.areEqual(a2.e(), obj));
        }
    }

    /* JADX INFO: renamed from: in0.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0003\u0010\u0007"}, d2 = {"K", "V", "Lin0/a;", "a", "", "b", "", "(Lin0/a;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class C0030d extends Lambda implements Function2<in0.a<V>, ?, Boolean> {
        public static final C0030d a = new C0030d();

        C0030d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(in0.a<V> a2, Object obj) {
            Intrinsics.checkNotNullParameter(a2, "a");
            return Boolean.valueOf(Intrinsics.areEqual(a2.e(), obj));
        }
    }

    public d(in0.c<K, V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.builtMap = map;
        this.firstKey = map.getFirstKey();
        this.lastKey = map.getLastKey();
        this.hashMapBuilder = map.i().builder();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getFirstKey() {
        return this.firstKey;
    }

    @Override // gn0.e.a
    public gn0.e<K, V> build() {
        in0.c<K, V> cVar = this.builtMap;
        if (cVar != null) {
            jn0.a.a(this.hashMapBuilder.c() != null);
            jn0.a.a(this.firstKey == cVar.getFirstKey());
            jn0.a.a(this.lastKey == cVar.getLastKey());
            return cVar;
        }
        jn0.a.a(this.hashMapBuilder.c() == null);
        in0.c<K, V> cVar2 = new in0.c<>(this.firstKey, this.lastKey, this.hashMapBuilder.build());
        this.builtMap = cVar2;
        return cVar2;
    }

    public final hn0.f<K, in0.a<V>> c() {
        return this.hashMapBuilder;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (!this.hashMapBuilder.isEmpty()) {
            this.builtMap = null;
        }
        this.hashMapBuilder.clear();
        jn0.c cVar = jn0.c.a;
        this.firstKey = cVar;
        this.lastKey = cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return this.hashMapBuilder.containsKey(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof Map)) {
            return false;
        }
        Map<?, ?> map = (Map) other;
        if (size() != map.size()) {
            return false;
        }
        if (map instanceof in0.c) {
            return this.hashMapBuilder.f().k(((in0.c) other).i().j(), a.a);
        }
        if (map instanceof d) {
            return this.hashMapBuilder.f().k(((d) other).hashMapBuilder.f(), b.a);
        }
        if (map instanceof hn0.d) {
            return this.hashMapBuilder.f().k(((hn0.d) other).j(), c.a);
        }
        return map instanceof hn0.f ? this.hashMapBuilder.f().k(((hn0.f) other).f(), C0030d.a) : jn0.d.a.b(this, map);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        in0.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<Map.Entry<K, V>> getEntries() {
        return new e(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Set<K> getKeys() {
        return new g(this);
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int getSize() {
        return this.hashMapBuilder.size();
    }

    @Override // kotlin.collections.AbstractMutableMap
    public Collection<V> getValues() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return jn0.d.a.c(this);
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        in0.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar != null) {
            if (aVar.e() == value) {
                return value;
            }
            this.builtMap = null;
            this.hashMapBuilder.put(key, aVar.h(value));
            return aVar.e();
        }
        this.builtMap = null;
        if (isEmpty()) {
            this.firstKey = key;
            this.lastKey = key;
            this.hashMapBuilder.put(key, new in0.a<>(value));
        } else {
            Object obj = this.lastKey;
            in0.a<V> aVar2 = this.hashMapBuilder.get(obj);
            Intrinsics.checkNotNull(aVar2);
            in0.a<V> aVar3 = aVar2;
            jn0.a.a(!aVar3.a());
            this.hashMapBuilder.put((K) obj, aVar3.f(key));
            this.hashMapBuilder.put(key, new in0.a<>(value, obj));
            this.lastKey = key;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        in0.a<V> aVarRemove = this.hashMapBuilder.remove(key);
        if (aVarRemove == null) {
            return null;
        }
        this.builtMap = null;
        if (aVarRemove.b()) {
            in0.a<V> aVar = this.hashMapBuilder.get(aVarRemove.getPrevious());
            Intrinsics.checkNotNull(aVar);
            this.hashMapBuilder.put((K) aVarRemove.getPrevious(), aVar.f(aVarRemove.getNext()));
        } else {
            this.firstKey = aVarRemove.getNext();
        }
        if (aVarRemove.a()) {
            in0.a<V> aVar2 = this.hashMapBuilder.get(aVarRemove.getNext());
            Intrinsics.checkNotNull(aVar2);
            this.hashMapBuilder.put((K) aVarRemove.getNext(), aVar2.g(aVarRemove.getPrevious()));
        } else {
            this.lastKey = aVarRemove.getPrevious();
        }
        return aVarRemove.e();
    }

    @Override // java.util.Map
    public final boolean remove(Object key, Object value) {
        in0.a<V> aVar = this.hashMapBuilder.get(key);
        if (aVar == null || !Intrinsics.areEqual(aVar.e(), value)) {
            return false;
        }
        remove(key);
        return true;
    }
}
