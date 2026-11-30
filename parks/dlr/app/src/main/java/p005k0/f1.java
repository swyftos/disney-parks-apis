package p005k0;

import androidx.collection.i1;
import androidx.collection.u0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.v0;
import p008n1.w;
import p008n1.w0;
import p008n1.w3;
import x1.c0;
import x1.d0;
import x1.k;
import x1.t;
import x1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u000e2\u00020\u00012\u00020\u0002:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B9\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u001c\u0010\f\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0018\u00010\b\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\rJ#\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\u0018\u0010\u0019J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\t2\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0011H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u000bH\u0096\u0001¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%¨\u0006'"}, d2 = {"Lk0/f1;", "Lx1/t;", "Lx1/k;", "wrappedRegistry", "wrappedHolder", "<init>", "(Lx1/t;Lx1/k;)V", "parentRegistry", "", "", "", "", "restoredValues", "(Lx1/t;Ljava/util/Map;Lx1/k;)V", "d", "()Ljava/util/Map;", "key", "Lkotlin/Function0;", "", "content", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "e", "(Ljava/lang/Object;)V", "f", "(Ljava/lang/String;)Ljava/lang/Object;", "valueProvider", "Lx1/t$a;", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lx1/t$a;", "value", "", "a", "(Ljava/lang/Object;)Z", "Lx1/t;", "Lx1/k;", "Landroidx/collection/u0;", "Landroidx/collection/u0;", "previouslyComposedKeys", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,97:1\n231#2,3:98\n200#2,7:101\n211#2,3:109\n214#2,9:113\n234#2:122\n1399#3:108\n1270#3:112\n1282#4,6:123\n66#5,5:129\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n70#1:98,3\n70#1:101,7\n70#1:109,3\n70#1:113,9\n70#1:122\n70#1:108\n70#1:112\n77#1:123,6\n79#1:129,5\n*E\n"})
final class f1 implements t, k {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t wrappedRegistry;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final k wrappedHolder;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u0<Object> previouslyComposedKeys;

    /* JADX INFO: renamed from: k0.f1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\r\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\n0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lk0/f1$a;", "", "<init>", "()V", "Lx1/t;", "parentRegistry", "Lx1/k;", "wrappedHolder", "Lx1/z;", "Lk0/f1;", "", "", "", "c", "(Lx1/t;Lx1/k;)Lx1/z;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n1#2:98\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map d(d0 d0Var, f1 f1Var) {
            Map<String, List<Object>> mapD = f1Var.d();
            if (mapD.isEmpty()) {
                return null;
            }
            return mapD;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f1 e(t tVar, k kVar, Map map) {
            return new f1(tVar, map, kVar);
        }

        @NotNull
        public final z<f1, Map<String, List<Object>>> c(@Nullable final t parentRegistry, @NotNull final k wrappedHolder) {
            return c0.e(new Function2() { // from class: k0.d1
                public final Object invoke(Object obj, Object obj2) {
                    return f1.Companion.d((d0) obj, (f1) obj2);
                }
            }, new Function1() { // from class: k0.e1
                public final Object invoke(Object obj) {
                    return f1.Companion.e(parentRegistry, wrappedHolder, (Map) obj);
                }
            });
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"k0/f1$b", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolder\n*L\n1#1,69:1\n79#2:70\n*E\n"})
    public static final class b implements v0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f17303b;

        public b(Object obj) {
            this.f17303b = obj;
        }

        @Override // p008n1.v0
        public void dispose() {
            f1.this.previouslyComposedKeys.x(this.f17303b);
        }
    }

    public f1(@NotNull t tVar, @NotNull k kVar) {
        this.wrappedRegistry = tVar;
        this.wrappedHolder = kVar;
        this.previouslyComposedKeys = i1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 j(f1 f1Var, Object obj, w0 w0Var) {
        f1Var.previouslyComposedKeys.u(obj);
        return f1Var.new b(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(f1 f1Var, Object obj, Function2 function2, int i6, m mVar, int i7) {
        f1Var.c(obj, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(t tVar, Object obj) {
        if (tVar != null) {
            return tVar.a(obj);
        }
        return true;
    }

    @Override // x1.t
    public boolean a(@NotNull Object value) {
        return this.wrappedRegistry.a(value);
    }

    @Override // x1.t
    @NotNull
    public t.a b(@NotNull String key, @NotNull Function0<? extends Object> valueProvider) {
        return this.wrappedRegistry.b(key, valueProvider);
    }

    @Override // x1.k
    public void c(@NotNull final Object obj, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-858296452);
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
            if (w.P()) {
                w.Y(-858296452, i7, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:74)");
            }
            int i8 = i7 & 14;
            this.wrappedHolder.c(obj, function2, mVarA, i7 & 126);
            boolean zP = mVarA.P(this) | mVarA.P(obj);
            Object objN = mVarA.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: k0.a1
                    public final Object invoke(Object obj2) {
                        return f1.j(this.f17243a, obj, (w0) obj2);
                    }
                };
                mVarA.G(objN);
            }
            p008n1.Function0.c(obj, (Function1) objN, mVarA, i8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k0.b1
                public final Object invoke(Object obj2, Object obj3) {
                    return f1.k(this.f17263a, obj, function2, i6, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // x1.t
    @NotNull
    public Map<String, List<Object>> d() {
        u0<Object> u0Var = this.previouslyComposedKeys;
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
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
                            this.wrappedHolder.e(objArr[(i6 << 3) + i8]);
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
        return this.wrappedRegistry.d();
    }

    @Override // x1.k
    public void e(@NotNull Object key) {
        this.wrappedHolder.e(key);
    }

    @Override // x1.t
    @Nullable
    public Object f(@NotNull String key) {
        return this.wrappedRegistry.f(key);
    }

    public f1(@Nullable final t tVar, @Nullable Map<String, ? extends List<? extends Object>> map, @NotNull k kVar) {
        this(x1.w.c(map, new Function1() { // from class: k0.c1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(f1.l(tVar, obj));
            }
        }), kVar);
    }
}
