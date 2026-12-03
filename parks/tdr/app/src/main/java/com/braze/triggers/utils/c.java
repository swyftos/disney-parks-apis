package com.braze.triggers.utils;

import com.braze.managers.r;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.BrazeLogger;
import com.braze.support.s;
import com.braze.triggers.actions.f;
import com.braze.triggers.actions.h;
import com.braze.triggers.conditions.e;
import com.braze.triggers.conditions.i;
import com.braze.triggers.conditions.j;
import com.braze.triggers.conditions.k;
import com.braze.triggers.utils.c;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f15490a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15491b = BrazeLogger.getBrazeLogTag((Class<?>) c.class);

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static InAppMessageBase a(final JSONObject jSONObject, r rVar) throws NoWhenBranchMatchedException {
        t.f(rVar, "brazeManager");
        try {
            if (jSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: h3.b
                    public final Object invoke() {
                        return c.a();
                    }
                }, 14, (Object) null);
                return null;
            }
            final String string = jSONObject.getString("type");
            if (!t.a(string, "inapp")) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: h3.c
                    public final Object invoke() {
                        return com.braze.triggers.utils.c.a(string);
                    }
                }, 12, (Object) null);
                return null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(Guest.DATA);
            if (jSONObject2 == null) {
                return null;
            }
            return s.a(jSONObject2, rVar);
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: h3.d
                public final Object invoke() {
                    return c.a(jSONObject);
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
    public final h b(final JSONObject jSONObject, r rVar) throws NoWhenBranchMatchedException {
        t.f(jSONObject, "actionJson");
        t.f(rVar, "brazeManager");
        try {
            final String string = jSONObject.getString("type");
            if (t.a(string, "inapp")) {
                return new com.braze.triggers.actions.c(jSONObject, rVar);
            }
            if (t.a(string, "templated_iam")) {
                return new f(jSONObject, rVar);
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: h3.g
                public final Object invoke() {
                    return c.c(string);
                }
            }, 6, (Object) null);
            return null;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: h3.h
                public final Object invoke() {
                    return c.b(jSONObject);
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

    public final ArrayList a(final JSONArray jSONArray, r rVar) {
        t.f(rVar, "brazeManager");
        try {
            if (jSONArray == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: h3.e
                    public final Object invoke() {
                        return c.c();
                    }
                }, 14, (Object) null);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i5 = 0; i5 < length; i5++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i5);
                t.c(jSONObject);
                h hVarB = b(jSONObject, rVar);
                if (hVarB != null) {
                    arrayList.add(hVarB);
                }
            }
            return arrayList;
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: h3.f
                public final Object invoke() {
                    return c.b(jSONArray);
                }
            }, 8, (Object) null);
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    public static ArrayList a(JSONArray jSONArray) throws JSONException, NoWhenBranchMatchedException {
        t.f(jSONArray, "triggerConditionsJson");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
            if (jSONObjectOptJSONObject == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: h3.i
                    public final Object invoke() {
                        return c.b();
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
                            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: h3.j
                                public final Object invoke() {
                                    return c.b(string);
                                }
                            }, 12, (Object) null);
                            break;
                    }
                } else {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f15491b, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: h3.j
                        public final Object invoke() {
                            return c.b(string);
                        }
                    }, 12, (Object) null);
                }
            }
        }
        return arrayList;
    }
}
