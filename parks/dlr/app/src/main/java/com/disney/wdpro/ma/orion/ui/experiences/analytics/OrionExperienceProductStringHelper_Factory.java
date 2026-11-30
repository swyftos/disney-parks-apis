package com.disney.wdpro.ma.orion.ui.experiences.analytics;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceProductStringHelper_Factory implements tk0.e<OrionExperienceProductStringHelper> {

    private static final class InstanceHolder {
        static final OrionExperienceProductStringHelper_Factory INSTANCE = new OrionExperienceProductStringHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static OrionExperienceProductStringHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OrionExperienceProductStringHelper newInstance() {
        return new OrionExperienceProductStringHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceProductStringHelper m254get() {
        return newInstance();
    }
}
