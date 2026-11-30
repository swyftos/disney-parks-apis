package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.mapwidget;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.MobileOrderHomeUseCases;
import jm0.e;
import jm0.j;
import oq.b;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderHomeMapWidgetViewModel_Factory implements e<MobileOrderHomeMapWidgetViewModel> {
    private final j<b> dispatcherProvider;
    private final j<MobileOrderHomeUseCases> useCasesProvider;

    private MobileOrderHomeMapWidgetViewModel_Factory(j<MobileOrderHomeUseCases> jVar, j<b> jVar2) {
        this.useCasesProvider = jVar;
        this.dispatcherProvider = jVar2;
    }

    public static MobileOrderHomeMapWidgetViewModel_Factory create(j<MobileOrderHomeUseCases> jVar, j<b> jVar2) {
        return new MobileOrderHomeMapWidgetViewModel_Factory(jVar, jVar2);
    }

    public static MobileOrderHomeMapWidgetViewModel newInstance(MobileOrderHomeUseCases mobileOrderHomeUseCases, b bVar) {
        return new MobileOrderHomeMapWidgetViewModel(mobileOrderHomeUseCases, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderHomeMapWidgetViewModel m178get() {
        return newInstance((MobileOrderHomeUseCases) this.useCasesProvider.get(), (b) this.dispatcherProvider.get());
    }
}
