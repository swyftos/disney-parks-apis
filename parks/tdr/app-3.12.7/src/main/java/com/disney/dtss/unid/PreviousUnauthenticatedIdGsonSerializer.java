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
class PreviousUnauthenticatedIdGsonSerializer implements q<b>, j<b> {
    PreviousUnauthenticatedIdGsonSerializer() {
    }

    @Override // p165m6.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b b(k kVar, Type type, i iVar) throws JsonParseException {
        m mVarH = kVar.h();
        return new b(mVarH.C("unid") ? mVarH.y("unid").j() : null, mVarH.C("swid") ? mVarH.y("swid").j() : null, mVarH.C("androidId") ? mVarH.y("androidId").j() : null, c.a.a(mVarH.C("vconsent") ? mVarH.y("vconsent").d() : c.a.UNKNOWN.b()));
    }

    @Override // p165m6.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k a(b bVar, Type type, p pVar) {
        m mVar = new m();
        if (bVar.d() != null) {
            mVar.v("unid", bVar.d());
        }
        if (bVar.c() != null) {
            mVar.v("swid", bVar.c());
        }
        if (bVar.b() != null) {
            mVar.v("androidId", bVar.b());
        }
        if (bVar.e() != null) {
            mVar.u("vconsent", Integer.valueOf(bVar.e().b()));
        }
        if (bVar.d() == null && bVar.c() == null && bVar.b() == null && bVar.e() == c.a.UNKNOWN) {
            return mVar;
        }
        mVar.u("vconsent", Integer.valueOf(bVar.e().b()));
        return mVar;
    }
}
