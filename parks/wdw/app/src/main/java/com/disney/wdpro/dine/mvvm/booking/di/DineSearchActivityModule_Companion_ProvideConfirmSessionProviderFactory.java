package com.disney.wdpro.dine.mvvm.booking.di;

import com.disney.wdpro.dine.mvvm.booking.DineSearchActivity;
import com.disney.wdpro.dine.mvvm.booking.confirm.BookingConfirmActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.confirm.ConfirmSessionProvider;
import com.disney.wdpro.fnb.commons.k;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class DineSearchActivityModule_Companion_ProvideConfirmSessionProviderFactory implements e<ConfirmSessionProvider> {
    private final j<DineSearchActivity> activityProvider;
    private final j<k<BookingConfirmActivityViewModel>> factoryProvider;

    private DineSearchActivityModule_Companion_ProvideConfirmSessionProviderFactory(j<DineSearchActivity> jVar, j<k<BookingConfirmActivityViewModel>> jVar2) {
        this.activityProvider = jVar;
        this.factoryProvider = jVar2;
    }

    public static DineSearchActivityModule_Companion_ProvideConfirmSessionProviderFactory create(j<DineSearchActivity> jVar, j<k<BookingConfirmActivityViewModel>> jVar2) {
        return new DineSearchActivityModule_Companion_ProvideConfirmSessionProviderFactory(jVar, jVar2);
    }

    public static ConfirmSessionProvider provideConfirmSessionProvider(DineSearchActivity dineSearchActivity, k<BookingConfirmActivityViewModel> kVar) {
        return (ConfirmSessionProvider) i.e(DineSearchActivityModule.INSTANCE.provideConfirmSessionProvider(dineSearchActivity, kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConfirmSessionProvider m235get() {
        return provideConfirmSessionProvider((DineSearchActivity) this.activityProvider.get(), (k) this.factoryProvider.get());
    }
}
