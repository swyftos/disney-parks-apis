package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f1 extends Lambda implements Function0<xj> {
    public final /* synthetic */ boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(boolean z) {
        super(0);
        this.a = z;
    }

    public final Object invoke() {
        return this.a ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
