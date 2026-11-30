package ji;

import g3.g0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c extends Lambda implements Function1<g0, Unit> {
    public final /* synthetic */ hi.d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(hi.d dVar) {
        super(1);
        this.l = dVar;
    }

    public final Object invoke(Object obj) {
        g0 g0Var = (g0) obj;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        hi.d dVar = this.l;
        if (dVar != null) {
            hi.a.a.b(g0Var, dVar);
        }
        return Unit.INSTANCE;
    }
}
