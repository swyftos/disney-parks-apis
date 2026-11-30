package hk0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final /* synthetic */ class je extends FunctionReferenceImpl implements Function2 {
    public je(Object obj) {
        super(2, obj, o7.class, "outputTimestampModifier", "outputTimestampModifier(JJ)J", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        o7 o7Var = (o7) this.receiver;
        o7Var.getClass();
        ((ob) o7Var.a).b();
        boolean z = o7Var.M;
        if (true != z) {
            boolean z2 = !z;
            o7Var.M = z2;
            o7Var.N.onNext(Boolean.valueOf(z2));
        }
        return Long.valueOf(jLongValue);
    }
}
