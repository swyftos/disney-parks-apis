package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ja extends Lambda implements Function0 {
    public final /* synthetic */ z5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(z5 z5Var) {
        super(0);
        this.l = z5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        z5 z5Var = this.l;
        if (z5Var == null) {
            return null;
        }
        l9.a(z5Var.get());
        return null;
    }
}
