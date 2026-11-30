package com.disney.wdpro.eservices_ui.resort.player;

import jm0.e;

/* JADX INFO: loaded from: classes3.dex */
public final class DTRFullScreenPlayerViewModel_Factory implements e<DTRFullScreenPlayerViewModel> {

    private static final class InstanceHolder {
        static final DTRFullScreenPlayerViewModel_Factory INSTANCE = new DTRFullScreenPlayerViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static DTRFullScreenPlayerViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DTRFullScreenPlayerViewModel newInstance() {
        return new DTRFullScreenPlayerViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DTRFullScreenPlayerViewModel m351get() {
        return newInstance();
    }
}
