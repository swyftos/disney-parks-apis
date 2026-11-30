package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class l9 extends Lambda implements Function0<wh> {
    public final /* synthetic */ yi.c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(yi.c cVar) {
        super(0);
        this.l = cVar;
    }

    public final Object invoke() {
        yi.c cVar = this.l;
        return (!(cVar != null ? Intrinsics.areEqual(cVar.getIsMasked(), Boolean.TRUE) : false) || Intrinsics.areEqual(this.l.getMaskingRule(), "DefaultMask")) ? wh.a.a : new wh.b("ParentMask");
    }
}
