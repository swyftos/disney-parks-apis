package v1;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p008n1.a5;
import p008n1.p2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00112\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005:\u0002\u0016\u000eB3\u0012\"\u0010\u0007\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\u00052\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lv1/z;", "Ls1/d;", "Ln1/d0;", "", "Ln1/a5;", "Ln1/p2;", "Ls1/t;", "node", "", "size", "<init>", "(Ls1/t;I)V", "T", "key", "b", "(Ln1/d0;)Ljava/lang/Object;", "value", "f", "(Ln1/d0;Ln1/a5;)Ln1/p2;", "Lv1/z$a;", "n", "()Lv1/z$a;", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z extends s1.d<p008n1.d0<Object>, a5<Object>> implements p2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f22547g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final z f22548h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0007\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lv1/z$a;", "Ls1/f;", "Ln1/d0;", "", "Ln1/a5;", "Ln1/p2$a;", "Lv1/z;", "map", "<init>", "(Lv1/z;)V", "l", "()Lv1/z;", "g", "Lv1/z;", "getMap$runtime", "setMap$runtime", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends s1.f<p008n1.d0<Object>, a5<Object>> implements p2.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private z map;

        public a(@NotNull z zVar) {
            super(zVar);
            this.map = zVar;
        }

        @Override // s1.f, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof p008n1.d0) {
                return m((p008n1.d0) obj);
            }
            return false;
        }

        @Override // java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof a5) {
                return n((a5) obj);
            }
            return false;
        }

        @Override // s1.f, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof p008n1.d0) {
                return o((p008n1.d0) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof p008n1.d0) ? obj2 : p((p008n1.d0) obj, (a5) obj2);
        }

        @Override // n1.p2.a
        @NotNull
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public z build() {
            z zVar;
            if (d() == this.map.i()) {
                zVar = this.map;
            } else {
                j(new u1.e());
                zVar = new z(d(), size());
            }
            this.map = zVar;
            return zVar;
        }

        public /* bridge */ boolean m(p008n1.d0<Object> d0Var) {
            return super.containsKey(d0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ boolean n(a5<Object> a5Var) {
            return super/*java.util.AbstractMap*/.containsValue(a5Var);
        }

        public /* bridge */ a5<Object> o(p008n1.d0<Object> d0Var) {
            return (a5) super.get(d0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* bridge */ a5<Object> p(p008n1.d0<Object> d0Var, a5<Object> a5Var) {
            return (a5) super/*java.util.AbstractMap*/.getOrDefault(d0Var, a5Var);
        }

        public /* bridge */ a5<Object> q(p008n1.d0<Object> d0Var) {
            return (a5) super.remove(d0Var);
        }

        @Override // s1.f, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof p008n1.d0) {
                return q((p008n1.d0) obj);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: v1.z$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lv1/z$b;", "", "<init>", "()V", "Lv1/z;", "Empty", "Lv1/z;", "a", "()Lv1/z;", "getEmpty$annotations", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z a() {
            return z.f22548h;
        }

        private Companion() {
        }
    }

    static {
        s1.t tVarA = s1.t.INSTANCE.a();
        Intrinsics.checkNotNull(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f22548h = new z(tVarA, 0);
    }

    public z(@NotNull s1.t<p008n1.d0<Object>, a5<Object>> tVar, int i6) {
        super(tVar, i6);
    }

    @Override // p008n1.i0
    public <T> T b(@NotNull p008n1.d0<T> key) {
        return (T) p008n1.j0.b(this, key);
    }

    @Override // s1.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof p008n1.d0) {
            return o((p008n1.d0) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a5) {
            return p((a5) obj);
        }
        return false;
    }

    @Override // p008n1.p2
    @NotNull
    public p2 f(@NotNull p008n1.d0<Object> key, @NotNull a5<Object> value) {
        s1.t.b<p008n1.d0<Object>, a5<Object>> bVarP = i().P(key.hashCode(), key, value, 0);
        return bVarP == null ? this : new z(bVarP.a(), size() + bVarP.getSizeDelta());
    }

    @Override // s1.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof p008n1.d0) {
            return q((p008n1.d0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof p008n1.d0) ? obj2 : r((p008n1.d0) obj, (a5) obj2);
    }

    @Override // p008n1.p2
    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean o(p008n1.d0<Object> d0Var) {
        return super.containsKey(d0Var);
    }

    public /* bridge */ boolean p(a5<Object> a5Var) {
        return super.containsValue(a5Var);
    }

    public /* bridge */ a5<Object> q(p008n1.d0<Object> d0Var) {
        return (a5) super.get(d0Var);
    }

    public /* bridge */ a5<Object> r(p008n1.d0<Object> d0Var, a5<Object> a5Var) {
        return (a5) super.getOrDefault(d0Var, a5Var);
    }
}
