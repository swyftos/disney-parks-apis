package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class t5 extends Lambda implements Function0<wh> {
    public final /* synthetic */ ah l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(ah ahVar) {
        super(0);
        this.l = ahVar;
    }

    public final Object invoke() {
        return this.l.a.b(dj.c.SESSION_REPLAY_DEFAULT_MASKING, true) ? new wh.b("DefaultMask") : new wh.c("DefaultMask");
    }
}
