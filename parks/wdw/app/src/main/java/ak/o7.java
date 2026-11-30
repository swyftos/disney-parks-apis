package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class o7 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        return Intrinsics.areEqual(this.l.d(), Boolean.FALSE) ? new wh.c("AllImageRemote") : wh.a.a;
    }
}
