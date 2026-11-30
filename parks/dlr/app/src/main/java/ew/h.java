package ew;

import com.disney.wdpro.hawkeye.domain.HawkeyeAssignableGuests;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: classes32.dex */
public final class h implements tk0.e<ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests>> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final d module;

    private h(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        this.module = dVar;
        this.authenticationManagerProvider = jVar;
    }

    public static h a(d dVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar) {
        return new h(dVar, jVar);
    }

    public static ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> c(d dVar, com.disney.wdpro.httpclient.authentication.f fVar) {
        return (ModelMapper) tk0.i.e(dVar.d(fVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ModelMapper<ProfileManager.ProfileDataEvent, HawkeyeAssignableGuests> get() {
        return c(this.module, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
    }
}
