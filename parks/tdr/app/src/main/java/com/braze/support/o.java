package com.braze.support;

import com.braze.models.BrazeGeofence;
import com.braze.support.o;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f15373a = new o();

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ArrayList a(JSONArray jSONArray) throws NoWhenBranchMatchedException {
        t.f(jSONArray, "geofenceJson");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            final JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i5);
            if (jSONObjectOptJSONObject == null) {
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15373a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.f1
                        public final Object invoke() {
                            return o.a();
                        }
                    }, 6, (Object) null);
                    G g5 = G.a;
                } catch (JSONException e5) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15373a, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: c3.h1
                        public final Object invoke() {
                            return o.a(jSONObjectOptJSONObject);
                        }
                    }, 4, (Object) null);
                    G g6 = G.a;
                } catch (Exception e6) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f15373a, BrazeLogger.Priority.E, (Throwable) e6, false, new Ka.a() { // from class: c3.g1
                        public final Object invoke() {
                            return o.b(jSONObjectOptJSONObject);
                        }
                    }, 4, (Object) null);
                    G g7 = G.a;
                }
            } else {
                arrayList.add(new BrazeGeofence(jSONObjectOptJSONObject));
            }
        }
        return arrayList;
    }

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize geofence Json:" + jSONObject;
    }

    public static final String a() {
        return "Received null or blank geofence Json. Not parsing.";
    }

    public static final String a(JSONObject jSONObject) {
        return "Failed to deserialize geofence Json due to JSONException: " + jSONObject;
    }
}
