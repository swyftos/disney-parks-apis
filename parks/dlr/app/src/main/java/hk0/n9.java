package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class n9 extends FunctionReferenceImpl implements Function0 {
    public n9(sj sjVar) {
        super(0, sjVar, sj.class, "processFrame", "processFrame()Lcom/snapchat/mediaengine/pipeline/Stage$ProcessResult;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        sj sjVar = (sj) this.receiver;
        return sjVar.g(sjVar.q);
    }
}
