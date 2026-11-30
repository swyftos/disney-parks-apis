package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class la extends FunctionReferenceImpl implements Function0 {
    public la(x8 x8Var) {
        super(0, x8Var, x8.class, "start", "start()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((x8) this.receiver).l();
        return Unit.INSTANCE;
    }
}
