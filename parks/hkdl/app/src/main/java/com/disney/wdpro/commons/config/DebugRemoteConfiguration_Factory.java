package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DebugRemoteConfiguration_Factory implements dl0.e<DebugRemoteConfiguration> {
    private final dl0.j<RemoteConfiguration> delegateProvider;

    private DebugRemoteConfiguration_Factory(dl0.j<RemoteConfiguration> jVar) {
        this.delegateProvider = jVar;
    }

    public static DebugRemoteConfiguration_Factory create(dl0.j<RemoteConfiguration> jVar) {
        return new DebugRemoteConfiguration_Factory(jVar);
    }

    public static DebugRemoteConfiguration newInstance(RemoteConfiguration remoteConfiguration) {
        return new DebugRemoteConfiguration(remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebugRemoteConfiguration m236get() {
        return newInstance((RemoteConfiguration) this.delegateProvider.get());
    }
}
