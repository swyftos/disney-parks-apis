package com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.di;

import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaFragment;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.SeatingAreaViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.seatingarea.adapter.SeatingAreaCategoryDA;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class SeatingAreaModule_Companion_ProvideSeatingAreaCategoryListenerFactory implements e<SeatingAreaCategoryDA.ActionListener> {
    private final j<k<SeatingAreaViewModel>> factoryProvider;
    private final j<SeatingAreaFragment> fragmentProvider;

    private SeatingAreaModule_Companion_ProvideSeatingAreaCategoryListenerFactory(j<SeatingAreaFragment> jVar, j<k<SeatingAreaViewModel>> jVar2) {
        this.fragmentProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static SeatingAreaModule_Companion_ProvideSeatingAreaCategoryListenerFactory create(j<SeatingAreaFragment> jVar, j<k<SeatingAreaViewModel>> jVar2) {
        return new SeatingAreaModule_Companion_ProvideSeatingAreaCategoryListenerFactory(jVar, jVar2);
    }

    public static SeatingAreaCategoryDA.ActionListener provideSeatingAreaCategoryListener(SeatingAreaFragment seatingAreaFragment, k<SeatingAreaViewModel> kVar) {
        return (SeatingAreaCategoryDA.ActionListener) i.e(SeatingAreaModule.INSTANCE.provideSeatingAreaCategoryListener(seatingAreaFragment, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SeatingAreaCategoryDA.ActionListener m228get() {
        return provideSeatingAreaCategoryListener((SeatingAreaFragment) this.fragmentProvider.get(), (k) this.factoryProvider.get());
    }
}
