package jy;

import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<com.disney.wdpro.hawkeye.domain.guest.usecase.d> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<MADispatchers> maDispatchersProvider;
    private final a module;
    private final jm0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> profileInformationToGuestMapperProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<StickyEventBus> stickyEventBusProvider;

    private d(a aVar, jm0.j<MADispatchers> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> jVar5) {
        this.module = aVar;
        this.maDispatchersProvider = jVar;
        this.stickyEventBusProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileInformationToGuestMapperProvider = jVar5;
    }

    public static d a(a aVar, jm0.j<MADispatchers> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest>> jVar5) {
        return new d(aVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.usecase.d c(a aVar, MADispatchers mADispatchers, StickyEventBus stickyEventBus, ProfileManager profileManager, AuthenticationManager authenticationManager, ModelMapper<com.disney.wdpro.hawkeye.domain.guest.usecase.l, HawkeyeAssignableGuestsInfo.Guest> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.guest.usecase.d) jm0.i.e(aVar.c(mADispatchers, stickyEventBus, profileManager, authenticationManager, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.usecase.d get() {
        return c(this.module, (MADispatchers) this.maDispatchersProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ModelMapper) this.profileInformationToGuestMapperProvider.get());
    }
}
