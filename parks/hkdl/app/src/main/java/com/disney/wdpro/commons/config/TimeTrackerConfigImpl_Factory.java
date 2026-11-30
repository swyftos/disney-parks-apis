package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class TimeTrackerConfigImpl_Factory implements dl0.e<TimeTrackerConfigImpl> {
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;

    private TimeTrackerConfigImpl_Factory(dl0.j<LiveConfigurations> jVar) {
        this.liveConfigurationsProvider = jVar;
    }

    public static TimeTrackerConfigImpl_Factory create(dl0.j<LiveConfigurations> jVar) {
        return new TimeTrackerConfigImpl_Factory(jVar);
    }

    public static TimeTrackerConfigImpl newInstance(LiveConfigurations liveConfigurations) {
        return new TimeTrackerConfigImpl(liveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TimeTrackerConfigImpl m240get() {
        return newInstance((LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
