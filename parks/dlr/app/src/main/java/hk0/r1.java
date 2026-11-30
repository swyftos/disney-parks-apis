package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r1 extends Lambda implements Function0 {
    public final /* synthetic */ n3 l;
    public final /* synthetic */ Throwable p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(n3 n3Var, Throwable th) {
        super(0);
        this.l = n3Var;
        this.p = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "async " + this.l.a + " flow onError: " + this.p.getMessage();
    }
}
