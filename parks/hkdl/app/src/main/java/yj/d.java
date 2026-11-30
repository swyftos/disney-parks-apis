package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d extends Lambda implements Function0<xj> {
    public final /* synthetic */ bj.d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(bj.d dVar) {
        super(0);
        this.a = dVar;
    }

    public final Object invoke() {
        int iD = this.a.d(bj.c.SCREEN_NUMBER, 0);
        int iD2 = this.a.d(bj.c.SESSION_ID, 0);
        bj.d dVar = this.a;
        bj.c cVar = bj.c.PAUSED_SESSION_ID;
        int iD3 = dVar.d(cVar, -1);
        bj.d dVar2 = this.a;
        bj.c cVar2 = bj.c.PAUSED_SCREEN_NUMBER;
        int iD4 = dVar2.d(cVar2, -1);
        boolean z = (iD3 == -1 || iD4 == -1) ? false : true;
        boolean z2 = iD2 != iD3;
        boolean z3 = iD != iD4;
        if (z && !z2 && !z3) {
            return xj.PROPAGATE_STOP;
        }
        this.a.o(cVar);
        this.a.o(cVar2);
        return xj.EVALUATE;
    }
}
