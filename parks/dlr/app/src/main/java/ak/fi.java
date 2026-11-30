package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class fi extends Lambda implements Function1<sj, Unit> {
    public final /* synthetic */ hj l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi(hj hjVar) {
        super(1);
        this.l = hjVar;
    }

    public final Object invoke(Object obj) {
        sj sjVar = (sj) obj;
        Intrinsics.checkNotNullParameter(sjVar, "it");
        this.l.f(sjVar);
        return Unit.INSTANCE;
    }
}
