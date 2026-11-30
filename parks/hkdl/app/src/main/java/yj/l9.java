package yj;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l9 extends Lambda implements Function0<wh> {
    public final /* synthetic */ wi.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(wi.c cVar) {
        super(0);
        this.a = cVar;
    }

    public final Object invoke() {
        wi.c cVar = this.a;
        return (!(cVar != null ? Intrinsics.areEqual(cVar.getIsMasked(), Boolean.TRUE) : false) || Intrinsics.areEqual(this.a.getMaskingRule(), "DefaultMask")) ? wh.a.a : new wh.b("ParentMask");
    }
}
