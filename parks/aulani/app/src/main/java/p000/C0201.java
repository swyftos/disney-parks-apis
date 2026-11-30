package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδδδδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0201 extends FutureTask<C0202> {

    /* JADX INFO: renamed from: Ѷ0476047604760476Ѷ0476, reason: contains not printable characters */
    private final C0593 f72104760476047604760476;

    /* JADX INFO: renamed from: Ѷ0476ѶѶѶ04760476, reason: contains not printable characters */
    private int f722047604760476;

    /* JADX INFO: renamed from: ѶѶ047604760476Ѷ0476, reason: contains not printable characters */
    private final ScheduledExecutorService f7230476047604760476;

    /* JADX INFO: renamed from: ѶѶ0476ѶѶ04760476, reason: contains not printable characters */
    private final Callable<C0202> f724047604760476;

    /* JADX INFO: renamed from: ѶѶѶѶѶ04760476, reason: contains not printable characters */
    private int f72504760476;

    /* JADX INFO: renamed from: ѶѶѶ04760476Ѷ0476, reason: contains not printable characters */
    private static final Logger f720047604760476 = LoggerFactory.getLogger((Class<?>) C0201.class);

    /* JADX INFO: renamed from: Ѷ0476Ѷ04760476Ѷ0476, reason: contains not printable characters */
    public static final C0202 f7190476047604760476 = new C0202(false, null);

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδδδδδ$ϖχϖϖϖϖϖ, reason: contains not printable characters */
    public static class C0202 {

        /* JADX INFO: renamed from: Ѷ04760476ѶѶ04760476, reason: contains not printable characters */
        public final boolean f7260476047604760476;

        /* JADX INFO: renamed from: ѶѶѶ0476Ѷ04760476, reason: contains not printable characters */
        public final InterfaceC0208 f727047604760476;

        public C0202(boolean z, InterfaceC0208 interfaceC0208) {
            this.f7260476047604760476 = z;
            this.f727047604760476 = interfaceC0208;
        }
    }

    public C0201(ScheduledExecutorService scheduledExecutorService, Callable<C0202> callable, C0593 c0593) {
        super(callable);
        this.f72504760476 = 0;
        this.f724047604760476 = callable;
        this.f7230476047604760476 = scheduledExecutorService;
        this.f72104760476047604760476 = c0593;
        this.f722047604760476 = c0593.m2277045704570457();
    }

    /* JADX INFO: renamed from: ї0457її0457ї0457, reason: contains not printable characters */
    private void m1011045704570457(InterfaceC0208 interfaceC0208) {
        if (interfaceC0208 != null) {
            this.f7230476047604760476.execute(new RunnableC0220(interfaceC0208));
        }
    }

    /* JADX INFO: renamed from: її0457ї0457ї0457, reason: contains not printable characters */
    private void m1012045704570457() {
        this.f7230476047604760476.schedule(this, this.f722047604760476, this.f72104760476047604760476.m2279045704570457());
        this.f722047604760476 *= this.f72104760476047604760476.m22760457045704570457();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() throws Exception {
        C0202 c0202Call = f7190476047604760476;
        try {
            c0202Call = this.f724047604760476.call();
        } catch (Exception unused) {
        }
        if (c0202Call.f7260476047604760476) {
            m1011045704570457(c0202Call.f727047604760476);
            set(c0202Call);
            return;
        }
        int i = this.f72504760476 + 1;
        this.f72504760476 = i;
        if (i > this.f72104760476047604760476.m2278045704570457()) {
            Integer.valueOf(this.f72104760476047604760476.m2278045704570457());
            m1011045704570457(c0202Call.f727047604760476);
        } else {
            Integer.valueOf(this.f72504760476);
            m1012045704570457();
        }
    }
}
