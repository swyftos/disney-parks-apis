package com.braze.support;

import com.braze.enums.BrazeDateFormat;
import com.braze.support.d;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f15362a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f15363b = kotlin.collections.q.n(new String[]{"$add", "$remove", "$update", "$identifier_key", "$identifier_value", "$new_object"});

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean a(final String str, Set set) throws NoWhenBranchMatchedException {
        t.f(set, "blocklistedAttributes");
        if (str == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15362a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.T0
                public final Object invoke() {
                    return d.c();
                }
            }, 6, (Object) null);
            return false;
        }
        if (!set.contains(str)) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15362a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.U0
            public final Object invoke() {
                return d.b(str);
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
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15362a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.b1
            public final Object invoke() {
                return d.d();
            }
        }, 6, (Object) null);
        return false;
    }

    public static final String d(Object obj) {
        return "JSON Object size (" + ((JSONObject) obj).toString().length() + " bytes) exceeds 76800";
    }

    public static final String b(Object obj) {
        return "Could not add unsupported custom attribute type with value: " + obj;
    }

    public static final String c(Object obj) {
        return "Error parsing date " + obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final JSONObject a(JSONObject jSONObject, int i5) throws JSONException, NoWhenBranchMatchedException {
        if (i5 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.Z0
                public final Object invoke() {
                    return d.b();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        t.e(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            final String next = itKeys.next();
            String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(next);
            d dVar = f15362a;
            if ((Ua.s.i0(strEnsureBrazeFieldLength) | Ua.s.T(strEnsureBrazeFieldLength, "$", false, 2, (Object) null) | Ua.s.T(strEnsureBrazeFieldLength, ".", false, 2, (Object) null)) & (!f15363b.contains(strEnsureBrazeFieldLength))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dVar, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.a1
                    public final Object invoke() {
                        return d.a(next);
                    }
                }, 6, (Object) null);
            }
            if (!Ua.s.i0(strEnsureBrazeFieldLength)) {
                if (jSONObject.isNull(next)) {
                    jSONObject2.put(next, JSONObject.NULL);
                } else {
                    Object obj = jSONObject.get(next);
                    t.e(obj, "get(...)");
                    Object objA = dVar.a(obj, i5);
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
    public final JSONArray a(JSONArray jSONArray, int i5) throws JSONException, NoWhenBranchMatchedException {
        if (i5 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.c1
                public final Object invoke() {
                    return d.a();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = jSONArray.get(i6);
            t.e(obj, "get(...)");
            Object objA = a(obj, i5);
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
    public final Object a(final Object obj, int i5) throws NoWhenBranchMatchedException {
        t.f(obj, "value");
        if ((obj instanceof Boolean) || (obj instanceof Integer) || (obj instanceof Float) || (obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof String) {
            return ValidationUtils.ensureBrazeFieldLength((String) obj);
        }
        if (obj instanceof Date) {
            try {
                return DateTimeUtils.formatDate$default((Date) obj, BrazeDateFormat.LONG, null, 2, null);
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: c3.V0
                    public final Object invoke() {
                        return d.c(obj);
                    }
                }, 4, (Object) null);
                return null;
            }
        }
        if (obj instanceof JSONObject) {
            if (i5 == 0 && ((JSONObject) obj).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.W0
                    public final Object invoke() {
                        return d.d(obj);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONObject) obj, i5 + 1);
        }
        if (obj instanceof JSONArray) {
            if (i5 == 0 && ((JSONArray) obj).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.X0
                    public final Object invoke() {
                        return d.a(obj);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONArray) obj, i5 + 1);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.Y0
            public final Object invoke() {
                return d.b(obj);
            }
        }, 6, (Object) null);
        return null;
    }

    public static final String a(Object obj) {
        return "JSON Array size (" + ((JSONArray) obj).toString().length() + " bytes) exceeds 76800";
    }
}
