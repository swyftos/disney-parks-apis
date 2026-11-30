package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: classes35.dex */
public final class DebugRemoteConfiguration_Factory implements jm0.e<DebugRemoteConfiguration> {
    private final jm0.j<RemoteConfiguration> delegateProvider;

    private DebugRemoteConfiguration_Factory(jm0.j<RemoteConfiguration> jVar) {
        this.delegateProvider = jVar;
    }

    public static DebugRemoteConfiguration_Factory create(jm0.j<RemoteConfiguration> jVar) {
        return new DebugRemoteConfiguration_Factory(jVar);
    }

    public static DebugRemoteConfiguration newInstance(RemoteConfiguration remoteConfiguration) {
        return new DebugRemoteConfiguration(remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebugRemoteConfiguration m96get() {
        return newInstance((RemoteConfiguration) this.delegateProvider.get());
    }
}
