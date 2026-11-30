package com.disney.wdpro.eservices_ui.olci.utils;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class NotificationAnalyticsUtils_Factory implements e<NotificationAnalyticsUtils> {

    private static final class InstanceHolder {
        static final NotificationAnalyticsUtils_Factory INSTANCE = new NotificationAnalyticsUtils_Factory();

        private InstanceHolder() {
        }
    }

    public static NotificationAnalyticsUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationAnalyticsUtils newInstance() {
        return new NotificationAnalyticsUtils();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NotificationAnalyticsUtils m355get() {
        return newInstance();
    }
}
