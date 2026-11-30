package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigator;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaNavigatorImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class SeatingAreaModule_ProvideSeatingAreaNavigatorFactory implements e<SeatingAreaNavigator> {
    private final j<SeatingAreaNavigatorImpl> implProvider;
    private final SeatingAreaModule module;

    private SeatingAreaModule_ProvideSeatingAreaNavigatorFactory(SeatingAreaModule seatingAreaModule, j<SeatingAreaNavigatorImpl> jVar) {
        this.module = seatingAreaModule;
        this.implProvider = jVar;
    }

    public static SeatingAreaModule_ProvideSeatingAreaNavigatorFactory create(SeatingAreaModule seatingAreaModule, j<SeatingAreaNavigatorImpl> jVar) {
        return new SeatingAreaModule_ProvideSeatingAreaNavigatorFactory(seatingAreaModule, jVar);
    }

    public static SeatingAreaNavigator provideSeatingAreaNavigator(SeatingAreaModule seatingAreaModule, SeatingAreaNavigatorImpl seatingAreaNavigatorImpl) {
        return (SeatingAreaNavigator) i.e(seatingAreaModule.provideSeatingAreaNavigator(seatingAreaNavigatorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaNavigator m188get() {
        return provideSeatingAreaNavigator(this.module, (SeatingAreaNavigatorImpl) this.implProvider.get());
    }
}
