package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y8 extends Lambda implements Function0<wh> {
    public final /* synthetic */ lf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(lf lfVar) {
        super(0);
        this.a = lfVar;
    }

    public final Object invoke() {
        return this.a == lf.b ? wh.a.a : new wh.b("Force");
    }
}
