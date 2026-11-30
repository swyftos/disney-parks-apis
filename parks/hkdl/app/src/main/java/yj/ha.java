package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ha extends Lambda implements Function0<wh> {
    public final /* synthetic */ wi.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(wi.c cVar) {
        super(0);
        this.a = cVar;
    }

    public final Object invoke() {
        if (Intrinsics.areEqual(this.a.getIsMasked(), Boolean.TRUE)) {
            return new wh.b("InstanceOrType");
        }
        return Intrinsics.areEqual(this.a.getIsMasked(), Boolean.FALSE) ? new wh.c("InstanceOrType") : wh.a.a;
    }
}
