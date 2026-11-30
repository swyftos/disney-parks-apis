package u1;

import androidx.collection.g1;
import androidx.collection.t0;
import androidx.compose.runtime.Composer;
import com.baidu.location.LocationConst;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import p008k1.m0;
import p008k1.n0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0018B1\u0012(\b\u0002\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ1\u0010\n\u001a$\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0010\u001a\u00020\u000f*\u00020\f2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R4\u0010\u0007\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00060\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010'¨\u0006)"}, d2 = {"Lu1/q;", "Lu1/k;", "", "", "", "", "", "savedStates", "<init>", "(Ljava/util/Map;)V", "q", "()Ljava/util/Map;", "Lu1/t;", "map", "key", "", "r", "(Lu1/t;Ljava/util/Map;Ljava/lang/Object;)V", "Lkotlin/Function0;", "content", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "d", "(Ljava/lang/Object;)V", "a", "Ljava/util/Map;", "Landroidx/collection/t0;", "b", "Landroidx/collection/t0;", "registries", "c", "Lu1/t;", "getParentSaveableStateRegistry", "()Lu1/t;", "s", "(Lu1/t;)V", "parentSaveableStateRegistry", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "canBeSaved", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,129:1\n142#2,3:130\n145#2,2:145\n1282#3,6:133\n1282#3,6:139\n357#4,4:147\n329#4,6:151\n339#4,3:158\n342#4,9:162\n361#4:171\n1399#5:157\n1270#5:161\n1#6:172\n66#7,5:173\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n72#1:130,3\n72#1:145,2\n73#1:133,6\n87#1:139,6\n102#1:147,4\n102#1:151,6\n102#1:158,3\n102#1:162,9\n102#1:171\n102#1:157\n102#1:161\n91#1:173,5\n*E\n"})
final class q implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final z<q, ?> f22066f = c0.e(new Function2() { // from class: u1.m
        public final Object invoke(Object obj, Object obj2) {
            return q.j((d0) obj, (q) obj2);
        }
    }, new Function1() { // from class: u1.n
        public final Object invoke(Object obj) {
            return q.k((Map) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<Object, Map<String, List<Object>>> savedStates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final t0<Object, t> registries;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private t parentSaveableStateRegistry;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Function1<Object, Boolean> canBeSaved;

    /* JADX INFO: renamed from: u1.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lu1/q$a;", "", "<init>", "()V", "Lu1/z;", "Lu1/q;", "Saver", "Lu1/z;", "a", "()Lu1/z;", "runtime-saveable"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z<q, ?> a() {
            return q.f22066f;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"u1/q$b", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderImpl\n*L\n1#1,69:1\n92#2,4:70\n*E\n"})
    public static final class b implements m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f22072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ y f22073c;

        public b(Object obj, y yVar) {
            this.f22072b = obj;
            this.f22073c = yVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            Object objU = q.this.registries.u(this.f22072b);
            y yVar = this.f22073c;
            if (objU == yVar) {
                q qVar = q.this;
                qVar.r(yVar, qVar.savedStates, this.f22072b);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public q() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 h(q qVar, Object obj, y yVar, n0 n0Var) {
        if (!qVar.registries.b(obj)) {
            qVar.savedStates.remove(obj);
            qVar.registries.x(obj, yVar);
            return qVar.new b(obj, yVar);
        }
        throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(q qVar, Object obj, Function2 function2, int i6, Composer composer, int i7) {
        qVar.e(obj, function2, composer, k2.a(i6 | 1));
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
        Map<String, List<Object>> mapC = tVar.c();
        if (mapC.isEmpty()) {
            map.remove(obj);
        } else {
            map.put(obj, mapC);
        }
    }

    @Override // u1.k
    public void d(Object key) {
        if (this.registries.u(key) == null) {
            this.savedStates.remove(key);
        }
    }

    @Override // u1.k
    public void e(final Object obj, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(533563200);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(obj) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(this) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(533563200, i7, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:70)");
            }
            composerD.q(207, obj);
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                if (!((Boolean) this.canBeSaved.invoke(obj)).booleanValue()) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objO = new y(w.c(this.savedStates.get(obj), this.canBeSaved));
                composerD.I(objO);
            }
            final y yVar = (y) objO;
            p008k1.b0.d(new h2[]{w.g().d(yVar), h9.b.c().d(yVar)}, function2, composerD, (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | h2.f19058i);
            Unit unit = Unit.INSTANCE;
            boolean zR = composerD.R(this) | composerD.R(obj) | composerD.R(yVar);
            Object objO2 = composerD.O();
            if (zR || objO2 == companion.a()) {
                objO2 = new Function1() { // from class: u1.o
                    public final Object invoke(Object obj2) {
                        return q.h(this.f22058a, obj, yVar, (n0) obj2);
                    }
                };
                composerD.I(objO2);
            }
            Function0.c(unit, (Function1) objO2, composerD, 6);
            composerD.M();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: u1.p
                public final Object invoke(Object obj2, Object obj3) {
                    return q.i(this.f22061a, obj, function2, i6, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final void s(t tVar) {
        this.parentSaveableStateRegistry = tVar;
    }

    public q(Map<Object, Map<String, List<Object>>> map) {
        this.savedStates = map;
        this.registries = g1.c();
        this.canBeSaved = new Function1() { // from class: u1.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.p(this.f22057a, obj));
            }
        };
    }

    public /* synthetic */ q(Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
