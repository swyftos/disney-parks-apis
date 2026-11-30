package p005k0;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.h0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import v1.v;
import x1.h;
import x1.k;
import x1.s;
import x1.t;
import x1.z;

/* JADX INFO: renamed from: k0.i1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/Function1;", "Lx1/k;", "", "content", "c", "(Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,97:1\n75#2:98\n1282#3,6:99\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n*L\n41#1:98\n47#1:99,6\n*E\n"})
public final class Function1 {

    /* JADX INFO: renamed from: k0.i1$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<k, m, Integer, Unit> f17318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f1 f17319b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super k, ? super m, ? super Integer, Unit> function3, f1 f1Var) {
            this.f17318a = function3;
            this.f17319b = f1Var;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-412824043, i6, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            this.f17318a.invoke(this.f17319b, mVar, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void c(@NotNull final Function3<? super k, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6) {
        int i7;
        m mVarA = mVar.A(-709502251);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.P(function3) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(-709502251, i7, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:39)");
            }
            final t tVar = (t) mVarA.l(x1.w.g());
            final k kVarB = s.b(mVarA, 0);
            Object[] objArr = {tVar};
            z<f1, Map<String, List<Object>>> zVarC = f1.INSTANCE.c(tVar, kVarB);
            boolean zP = mVarA.P(tVar) | mVarA.P(kVarB);
            Object objN = mVarA.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new Function0() { // from class: k0.g1
                    public final Object invoke() {
                        return Function1.d(tVar, kVarB);
                    }
                };
                mVarA.G(objN);
            }
            f1 f1Var = (f1) h.i(objArr, zVarC, (Function0) objN, mVarA, 0);
            h0.c(x1.w.g().d(f1Var), v.e(-412824043, true, new a(function3, f1Var), mVarA, 54), mVarA, x2.f19849i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: k0.h1
                public final Object invoke(Object obj, Object obj2) {
                    return Function1.e(function3, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f1 d(t tVar, k kVar) {
        return new f1(tVar, MapsKt.emptyMap(), kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Function3 function3, int i6, m mVar, int i7) {
        c(function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
