package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionMultiOptionViewBinder;
import sk0.a;
import tk0.d;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnModule_ProvideAddOnSelectionMultiOptionViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnSelectionMultiOptionViewBinder> binderProvider;
    private final AddOnModule module;

    private AddOnModule_ProvideAddOnSelectionMultiOptionViewBinderFactory(AddOnModule addOnModule, j<AddOnSelectionMultiOptionViewBinder> jVar) {
        this.module = addOnModule;
        this.binderProvider = jVar;
    }

    public static AddOnModule_ProvideAddOnSelectionMultiOptionViewBinderFactory create(AddOnModule addOnModule, j<AddOnSelectionMultiOptionViewBinder> jVar) {
        return new AddOnModule_ProvideAddOnSelectionMultiOptionViewBinderFactory(addOnModule, jVar);
    }

    public static c<?, ?> provideAddOnSelectionMultiOptionViewBinder(AddOnModule addOnModule, a<AddOnSelectionMultiOptionViewBinder> aVar) {
        return (c) i.e(addOnModule.provideAddOnSelectionMultiOptionViewBinder(aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m121get() {
        return provideAddOnSelectionMultiOptionViewBinder(this.module, d.c(this.binderProvider));
    }
}
