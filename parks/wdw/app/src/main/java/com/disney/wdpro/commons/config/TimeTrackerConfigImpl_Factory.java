package com.disney.wdpro.commons.config;

/* JADX INFO: loaded from: classes35.dex */
public final class TimeTrackerConfigImpl_Factory implements jm0.e<TimeTrackerConfigImpl> {
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;

    private TimeTrackerConfigImpl_Factory(jm0.j<LiveConfigurations> jVar) {
        this.liveConfigurationsProvider = jVar;
    }

    public static TimeTrackerConfigImpl_Factory create(jm0.j<LiveConfigurations> jVar) {
        return new TimeTrackerConfigImpl_Factory(jVar);
    }

    public static TimeTrackerConfigImpl newInstance(LiveConfigurations liveConfigurations) {
        return new TimeTrackerConfigImpl(liveConfigurations);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TimeTrackerConfigImpl m100get() {
        return newInstance((LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
