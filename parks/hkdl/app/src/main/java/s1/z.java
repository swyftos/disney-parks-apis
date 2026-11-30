package s1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p008k1.a2;
import p008k1.r3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00162\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005:\u0002\u0017\u000eB3\u0012\"\u0010\u0007\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Ls1/z;", "Lp1/d;", "Lk1/x;", "", "Lk1/r3;", "Lk1/a2;", "Lp1/t;", "node", "", "size", "<init>", "(Lp1/t;I)V", "T", "key", "b", "(Lk1/x;)Ljava/lang/Object;", "value", "e", "(Lk1/x;Lk1/r3;)Lk1/a2;", "Ls1/z$a;", "n", "()Ls1/z$a;", "f", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends p1.d<p008k1.x<Object>, r3<Object>> implements a2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21805g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final z f21806h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Ls1/z$a;", "Lp1/f;", "Lk1/x;", "", "Lk1/r3;", "Lk1/a2$a;", "Ls1/z;", "map", "<init>", "(Ls1/z;)V", "l", "()Ls1/z;", "g", "Ls1/z;", "getMap$runtime", "setMap$runtime", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends p1.f<p008k1.x<Object>, r3<Object>> implements a2.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private z map;

        public a(z zVar) {
            super(zVar);
            this.map = zVar;
        }

        @Override // p1.f, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof p008k1.x) {
                return m((p008k1.x) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof r3) {
                return n((r3) obj);
            }
            return false;
        }

        @Override // p1.f, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof p008k1.x) {
                return o((p008k1.x) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof p008k1.x) ? obj2 : p((p008k1.x) obj, (r3) obj2);
        }

        @Override // k1.a2.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public z build() {
            z zVar;
            if (d() == this.map.i()) {
                zVar = this.map;
            } else {
                j(new r1.e());
                zVar = new z(d(), size());
            }
            this.map = zVar;
            return zVar;
        }

        public /* bridge */ boolean m(p008k1.x<Object> xVar) {
            return super.containsKey(xVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ boolean n(r3<Object> r3Var) {
            return super/*java.util.AbstractMap*/.containsValue(r3Var);
        }

        public /* bridge */ r3<Object> o(p008k1.x<Object> xVar) {
            return (r3) super.get(xVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ r3<Object> p(p008k1.x<Object> xVar, r3<Object> r3Var) {
            return (r3) super/*java.util.AbstractMap*/.getOrDefault(xVar, r3Var);
        }

        public /* bridge */ r3<Object> q(p008k1.x<Object> xVar) {
            return (r3) super.remove(xVar);
        }

        @Override // p1.f, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof p008k1.x) {
                return q((p008k1.x) obj);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: s1.z$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Ls1/z$b;", "", "<init>", "()V", "Ls1/z;", "Empty", "Ls1/z;", "a", "()Ls1/z;", "getEmpty$annotations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z a() {
            return z.f21806h;
        }

        private Companion() {
        }
    }

    static {
        p1.t tVarA = p1.t.INSTANCE.a();
        Intrinsics.checkNotNull(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f21806h = new z(tVarA, 0);
    }

    public z(p1.t<p008k1.x<Object>, r3<Object>> tVar, int i6) {
        super(tVar, i6);
    }

    @Override // p008k1.c0
    public <T> T b(p008k1.x<T> key) {
        return (T) p008k1.d0.b(this, key);
    }

    @Override // p1.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof p008k1.x) {
            return o((p008k1.x) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof r3) {
            return p((r3) obj);
        }
        return false;
    }

    @Override // p008k1.a2
    public a2 e(p008k1.x<Object> key, r3<Object> value) {
        p1.t.b<p008k1.x<Object>, r3<Object>> bVarP = i().P(key.hashCode(), key, value, 0);
        return bVarP == null ? this : new z(bVarP.a(), size() + bVarP.getSizeDelta());
    }

    @Override // p1.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof p008k1.x) {
            return q((p008k1.x) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof p008k1.x) ? obj2 : r((p008k1.x) obj, (r3) obj2);
    }

    @Override // p008k1.a2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean o(p008k1.x<Object> xVar) {
        return super.containsKey(xVar);
    }

    public /* bridge */ boolean p(r3<Object> r3Var) {
        return super.containsValue(r3Var);
    }

    public /* bridge */ r3<Object> q(p008k1.x<Object> xVar) {
        return (r3) super.get(xVar);
    }

    public /* bridge */ r3<Object> r(p008k1.x<Object> xVar, r3<Object> r3Var) {
        return (r3) super.getOrDefault(xVar, r3Var);
    }
}
