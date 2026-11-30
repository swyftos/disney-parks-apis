package com.disney.wdpro.mmdp.data.task.executor;

import com.disney.wdpro.analytics.o;
import java.util.Set;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpAppStartupTaskExecutor_Factory implements e<MmdpAppStartupTaskExecutor> {
    private final j<o> crashHelperProvider;
    private final j<Set<MmdpTask>> tasksProvider;

    private MmdpAppStartupTaskExecutor_Factory(j<Set<MmdpTask>> jVar, j<o> jVar2) {
        this.tasksProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MmdpAppStartupTaskExecutor_Factory create(j<Set<MmdpTask>> jVar, j<o> jVar2) {
        return new MmdpAppStartupTaskExecutor_Factory(jVar, jVar2);
    }

    public static MmdpAppStartupTaskExecutor newInstance(Set<MmdpTask> set, o oVar) {
        return new MmdpAppStartupTaskExecutor(set, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAppStartupTaskExecutor m121get() {
        return newInstance((Set) this.tasksProvider.get(), (o) this.crashHelperProvider.get());
    }
}
