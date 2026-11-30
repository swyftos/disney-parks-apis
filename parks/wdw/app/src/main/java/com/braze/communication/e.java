package com.braze.communication;

import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.support.p;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class e {
    public final b a;

    public e(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "httpConnector");
        this.a = bVar;
    }

    public static final String b() {
        return "Exception while logging result: ";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final d a(final com.braze.requests.util.c cVar, final HashMap map, final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "requestTarget");
        Intrinsics.checkNotNullParameter(map, "requestHeaders");
        Intrinsics.checkNotNullParameter(jSONObject, "payload");
        Lazy lazy = LazyKt.lazy(new Function0() { // from class: cf.f
            public final Object invoke() {
                return com.braze.communication.e.a(cVar, map, jSONObject);
            }
        });
        a(cVar, map, lazy, jSONObject);
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVarA = this.a.a(cVar, map, jSONObject);
        a(lazy, cVar, dVarA.b, dVarA.c, System.currentTimeMillis() - jCurrentTimeMillis);
        return dVarA;
    }

    public static final String a(com.braze.requests.util.c cVar, Map map, JSONObject jSONObject) {
        Object[] objArr = {cVar, map, jSONObject};
        String str = p.a;
        Intrinsics.checkNotNullParameter(objArr, "requestArgs");
        long jHashCode = 1;
        for (int i = 0; i < 3; i++) {
            jHashCode *= (long) objArr[i].hashCode();
        }
        String hexString = Long.toHexString(jHashCode);
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        return hexString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final com.braze.requests.util.c cVar, final HashMap map, final Lazy lazy, final JSONObject jSONObject) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, cVar.d, new Function0() { // from class: cf.b
                public final Object invoke() {
                    return com.braze.communication.e.a(lazy, cVar, this, map, jSONObject);
                }
            }, 3, (Object) null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: cf.c
                public final Object invoke() {
                    return com.braze.communication.e.a();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(Lazy lazy, com.braze.requests.util.c cVar, e eVar, Map map, JSONObject jSONObject) {
        String str;
        Object value = lazy.getValue();
        eVar.getClass();
        String strA = a(map);
        if (jSONObject == null) {
            str = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            str = "and JSON :\n" + JsonUtils.getPrettyPrintedString(jSONObject);
        }
        return StringsKt.trimMargin$default("\n                |Making request with id => \"" + value + "\"\n                |to url: " + cVar + "\n                \n                |with headers:\n                " + strA + "\n                |\n                |" + str + "\n                ", (String) null, 1, (Object) null);
    }

    public static final String a() {
        return "Exception while logging request: ";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final Lazy lazy, final com.braze.requests.util.c cVar, final Map map, final JSONObject jSONObject, final long j) throws NoWhenBranchMatchedException {
        try {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: cf.d
                public final Object invoke() {
                    return com.braze.communication.e.a(lazy, cVar, j, this, map, jSONObject);
                }
            }, 7, (Object) null);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: cf.e
                public final Object invoke() {
                    return com.braze.communication.e.b();
                }
            }, 4, (Object) null);
        }
    }

    public static final String a(Lazy lazy, com.braze.requests.util.c cVar, long j, e eVar, Map map, JSONObject jSONObject) {
        Object value = lazy.getValue();
        eVar.getClass();
        return StringsKt.trimMargin$default("\n                |Made request with id => \"" + value + "\"\n                |to url: " + cVar + "\n                |took: " + j + "ms\n                \n                |with response headers:\n                " + a(map) + "\n                |\n                |and response JSON:\n                |" + JsonUtils.getPrettyPrintedString(jSONObject) + "\n                ", (String) null, 1, (Object) null);
    }

    public static String a(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add("|\"" + ((String) entry.getKey()) + "\" => \"" + ((String) entry.getValue()) + "\"");
        }
        return CollectionsKt.joinToString$default(arrayList, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }
}
