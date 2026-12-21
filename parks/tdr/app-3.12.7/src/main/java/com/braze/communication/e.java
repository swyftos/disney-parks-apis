package com.braze.communication;

import Ua.s;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.k;
import p337za.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f23783a;

    public e(b httpConnector) {
        C4448t.f(httpConnector, "httpConnector");
        this.f23783a = httpConnector;
    }

    public static final String b() {
        return "Exception while logging result: ";
    }

    public final d a(final com.braze.requests.util.d requestTarget, final HashMap requestHeaders, final JSONObject payload) {
        C4448t.f(requestTarget, "requestTarget");
        C4448t.f(requestHeaders, "requestHeaders");
        C4448t.f(payload, "payload");
        k kVarA = l.a(new Ka.a() { // from class: C2.b
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.communication.e.a(requestTarget, requestHeaders, payload);
            }
        });
        a(requestTarget, requestHeaders, kVarA, payload);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVarA = this.f23783a.a(requestTarget, requestHeaders, payload);
        a(kVarA, requestTarget, dVarA.f23742b, dVarA.f23743c, System.currentTimeMillis() - jCurrentTimeMillis);
        return dVarA;
    }

    public static final String a(com.braze.requests.util.d dVar, Map map, JSONObject jSONObject) {
        Object[] requestArgs = {dVar, map, jSONObject};
        String str = q.f24853a;
        C4448t.f(requestArgs, "requestArgs");
        long jHashCode = 1;
        for (int i10 = 0; i10 < 3; i10++) {
            jHashCode *= (long) requestArgs[i10].hashCode();
        }
        String hexString = Long.toHexString(jHashCode);
        C4448t.e(hexString, "toHexString(...)");
        return hexString;
    }

    public final void a(final com.braze.requests.util.d dVar, final HashMap map, final k kVar, final JSONObject jSONObject) {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, dVar.f24557d, new Ka.a() { // from class: C2.c
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.e.a(kVar, dVar, this, map, jSONObject);
                }
            }, 3, (Object) null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: C2.d
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.e.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(k kVar, com.braze.requests.util.d dVar, e eVar, Map map, JSONObject jSONObject) {
        String str;
        Object value = kVar.getValue();
        eVar.getClass();
        String strA = a(map);
        if (jSONObject == null) {
            str = "";
        } else {
            str = "and JSON :\n" + JsonUtils.getPrettyPrintedString(jSONObject);
        }
        return s.l("\n                |Making request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                \n                |with headers:\n                " + strA + "\n                |\n                |" + str + "\n                ", null, 1, null);
    }

    public static final String a() {
        return "Exception while logging request: ";
    }

    public final void a(final k kVar, final com.braze.requests.util.d dVar, final Map map, final JSONObject jSONObject, final long j10) {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: C2.e
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.e.a(kVar, dVar, j10, this, map, jSONObject);
                }
            }, 7, (Object) null);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: C2.f
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.communication.e.b();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(k kVar, com.braze.requests.util.d dVar, long j10, e eVar, Map map, JSONObject jSONObject) {
        Object value = kVar.getValue();
        eVar.getClass();
        return s.l("\n                |Made request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                |took: " + j10 + "ms\n                \n                |with response headers:\n                " + a(map) + "\n                |\n                |and response JSON:\n                |" + JsonUtils.getPrettyPrintedString(jSONObject) + "\n                ", null, 1, null);
    }

    public static String a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add("|\"" + ((String) entry.getKey()) + "\" => \"" + ((String) entry.getValue()) + "\"");
        }
        return C4423q.v0(arrayList, "\n", null, null, 0, null, null, 62, null);
    }
}
