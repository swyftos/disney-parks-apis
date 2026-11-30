package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionMultiOptionViewBinder;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m160get() {
        return provideAddOnSelectionMultiOptionViewBinder(this.module, d.c(this.binderProvider));
    }
}
