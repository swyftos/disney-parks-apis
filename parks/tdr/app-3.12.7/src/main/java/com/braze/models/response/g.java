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
import org.json.JSONArray;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f24330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f24331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f24332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f24333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InAppMessageBase f24334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f24335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f24336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f24337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final JSONArray f24338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f24339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f24340m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f24341n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f24342o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final JSONObject f24343p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d1 f24344q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(o request, com.braze.communication.d connectionResult, r brazeManager) {
        d bVar;
        c cVar;
        m mVar;
        super(request, connectionResult);
        C4448t.f(request, "request");
        C4448t.f(connectionResult, "connectionResult");
        C4448t.f(brazeManager, "brazeManager");
        JSONObject jsonObject = connectionResult.f23743c;
        jsonObject = jsonObject == null ? new JSONObject() : jsonObject;
        this.f24330c = jsonObject;
        C4448t.f(jsonObject, "jsonObject");
        C4448t.f(request, "request");
        String optionalString = JsonUtils.getOptionalString(jsonObject, "error");
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("auth_error");
        if (jSONObjectOptJSONObject != null) {
            bVar = new h(request, jSONObjectOptJSONObject.optInt("error_code", -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject, "reason"), optionalString);
        } else if (C4448t.a(optionalString, "invalid_api_key")) {
            bVar = new e(optionalString, request);
        } else {
            bVar = optionalString != null ? new b(optionalString, request) : null;
        }
        this.f24331d = bVar;
        C4448t.f(jsonObject, "jsonObject");
        C4448t.f(request, "request");
        JSONObject jSONObjectOptJSONObject2 = jsonObject.optJSONObject("optional_auth_error");
        this.f24332e = jSONObjectOptJSONObject2 != null ? new i(request, jSONObjectOptJSONObject2.optInt("error_code", -1), JsonUtils.getOptionalString(jSONObjectOptJSONObject2, "reason")) : null;
        this.f24338k = jsonObject.optJSONArray("feature_flags");
        this.f24342o = jsonObject.optLong("last_sync_at", -1L);
        this.f24343p = jsonObject.optJSONObject("banners");
        if (bVar == null && (request instanceof com.braze.requests.f)) {
            try {
                cVar = new c(jsonObject);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: T2.a
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.models.response.g.a(this.f11282a);
                    }
                }, 4, (Object) null);
                cVar = null;
            }
        } else {
            cVar = null;
        }
        this.f24333f = cVar;
        ArrayList arrayListA = com.braze.triggers.utils.c.f24968a.a(this.f24330c.optJSONArray("triggers"), brazeManager);
        this.f24335h = arrayListA;
        if (arrayListA != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: T2.b
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.response.g.b(this.f11283a);
                }
            }, 6, (Object) null);
        }
        final JSONObject jSONObjectOptJSONObject3 = this.f24330c.optJSONObject("config");
        if (jSONObjectOptJSONObject3 != null) {
            try {
                mVar = new m(jSONObjectOptJSONObject3);
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: T2.c
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.models.response.g.a(jSONObjectOptJSONObject3);
                        }
                    }, 6, (Object) null);
                } catch (Exception e11) {
                    e = e11;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Ka.a() { // from class: T2.d
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.models.response.g.b(jSONObjectOptJSONObject3);
                        }
                    }, 4, (Object) null);
                }
            } catch (Exception e12) {
                e = e12;
                mVar = null;
            }
        } else {
            mVar = null;
        }
        this.f24336i = mVar;
        this.f24334g = com.braze.triggers.utils.c.a(this.f24330c.optJSONObject("templated_message"), brazeManager);
        JSONArray jSONArrayOptJSONArray = this.f24330c.optJSONArray("geofences");
        this.f24337j = jSONArrayOptJSONArray != null ? com.braze.support.o.a(jSONArrayOptJSONArray) : null;
        if (request instanceof com.braze.requests.h) {
            this.f24339l = JsonUtils.getOptionalString(this.f24330c, "mite");
            this.f24340m = JsonUtils.getOptionalString(this.f24330c, "host");
            this.f24341n = JsonUtils.getOptionalString(this.f24330c, "auth");
        } else {
            this.f24339l = null;
            this.f24340m = null;
            this.f24341n = null;
        }
        this.f24344q = request instanceof w ? h1.f24085k.a(this.f24330c, true) : null;
    }

    public static final String a(g gVar) {
        return "Encountered Exception processing Content Cards response: " + gVar.f24330c;
    }

    public static final String b(g gVar) {
        return "Found " + gVar.f24335h.size() + " triggered actions in server response.";
    }

    public static final String a(JSONObject jSONObject) {
        return "Got server config: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public static final String b(JSONObject jSONObject) {
        return "Encountered Exception processing server config: " + jSONObject;
    }
}
