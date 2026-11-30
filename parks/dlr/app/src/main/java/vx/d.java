package vx;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.d> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<MADispatchers> maDispatchersProvider;
    private final a module;
    private final tk0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> profileInformationToGuestMapperProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<StickyEventBus> stickyEventBusProvider;

    private d(a aVar, tk0.j<MADispatchers> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> jVar5) {
        this.module = aVar;
        this.maDispatchersProvider = jVar;
        this.stickyEventBusProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileInformationToGuestMapperProvider = jVar5;
    }

    public static d a(a aVar, tk0.j<MADispatchers> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> jVar5) {
        return new d(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.d c(a aVar, MADispatchers mADispatchers, StickyEventBus stickyEventBus, ProfileManager profileManager, com.disney.wdpro.httpclient.authentication.f fVar, ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.d) tk0.i.e(aVar.c(mADispatchers, stickyEventBus, profileManager, fVar, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.d get() {
        return c(this.module, (MADispatchers) this.maDispatchersProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (ModelMapper) this.profileInformationToGuestMapperProvider.get());
    }
}
