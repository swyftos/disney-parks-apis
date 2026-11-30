package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class om extends FunctionReferenceImpl implements Function0 {
    public om(Object obj) {
        super(0, obj, o7.class, "onBeforeProcessFirstFrame", "onBeforeProcessFirstFrame()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((o7) this.receiver).v();
        return Unit.INSTANCE;
    }
}
