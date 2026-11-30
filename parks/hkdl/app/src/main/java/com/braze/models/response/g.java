package com.braze.models.response;

import com.baidu.mapapi.SDKInitializer;
import com.braze.managers.c1;
import com.braze.managers.q;
import com.braze.managers.y0;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.requests.v;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g extends a {
    public final JSONObject c;
    public final d d;
    public final i e;
    public final c f;
    public final InAppMessageBase g;
    public final ArrayList h;
    public final m i;
    public final ArrayList j;
    public final JSONArray k;
    public final String l;
    public final long m;
    public final JSONObject n;
    public final y0 o;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.braze.requests.n nVar, com.braze.communication.d dVar, q qVar) throws NoWhenBranchMatchedException {
        d bVar;
        c cVar;
        m mVar;
        super(nVar, dVar);
        Intrinsics.checkNotNullParameter(nVar, "request");
        Intrinsics.checkNotNullParameter(dVar, "connectionResult");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        JSONObject jSONObject = dVar.c;
        jSONObject = jSONObject == null ? new JSONObject() : jSONObject;
        this.c = jSONObject;
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        Intrinsics.checkNotNullParameter(nVar, "request");
        String optionalString = JsonUtils.getOptionalString(jSONObject, "error");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_error");
        if (jSONObjectOptJSONObject != null) {
            bVar = new h(nVar, jSONObjectOptJSONObject.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject, "reason"), optionalString);
        } else if (Intrinsics.areEqual(optionalString, "invalid_api_key")) {
            bVar = new e(optionalString, nVar);
        } else {
            bVar = optionalString != null ? new b(optionalString, nVar) : null;
        }
        this.d = bVar;
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        Intrinsics.checkNotNullParameter(nVar, "request");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("optional_auth_error");
        this.e = jSONObjectOptJSONObject2 != null ? new i(nVar, jSONObjectOptJSONObject2.optInt(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject2, "reason")) : null;
        this.k = jSONObject.optJSONArray("feature_flags");
        this.m = jSONObject.optLong("last_sync_at", -1L);
        this.n = jSONObject.optJSONObject("banners");
        if (bVar == null && (nVar instanceof com.braze.requests.e)) {
            try {
                cVar = new c(jSONObject);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: of.a
                    public final Object invoke() {
                        return com.braze.models.response.g.a(this.a);
                    }
                }, 4, (Object) null);
                cVar = null;
            }
        } else {
            cVar = null;
        }
        this.f = cVar;
        ArrayList arrayListA = com.braze.triggers.utils.c.a.a(this.c.optJSONArray("triggers"), qVar);
        this.h = arrayListA;
        if (arrayListA != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: of.b
                public final Object invoke() {
                    return com.braze.models.response.g.b(this.a);
                }
            }, 6, (Object) null);
        }
        final JSONObject jSONObjectOptJSONObject3 = this.c.optJSONObject("config");
        if (jSONObjectOptJSONObject3 != null) {
            try {
                mVar = new m(jSONObjectOptJSONObject3);
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Function0() { // from class: of.c
                        public final Object invoke() {
                            return com.braze.models.response.g.a(jSONObjectOptJSONObject3);
                        }
                    }, 6, (Object) null);
                } catch (Exception e2) {
                    e = e2;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: of.d
                        public final Object invoke() {
                            return com.braze.models.response.g.b(jSONObjectOptJSONObject3);
                        }
                    }, 4, (Object) null);
                }
            } catch (Exception e3) {
                e = e3;
                mVar = null;
            }
        } else {
            mVar = null;
        }
        this.i = mVar;
        this.g = com.braze.triggers.utils.c.a(this.c.optJSONObject("templated_message"), qVar);
        JSONArray jSONArrayOptJSONArray = this.c.optJSONArray("geofences");
        this.j = jSONArrayOptJSONArray != null ? com.braze.support.n.a(jSONArrayOptJSONArray) : null;
        this.l = nVar instanceof com.braze.requests.g ? JsonUtils.getOptionalString(this.c, "mite") : null;
        this.o = nVar instanceof v ? c1.k.a(this.c, true) : null;
    }

    public static final String a(g gVar) {
        return "Encountered Exception processing Content Cards response: " + gVar.c;
    }

    public static final String b(g gVar) {
        return "Found " + gVar.h.size() + " triggered actions in server response.";
    }

    public static final String a(JSONObject jSONObject) {
        return "Got server config: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public static final String b(JSONObject jSONObject) {
        return "Encountered Exception processing server config: " + jSONObject;
    }
}
