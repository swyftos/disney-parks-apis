package com.disney.wdpro.family_and_friends_ui.ui.view;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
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
    public ProgressDialogFragment.ProgressDialogManager m142get() {
        return newInstance();
    }
}
