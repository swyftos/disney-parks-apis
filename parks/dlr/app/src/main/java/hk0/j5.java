package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j5 extends Lambda implements Function0 {
    public final /* synthetic */ a8 l;
    public final /* synthetic */ bk p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(a8 a8Var, bk bkVar) {
        super(0);
        this.l = a8Var;
        this.p = bkVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ap apVar = this.l.h;
        apVar.a.add(this.p);
        apVar.b.release();
        return Unit.INSTANCE;
    }
}
