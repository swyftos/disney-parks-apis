package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xd extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(yi yiVar) {
        super(0);
        this.l = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((r8) this.l.j.getValue()).onComplete();
        return Unit.INSTANCE;
    }
}
