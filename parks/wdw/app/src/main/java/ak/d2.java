package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class d2 extends Lambda implements Function0<xj> {
    public final /* synthetic */ dj.d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(dj.d dVar) {
        super(0);
        this.l = dVar;
    }

    public final Object invoke() {
        if (!this.l.b(dj.c.PAUSE_TRACKING, false)) {
            return xj.EVALUATE;
        }
        int iD = this.l.d(dj.c.SESSION_ID, 0);
        int iD2 = this.l.d(dj.c.SCREEN_NUMBER, 0);
        this.l.j(dj.c.PAUSED_SESSION_ID, iD);
        this.l.j(dj.c.PAUSED_SCREEN_NUMBER, iD2);
        return xj.PROPAGATE_STOP;
    }
}
