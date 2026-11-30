package ew;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes32.dex */
public final class f implements tk0.e<com.disney.wdpro.hawkeye.domain.guest.repository.a> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<MADispatchers> dispatchersProvider;
    private final tk0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> mapperProvider;
    private final d module;
    private final tk0.j<StickyEventBus> ottoBusProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;

    private f(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<MADispatchers> jVar4, tk0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> jVar5) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
        this.ottoBusProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.dispatchersProvider = jVar4;
        this.mapperProvider = jVar5;
    }

    public static f a(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar, tk0.j<StickyEventBus> jVar2, tk0.j<ProfileManager> jVar3, tk0.j<MADispatchers> jVar4, tk0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> jVar5) {
        return new f(dVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.a c(d dVar, com.disney.wdpro.httpclient.authentication.f fVar, StickyEventBus stickyEventBus, ProfileManager profileManager, MADispatchers mADispatchers, ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.a) tk0.i.e(dVar.b(fVar, stickyEventBus, profileManager, mADispatchers, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.a get() {
        return c(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (StickyEventBus) this.ottoBusProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
