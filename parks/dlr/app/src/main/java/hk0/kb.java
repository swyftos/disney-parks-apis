package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class kb extends FunctionReferenceImpl implements Function0 {
    public kb(x8 x8Var) {
        super(0, x8Var, x8.class, "processFrame", "processFrame()Lcom/snapchat/mediaengine/pipeline/Stage$ProcessResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in, yf {
        x8 x8Var = (x8) this.receiver;
        uj ujVarG = x8Var.g(x8Var.q);
        Intrinsics.checkNotNullExpressionValue(ujVarG, "super.processFrame()");
        return ujVarG;
    }
}
