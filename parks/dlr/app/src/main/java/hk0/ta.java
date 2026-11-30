package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ta extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(yi yiVar) {
        super(0);
        this.l = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value = this.l.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-codecLeasingEngine>(...)");
        bn bnVar = this.l.g;
        ((ql) value).getClass();
        if (bnVar == null) {
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter(args, "args");
        } else {
            bl leaseStatus = bl.INVALID;
            Intrinsics.checkNotNullParameter(leaseStatus, "leaseStatus");
            bnVar.a = leaseStatus;
            bnVar.c.add(new em(bnVar, leaseStatus));
        }
        return Unit.INSTANCE;
    }
}
