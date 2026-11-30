package com.disney.wdpro.opp.dine.review.util;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.config.SipAndSavorConfigRepository;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class SipAndSavorManagerImpl_Factory implements e<SipAndSavorManagerImpl> {
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<SipAndSavorConfigRepository> sipAndSavorConfigRepositoryProvider;

    private SipAndSavorManagerImpl_Factory(j<MobileOrderCopyProvider> jVar, j<SipAndSavorConfigRepository> jVar2, j<OppSession> jVar3) {
        this.mobileOrderCopyProvider = jVar;
        this.sipAndSavorConfigRepositoryProvider = jVar2;
        this.oppSessionProvider = jVar3;
    }

    public static SipAndSavorManagerImpl_Factory create(j<MobileOrderCopyProvider> jVar, j<SipAndSavorConfigRepository> jVar2, j<OppSession> jVar3) {
        return new SipAndSavorManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static SipAndSavorManagerImpl newInstance(MobileOrderCopyProvider mobileOrderCopyProvider, SipAndSavorConfigRepository sipAndSavorConfigRepository, OppSession oppSession) {
        return new SipAndSavorManagerImpl(mobileOrderCopyProvider, sipAndSavorConfigRepository, oppSession);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SipAndSavorManagerImpl m420get() {
        return newInstance((MobileOrderCopyProvider) this.mobileOrderCopyProvider.get(), (SipAndSavorConfigRepository) this.sipAndSavorConfigRepositoryProvider.get(), (OppSession) this.oppSessionProvider.get());
    }
}
