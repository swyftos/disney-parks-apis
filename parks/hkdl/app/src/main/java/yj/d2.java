package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d2 extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        if (!this.a.b(bj.c.PAUSE_TRACKING, false)) {
            return xj.EVALUATE;
        }
        int iD = this.a.d(bj.c.SESSION_ID, 0);
        int iD2 = this.a.d(bj.c.SCREEN_NUMBER, 0);
        this.a.j(bj.c.PAUSED_SESSION_ID, iD);
        this.a.j(bj.c.PAUSED_SCREEN_NUMBER, iD2);
        return xj.PROPAGATE_STOP;
    }
}
