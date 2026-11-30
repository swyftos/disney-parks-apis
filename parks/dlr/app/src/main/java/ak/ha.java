package ak;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class ha extends Lambda implements Function0<wh> {
    public final /* synthetic */ yi.c l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(yi.c cVar) {
        super(0);
        this.l = cVar;
    }

    public final Object invoke() {
        if (Intrinsics.areEqual(this.l.getIsMasked(), Boolean.TRUE)) {
            return new wh.b("InstanceOrType");
        }
        return Intrinsics.areEqual(this.l.getIsMasked(), Boolean.FALSE) ? new wh.c("InstanceOrType") : wh.a.a;
    }
}
