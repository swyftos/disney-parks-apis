package com.disney.wdpro.ma.detail.ui.detail.standard;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsViewTypeFactory_Factory implements dl0.e<MAParkPassDetailsViewTypeFactory> {
    private final j<Context> contextProvider;
    private final j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> guestsMapperProvider;
    private final j<MADetailsTimeViewTypesProvider> timeViewTypesProvider;

    private MAParkPassDetailsViewTypeFactory_Factory(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsTimeViewTypesProvider> jVar3) {
        this.contextProvider = jVar;
        this.guestsMapperProvider = jVar2;
        this.timeViewTypesProvider = jVar3;
    }

    public static MAParkPassDetailsViewTypeFactory_Factory create(j<Context> jVar, j<EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper> jVar2, j<MADetailsTimeViewTypesProvider> jVar3) {
        return new MAParkPassDetailsViewTypeFactory_Factory(jVar, jVar2, jVar3);
    }

    public static MAParkPassDetailsViewTypeFactory newInstance(Context context, EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider) {
        return new MAParkPassDetailsViewTypeFactory(context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsTimeViewTypesProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAParkPassDetailsViewTypeFactory m139get() {
        return newInstance((Context) this.contextProvider.get(), (EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper) this.guestsMapperProvider.get(), (MADetailsTimeViewTypesProvider) this.timeViewTypesProvider.get());
    }
}
