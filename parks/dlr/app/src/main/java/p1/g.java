package p1;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.collection.u0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0081@\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00102\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0088\u0001\u0005\u0092\u0001\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006\u001d"}, d2 = {"Lp1/g;", "", "Key", "Scope", "Landroidx/collection/t0;", "map", "c", "(Landroidx/collection/t0;)Landroidx/collection/t0;", "key", "scope", "", "a", "(Landroidx/collection/t0;Ljava/lang/Object;Ljava/lang/Object;)V", "value", "i", "element", "", "e", "(Landroidx/collection/t0;Ljava/lang/Object;)Z", "b", "(Landroidx/collection/t0;)V", "g", "(Landroidx/collection/t0;Ljava/lang/Object;Ljava/lang/Object;)Z", "h", "(Landroidx/collection/t0;Ljava/lang/Object;)V", "", "f", "(Landroidx/collection/t0;)I", "size", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nScopeMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n*L\n1#1,193:1\n67#1,6:234\n75#1,4:265\n694#2,15:194\n842#2:269\n844#2:283\n845#2,3:311\n848#2:320\n842#2:321\n844#2:335\n845#2,3:363\n848#2:372\n842#2:373\n844#2,4:387\n848#2:397\n231#3,3:209\n200#3,7:212\n211#3,3:220\n214#3,9:224\n234#3:233\n231#3,3:240\n200#3,7:243\n211#3,3:251\n214#3,9:255\n234#3:264\n200#3,7:286\n211#3,3:294\n214#3,2:298\n217#3,6:304\n200#3,7:338\n211#3,3:346\n214#3,2:350\n217#3,6:356\n1399#4:219\n1270#4:223\n1399#4:250\n1270#4:254\n1399#4:276\n1270#4:280\n1399#4:293\n1270#4:297\n1399#4:328\n1270#4:332\n1399#4:345\n1270#4:349\n1399#4:380\n1270#4:384\n1399#4:408\n1270#4:412\n329#5,6:270\n339#5,3:277\n342#5,2:281\n345#5,6:314\n329#5,6:322\n339#5,3:329\n342#5,2:333\n345#5,6:366\n329#5,6:374\n339#5,3:381\n342#5,2:385\n345#5,6:391\n357#5,4:398\n329#5,6:402\n339#5,3:409\n342#5,9:413\n361#5:422\n809#6,2:284\n812#6,4:300\n816#6:310\n809#6,2:336\n812#6,4:352\n816#6:362\n*S KotlinDebug\n*F\n+ 1 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n*L\n81#1:234,6\n81#1:265,4\n36#1:194,15\n123#1:269\n123#1:283\n123#1:311,3\n123#1:320\n139#1:321\n139#1:335\n139#1:363,3\n139#1:372\n159#1:373\n159#1:387,4\n159#1:397\n72#1:209,3\n72#1:212,7\n72#1:220,3\n72#1:224,9\n72#1:233\n81#1:240,3\n81#1:243,7\n81#1:251,3\n81#1:255,9\n81#1:264\n127#1:286,7\n127#1:294,3\n127#1:298,2\n127#1:304,6\n144#1:338,7\n144#1:346,3\n144#1:350,2\n144#1:356,6\n72#1:219\n72#1:223\n81#1:250\n81#1:254\n123#1:276\n123#1:280\n127#1:293\n127#1:297\n139#1:328\n139#1:332\n144#1:345\n144#1:349\n159#1:380\n159#1:384\n179#1:408\n179#1:412\n123#1:270,6\n123#1:277,3\n123#1:281,2\n123#1:314,6\n139#1:322,6\n139#1:329,3\n139#1:333,2\n139#1:366,6\n159#1:374,6\n159#1:381,3\n159#1:385,2\n159#1:391,6\n179#1:398,4\n179#1:402,6\n179#1:409,3\n179#1:413,9\n179#1:422\n127#1:284,2\n127#1:300,4\n127#1:310\n144#1:336,2\n144#1:352,4\n144#1:362\n*E\n"})
public final class g<Key, Scope> {
    public static final void a(t0<Object, Object> t0Var, @NotNull Key key, @NotNull Scope scope) {
        int iN = t0Var.n(key);
        int i6 = 0;
        int i7 = 1;
        boolean z5 = iN < 0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object obj = z5 ? null : t0Var.values[iN];
        if (obj != null) {
            if (obj instanceof u0) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                ((u0) obj).h(scope);
            } else if (obj != scope) {
                u0 u0Var = new u0(i6, i7, defaultConstructorMarker);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                u0Var.h(obj);
                u0Var.h(scope);
                scope = (Scope) u0Var;
            }
            scope = (Scope) obj;
        }
        if (!z5) {
            t0Var.values[iN] = scope;
            return;
        }
        int i8 = ~iN;
        t0Var.keys[i8] = key;
        t0Var.values[i8] = scope;
    }

    public static final void b(t0<Object, Object> t0Var) {
        t0Var.k();
    }

    @NotNull
    public static <Key, Scope> t0<Object, Object> c(@NotNull t0<Object, Object> t0Var) {
        return t0Var;
    }

    public static /* synthetic */ t0 d(t0 t0Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            t0Var = g1.c();
        }
        return c(t0Var);
    }

    public static final boolean e(t0<Object, Object> t0Var, @NotNull Key key) {
        return t0Var.c(key);
    }

    public static final int f(t0<Object, Object> t0Var) {
        return t0Var.get_size();
    }

    public static final boolean g(t0<Object, Object> t0Var, @NotNull Key key, @NotNull Scope scope) {
        Object objE = t0Var.e(key);
        if (objE == null) {
            return false;
        }
        if (!(objE instanceof u0)) {
            if (!Intrinsics.areEqual(objE, scope)) {
                return false;
            }
            t0Var.u(key);
            return true;
        }
        u0 u0Var = (u0) objE;
        boolean zY = u0Var.y(scope);
        if (zY && u0Var.d()) {
            t0Var.u(key);
        }
        return zY;
    }

    public static final void h(t0<Object, Object> t0Var, @NotNull Scope scope) {
        boolean zD;
        long[] jArr = t0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        int i9 = (i6 << 3) + i8;
                        Object obj = t0Var.keys[i9];
                        Object obj2 = t0Var.values[i9];
                        if (obj2 instanceof u0) {
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                            u0 u0Var = (u0) obj2;
                            u0Var.y(scope);
                            zD = u0Var.d();
                        } else {
                            zD = obj2 == scope;
                        }
                        if (zD) {
                            t0Var.v(i9);
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length) {
                return;
            } else {
                i6++;
            }
        }
    }

    public static final void i(t0<Object, Object> t0Var, @NotNull Key key, @NotNull Scope scope) {
        t0Var.x(key, scope);
    }
}
