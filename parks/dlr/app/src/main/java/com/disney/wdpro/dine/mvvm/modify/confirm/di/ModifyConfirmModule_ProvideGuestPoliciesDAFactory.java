package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.adapter.GuestPoliciesDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideGuestPoliciesDAFactory implements e<c<?, ?>> {
    private final j<GuestPoliciesDA> guestPoliciesDAProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideGuestPoliciesDAFactory(ModifyConfirmModule modifyConfirmModule, j<GuestPoliciesDA> jVar) {
        this.module = modifyConfirmModule;
        this.guestPoliciesDAProvider = jVar;
    }

    public static ModifyConfirmModule_ProvideGuestPoliciesDAFactory create(ModifyConfirmModule modifyConfirmModule, j<GuestPoliciesDA> jVar) {
        return new ModifyConfirmModule_ProvideGuestPoliciesDAFactory(modifyConfirmModule, jVar);
    }

    public static c<?, ?> provideGuestPoliciesDA(ModifyConfirmModule modifyConfirmModule, GuestPoliciesDA guestPoliciesDA) {
        return (c) i.e(modifyConfirmModule.provideGuestPoliciesDA(guestPoliciesDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m314get() {
        return provideGuestPoliciesDA(this.module, (GuestPoliciesDA) this.guestPoliciesDAProvider.get());
    }
}
