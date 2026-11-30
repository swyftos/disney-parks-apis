package com.disney.wdpro.facilityui.fragments.detail;

import android.content.Context;
import com.disney.wdpro.commons.Time;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EventDatesDelegateAdapter_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<Time> timeProvider;

    public EventDatesDelegateAdapter_Factory(Provider<Context> provider, Provider<Time> provider2) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
    }

    public static EventDatesDelegateAdapter_Factory create(Provider<Context> provider, Provider<Time> provider2) {
        return new EventDatesDelegateAdapter_Factory(provider, provider2);
    }

    public static EventDatesDelegateAdapter newEventDatesDelegateAdapter(Context context, Time time) {
        return new EventDatesDelegateAdapter(context, time);
    }

    public static EventDatesDelegateAdapter provideInstance(Provider<Context> provider, Provider<Time> provider2) {
        return new EventDatesDelegateAdapter(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public EventDatesDelegateAdapter get() {
        return provideInstance(this.contextProvider, this.timeProvider);
    }
}
