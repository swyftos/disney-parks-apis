package com.braze.triggers.utils;

import com.braze.managers.q;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.BrazeLogger;
import com.braze.support.r;
import com.braze.triggers.actions.f;
import com.braze.triggers.actions.h;
import com.braze.triggers.conditions.e;
import com.braze.triggers.conditions.i;
import com.braze.triggers.conditions.j;
import com.braze.triggers.conditions.k;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c {
    public static final c a = new c();
    public static final String b = BrazeLogger.getBrazeLogTag((Class<?>) c.class);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static InAppMessageBase a(final JSONObject jSONObject, q qVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        try {
            if (jSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: bg.f
                    public final Object invoke() {
                        return com.braze.triggers.utils.c.a();
                    }
                }, 14, (Object) null);
                return null;
            }
            final String string = jSONObject.getString("type");
            if (!Intrinsics.areEqual(string, "inapp")) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bg.g
                    public final Object invoke() {
                        return com.braze.triggers.utils.c.a(string);
                    }
                }, 12, (Object) null);
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (jSONObject2 == null) {
                return null;
            }
            return r.a(jSONObject2, qVar);
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bg.h
                public final Object invoke() {
                    return com.braze.triggers.utils.c.a(jSONObject);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    public static final String b(JSONArray jSONArray) {
        return "Failed to deserialize triggered actions Json array: " + jSONArray;
    }

    public static final String c() {
        return "Triggered actions Json array was null. Not de-serializing triggered actions.";
    }

    public static final String c(String str) {
        return "Received unknown trigger type: " + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final h b(final JSONObject jSONObject, q qVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONObject, "actionJson");
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        try {
            final String string = jSONObject.getString("type");
            if (Intrinsics.areEqual(string, "inapp")) {
                return new com.braze.triggers.actions.c(jSONObject, qVar);
            }
            if (Intrinsics.areEqual(string, "templated_iam")) {
                return new f(jSONObject, qVar);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Function0() { // from class: bg.b
                public final Object invoke() {
                    return com.braze.triggers.utils.c.c(string);
                }
            }, 6, (Object) null);
            return null;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bg.c
                public final Object invoke() {
                    return com.braze.triggers.utils.c.b(jSONObject);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    public static final String a() {
        return "Templated message Json was null. Not de-serializing templated message.";
    }

    public static final String a(String str) {
        return "Received templated message Json with unknown type: " + str + ". Not parsing.";
    }

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize triggered action Json: " + jSONObject;
    }

    public static final String a(JSONObject jSONObject) {
        return "Encountered exception processing templated message: " + jSONObject;
    }

    public static final String b() {
        return "Received null or blank trigger condition Json. Not parsing.";
    }

    public static final String b(String str) {
        return "Received triggered condition Json with unknown type: " + str + ". Not parsing.";
    }

    public final ArrayList a(final JSONArray jSONArray, q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        try {
            if (jSONArray == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: bg.i
                    public final Object invoke() {
                        return com.braze.triggers.utils.c.c();
                    }
                }, 14, (Object) null);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                Intrinsics.checkNotNull(jSONObject);
                h hVarB = b(jSONObject, qVar);
                if (hVarB != null) {
                    arrayList.add(hVarB);
                }
            }
            return arrayList;
        } catch (Exception e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: bg.j
                public final Object invoke() {
                    return com.braze.triggers.utils.c.b(jSONArray);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    public static ArrayList a(JSONArray jSONArray) throws JSONException, NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(jSONArray, "triggerConditionsJson");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bg.d
                    public final Object invoke() {
                        return com.braze.triggers.utils.c.b();
                    }
                }, 12, (Object) null);
            } else {
                final String string = jSONObjectOptJSONObject.getString("type");
                if (string != null) {
                    switch (string) {
                        case "purchase_property":
                            arrayList.add(new i(jSONObjectOptJSONObject));
                            break;
                        case "open":
                            arrayList.add(new com.braze.triggers.conditions.f());
                            break;
                        case "test":
                            arrayList.add(new k());
                            break;
                        case "custom_event_property":
                            arrayList.add(new com.braze.triggers.conditions.b(jSONObjectOptJSONObject));
                            break;
                        case "custom_event":
                            arrayList.add(new com.braze.triggers.conditions.a(jSONObjectOptJSONObject));
                            break;
                        case "iam_click":
                            arrayList.add(new e(jSONObjectOptJSONObject));
                            break;
                        case "purchase":
                            arrayList.add(new com.braze.triggers.conditions.h(jSONObjectOptJSONObject));
                            break;
                        case "push_click":
                            arrayList.add(new j(jSONObjectOptJSONObject));
                            break;
                        default:
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bg.e
                                public final Object invoke() {
                                    return com.braze.triggers.utils.c.b(string);
                                }
                            }, 12, (Object) null);
                            break;
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, b, BrazeLogger.Priority.W, (Throwable) null, false, new Function0() { // from class: bg.e
                        public final Object invoke() {
                            return com.braze.triggers.utils.c.b(string);
                        }
                    }, 12, (Object) null);
                }
            }
        }
        return arrayList;
    }
}
