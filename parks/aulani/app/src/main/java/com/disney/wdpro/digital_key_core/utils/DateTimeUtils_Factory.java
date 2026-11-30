package com.disney.wdpro.digital_key_core.utils;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class DateTimeUtils_Factory implements Factory<DateTimeUtils> {
    private final Provider<Context> contextProvider;
    private final Provider<Time> timeProvider;

    public DateTimeUtils_Factory(Provider<Context> provider, Provider<Time> provider2) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DateTimeUtils m491get() {
        return provideInstance(this.contextProvider, this.timeProvider);
    }

    public static DateTimeUtils provideInstance(Provider<Context> provider, Provider<Time> provider2) {
        return new DateTimeUtils((Context) provider.get(), (Time) provider2.get());
    }

    public static DateTimeUtils_Factory create(Provider<Context> provider, Provider<Time> provider2) {
        return new DateTimeUtils_Factory(provider, provider2);
    }

    public static DateTimeUtils newDateTimeUtils(Context context, Time time) {
        return new DateTimeUtils(context, time);
    }
}
