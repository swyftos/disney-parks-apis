package com.braze.models.response;

import com.braze.managers.d1;
import com.braze.managers.h1;
import com.braze.managers.r;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.requests.o;
import com.braze.requests.w;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f14852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f14853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f14854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f14855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InAppMessageBase f14856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f14857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f14858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f14859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final JSONArray f14860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f14861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f14862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f14863n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f14864o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final JSONObject f14865p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d1 f14866q;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o oVar, com.braze.communication.d dVar, r rVar) throws NoWhenBranchMatchedException {
        d bVar;
        c cVar;
        m mVar;
        super(oVar, dVar);
        t.f(oVar, "request");
        t.f(dVar, "connectionResult");
        t.f(rVar, "brazeManager");
        JSONObject jSONObject = dVar.f14265c;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.f14852c = jSONObject;
        t.f(jSONObject, "jsonObject");
        t.f(oVar, "request");
        String optionalString = JsonUtils.getOptionalString(jSONObject, "error");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_error");
        if (jSONObjectOptJSONObject != null) {
            bVar = new h(oVar, jSONObjectOptJSONObject.optInt("error_code", -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject, "reason"), optionalString);
        } else if (t.a(optionalString, "invalid_api_key")) {
            bVar = new e(optionalString, oVar);
        } else {
            bVar = optionalString != null ? new b(optionalString, oVar) : null;
        }
        this.f14853d = bVar;
        t.f(jSONObject, "jsonObject");
        t.f(oVar, "request");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("optional_auth_error");
        this.f14854e = jSONObjectOptJSONObject2 != null ? new i(oVar, jSONObjectOptJSONObject2.optInt("error_code", -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject2, "reason")) : null;
        this.f14860k = jSONObject.optJSONArray("feature_flags");
        this.f14864o = jSONObject.optLong("last_sync_at", -1L);
        this.f14865p = jSONObject.optJSONObject("banners");
        if (bVar == null && (oVar instanceof com.braze.requests.f)) {
            try {
                cVar = new c(jSONObject);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: U2.a
                    public final Object invoke() {
                        return com.braze.models.response.g.a(this.f4488a);
                    }
                }, 4, (Object) null);
                cVar = null;
            }
        } else {
            cVar = null;
        }
        this.f14855f = cVar;
        ArrayList arrayListA = com.braze.triggers.utils.c.f15490a.a(this.f14852c.optJSONArray("triggers"), rVar);
        this.f14857h = arrayListA;
        if (arrayListA != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: U2.b
                public final Object invoke() {
                    return com.braze.models.response.g.b(this.f4489a);
                }
            }, 6, (Object) null);
        }
        final JSONObject jSONObjectOptJSONObject3 = this.f14852c.optJSONObject("config");
        if (jSONObjectOptJSONObject3 != null) {
            try {
                mVar = new m(jSONObjectOptJSONObject3);
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: U2.c
                        public final Object invoke() {
                            return com.braze.models.response.g.a(jSONObjectOptJSONObject3);
                        }
                    }, 6, (Object) null);
                } catch (Exception e6) {
                    e = e6;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: U2.d
                        public final Object invoke() {
                            return com.braze.models.response.g.b(jSONObjectOptJSONObject3);
                        }
                    }, 4, (Object) null);
                }
            } catch (Exception e7) {
                e = e7;
                mVar = null;
            }
        } else {
            mVar = null;
        }
        this.f14858i = mVar;
        this.f14856g = com.braze.triggers.utils.c.a(this.f14852c.optJSONObject("templated_message"), rVar);
        JSONArray jSONArrayOptJSONArray = this.f14852c.optJSONArray("geofences");
        this.f14859j = jSONArrayOptJSONArray != null ? com.braze.support.o.a(jSONArrayOptJSONArray) : null;
        if (oVar instanceof com.braze.requests.h) {
            this.f14861l = JsonUtils.getOptionalString(this.f14852c, "mite");
            this.f14862m = JsonUtils.getOptionalString(this.f14852c, "host");
            this.f14863n = JsonUtils.getOptionalString(this.f14852c, "auth");
        } else {
            this.f14861l = null;
            this.f14862m = null;
            this.f14863n = null;
        }
        this.f14866q = oVar instanceof w ? h1.f14607k.a(this.f14852c, true) : null;
    }

    public static final String a(g gVar) {
        return "Encountered Exception processing Content Cards response: " + gVar.f14852c;
    }

    public static final String b(g gVar) {
        return "Found " + gVar.f14857h.size() + " triggered actions in server response.";
    }

    public static final String a(JSONObject jSONObject) {
        return "Got server config: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public static final String b(JSONObject jSONObject) {
        return "Encountered Exception processing server config: " + jSONObject;
    }
}
