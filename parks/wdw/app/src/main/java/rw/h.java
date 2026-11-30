package rw;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements jm0.e<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final d module;

    private h(d dVar, jm0.j<AuthenticationManager> jVar) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
    }

    public static h a(d dVar, jm0.j<AuthenticationManager> jVar) {
        return new h(dVar, jVar);
    }

    public static ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> c(d dVar, AuthenticationManager authenticationManager) {
        return (ModelMapper) jm0.i.e(dVar.d(authenticationManager));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> get() {
        return c(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
