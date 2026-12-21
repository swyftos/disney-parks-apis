package com.disney.dtss.unid;

import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import p165m6.i;
import p165m6.j;
import p165m6.k;
import p165m6.m;
import p165m6.p;
import p165m6.q;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class UnauthenticatedIdGsonSerializer implements q<c>, j<c> {
    UnauthenticatedIdGsonSerializer() {
    }

    @Override // p165m6.j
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
        boolean z10 = mVarH.y("expiredTTL").d() != 0;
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
        cVar.q(z10);
        cVar.p(aVar);
        cVar.r(bVarA);
        return cVar;
    }

    @Override // p165m6.q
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
            mVar.t("previous", b.f25638e.b().y(cVar.j()));
        }
        if (cVar.i() != null) {
            mVar.v("oneIdSdkVersion", cVar.i());
        }
        return mVar;
    }
}
