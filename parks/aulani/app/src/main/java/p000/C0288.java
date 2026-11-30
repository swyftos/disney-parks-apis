package p000;

import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐϐϐϐκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0288 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: ѹ04790479ѹѹ0479ѹ, reason: contains not printable characters */
    public final /* synthetic */ Function0 f933047904790479;

    /* JADX INFO: renamed from: ѹ0479ѹѹѹ0479ѹ, reason: contains not printable characters */
    public final /* synthetic */ Semaphore f93404790479;

    /* JADX INFO: renamed from: ѹѹ0479ѹѹ0479ѹ, reason: contains not printable characters */
    public final /* synthetic */ int f93504790479;

    /* JADX INFO: renamed from: ѹѹѹѹѹ0479ѹ, reason: contains not printable characters */
    public final /* synthetic */ C0042 f9360479;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0288(C0042 c0042, Semaphore semaphore, int i, Function0 function0) {
        super(0);
        this.f9360479 = c0042;
        this.f93404790479 = semaphore;
        this.f93504790479 = i;
        this.f933047904790479 = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke() throws InterruptedException {
        m1180041D041D041D();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Н041DН041DН041DН, reason: contains not printable characters */
    public final void m1180041D041D041D() throws InterruptedException {
        this.f93404790479.acquire(this.f93504790479);
        this.f9360479.f276042504250425.mo21820457045704570457(new RunnableC0348(this));
    }
}
