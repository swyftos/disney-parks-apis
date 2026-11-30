package com.braze.support;

import com.braze.enums.BrazeDateFormat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Instrumented
public final class d {
    public static final d a = new d();
    public static final List b = CollectionsKt.listOf(new String[]{"$add", "$remove", "$update", "$identifier_key", "$identifier_value", "$new_object"});

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean a(final String str, Set set) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(set, "blocklistedAttributes");
        if (str == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.r2
                public final Object invoke() {
                    return com.braze.support.d.c();
                }
            }, 6, (Object) null);
            return false;
        }
        if (!set.contains(str)) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.s2
            public final Object invoke() {
                return com.braze.support.d.b(str);
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String b(String str) {
        return "Custom attribute key cannot be blocklisted attribute: " + str + ".";
    }

    public static final String c() {
        return "Custom attribute key cannot be null.";
    }

    public static final String d() {
        return "Custom attribute value cannot be null.";
    }

    public static final String b() {
        return "JSON Object nested too deep (limit 50). Returning null.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean c(String str) throws NoWhenBranchMatchedException {
        if (str != null) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) a, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.z2
            public final Object invoke() {
                return com.braze.support.d.d();
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String d(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        return "JSON Object size (" + (jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).length() + " bytes) exceeds 76800";
    }

    public static final String b(Object obj) {
        return "Could not add unsupported custom attribute type with value: " + obj;
    }

    public static final String c(Object obj) {
        return "Error parsing date " + obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject a(JSONObject jSONObject, int i) throws JSONException, NoWhenBranchMatchedException {
        if (i > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: wf.x2
                public final Object invoke() {
                    return com.braze.support.d.b();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            final String next = itKeys.next();
            String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(next);
            d dVar = a;
            if ((StringsKt.isBlank(strEnsureBrazeFieldLength) | StringsKt.contains$default(strEnsureBrazeFieldLength, "$", false, 2, (Object) null) | StringsKt.contains$default(strEnsureBrazeFieldLength, ".", false, 2, (Object) null)) & (!b.contains(strEnsureBrazeFieldLength))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dVar, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.y2
                    public final Object invoke() {
                        return com.braze.support.d.a(next);
                    }
                }, 6, (Object) null);
            }
            if (!StringsKt.isBlank(strEnsureBrazeFieldLength)) {
                if (jSONObject.isNull(next)) {
                    jSONObject2.put(next, JSONObject.NULL);
                } else {
                    Object obj = jSONObject.get(next);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Object objA = dVar.a(obj, i);
                    if (objA == null) {
                        return null;
                    }
                    jSONObject2.put(strEnsureBrazeFieldLength, objA);
                }
            }
        }
        return jSONObject2;
    }

    public static final String a(String str) {
        return "Nested Custom Attribute Key '" + str + "' is invalid.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONArray a(JSONArray jSONArray, int i) throws JSONException, NoWhenBranchMatchedException {
        if (i > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: wf.a3
                public final Object invoke() {
                    return com.braze.support.d.a();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Object objA = a(obj, i);
            if (objA == null) {
                return null;
            }
            jSONArray2.put(objA);
        }
        return jSONArray2;
    }

    public static final String a() {
        return "JSON Object nested too deep (limit 50). Returning null.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object a(final Object obj, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(obj, "value");
        if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof String) {
            return ValidationUtils.ensureBrazeFieldLength((String) obj);
        }
        if (obj instanceof Date) {
            try {
                return DateTimeUtils.formatDate$default((Date) obj, BrazeDateFormat.LONG, null, 2, null);
            } catch (Exception e) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: wf.t2
                    public final Object invoke() {
                        return com.braze.support.d.c(obj);
                    }
                }, 4, (Object) null);
                return null;
            }
        }
        if (obj instanceof JSONObject) {
            if (i == 0 && JSONObjectInstrumentation.toString((JSONObject) obj).length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.u2
                    public final Object invoke() {
                        return com.braze.support.d.d(obj);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONObject) obj, i + 1);
        }
        if (obj instanceof JSONArray) {
            if (i == 0 && JSONArrayInstrumentation.toString((JSONArray) obj).length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.v2
                    public final Object invoke() {
                        return com.braze.support.d.a(obj);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONArray) obj, i + 1);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: wf.w2
            public final Object invoke() {
                return com.braze.support.d.b(obj);
            }
        }, 6, (Object) null);
        return null;
    }

    public static final String a(Object obj) {
        JSONArray jSONArray = (JSONArray) obj;
        return "JSON Array size (" + (jSONArray == null ? jSONArray.toString() : JSONArrayInstrumentation.toString(jSONArray)).length() + " bytes) exceeds 76800";
    }
}
