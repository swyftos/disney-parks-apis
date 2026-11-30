package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnSelectionMultiOptionViewBinder_Factory implements e<AddOnSelectionMultiOptionViewBinder> {
    private final j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> selectionListenerProvider;

    private AddOnSelectionMultiOptionViewBinder_Factory(j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> jVar) {
        this.selectionListenerProvider = jVar;
    }

    public static AddOnSelectionMultiOptionViewBinder_Factory create(j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> jVar) {
        return new AddOnSelectionMultiOptionViewBinder_Factory(jVar);
    }

    public static AddOnSelectionMultiOptionViewBinder newInstance(AddOnSelectionViewBinder.AddOnSelectionOptionListener addOnSelectionOptionListener) {
        return new AddOnSelectionMultiOptionViewBinder(addOnSelectionOptionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSelectionMultiOptionViewBinder m109get() {
        return newInstance((AddOnSelectionViewBinder.AddOnSelectionOptionListener) this.selectionListenerProvider.get());
    }
}
