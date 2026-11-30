package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryFooterViewBinder;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory implements e<c<?, ?>> {
    private final j<AddOnSummaryFooterAccessibilityViewBinder> accessibilityDAProvider;
    private final j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> addOnSummaryFooterViewBinderProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory(ModifyConfirmModule modifyConfirmModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        this.module = modifyConfirmModule;
        this.addOnSummaryFooterViewBinderProvider = jVar;
        this.accessibilityDAProvider = jVar2;
    }

    public static ModifyConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory create(ModifyConfirmModule modifyConfirmModule, j<WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model>> jVar, j<AddOnSummaryFooterAccessibilityViewBinder> jVar2) {
        return new ModifyConfirmModule_ProvideAddOnSummaryFooterViewBinderFactory(modifyConfirmModule, jVar, jVar2);
    }

    public static c<?, ?> provideAddOnSummaryFooterViewBinder(ModifyConfirmModule modifyConfirmModule, WiredDelegateAdapter<AddOnSummaryFooterViewBinder, AddOnSummaryFooterViewBinder.Model> wiredDelegateAdapter, AddOnSummaryFooterAccessibilityViewBinder addOnSummaryFooterAccessibilityViewBinder) {
        return (c) i.e(modifyConfirmModule.provideAddOnSummaryFooterViewBinder(wiredDelegateAdapter, addOnSummaryFooterAccessibilityViewBinder));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m304get() {
        return provideAddOnSummaryFooterViewBinder(this.module, (WiredDelegateAdapter) this.addOnSummaryFooterViewBinderProvider.get(), (AddOnSummaryFooterAccessibilityViewBinder) this.accessibilityDAProvider.get());
    }
}
