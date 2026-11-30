package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m2 extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        return !this.a.b(bj.c.TRACKING_ENABLE, false) ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
