package com.disney.wdpro.base_sales_ui_lib.fragments;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ProgressDialogFragment_ProgressDialogManager_Factory implements tk0.e<ProgressDialogFragment.ProgressDialogManager> {

    private static final class InstanceHolder {
        static final ProgressDialogFragment_ProgressDialogManager_Factory INSTANCE = new ProgressDialogFragment_ProgressDialogManager_Factory();

        private InstanceHolder() {
        }
    }

    public static ProgressDialogFragment_ProgressDialogManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ProgressDialogFragment.ProgressDialogManager newInstance() {
        return new ProgressDialogFragment.ProgressDialogManager();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProgressDialogFragment.ProgressDialogManager m242get() {
        return newInstance();
    }
}
