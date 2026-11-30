package en0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(bv = {1, 0, 2}, k = 3, mv = {1, 1, 11})
final class c implements vm0.c {
    private final /* synthetic */ Function1 a;

    c(Function1 function1) {
        this.a = function1;
    }

    @Override // vm0.c
    public final /* synthetic */ void accept(Object obj) {
        Intrinsics.checkExpressionValueIsNotNull(this.a.invoke(obj), "invoke(...)");
    }
}
