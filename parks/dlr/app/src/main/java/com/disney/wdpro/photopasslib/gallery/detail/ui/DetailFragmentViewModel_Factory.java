package com.disney.wdpro.photopasslib.gallery.detail.ui;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailFragmentViewModel_Factory implements tk0.e<DetailFragmentViewModel> {

    private static final class InstanceHolder {
        static final DetailFragmentViewModel_Factory INSTANCE = new DetailFragmentViewModel_Factory();

        private InstanceHolder() {
        }
    }

    public static DetailFragmentViewModel_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DetailFragmentViewModel newInstance() {
        return new DetailFragmentViewModel();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DetailFragmentViewModel m226get() {
        return newInstance();
    }
}
