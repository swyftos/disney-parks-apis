package hi;

import d3.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends Lambda implements Function1<f0, Unit> {
    public final /* synthetic */ fi.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(fi.d dVar) {
        super(1);
        this.a = dVar;
    }

    public final Object invoke(Object obj) {
        f0 f0Var = (f0) obj;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        fi.d dVar = this.a;
        if (dVar != null) {
            fi.a.a.b(f0Var, dVar);
        }
        return Unit.INSTANCE;
    }
}
