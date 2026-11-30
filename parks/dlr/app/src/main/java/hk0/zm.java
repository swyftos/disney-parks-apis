package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zm extends Lambda implements Function0 {
    public final /* synthetic */ zn l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(zn znVar) {
        super(0);
        this.l = znVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        zn znVar = this.l;
        m3 m3Var = znVar.d;
        cm message = new cm(znVar);
        m3Var.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        this.l.i.set(true);
        return Unit.INSTANCE;
    }
}
