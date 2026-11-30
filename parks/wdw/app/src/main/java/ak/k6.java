package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class k6 extends Lambda implements Function1<q8, Boolean> {
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(int i) {
        super(1);
        this.l = i;
    }

    public final Object invoke(Object obj) {
        q8 q8Var = (q8) obj;
        Intrinsics.checkNotNullParameter(q8Var, "jsonView");
        return Boolean.valueOf(q8Var.g.getInt("y") < this.l);
    }
}
