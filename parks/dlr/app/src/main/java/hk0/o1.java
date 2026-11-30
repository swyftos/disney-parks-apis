package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class o1 extends Lambda implements Function0 {
    public final /* synthetic */ long l;
    public final /* synthetic */ n2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(long j, n2 n2Var) {
        super(0);
        this.l = j;
        this.p = n2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "The " + this.l + "us is out of the defined maximum duration " + this.p.b + "us";
    }
}
