package p008k1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: renamed from: k1.q0, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a2\u0010\u000b\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000e\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aF\u0010\u0011\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a@\u0010\u0015\u001a\u00020\u00012\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0013\"\u0004\u0018\u00010\u00052\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aB\u0010\u001b\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aL\u0010\u001d\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aV\u0010\u001f\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aP\u0010!\u001a\u00020\u00012\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0013\"\u0004\u0018\u00010\u00052'\u0010\u001a\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0017¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010'\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(\"\u0014\u0010*\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)¨\u0006+"}, d2 = {"Lkotlin/Function0;", "", "effect", "i", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "", "key1", "Lkotlin/Function1;", "Lk1/n0;", "Lk1/m0;", "Lkotlin/ExtensionFunctionType;", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key2", "b", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "key3", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "", "keys", "d", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function2;", "Lkotlinx/coroutines/p0;", "Lkotlin/coroutines/Continuation;", "block", "g", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "f", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "e", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "h", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Landroidx/compose/runtime/Composer;", "composer", "k", "(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;)Lkotlinx/coroutines/p0;", "Lk1/n0;", "InternalDisposableEffectScope", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,611:1\n1282#2,6:612\n1282#2,6:618\n1282#2,6:624\n1282#2,6:634\n1282#2,6:640\n1282#2,6:646\n1282#2,6:652\n1282#2,6:662\n1282#2,6:668\n85#3,4:630\n85#3,4:658\n*S KotlinDebug\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/EffectsKt\n*L\n155#1:612,6\n192#1:618,6\n230#1:624,6\n266#1:634,6\n344#1:640,6\n363#1:646,6\n387#1:652,6\n410#1:662,6\n609#1:668,6\n266#1:630,4\n410#1:658,4\n*E\n"})
public final class Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n0 f19117a = new n0();

    public static final void a(Object obj, Object obj2, Object obj3, Function1<? super n0, ? extends m0> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1239538271, i6, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:228)");
        }
        boolean zChanged = composer.changed(obj) | composer.changed(obj2) | composer.changed(obj3);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new l0(function1);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void b(Object obj, Object obj2, Function1<? super n0, ? extends m0> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(1429097729, i6, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:190)");
        }
        boolean zChanged = composer.changed(obj) | composer.changed(obj2);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new l0(function1);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void c(Object obj, Function1<? super n0, ? extends m0> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1371986847, i6, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:153)");
        }
        boolean zChanged = composer.changed(obj);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new l0(function1);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void d(Object[] objArr, Function1<? super n0, ? extends m0> function1, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1307627122, i6, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:264)");
        }
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= composer.changed(obj);
        }
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            composer.I(new l0(function1));
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void e(Object obj, Object obj2, Object obj3, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-54093371, i6, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:384)");
        }
        CoroutineContext applyCoroutineContext = composer.getApplyCoroutineContext();
        boolean zChanged = composer.changed(obj) | composer.changed(obj2) | composer.changed(obj3);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new a1(applyCoroutineContext, function2);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void f(Object obj, Object obj2, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(590241125, i6, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        CoroutineContext applyCoroutineContext = composer.getApplyCoroutineContext();
        boolean zChanged = composer.changed(obj) | composer.changed(obj2);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new a1(applyCoroutineContext, function2);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void g(Object obj, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(1179185413, i6, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:341)");
        }
        CoroutineContext applyCoroutineContext = composer.getApplyCoroutineContext();
        boolean zChanged = composer.changed(obj);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = new a1(applyCoroutineContext, function2);
            composer.I(objO);
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void h(Object[] objArr, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-139560008, i6, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:407)");
        }
        CoroutineContext applyCoroutineContext = composer.getApplyCoroutineContext();
        boolean zChanged = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            zChanged |= composer.changed(obj);
        }
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            composer.I(new a1(applyCoroutineContext, function2));
        }
        if (d.P()) {
            d.X();
        }
    }

    public static final void i(kotlin.jvm.functions.Function0<Unit> function0, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1288466761, i6, -1, "androidx.compose.runtime.SideEffect (Effects.kt:51)");
        }
        composer.m(function0);
        if (d.P()) {
            d.X();
        }
    }

    @PublishedApi
    public static final p0 k(CoroutineContext coroutineContext, Composer composer) {
        if (coroutineContext.get(f2.x0) == null) {
            return new z2(composer.getApplyCoroutineContext(), coroutineContext);
        }
        a0 a0VarB = i2.b((f2) null, 1, (Object) null);
        a0VarB.a(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return q0.a(a0VarB);
    }
}
