package com.disney.wdpro.park.actionsheet.viewmodels;

import com.disney.wdpro.park.actionsheet.DynamicActionSheetItemsProvider;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class ActionSheetViewModel_Factory implements e<ActionSheetViewModel> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<DynamicActionSheetItemsProvider> dynamicActionSheetItemsProvider;

    private ActionSheetViewModel_Factory(j<qm.j> jVar, j<DynamicActionSheetItemsProvider> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.dynamicActionSheetItemsProvider = jVar2;
    }

    public static ActionSheetViewModel_Factory create(j<qm.j> jVar, j<DynamicActionSheetItemsProvider> jVar2) {
        return new ActionSheetViewModel_Factory(jVar, jVar2);
    }

    public static ActionSheetViewModel newInstance(qm.j jVar, DynamicActionSheetItemsProvider dynamicActionSheetItemsProvider) {
        return new ActionSheetViewModel(jVar, dynamicActionSheetItemsProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ActionSheetViewModel m290get() {
        return newInstance((qm.j) this.analyticsHelperProvider.get(), (DynamicActionSheetItemsProvider) this.dynamicActionSheetItemsProvider.get());
    }
}
