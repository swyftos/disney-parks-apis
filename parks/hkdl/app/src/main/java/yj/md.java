package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class md extends Lambda implements Function0<Unit> {
    public final /* synthetic */ ma a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(ma maVar) {
        super(0);
        this.a = maVar;
    }

    public final Object invoke() {
        this.a.a.a.h(t1.d.a);
        return Unit.INSTANCE;
    }
}
