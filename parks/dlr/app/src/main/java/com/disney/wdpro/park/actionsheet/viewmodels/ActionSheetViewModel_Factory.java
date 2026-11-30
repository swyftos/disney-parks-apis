package com.disney.wdpro.park.actionsheet.viewmodels;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.park.actionsheet.DynamicActionSheetItemsProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class ActionSheetViewModel_Factory implements e<ActionSheetViewModel> {
    private final j<k> analyticsHelperProvider;
    private final j<DynamicActionSheetItemsProvider> dynamicActionSheetItemsProvider;

    private ActionSheetViewModel_Factory(j<k> jVar, j<DynamicActionSheetItemsProvider> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.dynamicActionSheetItemsProvider = jVar2;
    }

    public static ActionSheetViewModel_Factory create(j<k> jVar, j<DynamicActionSheetItemsProvider> jVar2) {
        return new ActionSheetViewModel_Factory(jVar, jVar2);
    }

    public static ActionSheetViewModel newInstance(k kVar, DynamicActionSheetItemsProvider dynamicActionSheetItemsProvider) {
        return new ActionSheetViewModel(kVar, dynamicActionSheetItemsProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActionSheetViewModel m2get() {
        return newInstance((k) this.analyticsHelperProvider.get(), (DynamicActionSheetItemsProvider) this.dynamicActionSheetItemsProvider.get());
    }
}
