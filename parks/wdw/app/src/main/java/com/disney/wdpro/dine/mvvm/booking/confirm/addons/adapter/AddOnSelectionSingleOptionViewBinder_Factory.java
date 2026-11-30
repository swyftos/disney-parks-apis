package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AddOnSelectionSingleOptionViewBinder_Factory implements e<AddOnSelectionSingleOptionViewBinder> {
    private final j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> selectionListenerProvider;

    private AddOnSelectionSingleOptionViewBinder_Factory(j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> jVar) {
        this.selectionListenerProvider = jVar;
    }

    public static AddOnSelectionSingleOptionViewBinder_Factory create(j<AddOnSelectionViewBinder.AddOnSelectionOptionListener> jVar) {
        return new AddOnSelectionSingleOptionViewBinder_Factory(jVar);
    }

    public static AddOnSelectionSingleOptionViewBinder newInstance(AddOnSelectionViewBinder.AddOnSelectionOptionListener addOnSelectionOptionListener) {
        return new AddOnSelectionSingleOptionViewBinder(addOnSelectionOptionListener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AddOnSelectionSingleOptionViewBinder m149get() {
        return newInstance((AddOnSelectionViewBinder.AddOnSelectionOptionListener) this.selectionListenerProvider.get());
    }
}
