package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class m extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        return this.a.d(bj.c.SCREEN_NUMBER, 0) == 0 ? xj.PROPAGATE_STOP : xj.EVALUATE;
    }
}
