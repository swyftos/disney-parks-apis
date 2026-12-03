package com.disney.dtss.unid;

import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import q6.i;
import q6.j;
import q6.k;
import q6.m;
import q6.p;
import q6.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class UnauthenticatedIdGsonSerializer implements q<c>, j<c> {
    UnauthenticatedIdGsonSerializer() {
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c b(k kVar, Type type, i iVar) throws JsonParseException {
        m mVarH = kVar.h();
        String strJ = mVarH.y("app").j();
        String strJ2 = mVarH.y("clientId").j();
        String strJ3 = mVarH.C("unid") ? mVarH.y("unid").j() : null;
        String strJ4 = mVarH.C("swid") ? mVarH.y("swid").j() : null;
        String strJ5 = mVarH.C("anon") ? mVarH.y("anon").j() : null;
        String strJ6 = mVarH.C("androidId") ? mVarH.y("androidId").j() : null;
        int iD = mVarH.C("vconsent") ? mVarH.y("vconsent").d() : c.a.UNKNOWN.b();
        boolean z4 = mVarH.y("expiredTTL").d() != 0;
        String strJ7 = mVarH.C("serial") ? mVarH.y("serial").j() : null;
        String strJ8 = mVarH.C("connectionType") ? mVarH.y("connectionType").j() : null;
        String strJ9 = mVarH.C("unidInstallId") ? mVarH.y("unidInstallId").j() : null;
        String strJ10 = mVarH.C("oneIdSdkVersion") ? mVarH.y("oneIdSdkVersion").j() : null;
        a aVar = new a();
        aVar.q(mVarH.y("sdk").d());
        aVar.j(mVarH.y("bootloader").j());
        aVar.k(mVarH.y("display").j());
        aVar.l(mVarH.y("hardware").j());
        aVar.m(mVarH.y("host").j());
        aVar.n(mVarH.y("id").j());
        aVar.o(mVarH.y("manufacturer").j());
        aVar.p(mVarH.y("product").j());
        aVar.r(strJ7);
        k kVarY = kVar.h().y("previous");
        b bVarA = kVarY != null ? b.a(kVarY.toString()) : null;
        c cVar = new c(strJ2, strJ3, strJ4, strJ6, c.a.a(iD), strJ, strJ9, strJ8, strJ10);
        cVar.o(strJ5);
        cVar.q(z4);
        cVar.p(aVar);
        cVar.r(bVarA);
        return cVar;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k a(c cVar, Type type, p pVar) {
        m mVar = new m();
        mVar.v("app", cVar.c());
        mVar.v("clientId", cVar.d());
        String strB = d.b();
        if (strB != null) {
            mVar.v("langCountry", strB);
        }
        mVar.u("debug", Integer.valueOf(cVar.g() ? 1 : 0));
        mVar.u("expiredTTL", Integer.valueOf(cVar.h() ? 1 : 0));
        mVar.u("vconsent", Integer.valueOf(cVar.n().b()));
        if (cVar.l() != null) {
            mVar.v("unid", cVar.l());
        }
        if (cVar.k() != null) {
            mVar.v("swid", cVar.k());
        }
        if (cVar.b() != null) {
            mVar.v("anon", cVar.b());
        }
        if (cVar.a() != null) {
            mVar.v("androidId", cVar.a());
        }
        mVar.v("connectionType", cVar.e());
        mVar.v("unidInstallId", cVar.m());
        mVar.u("sdk", Integer.valueOf(cVar.f().h()));
        mVar.v("bootloader", cVar.f().a());
        mVar.v("display", cVar.f().b());
        mVar.v("hardware", cVar.f().c());
        mVar.v("host", cVar.f().d());
        mVar.v("id", cVar.f().e());
        mVar.v("manufacturer", cVar.f().f());
        mVar.v("product", cVar.f().g());
        if (cVar.f() != null) {
            mVar.v("serial", cVar.f().i());
        }
        if (cVar.j() != null) {
            mVar.t("previous", b.f16160e.b().x(cVar.j()));
        }
        if (cVar.i() != null) {
            mVar.v("oneIdSdkVersion", cVar.i());
        }
        return mVar;
    }
}
