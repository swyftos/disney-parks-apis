package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m157get() {
        return provideAddOnItemDa(this.module, (AddOnItemDA) this.addOnItemDAProvider.get(), (AddOnItemAccessibilityDA) this.accessibilityDAProvider.get());
    }
}
