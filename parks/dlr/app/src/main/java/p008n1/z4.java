package p008n1;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u00020\f\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0011"}, d2 = {"Ln1/z4;", "T", "", "Ln1/m;", "composer", "a", "(Ln1/m;)Ln1/m;", "V", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Ln1/m;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class z4<T> {
    @NotNull
    public static <T> m a(@NotNull m mVar) {
        return mVar;
    }

    public static final <V> void b(m mVar, V v5, @NotNull Function2<? super T, ? super V, Unit> function2) {
        if (mVar.z() || !Intrinsics.areEqual(mVar.N(), v5)) {
            mVar.G(v5);
            mVar.c(v5, function2);
        }
    }
}
