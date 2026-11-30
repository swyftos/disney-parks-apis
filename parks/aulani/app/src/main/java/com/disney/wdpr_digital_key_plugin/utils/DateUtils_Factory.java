package com.disney.wdpr_digital_key_plugin.utils;

import dagger.internal.Factory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DateUtils_Factory implements Factory<DateUtils> {
    private static final DateUtils_Factory INSTANCE = new DateUtils_Factory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateUtils m421get() {
        return provideInstance();
    }

    public static DateUtils provideInstance() {
        return new DateUtils();
    }

    public static DateUtils_Factory create() {
        return INSTANCE;
    }

    public static DateUtils newDateUtils() {
        return new DateUtils();
    }
}
