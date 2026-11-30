package rw;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements jm0.e<com.disney.wdpro.hawkeye.domain.guest.repository.a> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<MADispatchers> dispatchersProvider;
    private final jm0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> mapperProvider;
    private final d module;
    private final jm0.j<StickyEventBus> ottoBusProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;

    private f(d dVar, jm0.j<AuthenticationManager> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<MADispatchers> jVar4, jm0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> jVar5) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
        this.ottoBusProvider = jVar2;
        this.profileManagerProvider = jVar3;
        this.dispatchersProvider = jVar4;
        this.mapperProvider = jVar5;
    }

    public static f a(d dVar, jm0.j<AuthenticationManager> jVar, jm0.j<StickyEventBus> jVar2, jm0.j<ProfileManager> jVar3, jm0.j<MADispatchers> jVar4, jm0.j<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> jVar5) {
        return new f(dVar, jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static com.disney.wdpro.hawkeye.domain.guest.repository.a c(d dVar, AuthenticationManager authenticationManager, StickyEventBus stickyEventBus, ProfileManager profileManager, MADispatchers mADispatchers, ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> modelMapper) {
        return (com.disney.wdpro.hawkeye.domain.guest.repository.a) jm0.i.e(dVar.b(authenticationManager, stickyEventBus, profileManager, mADispatchers, modelMapper));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.hawkeye.domain.guest.repository.a get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get(), (StickyEventBus) this.ottoBusProvider.get(), (ProfileManager) this.profileManagerProvider.get(), (MADispatchers) this.dispatchersProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}
