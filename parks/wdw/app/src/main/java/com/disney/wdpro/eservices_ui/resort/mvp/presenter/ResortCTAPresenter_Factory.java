package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import jm0.e;

/* JADX INFO: loaded from: classes3.dex */
public final class ResortCTAPresenter_Factory implements e<ResortCTAPresenter> {

    private static final class InstanceHolder {
        static final ResortCTAPresenter_Factory INSTANCE = new ResortCTAPresenter_Factory();

        private InstanceHolder() {
        }
    }

    public static ResortCTAPresenter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ResortCTAPresenter newInstance() {
        return new ResortCTAPresenter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortCTAPresenter m343get() {
        return newInstance();
    }
}
