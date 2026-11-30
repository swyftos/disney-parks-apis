package vm0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xm0.DeltaCounter;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0005\n\u0002\u0010\u001f\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0014\u0010\u0015\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u0010J\u001d\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R@\u0010'\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00058\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\nR$\u0010,\u001a\u00020(2\u0006\u0010#\u001a\u00020(8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+RB\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010-8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010:\u001a\u0004\u0018\u00018\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010>\u001a\u00020 8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010;\u001a\u0004\b4\u0010\"\"\u0004\b<\u0010=R*\u0010B\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020 8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010;\u001a\u0004\b@\u0010\"\"\u0004\bA\u0010=R&\u0010G\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010D0C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000C8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010FR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lvm0/f;", "K", "V", "Lum0/e$a;", "Lkotlin/collections/AbstractMutableMap;", "Lvm0/d;", "map", "<init>", "(Lvm0/d;)V", "b", "()Lvm0/d;", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "from", "", "putAll", "(Ljava/util/Map;)V", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "clear", "()V", "", "other", "equals", "", "hashCode", "()I", "<set-?>", "a", "Lvm0/d;", "c", "builtMap", "Lxm0/e;", "Lxm0/e;", "h", "()Lxm0/e;", "ownership", "Lvm0/t;", "Lvm0/t;", "e", "()Lvm0/t;", "j", "(Lvm0/t;)V", "node", "d", "Ljava/lang/Object;", "getOperationResult$kotlinx_collections_immutable", "()Ljava/lang/Object;", "k", "(Ljava/lang/Object;)V", "operationResult", "I", "i", "(I)V", "modCount", "f", "getSize", "l", "size", "", "", "getEntries", "()Ljava/util/Set;", "entries", "getKeys", "keys", "", "getValues", "()Ljava/util/Collection;", "values", "kotlinx-collections-immutable"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f<K, V> extends AbstractMutableMap<K, V> implements um0.e.a<K, V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private vm0.d<K, V> builtMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private xm0.e ownership;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private t<K, V> node;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private V operationResult;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int modCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int size;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0002\u0010\u0006"}, d2 = {"K", "V", "a", "", "b", "", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class a extends Lambda implements Function2<V, ?, Boolean> {
        public static final a l = new a();

        a() {
            super(2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v, @Nullable Object obj) {
            return Boolean.valueOf(Intrinsics.areEqual(v, obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0002\u0010\u0006"}, d2 = {"K", "V", "a", "", "b", "", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function2<V, ?, Boolean> {
        public static final b l = new b();

        b() {
            super(2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v, @Nullable Object obj) {
            return Boolean.valueOf(Intrinsics.areEqual(v, obj));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0002\u0010\u0007"}, d2 = {"K", "V", "a", "Lwm0/a;", "", "b", "", "(Ljava/lang/Object;Lwm0/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class c extends Lambda implements Function2<V, ?, Boolean> {
        public static final c l = new c();

        c() {
            super(2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v, @NotNull wm0.a<? extends Object> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "b");
            return Boolean.valueOf(Intrinsics.areEqual(v, aVar.e()));
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00012\u0010\u0010\u0005\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0004\b\u0002\u0010\u0007"}, d2 = {"K", "V", "a", "Lwm0/a;", "", "b", "", "(Ljava/lang/Object;Lwm0/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0})
    static final class d extends Lambda implements Function2<V, ?, Boolean> {
        public static final d l = new d();

        d() {
            super(2);
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(V v, @NotNull wm0.a<? extends Object> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "b");
            return Boolean.valueOf(Intrinsics.areEqual(v, aVar.e()));
        }
    }

    public f(@NotNull vm0.d<K, V> dVar) {
        Intrinsics.checkNotNullParameter(dVar, "map");
        this.builtMap = dVar;
        this.ownership = new xm0.e();
        this.node = dVar.j();
        this.size = dVar.size();
    }

    @Override // um0.e.a
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public vm0.d<K, V> build() {
        vm0.d<K, V> dVar = this.builtMap;
        if (dVar != null) {
            return dVar;
        }
        vm0.d<K, V> dVar2 = new vm0.d<>(this.node, size());
        this.builtMap = dVar2;
        this.ownership = new xm0.e();
        return dVar2;
    }

    @Nullable
    public final vm0.d<K, V> c() {
        return this.builtMap;
    }

    @Override // java.util.Map
    public void clear() {
        t tVarA = t.INSTANCE.a();
        Intrinsics.checkNotNull(tVarA, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        j(tVarA);
        l(0);
    }

    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return this.node.g(key != null ? key.hashCode() : 0, key, 0);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getModCount() {
        return this.modCount;
    }

    @NotNull
    public final t<K, V> e() {
        return this.node;
    }

    @Override // java.util.Map
    public boolean equals(@Nullable Object other) {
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
        if (map instanceof vm0.d) {
            return this.node.k(((vm0.d) other).j(), a.l);
        }
        if (map instanceof f) {
            return this.node.k(((f) other).node, b.l);
        }
        if (map instanceof wm0.c) {
            return this.node.k(((wm0.c) other).i().j(), c.l);
        }
        return map instanceof wm0.d ? this.node.k(((wm0.d) other).c().node, d.l) : xm0.d.a.b(this, map);
    }

    @Override // java.util.Map
    @Nullable
    public V get(Object key) {
        return this.node.l(key != null ? key.hashCode() : 0, key, 0);
    }

    @NotNull
    public Set<Map.Entry<K, V>> getEntries() {
        return (Set<Map.Entry<K, V>>) new h(this);
    }

    @NotNull
    public Set<K> getKeys() {
        return new j(this);
    }

    public int getSize() {
        return this.size;
    }

    @NotNull
    public Collection<V> getValues() {
        return new l(this);
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final xm0.e getOwnership() {
        return this.ownership;
    }

    @Override // java.util.Map
    public int hashCode() {
        return xm0.d.a.c(this);
    }

    public final void i(int i) {
        this.modCount = i;
    }

    public final void j(@NotNull t<K, V> tVar) {
        Intrinsics.checkNotNullParameter(tVar, "value");
        if (tVar != this.node) {
            this.node = tVar;
            this.builtMap = null;
        }
    }

    public final void k(@Nullable V v) {
        this.operationResult = v;
    }

    public void l(int i) {
        this.size = i;
        this.modCount++;
    }

    @Override // java.util.Map
    @Nullable
    public V put(K key, V value) {
        this.operationResult = null;
        j(this.node.y(key != null ? key.hashCode() : 0, key, value, 0, this));
        return this.operationResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(@NotNull Map<? extends K, ? extends V> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (from.isEmpty()) {
            return;
        }
        vm0.d<K, V> dVarBuild = from instanceof vm0.d ? (vm0.d) from : null;
        if (dVarBuild == null) {
            f fVar = from instanceof f ? (f) from : null;
            dVarBuild = fVar != null ? fVar.build() : null;
        }
        if (dVarBuild == null) {
            super/*java.util.AbstractMap*/.putAll(from);
            return;
        }
        DeltaCounter deltaCounter = new DeltaCounter(0, 1, null);
        int size = size();
        t<K, V> tVar = this.node;
        t<K, V> tVarJ = dVarBuild.j();
        Intrinsics.checkNotNull(tVarJ, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        j(tVar.z(tVarJ, 0, deltaCounter, this));
        int size2 = (dVarBuild.size() + size) - deltaCounter.getCount();
        if (size != size2) {
            l(size2);
        }
    }

    @Override // java.util.Map
    @Nullable
    public V remove(Object key) {
        this.operationResult = null;
        t tVarB = this.node.B(key != null ? key.hashCode() : 0, key, 0, this);
        if (tVarB == null) {
            tVarB = t.INSTANCE.a();
            Intrinsics.checkNotNull(tVarB, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        j(tVarB);
        return this.operationResult;
    }

    @Override // java.util.Map
    public final boolean remove(Object key, Object value) {
        int size = size();
        t tVarC = this.node.C(key != null ? key.hashCode() : 0, key, value, 0, this);
        if (tVarC == null) {
            tVarC = t.INSTANCE.a();
            Intrinsics.checkNotNull(tVarC, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        j(tVarC);
        return size != size();
    }
}
