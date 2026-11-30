package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class md extends Lambda implements Function0<Unit> {
    public final /* synthetic */ ma l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(ma maVar) {
        super(0);
        this.l = maVar;
    }

    public final Object invoke() {
        this.l.a.a.h(t1.d.a);
        return Unit.INSTANCE;
    }
}
