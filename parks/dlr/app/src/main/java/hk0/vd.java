package hk0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vd extends Lambda implements Function0 {
    public final /* synthetic */ af l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd(af afVar) {
        super(0);
        this.l = afVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.l.start();
        return Unit.INSTANCE;
    }
}
