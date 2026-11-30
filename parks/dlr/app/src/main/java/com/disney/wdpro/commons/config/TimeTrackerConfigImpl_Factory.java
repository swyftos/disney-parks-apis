package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class TimeTrackerConfigImpl_Factory implements tk0.e<TimeTrackerConfigImpl> {
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private TimeTrackerConfigImpl_Factory(tk0.j<LiveConfigurations> jVar) {
        this.liveConfigurationsProvider = jVar;
    }

    public static TimeTrackerConfigImpl_Factory create(tk0.j<LiveConfigurations> jVar) {
        return new TimeTrackerConfigImpl_Factory(jVar);
    }

    public static TimeTrackerConfigImpl newInstance(LiveConfigurations liveConfigurations) {
        return new TimeTrackerConfigImpl(liveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TimeTrackerConfigImpl m64get() {
        return newInstance((LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
