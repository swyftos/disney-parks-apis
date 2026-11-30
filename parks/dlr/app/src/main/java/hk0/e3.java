package hk0;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e3 extends Lambda implements Function0 {
    public final /* synthetic */ a8 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(a8 a8Var) {
        super(0);
        this.l = a8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        va vaVar = this.l.d;
        if (vaVar != null) {
            ((ad) vaVar).c();
        }
        return Unit.INSTANCE;
    }
}
