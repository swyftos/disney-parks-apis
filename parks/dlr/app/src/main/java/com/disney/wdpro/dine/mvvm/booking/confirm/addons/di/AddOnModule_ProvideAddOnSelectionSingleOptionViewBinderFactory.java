package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionSingleOptionViewBinder;
import sk0.a;
import tk0.d;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnSelectionSingleOptionViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnSelectionSingleOptionViewBinder> binderProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSelectionSingleOptionViewBinderFactory(AddOnModule addOnModule, j<AddOnSelectionSingleOptionViewBinder> jVar) {
        this.module = addOnModule;
        this.binderProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnSelectionSingleOptionViewBinderFactory create(AddOnModule addOnModule, j<AddOnSelectionSingleOptionViewBinder> jVar) {
        return new AddOnModule_ProvideAddOnSelectionSingleOptionViewBinderFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideAddOnSelectionSingleOptionViewBinder(AddOnModule addOnModule, a<AddOnSelectionSingleOptionViewBinder> aVar) {
        return (c) i.e(addOnModule.provideAddOnSelectionSingleOptionViewBinder(aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m122get() {
        return provideAddOnSelectionSingleOptionViewBinder(this.module, d.c(this.binderProvider));
    }
}
