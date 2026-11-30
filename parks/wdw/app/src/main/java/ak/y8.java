package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class y8 extends Lambda implements Function0<wh> {
    public final /* synthetic */ lf l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(lf lfVar) {
        super(0);
        this.l = lfVar;
    }

    public final Object invoke() {
        return this.l == lf.b ? wh.a.a : new wh.b("Force");
    }
}
