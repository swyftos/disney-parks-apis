package w1;

import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.Function0;
import p008n1.b2;
import p008n1.m;
import p008n1.q4;
import p008n1.v0;
import p008n1.v4;
import p008n1.w;
import p008n1.w0;
import w5.s;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0005\"\b\b\u0001\u0010\u0000*\u00028\u0000*\b\u0012\u0004\u0012\u00028\u00010\u00012\u0006\u0010\u0006\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"T", "Landroidx/lifecycle/m0;", "Ln1/v4;", "d", "(Landroidx/lifecycle/m0;Ln1/m;I)Ln1/v4;", "R", "initial", "c", "(Landroidx/lifecycle/m0;Ljava/lang/Object;Ln1/m;I)Ln1/v4;", "runtime-livedata_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLiveDataAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,70:1\n75#2:71\n1282#3,6:72\n1282#3,6:78\n66#4,5:84\n*S KotlinDebug\n*F\n+ 1 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n58#1:71\n59#1:72,6\n63#1:78,6\n66#1:84,5\n*E\n"})
public final class c {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"w1/c$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 LiveDataAdapter.kt\nandroidx/compose/runtime/livedata/LiveDataAdapterKt\n*L\n1#1,69:1\n66#2:70\n*E\n"})
    public static final class a implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m0 f22631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f22632b;

        public a(m0 m0Var, s0 s0Var) {
            this.f22631a = m0Var;
            this.f22632b = s0Var;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f22631a.removeObserver(this.f22632b);
        }
    }

    @NotNull
    public static final <R, T extends R> v4<R> c(@NotNull final m0<T> m0Var, R r6, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(411178300, i6, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:56)");
        }
        final e0 e0Var = (e0) mVar.l(s.c());
        Object objN = mVar.N();
        m.Companion companion = m.INSTANCE;
        if (objN == companion.a()) {
            if (m0Var.isInitialized()) {
                r6 = (R) m0Var.getValue();
            }
            objN = q4.d(r6, null, 2, null);
            mVar.G(objN);
        }
        final b2 b2Var = (b2) objN;
        boolean zP = mVar.P(m0Var) | mVar.P(e0Var);
        Object objN2 = mVar.N();
        if (zP || objN2 == companion.a()) {
            objN2 = new Function1() { // from class: w1.a
                public final Object invoke(Object obj) {
                    return c.e(m0Var, e0Var, b2Var, (w0) obj);
                }
            };
            mVar.G(objN2);
        }
        Function0.b(m0Var, e0Var, (Function1) objN2, mVar, i6 & 14);
        if (w.P()) {
            w.X();
        }
        return b2Var;
    }

    @NotNull
    public static final <T> v4<T> d(@NotNull m0<T> m0Var, @Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-2027206144, i6, -1, "androidx.compose.runtime.livedata.observeAsState (LiveDataAdapter.kt:39)");
        }
        v4<T> v4VarC = c(m0Var, m0Var.getValue(), mVar, i6 & 14);
        if (w.P()) {
            w.X();
        }
        return v4VarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 e(m0 m0Var, e0 e0Var, final b2 b2Var, w0 w0Var) {
        s0 s0Var = new s0() { // from class: w1.b
            public final void onChanged(Object obj) {
                c.f(b2Var, obj);
            }
        };
        m0Var.observe(e0Var, s0Var);
        return new a(m0Var, s0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(b2 b2Var, Object obj) {
        b2Var.setValue(obj);
    }
}
