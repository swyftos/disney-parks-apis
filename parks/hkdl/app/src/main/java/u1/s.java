package u1;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lu1/k;", "b", "(Landroidx/compose/runtime/Composer;I)Lu1/k;", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,129:1\n1282#2,6:130\n1#3:136\n75#4:137\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n58#1:130,6\n59#1:137\n*E\n"})
public final class s {
    public static final k b(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(15454635, i6, -1, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:57)");
        }
        composer.v(1967008021);
        Object[] objArr = new Object[0];
        z<q, ?> zVarA = q.INSTANCE.a();
        Object objO = composer.O();
        if (objO == Composer.INSTANCE.a()) {
            objO = new Function0() { // from class: u1.r
                public final Object invoke() {
                    return s.c();
                }
            };
            composer.I(objO);
        }
        q qVar = (q) h.i(objArr, zVarA, (Function0) objO, composer, 384);
        qVar.s((t) composer.p(w.g()));
        composer.t();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q c() {
        return new q(null, 1, null);
    }
}
