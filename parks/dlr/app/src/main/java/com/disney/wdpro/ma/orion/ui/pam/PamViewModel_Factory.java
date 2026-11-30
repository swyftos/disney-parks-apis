package com.disney.wdpro.ma.orion.ui.pam;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamViewModel_Factory implements e<PamViewModel> {

    private static final class InstanceHolder {
        static final PamViewModel_Factory INSTANCE = new PamViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static PamViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PamViewModel newInstance() {
        return new PamViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamViewModel m520get() {
        return newInstance();
    }
}
