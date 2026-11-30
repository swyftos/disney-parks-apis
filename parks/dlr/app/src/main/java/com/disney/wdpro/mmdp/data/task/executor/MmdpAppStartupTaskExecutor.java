package com.disney.wdpro.mmdp.data.task.executor;

import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import androidx.lifecycle.x0;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B$\b\u0007\u0012\u0011\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\fR\u001f\u0010\u0005\u001a\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor;", "Landroidx/lifecycle/d0;", "", "Lcom/disney/wdpro/mmdp/data/task/executor/MmdpTask;", "Lkotlin/jvm/JvmSuppressWildcards;", "tasks", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ljava/util/Set;Lcom/disney/wdpro/analytics/o;)V", "", "initialize", "()V", "startTasks", "stopTasks", "Ljava/util/Set;", "Lcom/disney/wdpro/analytics/o;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpAppStartupTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpAppStartupTaskExecutor.kt\ncom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n1869#2,2:47\n1869#2,2:49\n*S KotlinDebug\n*F\n+ 1 MmdpAppStartupTaskExecutor.kt\ncom/disney/wdpro/mmdp/data/task/executor/MmdpAppStartupTaskExecutor\n*L\n26#1:47,2\n35#1:49,2\n*E\n"})
public final class MmdpAppStartupTaskExecutor implements d0 {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final Set<MmdpTask> tasks;

    @Inject
    public MmdpAppStartupTaskExecutor(@NotNull Set<MmdpTask> set, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(set, "tasks");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.tasks = set;
        this.crashHelper = oVar;
    }

    public final void initialize() {
        x0.i.a().getLifecycle().a(this);
    }

    @t0(u.a.ON_RESUME)
    public final void startTasks() {
        try {
            Iterator<T> it = this.tasks.iterator();
            while (it.hasNext()) {
                ((MmdpTask) it.next()).start();
            }
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }

    @t0(u.a.ON_STOP)
    public final void stopTasks() {
        try {
            Iterator<T> it = this.tasks.iterator();
            while (it.hasNext()) {
                ((MmdpTask) it.next()).stop();
            }
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
        }
    }
}
