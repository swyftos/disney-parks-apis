package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class fi extends Lambda implements Function1<sj, Unit> {
    public final /* synthetic */ hj a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi(hj hjVar) {
        super(1);
        this.a = hjVar;
    }

    public final Object invoke(Object obj) {
        sj sjVar = (sj) obj;
        Intrinsics.checkNotNullParameter(sjVar, "it");
        this.a.g(sjVar);
        return Unit.INSTANCE;
    }
}
