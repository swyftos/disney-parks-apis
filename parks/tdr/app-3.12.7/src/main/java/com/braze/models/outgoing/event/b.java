package com.braze.models.outgoing.event;

import Qa.m;
import com.braze.enums.d;
import com.braze.models.k;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.disney.id.android.Guest;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.A;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f24278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f24279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f24280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.support.delegates.a f24282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.braze.support.delegates.a f24283f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f24277h = {O.d(new A(b.class, "userId", "getUserId()Ljava/lang/String;", 0)), O.d(new A(b.class, "sessionId", "getSessionId()Lcom/braze/models/SessionId;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f24276g = new a();

    public b(d type, JSONObject data, double d10, String uniqueIdentifier) {
        C4448t.f(type, "type");
        C4448t.f(data, "data");
        C4448t.f(uniqueIdentifier, "uniqueIdentifier");
        this.f24278a = type;
        this.f24279b = data;
        this.f24280c = d10;
        this.f24281d = uniqueIdentifier;
        this.f24282e = new com.braze.support.delegates.a();
        this.f24283f = new com.braze.support.delegates.a();
        if (type == d.UNKNOWN) {
            throw new IllegalArgumentException("Event type cannot be unknown.");
        }
    }

    public static final String c() {
        return "Caught exception creating Braze event json";
    }

    public final void a(q qVar) {
        this.f24283f.setValue(this, f24277h[1], qVar);
    }

    public final d d() {
        return this.f24278a;
    }

    public final String e() {
        return this.f24281d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C4448t.a(getClass(), obj.getClass())) {
            return false;
        }
        return C4448t.a(this.f24281d, ((b) obj).f24281d);
    }

    public final int hashCode() {
        return this.f24281d.hashCode();
    }

    public final String toString() {
        return a();
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f24278a.f23870a);
            jSONObject.put(Guest.DATA, this.f24279b);
            jSONObject.put("time", this.f24280c);
            com.braze.support.delegates.a aVar = this.f24282e;
            m[] mVarArr = f24277h;
            m property = mVarArr[0];
            aVar.getClass();
            C4448t.f(this, "thisRef");
            C4448t.f(property, "property");
            String str = (String) aVar.f24842a;
            if (str != null && str.length() != 0) {
                com.braze.support.delegates.a aVar2 = this.f24282e;
                m property2 = mVarArr[0];
                aVar2.getClass();
                C4448t.f(this, "thisRef");
                C4448t.f(property2, "property");
                jSONObject.put("user_id", (String) aVar2.f24842a);
            }
            com.braze.support.delegates.a aVar3 = this.f24283f;
            m property3 = mVarArr[1];
            aVar3.getClass();
            C4448t.f(this, "thisRef");
            C4448t.f(property3, "property");
            q qVar = (q) aVar3.f24842a;
            if (qVar != null) {
                jSONObject.put("session_id", qVar.f24317b);
                return jSONObject;
            }
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: R2.C
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.models.outgoing.event.b.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }

    public /* synthetic */ b(d dVar, JSONObject jSONObject, double d10, int i10) {
        this(dVar, (i10 & 2) != 0 ? new JSONObject() : jSONObject, (i10 & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d10, UUID.randomUUID().toString());
    }
}
