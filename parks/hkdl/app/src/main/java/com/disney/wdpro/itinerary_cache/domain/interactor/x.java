package com.disney.wdpro.itinerary_cache.domain.interactor;

import android.app.Application;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Singleton;
import mw.e2;
import mw.f2;
import mw.h2;
import mw.p1;
import mw.r1;
import mw.t1;
import mw.v1;
import mw.x1;
import mw.z1;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class x {
    private Application application;

    public x(Application application) {
        this.application = application;
    }

    public a A(d1 d1Var) {
        return d1Var;
    }

    public a B(f1 f1Var) {
        return f1Var;
    }

    @Singleton
    public x1 C(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.s();
    }

    @Singleton
    public z1 D(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.t();
    }

    public a E(j1 j1Var) {
        return j1Var;
    }

    public e2 F(ProxyFactory proxyFactory, f2 f2Var) {
        return (e2) proxyFactory.createProxy(f2Var);
    }

    public a G(m1 m1Var) {
        return m1Var;
    }

    @Singleton
    public h2 H(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.u();
    }

    @Singleton
    public mw.a a(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.e();
    }

    public a b(c cVar) {
        return cVar;
    }

    @Singleton
    public mw.c c(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.f();
    }

    public a d(g gVar) {
        return gVar;
    }

    @Singleton
    public mw.h e(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.g();
    }

    public a f(m mVar) {
        return mVar;
    }

    @Singleton
    public mw.j g(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.i();
    }

    public a h(p pVar) {
        return pVar;
    }

    @Singleton
    public mw.l i(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.j();
    }

    public a j(s sVar) {
        return sVar;
    }

    @Singleton
    public mw.n k(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.k();
    }

    public mw.r l(ProxyFactory proxyFactory, v vVar) {
        return (mw.r) proxyFactory.createProxy(vVar);
    }

    @Singleton
    public mw.u m(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.l();
    }

    @Singleton
    public ItineraryDatabase n() {
        return (ItineraryDatabase) androidx.room.x.a(this.application, ItineraryDatabase.class, "itinerary_cache").e().d();
    }

    @Singleton
    public mw.f o(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.h();
    }

    public a p(j jVar) {
        return jVar;
    }

    @Singleton
    public mw.l1 q(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.m();
    }

    @Singleton
    public mw.n1 r(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.n();
    }

    public a s(r0 r0Var) {
        return r0Var;
    }

    @Singleton
    public p1 t(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.o();
    }

    public a u(u0 u0Var) {
        return u0Var;
    }

    @Singleton
    public r1 v(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.p();
    }

    public a w(x0 x0Var) {
        return x0Var;
    }

    @Singleton
    public t1 x(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.q();
    }

    public a y(a1 a1Var) {
        return a1Var;
    }

    @Singleton
    public v1 z(ItineraryDatabase itineraryDatabase) {
        return itineraryDatabase.r();
    }
}
