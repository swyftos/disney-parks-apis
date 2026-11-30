package com.disney.wdpro.opp.dine.common.data.copy;

import android.content.Context;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderCopyProviderImpl_Factory implements e<MobileOrderCopyProviderImpl> {
    private final j<Context> contextProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<MobileOrderCopyRepository> repositoryProvider;

    private MobileOrderCopyProviderImpl_Factory(j<Context> jVar, j<DestinationCode> jVar2, j<MobileOrderCopyRepository> jVar3) {
        this.contextProvider = jVar;
        this.destinationCodeProvider = jVar2;
        this.repositoryProvider = jVar3;
    }

    public static MobileOrderCopyProviderImpl_Factory create(j<Context> jVar, j<DestinationCode> jVar2, j<MobileOrderCopyRepository> jVar3) {
        return new MobileOrderCopyProviderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileOrderCopyProviderImpl newInstance(Context context, DestinationCode destinationCode, MobileOrderCopyRepository mobileOrderCopyRepository) {
        return new MobileOrderCopyProviderImpl(context, destinationCode, mobileOrderCopyRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderCopyProviderImpl m998get() {
        return newInstance((Context) this.contextProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (MobileOrderCopyRepository) this.repositoryProvider.get());
    }
}
