package com.disney.wdpro.mmdp.data.task.executor;

import dl0.e;
import dl0.j;
import java.util.Set;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpAppStartupTaskExecutor_Factory implements e<MmdpAppStartupTaskExecutor> {
    private final j<n> crashHelperProvider;
    private final j<Set<MmdpTask>> tasksProvider;

    private MmdpAppStartupTaskExecutor_Factory(j<Set<MmdpTask>> jVar, j<n> jVar2) {
        this.tasksProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static MmdpAppStartupTaskExecutor_Factory create(j<Set<MmdpTask>> jVar, j<n> jVar2) {
        return new MmdpAppStartupTaskExecutor_Factory(jVar, jVar2);
    }

    public static MmdpAppStartupTaskExecutor newInstance(Set<MmdpTask> set, n nVar) {
        return new MmdpAppStartupTaskExecutor(set, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpAppStartupTaskExecutor m121get() {
        return newInstance((Set) this.tasksProvider.get(), (n) this.crashHelperProvider.get());
    }
}
