package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MenuForSpecialHourRecyclerModelMapperUseCaseImpl_Factory implements e<MenuForSpecialHourRecyclerModelMapperUseCaseImpl> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<x> timeProvider;

    private MenuForSpecialHourRecyclerModelMapperUseCaseImpl_Factory(j<OppSession> jVar, j<OppTimeFormatter> jVar2, j<x> jVar3, j<MobileOrderCopyProvider> jVar4) {
        this.oppSessionProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.timeProvider = jVar3;
        this.copyProvider = jVar4;
    }

    public static MenuForSpecialHourRecyclerModelMapperUseCaseImpl_Factory create(j<OppSession> jVar, j<OppTimeFormatter> jVar2, j<x> jVar3, j<MobileOrderCopyProvider> jVar4) {
        return new MenuForSpecialHourRecyclerModelMapperUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MenuForSpecialHourRecyclerModelMapperUseCaseImpl newInstance(OppSession oppSession, OppTimeFormatter oppTimeFormatter, x xVar, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MenuForSpecialHourRecyclerModelMapperUseCaseImpl(oppSession, oppTimeFormatter, xVar, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MenuForSpecialHourRecyclerModelMapperUseCaseImpl m224get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (x) this.timeProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
