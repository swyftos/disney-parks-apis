package yj;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class wb extends Lambda implements Function1<ma.a, Boolean> {
    public final /* synthetic */ ma a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(ma maVar) {
        super(1);
        this.a = maVar;
    }

    public final Object invoke(Object obj) {
        ma.a aVar = (ma.a) obj;
        Intrinsics.checkNotNullParameter(aVar, "itemView");
        return Boolean.valueOf(this.a.f.contains(Integer.valueOf(aVar.b)));
    }
}
