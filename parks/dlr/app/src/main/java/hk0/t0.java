package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class t0 extends Lambda implements Function0 {
    public final /* synthetic */ nc l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(nc ncVar) {
        super(0);
        this.l = ncVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Prepare recorder with the config: " + this.l;
    }
}
