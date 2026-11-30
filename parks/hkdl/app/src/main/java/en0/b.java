package en0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Metadata(bv = {1, 0, 2}, k = 3, mv = {1, 1, 11})
final class b implements vm0.a {
    private final /* synthetic */ Function0 a;

    b(Function0 function0) {
        this.a = function0;
    }

    @Override // vm0.a
    public final /* synthetic */ void run() {
        Intrinsics.checkExpressionValueIsNotNull(this.a.invoke(), "invoke(...)");
    }
}
