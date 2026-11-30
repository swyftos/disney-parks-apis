package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class d extends Lambda implements Function0<xj> {
    public final /* synthetic */ dj.d l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(dj.d dVar) {
        super(0);
        this.l = dVar;
    }

    public final Object invoke() {
        int iD = this.l.d(dj.c.SCREEN_NUMBER, 0);
        int iD2 = this.l.d(dj.c.SESSION_ID, 0);
        dj.d dVar = this.l;
        dj.c cVar = dj.c.PAUSED_SESSION_ID;
        int iD3 = dVar.d(cVar, -1);
        dj.d dVar2 = this.l;
        dj.c cVar2 = dj.c.PAUSED_SCREEN_NUMBER;
        int iD4 = dVar2.d(cVar2, -1);
        boolean z = (iD3 == -1 || iD4 == -1) ? false : true;
        boolean z2 = iD2 != iD3;
        boolean z3 = iD != iD4;
        if (z && !z2 && !z3) {
            return xj.PROPAGATE_STOP;
        }
        this.l.o(cVar);
        this.l.o(cVar2);
        return xj.EVALUATE;
    }
}
