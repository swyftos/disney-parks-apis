package com.disney.wdpro.dine.mvvm.booking.confirm.addons.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionSingleOptionViewBinder;
import im0.a;
import jm0.d;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public c<?, ?> m161get() {
        return provideAddOnSelectionSingleOptionViewBinder(this.module, d.c(this.binderProvider));
    }
}
