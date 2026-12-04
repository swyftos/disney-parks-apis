package com.braze.communication;

import Ua.s;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONObject;
import za.k;
import za.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14305a;

    public e(b bVar) {
        t.f(bVar, "httpConnector");
        this.f14305a = bVar;
    }

    public static final String b() {
        return "Exception while logging result: ";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final d a(final com.braze.requests.util.d dVar, final HashMap map, final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        t.f(dVar, "requestTarget");
        t.f(map, "requestHeaders");
        t.f(jSONObject, "payload");
        k kVarA = l.a(new Ka.a() { // from class: D2.b
            public final Object invoke() {
                return com.braze.communication.e.a(dVar, map, jSONObject);
            }
        });
        a(dVar, map, kVarA, jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVarA = this.f14305a.a(dVar, map, jSONObject);
        a(kVarA, dVar, dVarA.f14264b, dVarA.f14265c, System.currentTimeMillis() - jCurrentTimeMillis);
        return dVarA;
    }

    public static final String a(com.braze.requests.util.d dVar, Map map, JSONObject jSONObject) {
        Object[] objArr = {dVar, map, jSONObject};
        String str = q.f15375a;
        t.f(objArr, "requestArgs");
        long jHashCode = 1;
        for (int i5 = 0; i5 < 3; i5++) {
            jHashCode *= (long) objArr[i5].hashCode();
        }
        String hexString = Long.toHexString(jHashCode);
        t.e(hexString, "toHexString(...)");
        return hexString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.requests.util.d dVar, final HashMap map, final k kVar, final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, dVar.f15079d, new Ka.a() { // from class: D2.c
                public final Object invoke() {
                    return com.braze.communication.e.a(kVar, dVar, this, map, jSONObject);
                }
            }, 3, (Object) null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: D2.d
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
        return s.l("\n                |Making request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                \n                |with headers:\n                " + strA + "\n                |\n                |" + str + "\n                ", (String) null, 1, (Object) null);
    }

    public static final String a() {
        return "Exception while logging request: ";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final k kVar, final com.braze.requests.util.d dVar, final Map map, final JSONObject jSONObject, final long j5) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: D2.e
                public final Object invoke() {
                    return com.braze.communication.e.a(kVar, dVar, j5, this, map, jSONObject);
                }
            }, 7, (Object) null);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: D2.f
                public final Object invoke() {
                    return com.braze.communication.e.b();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(k kVar, com.braze.requests.util.d dVar, long j5, e eVar, Map map, JSONObject jSONObject) {
        Object value = kVar.getValue();
        eVar.getClass();
        return s.l("\n                |Made request with id => \"" + value + "\"\n                |to url: " + dVar + "\n                |took: " + j5 + "ms\n                \n                |with response headers:\n                " + a(map) + "\n                |\n                |and response JSON:\n                |" + JsonUtils.getPrettyPrintedString(jSONObject) + "\n                ", (String) null, 1, (Object) null);
    }

    public static String a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add("|\"" + ((String) entry.getKey()) + "\" => \"" + ((String) entry.getValue()) + "\"");
        }
        return kotlin.collections.q.v0(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Ka.l) null, 62, (Object) null);
    }
}
