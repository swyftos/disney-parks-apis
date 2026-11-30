package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f5 extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(yi yiVar) {
        super(0);
        this.l = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new m3(this.l.a(), this.l.a);
    }
}
