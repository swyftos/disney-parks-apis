package yj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ r8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(r8 r8Var) {
        super(0);
        this.a = r8Var;
    }

    public final Object invoke() {
        this.a.invoke();
        return Unit.INSTANCE;
    }
}
