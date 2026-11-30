package ak;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class wb extends Lambda implements Function1<ma.a, Boolean> {
    public final /* synthetic */ ma l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(ma maVar) {
        super(1);
        this.l = maVar;
    }

    public final Object invoke(Object obj) {
        ma.a aVar = (ma.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "itemView");
        return Boolean.valueOf(this.l.f.contains(Integer.valueOf(aVar.b)));
    }
}
