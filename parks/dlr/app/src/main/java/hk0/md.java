package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class md extends FunctionReferenceImpl implements Function0 {
    public md(bm bmVar) {
        super(0, bmVar, bm.class, "stop", "stop()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((bm) this.receiver).m());
    }
}
