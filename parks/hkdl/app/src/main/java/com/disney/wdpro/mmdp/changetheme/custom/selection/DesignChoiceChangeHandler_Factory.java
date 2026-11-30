package com.disney.wdpro.mmdp.changetheme.custom.selection;

import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class DesignChoiceChangeHandler_Factory implements e<DesignChoiceChangeHandler> {
    private final j<DesignDeSelectionBehavior> deselectionBehaviorProvider;
    private final j<DesignSelectionBehavior> selectionBehaviorProvider;

    private DesignChoiceChangeHandler_Factory(j<DesignSelectionBehavior> jVar, j<DesignDeSelectionBehavior> jVar2) {
        this.selectionBehaviorProvider = jVar;
        this.deselectionBehaviorProvider = jVar2;
    }

    public static DesignChoiceChangeHandler_Factory create(j<DesignSelectionBehavior> jVar, j<DesignDeSelectionBehavior> jVar2) {
        return new DesignChoiceChangeHandler_Factory(jVar, jVar2);
    }

    public static DesignChoiceChangeHandler newInstance(DesignSelectionBehavior designSelectionBehavior, DesignDeSelectionBehavior designDeSelectionBehavior) {
        return new DesignChoiceChangeHandler(designSelectionBehavior, designDeSelectionBehavior);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DesignChoiceChangeHandler m21get() {
        return newInstance((DesignSelectionBehavior) this.selectionBehaviorProvider.get(), (DesignDeSelectionBehavior) this.deselectionBehaviorProvider.get());
    }
}
