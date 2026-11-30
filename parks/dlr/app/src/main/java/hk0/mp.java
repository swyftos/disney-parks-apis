package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class mp extends FunctionReferenceImpl implements Function0 {
    public mp(o7 o7Var) {
        super(0, o7Var, o7.class, "countDownRecordingTask", "countDownRecordingTask()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((o7) this.receiver).k();
        return Unit.INSTANCE;
    }
}
