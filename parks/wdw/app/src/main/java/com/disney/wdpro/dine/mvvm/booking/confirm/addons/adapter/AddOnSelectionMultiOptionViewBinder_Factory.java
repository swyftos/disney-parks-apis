package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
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
    public AddOnSelectionMultiOptionViewBinder m148get() {
        return newInstance((AddOnSelectionViewBinder.AddOnSelectionOptionListener) this.selectionListenerProvider.get());
    }
}
