package ak;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class i2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ r8 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(r8 r8Var) {
        super(0);
        this.l = r8Var;
    }

    public final Object invoke() {
        this.l.invoke();
        return Unit.INSTANCE;
    }
}
