package p000;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.slf4j.Logger;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκκκϐκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0231 implements Runnable {

    /* JADX INFO: renamed from: ѹ0479ѹѹѹѹѹ, reason: contains not printable characters */
    public final /* synthetic */ C0019 f8110479;

    /* JADX INFO: renamed from: ѹѹ0479ѹѹѹѹ, reason: contains not printable characters */
    public final /* synthetic */ Function0 f8120479;

    public RunnableC0231(C0019 c0019, Function0 function0) {
        this.f8110479 = c0019;
        this.f8120479 = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function0 function0;
        if (this.f8110479.m19204540454().m1022041904190419(this.f8110479)) {
            Logger unused = this.f8110479.f139042804280428;
            this.f8110479.f14204280428 = true;
            this.f8110479.f12904280428042804280428 = this.f8120479;
            return;
        }
        this.f8110479.m22504540454().m254047E047E047E().m1282045B045B045B();
        Logger unused2 = this.f8110479.f139042804280428;
        C0019.C0020 c0020M22504540454 = this.f8110479.m22504540454();
        c0020M22504540454.m246047E047E047E(true);
        c0020M22504540454.m258047E().destroy();
        c0020M22504540454.m254047E047E047E().m1279045B045B();
        c0020M22504540454.m239047E047E047E047E047E().m869043404340434();
        c0020M22504540454.m249047E047E().m789041A041A041A();
        this.f8110479.f1340428042804280428.m411045404540454(null);
        Function0 function1 = this.f8110479.f12904280428042804280428;
        if ((function1 == null || ((Unit) function1.invoke()) == null) && (function0 = this.f8120479) != null) {
        }
        this.f8110479.m22504540454().m254047E047E047E().m1283045B045B045B(false);
    }
}
