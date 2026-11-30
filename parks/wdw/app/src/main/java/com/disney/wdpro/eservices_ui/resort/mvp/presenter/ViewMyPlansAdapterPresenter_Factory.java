package com.disney.wdpro.eservices_ui.resort.mvp.presenter;

import jm0.e;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewMyPlansAdapterPresenter_Factory implements e<ViewMyPlansAdapterPresenter> {

    private static final class InstanceHolder {
        static final ViewMyPlansAdapterPresenter_Factory INSTANCE = new ViewMyPlansAdapterPresenter_Factory();

        private InstanceHolder() {
        }
    }

    public static ViewMyPlansAdapterPresenter_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ViewMyPlansAdapterPresenter newInstance() {
        return new ViewMyPlansAdapterPresenter();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewMyPlansAdapterPresenter m347get() {
        return newInstance();
    }
}
