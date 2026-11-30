package x1;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lx1/k;", "b", "(Ln1/m;I)Lx1/k;", "runtime-saveable"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,129:1\n1282#2,6:130\n1#3:136\n75#4:137\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n58#1:130,6\n59#1:137\n*E\n"})
public final class s {
    @NotNull
    public static final k b(@Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(15454635, i6, -1, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:57)");
        }
        mVar.s(1967008021);
        Object[] objArr = new Object[0];
        z<q, ?> zVarA = q.INSTANCE.a();
        Object objN = mVar.N();
        if (objN == p008n1.m.INSTANCE.a()) {
            objN = new Function0() { // from class: x1.r
                public final Object invoke() {
                    return s.c();
                }
            };
            mVar.G(objN);
        }
        q qVar = (q) h.i(objArr, zVarA, (Function0) objN, mVar, 384);
        qVar.s((t) mVar.l(w.g()));
        mVar.q();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q c() {
        return new q(null, 1, null);
    }
}
