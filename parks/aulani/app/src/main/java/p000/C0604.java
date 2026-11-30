package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖϖϖϖχϖϖ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0604 implements InterfaceC0212 {

    /* JADX INFO: renamed from: ЖЖЖЖ0416ЖЖ, reason: contains not printable characters */
    private static final Logger f27220416 = LoggerFactory.getLogger((Class<?>) C0604.class);

    /* JADX INFO: renamed from: Ж04160416Ж0416ЖЖ, reason: contains not printable characters */
    private final ScheduledExecutorService f2723041604160416 = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: νεββρλνλοϕγώγθθ.ϖϖϖϖχϖϖ$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return C0604.m22960457045704570457(runnable);
        }
    });

    /* JADX INFO: renamed from: Ж0416ЖЖ0416ЖЖ, reason: contains not printable characters */
    private final Executor f272404160416;

    /* JADX INFO: renamed from: ЖЖ0416Ж0416ЖЖ, reason: contains not printable characters */
    private RunnableC0188 f272504160416;

    public C0604(Executor executor) {
        this.f272404160416 = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: її04570457ї04570457, reason: contains not printable characters */
    public static /* synthetic */ Thread m22960457045704570457(Runnable runnable) {
        return new Thread(runnable, C0441.m1559040F040F040F("\u001fe\u001aEI2\u000f\\16", (char) (C0420.m1522046D046D() ^ 831682897), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
    }

    @Override // p000.InterfaceC0212
    /* JADX INFO: renamed from: ї045704570457її0457 */
    public synchronized boolean mo10350457045704570457() {
        RunnableC0188 runnableC0188;
        runnableC0188 = this.f272504160416;
        return (runnableC0188 == null || runnableC0188.m96604570457()) ? false : true;
    }

    @Override // p000.InterfaceC0212
    /* JADX INFO: renamed from: ї0457ї0457її0457 */
    public synchronized void mo1036045704570457(InterfaceC0195 interfaceC0195) {
        interfaceC0195.getClass().getSimpleName();
        if (mo10350457045704570457()) {
            throw new ApiException(InternalErrorCode.SDK_BUSY);
        }
        RunnableC0188 runnableC0188 = new RunnableC0188(interfaceC0195, this.f272404160416);
        this.f272504160416 = runnableC0188;
        this.f2723041604160416.execute(runnableC0188);
    }

    @Override // p000.InterfaceC0212
    /* JADX INFO: renamed from: її04570457її0457 */
    public synchronized void mo1037045704570457(InterfaceC0195 interfaceC0195) {
        interfaceC0195.getClass().getSimpleName();
        this.f2723041604160416.execute(new RunnableC0188(interfaceC0195, this.f272404160416));
    }

    @Override // p000.InterfaceC0212
    /* JADX INFO: renamed from: їїїї0457ї0457 */
    public void mo103804570457(InterfaceC0195 interfaceC0195) {
        interfaceC0195.getClass().getSimpleName();
        ScheduledExecutorService scheduledExecutorService = this.f2723041604160416;
        scheduledExecutorService.execute(new C0201(scheduledExecutorService, new CallableC0570(this, interfaceC0195), C0593.m227504570457()));
    }
}
