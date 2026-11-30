package w00;

import com.disney.wdpro.commons.config.LiveConfigurations;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class m0 implements bl0.b<l0> {
    public static void a(l0 l0Var, ep.b bVar) {
        l0Var.anrWatcher = bVar;
    }

    public static void b(l0 l0Var, a aVar) {
        l0Var.appStartUpEntities = aVar;
    }

    public static void c(l0 l0Var, bp.a aVar) {
        l0Var.appVersionUtils = aVar;
    }

    public static void d(l0 l0Var, bl0.a<qm.n> aVar) {
        l0Var.crashHelper = aVar;
    }

    public static void e(l0 l0Var, bl0.a<ep.m> aVar) {
        l0Var.dbManager = aVar;
    }

    public static void f(l0 l0Var, ScheduledExecutorService scheduledExecutorService) {
        l0Var.executorService = scheduledExecutorService;
    }

    public static void g(l0 l0Var, bl0.a<js.j> aVar) {
        l0Var.experienceRepositoryLazy = aVar;
    }

    public static void h(l0 l0Var, tm.a aVar) {
        l0Var.lifecycleObserver = aVar;
    }

    public static void i(l0 l0Var, bl0.a<LiveConfigurations> aVar) {
        l0Var.liveConfigurations = aVar;
    }

    public static void j(l0 l0Var, bl0.a<a20.a> aVar) {
        l0Var.parkLibLaunchDarklyClientManager = aVar;
    }

    public static void k(l0 l0Var, y20.u uVar) {
        l0Var.parkLibSecretConfig = uVar;
    }

    public static void l(l0 l0Var, r60.a aVar) {
        l0Var.subscriptionListsManager = aVar;
    }

    public static void m(l0 l0Var, bl0.a<qm.r> aVar) {
        l0Var.timeTracker = aVar;
    }

    public static void n(l0 l0Var, bl0.a<qm.s> aVar) {
        l0Var.timerTrackerConfig = aVar;
    }

    public static void o(l0 l0Var, androidx.work.c cVar) {
        l0Var.workerConfiguration = cVar;
    }
}
