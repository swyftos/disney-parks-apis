package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dk extends Lambda implements Function0 {
    public final /* synthetic */ j2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(j2 j2Var) {
        super(0);
        this.l = j2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        j2 j2Var = this.l;
        if (!j2Var.b) {
            synchronized (j2Var) {
                try {
                    if (!j2Var.b) {
                        ro roVar = j2Var.a;
                        j2Var.a = null;
                        j2.d(roVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
