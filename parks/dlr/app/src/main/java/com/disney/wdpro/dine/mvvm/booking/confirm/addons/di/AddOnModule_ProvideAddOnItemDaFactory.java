package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnItemDaFactory implements e<c<?, ?>> {
    private final j<AddOnItemAccessibilityDA> accessibilityDAProvider;
    private final j<AddOnItemDA> addOnItemDAProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnItemDaFactory(AddOnModule addOnModule, j<AddOnItemDA> jVar, j<AddOnItemAccessibilityDA> jVar2) {
        this.module = addOnModule;
        this.addOnItemDAProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static AddOnModule_ProvideAddOnItemDaFactory create(AddOnModule addOnModule, j<AddOnItemDA> jVar, j<AddOnItemAccessibilityDA> jVar2) {
        return new AddOnModule_ProvideAddOnItemDaFactory(addOnModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnItemDa(AddOnModule addOnModule, AddOnItemDA addOnItemDA, AddOnItemAccessibilityDA addOnItemAccessibilityDA) {
        return (c) i.e(addOnModule.provideAddOnItemDa(addOnItemDA, addOnItemAccessibilityDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m118get() {
        return provideAddOnItemDa(this.module, (AddOnItemDA) this.addOnItemDAProvider.get(), (AddOnItemAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
