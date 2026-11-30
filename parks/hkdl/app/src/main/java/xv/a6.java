package xv;

import android.content.Context;
import com.disney.wdpro.commons.config.model.RemoteConfigEnvironment;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.service.model.ProfileEnvironment;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a6 {
    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    AuthEnvironment a(jw.f fVar) {
        return fVar;
    }

    @Singleton
    c10.b b(jw.f fVar) {
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    com.disney.wdpro.commons.j c(jw.f fVar) {
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    ln0.j d(jw.f fVar) {
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    FacilityEnvironment e(jw.f fVar) {
        return fVar;
    }

    @Singleton
    jw.f f(com.disney.wdpro.commons.settings.b bVar) {
        return (jw.f) bVar.e();
    }

    @Singleton
    jw.j g(Context context, com.disney.wdpro.commons.n nVar) {
        return (jw.j) new jw.j(context, nVar).f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    com.disney.wdpro.commons.settings.b h(Context context, jw.j jVar, ap.f fVar, jw.g gVar) {
        return new com.disney.wdpro.commons.settings.b(context, jVar, jw.f.class, gVar, fVar.b("environments.bin"));
    }

    @Singleton
    com.disney.wdpro.park.hubcampaign.b0 i(jw.f fVar) {
        return fVar;
    }

    @Singleton
    x20.c j(jw.f fVar) {
        return fVar;
    }

    @Singleton
    y20.t k(jw.f fVar) {
        return fVar;
    }

    @Singleton
    y20.u l(jw.j jVar) {
        return jVar;
    }

    @Singleton
    z10.c m(jw.f fVar) {
        return fVar;
    }

    @Singleton
    ProfileEnvironment n(jw.f fVar) {
        return fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    com.disney.wdpro.commons.settings.c o(jw.j jVar) {
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    com.disney.wdpro.commons.settings.d p(jw.j jVar) {
        return jVar;
    }

    @Singleton
    com.disney.wdpro.park.fragments.r4 q() {
        return new jw.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Singleton
    RemoteConfigEnvironment r(jw.f fVar) {
        return fVar;
    }

    @Singleton
    z10.b s(jw.f fVar) {
        return fVar;
    }
}
