package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyRepository;
import com.disney.wdpro.opp.dine.util.MenuFooterDisclaimerMapper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MenuRecyclerModelMapperUseCaseImpl_Factory implements e<MenuRecyclerModelMapperUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<MenuFooterDisclaimerMapper> menuFooterDisclaimerMapperProvider;
    private final j<MobileOrderCopyRepository> mobileOrderCopyRepositoryProvider;
    private final j<MobileOrderLiveConfigurations> mobileOrderLiveConfigurationsProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private MenuRecyclerModelMapperUseCaseImpl_Factory(j<OppSession> jVar, j<OppTimeFormatter> jVar2, j<MobileOrderLiveConfigurations> jVar3, j<MenuFooterDisclaimerMapper> jVar4, j<OppConfiguration> jVar5, j<MobileOrderCopyRepository> jVar6, j<MobileOrderCopyProvider> jVar7) {
        this.oppSessionProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.mobileOrderLiveConfigurationsProvider = jVar3;
        this.menuFooterDisclaimerMapperProvider = jVar4;
        this.oppConfigurationProvider = jVar5;
        this.mobileOrderCopyRepositoryProvider = jVar6;
        this.copyProvider = jVar7;
    }

    public static MenuRecyclerModelMapperUseCaseImpl_Factory create(j<OppSession> jVar, j<OppTimeFormatter> jVar2, j<MobileOrderLiveConfigurations> jVar3, j<MenuFooterDisclaimerMapper> jVar4, j<OppConfiguration> jVar5, j<MobileOrderCopyRepository> jVar6, j<MobileOrderCopyProvider> jVar7) {
        return new MenuRecyclerModelMapperUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MenuRecyclerModelMapperUseCaseImpl newInstance(OppSession oppSession, OppTimeFormatter oppTimeFormatter, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, MenuFooterDisclaimerMapper menuFooterDisclaimerMapper, OppConfiguration oppConfiguration, MobileOrderCopyRepository mobileOrderCopyRepository, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MenuRecyclerModelMapperUseCaseImpl(oppSession, oppTimeFormatter, mobileOrderLiveConfigurations, menuFooterDisclaimerMapper, oppConfiguration, mobileOrderCopyRepository, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuRecyclerModelMapperUseCaseImpl m225get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderLiveConfigurations) this.mobileOrderLiveConfigurationsProvider.get(), (MenuFooterDisclaimerMapper) this.menuFooterDisclaimerMapperProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderCopyRepository) this.mobileOrderCopyRepositoryProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
