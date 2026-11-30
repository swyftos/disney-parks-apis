package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dp extends Lambda implements Function0 {
    public final /* synthetic */ q9 l;
    public final /* synthetic */ Throwable p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(q9 q9Var, Throwable th) {
        super(0);
        this.l = q9Var;
        this.p = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!((w1) this.l).c()) {
            ((w1) this.l).a(this.p);
        }
        return Unit.INSTANCE;
    }
}
