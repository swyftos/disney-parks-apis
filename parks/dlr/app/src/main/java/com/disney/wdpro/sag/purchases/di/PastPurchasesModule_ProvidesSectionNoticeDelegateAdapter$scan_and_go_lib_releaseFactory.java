package com.disney.wdpro.sag.purchases.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.common.adapter.ScanAndGoSectionNoticeDelegateAdapter;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class PastPurchasesModule_ProvidesSectionNoticeDelegateAdapter$scan_and_go_lib_releaseFactory implements e<c<?, ?>> {
    private final PastPurchasesModule module;
    private final j<ScanAndGoSectionNoticeDelegateAdapter> sectionNoticeDelegateAdapterProvider;

    private PastPurchasesModule_ProvidesSectionNoticeDelegateAdapter$scan_and_go_lib_releaseFactory(PastPurchasesModule pastPurchasesModule, j<ScanAndGoSectionNoticeDelegateAdapter> jVar) {
        this.module = pastPurchasesModule;
        this.sectionNoticeDelegateAdapterProvider = jVar;
    }

    public static PastPurchasesModule_ProvidesSectionNoticeDelegateAdapter$scan_and_go_lib_releaseFactory create(PastPurchasesModule pastPurchasesModule, j<ScanAndGoSectionNoticeDelegateAdapter> jVar) {
        return new PastPurchasesModule_ProvidesSectionNoticeDelegateAdapter$scan_and_go_lib_releaseFactory(pastPurchasesModule, jVar);
    }

    public static c<?, ?> providesSectionNoticeDelegateAdapter$scan_and_go_lib_release(PastPurchasesModule pastPurchasesModule, ScanAndGoSectionNoticeDelegateAdapter scanAndGoSectionNoticeDelegateAdapter) {
        return (c) i.e(pastPurchasesModule.providesSectionNoticeDelegateAdapter$scan_and_go_lib_release(scanAndGoSectionNoticeDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m279get() {
        return providesSectionNoticeDelegateAdapter$scan_and_go_lib_release(this.module, (ScanAndGoSectionNoticeDelegateAdapter) this.sectionNoticeDelegateAdapterProvider.get());
    }
}
