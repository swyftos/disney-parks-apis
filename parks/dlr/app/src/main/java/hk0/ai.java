package hk0;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ai extends Lambda implements Function0 {
    public final /* synthetic */ yi l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai(yi yiVar) {
        super(0);
        this.l = yiVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws in {
        yi yiVar = this.l;
        yh.a.d("AsyncEncoder#setup");
        yiVar.getClass();
        yiVar.s = 0;
        yiVar.t = 0;
        yiVar.q = -1L;
        yiVar.n = null;
        kg kgVarE = yiVar.e();
        a3 a3Var = new a3(yiVar);
        Handler handler = yiVar.c;
        kgVarE.getClass();
        kgVarE.c.g(new aa(kgVarE, a3Var), handler);
        kgVarE.g = ce.ASYNC;
        yiVar.e().h();
        return Unit.INSTANCE;
    }
}
