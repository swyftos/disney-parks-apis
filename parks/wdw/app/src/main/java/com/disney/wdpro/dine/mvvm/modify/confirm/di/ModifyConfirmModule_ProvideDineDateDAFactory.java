package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateAccessibilityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyConfirmModule_ProvideDineDateDAFactory implements e<c<?, ?>> {
    private final j<ReservationDateAccessibilityDA> accessibilityDelegateAdapterProvider;
    private final j<ReservationDateDA> delegateAdapterProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideDineDateDAFactory(ModifyConfirmModule modifyConfirmModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        this.module = modifyConfirmModule;
        this.delegateAdapterProvider = jVar;
        this.accessibilityDelegateAdapterProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvideDineDateDAFactory create(ModifyConfirmModule modifyConfirmModule, j<ReservationDateDA> jVar, j<ReservationDateAccessibilityDA> jVar2) {
        return new ModifyConfirmModule_ProvideDineDateDAFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideDineDateDA(ModifyConfirmModule modifyConfirmModule, ReservationDateDA reservationDateDA, ReservationDateAccessibilityDA reservationDateAccessibilityDA) {
        return (c) i.e(modifyConfirmModule.provideDineDateDA(reservationDateDA, reservationDateAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m377get() {
        return provideDineDateDA(this.module, (ReservationDateDA) this.delegateAdapterProvider.get(), (ReservationDateAccessibilityDA) this.accessibilityDelegateAdapterProvider.get());
    }
}
