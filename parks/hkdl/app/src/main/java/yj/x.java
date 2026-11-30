package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        return this.a.b(bj.c.LOCAL_SESSION_REPLAY_MODE, false) ? xj.PROPAGATE_START : xj.EVALUATE;
    }
}
