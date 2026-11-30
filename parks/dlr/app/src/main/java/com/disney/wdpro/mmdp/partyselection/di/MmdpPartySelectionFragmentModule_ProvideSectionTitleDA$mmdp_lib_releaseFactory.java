package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.mmdp.common.adapter.SectionTitleDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpPartySelectionFragmentModule_ProvideSectionTitleDA$mmdp_lib_releaseFactory implements e<c<?, ?>> {
    private final MmdpPartySelectionFragmentModule module;
    private final j<SectionTitleDA> sectionTitleDaProvider;

    private MmdpPartySelectionFragmentModule_ProvideSectionTitleDA$mmdp_lib_releaseFactory(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SectionTitleDA> jVar) {
        this.module = mmdpPartySelectionFragmentModule;
        this.sectionTitleDaProvider = jVar;
    }

    public static MmdpPartySelectionFragmentModule_ProvideSectionTitleDA$mmdp_lib_releaseFactory create(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, j<SectionTitleDA> jVar) {
        return new MmdpPartySelectionFragmentModule_ProvideSectionTitleDA$mmdp_lib_releaseFactory(mmdpPartySelectionFragmentModule, jVar);
    }

    public static c<?, ?> provideSectionTitleDA$mmdp_lib_release(MmdpPartySelectionFragmentModule mmdpPartySelectionFragmentModule, SectionTitleDA sectionTitleDA) {
        return (c) i.e(mmdpPartySelectionFragmentModule.provideSectionTitleDA$mmdp_lib_release(sectionTitleDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m274get() {
        return provideSectionTitleDA$mmdp_lib_release(this.module, (SectionTitleDA) this.sectionTitleDaProvider.get());
    }
}
