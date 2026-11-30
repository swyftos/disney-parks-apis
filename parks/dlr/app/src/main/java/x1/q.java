package x1;

import androidx.collection.g1;
import androidx.collection.t0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b3;
import p008n1.h0;
import p008n1.v0;
import p008n1.w0;
import p008n1.w3;
import p008n1.x2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0018B1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ1\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0010\u001a\u00020\u000f*\u00020\f2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lx1/q;", "Lx1/k;", "", "", "", "", "", "savedStates", "<init>", "(Ljava/util/Map;)V", "q", "()Ljava/util/Map;", "Lx1/t;", "map", "key", "", "r", "(Lx1/t;Ljava/util/Map;Ljava/lang/Object;)V", "Lkotlin/Function0;", "content", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "e", "(Ljava/lang/Object;)V", "a", "Ljava/util/Map;", "Landroidx/collection/t0;", "b", "Landroidx/collection/t0;", "registries", "Lx1/t;", "getParentSaveableStateRegistry", "()Lx1/t;", "s", "(Lx1/t;)V", "parentSaveableStateRegistry", "Lkotlin/Function1;", "", "d", "Lkotlin/jvm/functions/Function1;", "canBeSaved", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,129:1\n142#2,3:130\n145#2,2:145\n1282#3,6:133\n1282#3,6:139\n357#4,4:147\n329#4,6:151\n339#4,3:158\n342#4,9:162\n361#4:171\n1399#5:157\n1270#5:161\n1#6:172\n66#7,5:173\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n72#1:130,3\n72#1:145,2\n73#1:133,6\n87#1:139,6\n102#1:147,4\n102#1:151,6\n102#1:158,3\n102#1:162,9\n102#1:171\n102#1:157\n102#1:161\n91#1:173,5\n*E\n"})
final class q implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final z<q, ?> f22700f = c0.e(new Function2() { // from class: x1.m
        public final Object invoke(Object obj, Object obj2) {
            return q.j((d0) obj, (q) obj2);
        }
    }, new Function1() { // from class: x1.n
        public final Object invoke(Object obj) {
            return q.k((Map) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<Object, Map<String, List<Object>>> savedStates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, t> registries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private t parentSaveableStateRegistry;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<Object, Boolean> canBeSaved;

    /* JADX INFO: renamed from: x1.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lx1/q$a;", "", "<init>", "()V", "Lx1/z;", "Lx1/q;", "Saver", "Lx1/z;", "a", "()Lx1/z;", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<q, ?> a() {
            return q.f22700f;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"x1/q$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n1#1,69:1\n92#2,4:70\n*E\n"})
    public static final class b implements v0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f22706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f22707c;

        public b(Object obj, y yVar) {
            this.f22706b = obj;
            this.f22707c = yVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            Object objU = q.this.registries.u(this.f22706b);
            y yVar = this.f22707c;
            if (objU == yVar) {
                q qVar = q.this;
                qVar.r(yVar, qVar.savedStates, this.f22706b);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 h(q qVar, Object obj, y yVar, w0 w0Var) {
        if (!qVar.registries.b(obj)) {
            qVar.savedStates.remove(obj);
            qVar.registries.x(obj, yVar);
            return qVar.new b(obj, yVar);
        }
        throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(q qVar, Object obj, Function2 function2, int i6, p008n1.m mVar, int i7) {
        qVar.c(obj, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map j(d0 d0Var, q qVar) {
        return qVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q k(Map map) {
        return new q(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(q qVar, Object obj) {
        t tVar = qVar.parentSaveableStateRegistry;
        if (tVar != null) {
            return tVar.a(obj);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x004c A[LOOP:0: B:5:0x0013->B:15:0x004c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f A[EDGE_INSN: B:22:0x004f->B:16:0x004f BREAK  A[LOOP:0: B:5:0x0013->B:15:0x004c], SYNTHETIC] */
    private final Map<Object, Map<String, List<Object>>> q() {
        Map<Object, Map<String, List<Object>>> map = this.savedStates;
        t0<Object, t> t0Var = this.registries;
        Object[] objArr = t0Var.keys;
        Object[] objArr2 = t0Var.values;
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
                            int i9 = (i6 << 3) + i8;
                            r((t) objArr2[i9], map, objArr[i9]);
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
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(t tVar, Map<Object, Map<String, List<Object>>> map, Object obj) {
        Map<String, List<Object>> mapD = tVar.d();
        if (mapD.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapD);
        }
    }

    @Override // x1.k
    public void c(@NotNull final Object obj, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(533563200);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(obj) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(this) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(533563200, i7, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:70)");
            }
            mVarA.m(207, obj);
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                if (!((Boolean) this.canBeSaved.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objN = new y(w.c(this.savedStates.get(obj), this.canBeSaved));
                mVarA.G(objN);
            }
            final y yVar = (y) objN;
            h0.d(new x2[]{w.g().d(yVar), o9.b.c().d(yVar)}, function2, mVarA, (i7 & 112) | x2.f19849i);
            Unit unit = Unit.INSTANCE;
            boolean zP = mVarA.P(this) | mVarA.P(obj) | mVarA.P(yVar);
            Object objN2 = mVarA.N();
            if (zP || objN2 == companion.a()) {
                objN2 = new Function1() { // from class: x1.o
                    public final Object invoke(Object obj2) {
                        return q.h(this.f22692a, obj, yVar, (w0) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            Function0.c(unit, (Function1) objN2, mVarA, 6);
            mVarA.K();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: x1.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.i(this.f22695a, obj, function2, i6, (p008n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    @Override // x1.k
    public void e(@NotNull Object key) {
        if (this.registries.u(key) == null) {
            this.savedStates.remove(key);
        }
    }

    public final void s(@Nullable t tVar) {
        this.parentSaveableStateRegistry = tVar;
    }

    public q(@NotNull Map<Object, Map<String, List<Object>>> map) {
        this.savedStates = map;
        this.registries = g1.c();
        this.canBeSaved = new Function1() { // from class: x1.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.p(this.f22691a, obj));
            }
        };
    }

    public /* synthetic */ q(Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
