package t1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import androidx.p001lifecycle.e0;
import androidx.p001lifecycle.s0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.Function0;
import p008k1.m0;
import p008k1.n0;
import p008k1.n3;
import p008k1.o1;
import q5.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0001*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"R", "T", "Landroidx/lifecycle/m0;", "initial", "Lk1/n3;", "c", "(Landroidx/lifecycle/m0;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "runtime-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLiveDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,70:1\n75#2:71\n1282#3,6:72\n1282#3,6:78\n66#4,5:84\n*S KotlinDebug\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n58#1:71\n59#1:72,6\n63#1:78,6\n66#1:84,5\n*E\n"})
public final class c {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"t1/c$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n1#1,69:1\n66#2:70\n*E\n"})
    public static final class a implements m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.p001lifecycle.m0 f21964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f21965b;

        public a(androidx.p001lifecycle.m0 m0Var, s0 s0Var) {
            this.f21964a = m0Var;
            this.f21965b = s0Var;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f21964a.removeObserver(this.f21965b);
        }
    }

    public static final <R, T extends R> n3<R> c(final androidx.p001lifecycle.m0<T> m0Var, R r6, Composer composer, int i6) {
        if (d.P()) {
            d.Y(411178300, i6, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:56)");
        }
        final e0 e0Var = (e0) composer.p(p.c());
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            if (m0Var.isInitialized()) {
                r6 = m0Var.getValue();
            }
            objO = k0.d(r6, null, 2, null);
            composer.I(objO);
        }
        final o1 o1Var = (o1) objO;
        boolean zR = composer.R(m0Var) | composer.R(e0Var);
        Object objO2 = composer.O();
        if (zR || objO2 == companion.a()) {
            objO2 = new Function1() { // from class: t1.a
                public final Object invoke(Object obj) {
                    return c.d(m0Var, e0Var, o1Var, (n0) obj);
                }
            };
            composer.I(objO2);
        }
        Function0.b(m0Var, e0Var, (Function1) objO2, composer, i6 & 14);
        if (d.P()) {
            d.X();
        }
        return o1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 d(androidx.p001lifecycle.m0 m0Var, e0 e0Var, final o1 o1Var, n0 n0Var) {
        s0 s0Var = new s0() { // from class: t1.b
            @Override // androidx.p001lifecycle.s0
            public final void onChanged(Object obj) {
                c.e(o1Var, obj);
            }
        };
        m0Var.observe(e0Var, s0Var);
        return new a(m0Var, s0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(o1 o1Var, Object obj) {
        o1Var.setValue(obj);
    }
}
