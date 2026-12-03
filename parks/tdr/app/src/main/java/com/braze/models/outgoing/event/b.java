package com.braze.models.outgoing.event;

import Qa.m;
import com.braze.enums.d;
import com.braze.models.k;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.disney.id.android.Guest;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f14800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f14801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f14802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.braze.support.delegates.a f14804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.braze.support.delegates.a f14805f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f14799h = {O.d(new A(b.class, "userId", "getUserId()Ljava/lang/String;", 0)), O.d(new A(b.class, "sessionId", "getSessionId()Lcom/braze/models/SessionId;", 0))};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f14798g = new a();

    public b(d dVar, JSONObject jSONObject, double d5, String str) {
        t.f(dVar, "type");
        t.f(jSONObject, Guest.DATA);
        t.f(str, "uniqueIdentifier");
        this.f14800a = dVar;
        this.f14801b = jSONObject;
        this.f14802c = d5;
        this.f14803d = str;
        this.f14804e = new com.braze.support.delegates.a();
        this.f14805f = new com.braze.support.delegates.a();
        if (dVar == d.UNKNOWN) {
            throw new IllegalArgumentException("Event type cannot be unknown.");
        }
    }

    public static final String c() {
        return "Caught exception creating Braze event json";
    }

    public final void a(q qVar) {
        this.f14805f.setValue(this, f14799h[1], qVar);
    }

    public final d d() {
        return this.f14800a;
    }

    public final String e() {
        return this.f14803d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !t.a(getClass(), obj.getClass())) {
            return false;
        }
        return t.a(this.f14803d, ((b) obj).f14803d);
    }

    public final int hashCode() {
        return this.f14803d.hashCode();
    }

    public final String toString() {
        return a();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getJsonKey() throws NoWhenBranchMatchedException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.f14800a.f14392a);
            jSONObject.put(Guest.DATA, this.f14801b);
            jSONObject.put("time", this.f14802c);
            com.braze.support.delegates.a aVar = this.f14804e;
            m[] mVarArr = f14799h;
            m mVar = mVarArr[0];
            aVar.getClass();
            t.f(this, "thisRef");
            t.f(mVar, "property");
            String str = (String) aVar.f15364a;
            if (str != null && str.length() != 0) {
                com.braze.support.delegates.a aVar2 = this.f14804e;
                m mVar2 = mVarArr[0];
                aVar2.getClass();
                t.f(this, "thisRef");
                t.f(mVar2, "property");
                jSONObject.put("user_id", (String) aVar2.f15364a);
            }
            com.braze.support.delegates.a aVar3 = this.f14805f;
            m mVar3 = mVarArr[1];
            aVar3.getClass();
            t.f(this, "thisRef");
            t.f(mVar3, "property");
            q qVar = (q) aVar3.f15364a;
            if (qVar != null) {
                jSONObject.put("session_id", qVar.f14839b);
                return jSONObject;
            }
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: S2.C
                public final Object invoke() {
                    return com.braze.models.outgoing.event.b.c();
                }
            }, 4, (Object) null);
        }
        return jSONObject;
    }

    public /* synthetic */ b(d dVar, JSONObject jSONObject, double d5, int i5) {
        this(dVar, (i5 & 2) != 0 ? new JSONObject() : jSONObject, (i5 & 4) != 0 ? DateTimeUtils.nowInSecondsPrecise() : d5, UUID.randomUUID().toString());
    }
}
