package com.disney.wdpro.ma.support.app_setup.foreground;

import dl0.e;
import dl0.j;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
public final class MAForegroundDispatcherImpl_Factory implements e<MAForegroundDispatcherImpl> {
    private final j<Set<MAForegroundTask>> foregroundTasksProvider;

    private MAForegroundDispatcherImpl_Factory(j<Set<MAForegroundTask>> jVar) {
        this.foregroundTasksProvider = jVar;
    }

    public static MAForegroundDispatcherImpl_Factory create(j<Set<MAForegroundTask>> jVar) {
        return new MAForegroundDispatcherImpl_Factory(jVar);
    }

    public static MAForegroundDispatcherImpl newInstance(Set<MAForegroundTask> set) {
        return new MAForegroundDispatcherImpl(set);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAForegroundDispatcherImpl m89get() {
        return newInstance((Set) this.foregroundTasksProvider.get());
    }
}
