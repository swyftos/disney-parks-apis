package hk0;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class lb extends Lambda implements Function0 {
    public final /* synthetic */ kc l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(kc kcVar) {
        super(0);
        this.l = kcVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(((Number) this.l.d.invoke(TimeUnit.NANOSECONDS)).longValue() - this.l.g);
    }
}
