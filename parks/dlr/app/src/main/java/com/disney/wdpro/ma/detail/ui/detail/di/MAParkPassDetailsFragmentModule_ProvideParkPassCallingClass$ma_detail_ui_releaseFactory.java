package com.disney.wdpro.ma.detail.ui.detail.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAParkPassDetailsFragmentModule_ProvideParkPassCallingClass$ma_detail_ui_releaseFactory implements e<String> {
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideParkPassCallingClass$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        this.module = mAParkPassDetailsFragmentModule;
    }

    public static MAParkPassDetailsFragmentModule_ProvideParkPassCallingClass$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return new MAParkPassDetailsFragmentModule_ProvideParkPassCallingClass$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule);
    }

    public static String provideParkPassCallingClass$ma_detail_ui_release(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return (String) i.e(mAParkPassDetailsFragmentModule.provideParkPassCallingClass$ma_detail_ui_release());
    }

    public String get() {
        return provideParkPassCallingClass$ma_detail_ui_release(this.module);
    }
}
