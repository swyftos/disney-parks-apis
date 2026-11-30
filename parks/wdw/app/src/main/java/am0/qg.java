package am0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes31.dex */
public final class qg extends Lambda implements Function0 {
    public final /* synthetic */ oh l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qg(oh ohVar) {
        super(0);
        this.l = ohVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        super/*java.lang.Thread*/.start();
        return Unit.INSTANCE;
    }
}
