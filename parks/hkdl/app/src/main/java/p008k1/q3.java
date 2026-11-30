package p008k1;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u00020\f\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0011"}, d2 = {"Lk1/q3;", "T", "", "Landroidx/compose/runtime/Composer;", "composer", "a", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/Composer;", "V", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class q3<T> {
    public static <T> Composer a(Composer composer) {
        return composer;
    }

    public static final <V> void b(Composer composer, V v6, Function2<? super T, ? super V, Unit> function2) {
        if (composer.C() || !Intrinsics.areEqual(composer.O(), v6)) {
            composer.I(v6);
            composer.e(v6, function2);
        }
    }
}
