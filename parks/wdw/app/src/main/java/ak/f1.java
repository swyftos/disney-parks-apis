package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class f1 extends Lambda implements Function0<xj> {
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(boolean z) {
        super(0);
        this.l = z;
    }

    public final Object invoke() {
        return this.l ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
