package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h0 extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        return this.a.b(bj.c.SESSION_REPLAY_FORCE_START, false) ? xj.PROPAGATE_START : xj.EVALUATE;
    }
}
