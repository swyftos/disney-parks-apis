package y20;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<m10.h> dashboardCacheProvider;
    private final dl0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;

    private g(dl0.j<ScheduledExecutorService> jVar, dl0.j<m10.h> jVar2, dl0.j<Context> jVar3) {
        this.scheduledExecutorServiceProvider = jVar;
        this.dashboardCacheProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static g a(dl0.j<ScheduledExecutorService> jVar, dl0.j<m10.h> jVar2, dl0.j<Context> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(Provider<ScheduledExecutorService> provider, m10.h hVar, Context context) {
        return new f(provider, hVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.scheduledExecutorServiceProvider, (m10.h) this.dashboardCacheProvider.get(), (Context) this.contextProvider.get());
    }
}
