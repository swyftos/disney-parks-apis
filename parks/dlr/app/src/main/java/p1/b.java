package p1;

import androidx.collection.a1;
import androidx.collection.b1;
import androidx.collection.q0;
import androidx.collection.t0;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u0004\u0018\u00018\u00012\u0006\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010!\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002!\u0010 \u001a\u001d\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u000f0\u001d¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006-"}, d2 = {"Lp1/b;", "", "K", "V", "Landroidx/collection/t0;", "map", "d", "(Landroidx/collection/t0;)Landroidx/collection/t0;", "key", "value", "", "a", "(Landroidx/collection/t0;Ljava/lang/Object;Ljava/lang/Object;)V", "c", "(Landroidx/collection/t0;)V", "", "f", "(Landroidx/collection/t0;Ljava/lang/Object;)Z", "Landroidx/collection/a1;", "h", "(Landroidx/collection/t0;Ljava/lang/Object;)Landroidx/collection/a1;", "j", "(Landroidx/collection/t0;)Z", "k", "m", "(Landroidx/collection/t0;Ljava/lang/Object;)Ljava/lang/Object;", "l", "q", "(Landroidx/collection/t0;)Landroidx/collection/a1;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "condition", "n", "(Landroidx/collection/t0;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/collection/t0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nMultiValueMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n+ 8 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,141:1\n694#2,5:142\n701#2,8:151\n4802#3,4:147\n1516#4:159\n372#5,3:160\n329#5,6:163\n339#5,3:170\n342#5,9:174\n375#5:183\n1399#6:169\n1270#6:173\n287#7,6:184\n84#7:194\n943#8,4:190\n947#8,8:195\n*S KotlinDebug\n*F\n+ 1 MultiValueMap.kt\nandroidx/compose/runtime/collection/MultiValueMap\n*L\n44#1:142,5\n44#1:151,8\n45#1:147,4\n107#1:159\n108#1:160,3\n108#1:163,6\n108#1:170,3\n108#1:174,9\n108#1:183\n108#1:169\n108#1:173\n121#1:184,6\n132#1:194\n132#1:190,4\n132#1:195,8\n*E\n"})
public final class b<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, Object> map;

    private /* synthetic */ b(t0 t0Var) {
        this.map = t0Var;
    }

    public static final void a(t0<Object, Object> t0Var, @NotNull K k6, @NotNull V v5) {
        int iN = t0Var.n(k6);
        boolean z5 = iN < 0;
        Object obj = z5 ? null : t0Var.values[iN];
        TypeIntrinsics.isMutableList(obj);
        if (obj != null) {
            if (obj instanceof q0) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<kotlin.Any>");
                q0 q0Var = (q0) obj;
                q0Var.n(v5);
                v5 = (V) q0Var;
            } else {
                v5 = (V) b1.h(obj, v5);
            }
        }
        if (!z5) {
            t0Var.values[iN] = v5;
            return;
        }
        int i6 = ~iN;
        t0Var.keys[i6] = k6;
        t0Var.values[i6] = v5;
    }

    public static final /* synthetic */ b b(t0 t0Var) {
        return new b(t0Var);
    }

    public static final void c(t0<Object, Object> t0Var) {
        t0Var.k();
    }

    @NotNull
    public static <K, V> t0<Object, Object> d(@NotNull t0<Object, Object> t0Var) {
        return t0Var;
    }

    public static /* synthetic */ t0 e(t0 t0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            t0Var = new t0(0, 1, null);
        }
        return d(t0Var);
    }

    public static final boolean f(t0<Object, Object> t0Var, @NotNull K k6) {
        return t0Var.b(k6);
    }

    public static boolean g(t0<Object, Object> t0Var, Object obj) {
        return (obj instanceof b) && Intrinsics.areEqual(t0Var, ((b) obj).getMap());
    }

    @NotNull
    public static final a1<V> h(t0<Object, Object> t0Var, @NotNull K k6) {
        Object objE = t0Var.e(k6);
        if (objE == null) {
            return b1.f();
        }
        return objE instanceof q0 ? (a1) objE : b1.i(objE);
    }

    public static int i(t0<Object, Object> t0Var) {
        return t0Var.hashCode();
    }

    public static final boolean j(t0<Object, Object> t0Var) {
        return t0Var.h();
    }

    public static final boolean k(t0<Object, Object> t0Var) {
        return t0Var.i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final V l(t0<Object, Object> t0Var, @NotNull K k6) {
        V v5 = (V) t0Var.e(k6);
        if (v5 == 0) {
            return null;
        }
        if (!(v5 instanceof q0)) {
            t0Var.u(k6);
            return v5;
        }
        q0 q0Var = (q0) v5;
        V v6 = (V) q0Var.B(0);
        if (q0Var.g()) {
            t0Var.u(k6);
        }
        if (q0Var.get_size() == 1) {
            t0Var.x(k6, q0Var.c());
        }
        return v6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final V m(t0<Object, Object> t0Var, @NotNull K k6) {
        V v5 = (V) t0Var.e(k6);
        if (v5 == 0) {
            return null;
        }
        if (!(v5 instanceof q0)) {
            t0Var.u(k6);
            return v5;
        }
        q0 q0Var = (q0) v5;
        V v6 = (V) a.b(q0Var);
        Intrinsics.checkNotNull(v6, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
        if (q0Var.g()) {
            t0Var.u(k6);
        }
        if (q0Var.get_size() == 1) {
            t0Var.x(k6, q0Var.c());
        }
        return v6;
    }

    public static final void n(t0<Object, Object> t0Var, @NotNull K k6, @NotNull Function1<? super V, Boolean> function1) {
        Object objE = t0Var.e(k6);
        if (objE != null) {
            if (!(objE instanceof q0)) {
                if (((Boolean) function1.invoke(objE)).booleanValue()) {
                    t0Var.u(k6);
                    return;
                }
                return;
            }
            q0 q0Var = (q0) objE;
            int i6 = q0Var._size;
            Object[] objArr = q0Var.content;
            int i7 = 0;
            IntRange intRangeUntil = RangesKt.until(0, i6);
            int first = intRangeUntil.getFirst();
            int last = intRangeUntil.getLast();
            if (first <= last) {
                while (true) {
                    objArr[first - i7] = objArr[first];
                    if (((Boolean) function1.invoke(objArr[first])).booleanValue()) {
                        i7++;
                    }
                    if (first == last) {
                        break;
                    } else {
                        first++;
                    }
                }
            }
            ArraysKt.fill(objArr, (Object) null, i6 - i7, i6);
            q0Var._size -= i7;
            if (q0Var.g()) {
                t0Var.u(k6);
            }
            if (q0Var.get_size() == 0) {
                t0Var.x(k6, q0Var.c());
            }
        }
    }

    public static String o(t0<Object, Object> t0Var) {
        return "MultiValueMap(map=" + t0Var + ')';
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[LOOP:0: B:9:0x001d->B:22:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[EDGE_INSN: B:25:0x0069->B:23:0x0069 BREAK  A[LOOP:0: B:9:0x001d->B:22:0x0066], SYNTHETIC] */
    @NotNull
    public static final a1<V> q(t0<Object, Object> t0Var) {
        if (t0Var.h()) {
            return b1.f();
        }
        q0 q0Var = new q0(0, 1, null);
        Object[] objArr = t0Var.values;
        long[] jArr = t0Var.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j6 = jArr[i6];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i6 != length) {
                        break;
                        break;
                    }
                    i6++;
                } else {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j6) < 128) {
                            Object obj = objArr[(i6 << 3) + i8];
                            if (obj instanceof q0) {
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                q0Var.p((q0) obj);
                            } else {
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                q0Var.n(obj);
                            }
                        }
                        j6 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                    if (i6 != length) {
                        break;
                    }
                    i6++;
                }
            }
        }
        return q0Var;
    }

    public boolean equals(Object other) {
        return g(this.map, other);
    }

    public int hashCode() {
        return i(this.map);
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final /* synthetic */ t0 getMap() {
        return this.map;
    }

    public String toString() {
        return o(this.map);
    }
}
