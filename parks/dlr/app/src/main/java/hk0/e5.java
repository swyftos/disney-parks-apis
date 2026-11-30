package hk0;

import java.util.ArrayDeque;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e5 extends Lambda implements Function1 {
    public final /* synthetic */ vn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(vn vnVar) {
        super(1);
        this.l = vnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayDeque it = (ArrayDeque) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.add(this.l));
    }
}
