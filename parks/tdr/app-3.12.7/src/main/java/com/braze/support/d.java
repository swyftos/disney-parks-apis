package com.braze.support;

import com.braze.enums.BrazeDateFormat;
import com.braze.support.d;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f24840a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f24841b = C4423q.n("$add", "$remove", "$update", "$identifier_key", "$identifier_value", "$new_object");

    public static final boolean a(final String str, Set blocklistedAttributes) {
        C4448t.f(blocklistedAttributes, "blocklistedAttributes");
        if (str == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24840a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.T0
                @Override // Ka.a
                public final Object invoke() {
                    return d.c();
                }
            }, 6, (Object) null);
            return false;
        }
        if (!blocklistedAttributes.contains(str)) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24840a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.U0
            @Override // Ka.a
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

    public static final boolean c(String str) {
        if (str != null) {
            return true;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24840a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.b1
            @Override // Ka.a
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

    public final JSONObject a(JSONObject jSONObject, int i10) throws JSONException {
        if (i10 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.Z0
                @Override // Ka.a
                public final Object invoke() {
                    return d.b();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        C4448t.e(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            final String next = itKeys.next();
            String strEnsureBrazeFieldLength = ValidationUtils.ensureBrazeFieldLength(next);
            d dVar = f24840a;
            if ((Ua.s.i0(strEnsureBrazeFieldLength) | Ua.s.T(strEnsureBrazeFieldLength, "$", false, 2, null) | Ua.s.T(strEnsureBrazeFieldLength, ".", false, 2, null)) & (!f24841b.contains(strEnsureBrazeFieldLength))) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) dVar, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.a1
                    @Override // Ka.a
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
                    C4448t.e(obj, "get(...)");
                    Object objA = dVar.a(obj, i10);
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

    public final JSONArray a(JSONArray jSONArray, int i10) throws JSONException {
        if (i10 > 50) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: b3.c1
                @Override // Ka.a
                public final Object invoke() {
                    return d.a();
                }
            }, 7, (Object) null);
            return null;
        }
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = jSONArray.get(i11);
            C4448t.e(obj, "get(...)");
            Object objA = a(obj, i10);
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

    public final Object a(final Object value, int i10) {
        C4448t.f(value, "value");
        if ((value instanceof Boolean) || (value instanceof Integer) || (value instanceof Float) || (value instanceof Long) || (value instanceof Double)) {
            return value;
        }
        if (value instanceof String) {
            return ValidationUtils.ensureBrazeFieldLength((String) value);
        }
        if (value instanceof Date) {
            try {
                return DateTimeUtils.formatDate$default((Date) value, BrazeDateFormat.LONG, null, 2, null);
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: b3.V0
                    @Override // Ka.a
                    public final Object invoke() {
                        return d.c(value);
                    }
                }, 4, (Object) null);
                return null;
            }
        }
        if (value instanceof JSONObject) {
            if (i10 == 0 && ((JSONObject) value).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.W0
                    @Override // Ka.a
                    public final Object invoke() {
                        return d.d(value);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONObject) value, i10 + 1);
        }
        if (value instanceof JSONArray) {
            if (i10 == 0 && ((JSONArray) value).toString().length() > 76800) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.X0
                    @Override // Ka.a
                    public final Object invoke() {
                        return d.a(value);
                    }
                }, 6, (Object) null);
                return null;
            }
            return a((JSONArray) value, i10 + 1);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.Y0
            @Override // Ka.a
            public final Object invoke() {
                return d.b(value);
            }
        }, 6, (Object) null);
        return null;
    }

    public static final String a(Object obj) {
        return "JSON Array size (" + ((JSONArray) obj).toString().length() + " bytes) exceeds 76800";
    }
}
