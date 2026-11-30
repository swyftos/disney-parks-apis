package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fo extends Lambda implements Function0 {
    public final /* synthetic */ q9 l;
    public final /* synthetic */ hi p;
    public final /* synthetic */ m0 q;
    public final /* synthetic */ j2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(m0 m0Var, hi hiVar, q9 q9Var, j2 j2Var) {
        super(0);
        this.l = q9Var;
        this.p = hiVar;
        this.q = m0Var;
        this.r = j2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q9 q9Var = this.l;
        hi hiVar = this.p;
        w1 w1Var = (w1) q9Var;
        if (hiVar == null) {
            w1Var.getClass();
            cb cbVar = cc.a;
            w1Var.a(new NullPointerException("onNext called with a null value.".concat(" Null values are generally not allowed in 3.x operators and sources.")));
        } else if (!w1Var.c()) {
            w1Var.a.onNext(hiVar);
        }
        this.q.g(this.l, this.r);
        return Unit.INSTANCE;
    }
}
