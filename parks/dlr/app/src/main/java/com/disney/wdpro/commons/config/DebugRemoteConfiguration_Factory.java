package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DebugRemoteConfiguration_Factory implements tk0.e<DebugRemoteConfiguration> {
    private final tk0.j<RemoteConfiguration> delegateProvider;

    private DebugRemoteConfiguration_Factory(tk0.j<RemoteConfiguration> jVar) {
        this.delegateProvider = jVar;
    }

    public static DebugRemoteConfiguration_Factory create(tk0.j<RemoteConfiguration> jVar) {
        return new DebugRemoteConfiguration_Factory(jVar);
    }

    public static DebugRemoteConfiguration newInstance(RemoteConfiguration remoteConfiguration) {
        return new DebugRemoteConfiguration(remoteConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DebugRemoteConfiguration m60get() {
        return newInstance((RemoteConfiguration) this.delegateProvider.get());
    }
}
