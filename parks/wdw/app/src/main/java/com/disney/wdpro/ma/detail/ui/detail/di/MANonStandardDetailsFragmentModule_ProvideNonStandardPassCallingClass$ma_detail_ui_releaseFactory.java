package com.disney.wdpro.ma.detail.ui.detail.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes8.dex */
public final class MANonStandardDetailsFragmentModule_ProvideNonStandardPassCallingClass$ma_detail_ui_releaseFactory implements e<String> {
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideNonStandardPassCallingClass$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        this.module = mANonStandardDetailsFragmentModule;
    }

    public static MANonStandardDetailsFragmentModule_ProvideNonStandardPassCallingClass$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return new MANonStandardDetailsFragmentModule_ProvideNonStandardPassCallingClass$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule);
    }

    public static String provideNonStandardPassCallingClass$ma_detail_ui_release(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return (String) i.e(mANonStandardDetailsFragmentModule.provideNonStandardPassCallingClass$ma_detail_ui_release());
    }

    public String get() {
        return provideNonStandardPassCallingClass$ma_detail_ui_release(this.module);
    }
}
