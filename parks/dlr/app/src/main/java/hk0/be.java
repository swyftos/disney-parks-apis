package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class be extends Lambda implements Function0 {
    public final /* synthetic */ yb l;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be(yb ybVar, long j) {
        super(0);
        this.l = ybVar;
        this.p = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Duration for " + this.l + " is " + this.p + "ms";
    }
}
