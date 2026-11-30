package p000;

import java.util.concurrent.Semaphore;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκϐϐϐκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0253 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: ѹѹ047904790479ѹѹ, reason: contains not printable characters */
    public final /* synthetic */ Semaphore f843047904790479;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0253(Semaphore semaphore) {
        super(0);
        this.f843047904790479 = semaphore;
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m1119041D041D041D();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Н041D041DНН041DН, reason: contains not printable characters */
    public final void m1119041D041D041D() {
        this.f843047904790479.release();
    }
}
