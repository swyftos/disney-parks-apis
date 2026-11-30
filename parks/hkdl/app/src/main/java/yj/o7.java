package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o7 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(ah ahVar) {
        super(0);
        this.a = ahVar;
    }

    public final Object invoke() {
        return Intrinsics.areEqual(this.a.d(), Boolean.FALSE) ? new wh.c("AllImageRemote") : wh.a.a;
    }
}
