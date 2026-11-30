package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class h0 extends Lambda implements Function0<xj> {
    public final /* synthetic */ dj.d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(dj.d dVar) {
        super(0);
        this.l = dVar;
    }

    public final Object invoke() {
        return this.l.b(dj.c.SESSION_REPLAY_FORCE_START, false) ? xj.PROPAGATE_START : xj.EVALUATE;
    }
}
