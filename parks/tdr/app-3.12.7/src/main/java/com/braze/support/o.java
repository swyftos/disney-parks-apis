package com.braze.support;

import com.braze.models.BrazeGeofence;
import com.braze.support.o;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f24851a = new o();

    public static final ArrayList a(JSONArray geofenceJson) {
        C4448t.f(geofenceJson, "geofenceJson");
        ArrayList arrayList = new ArrayList();
        int length = geofenceJson.length();
        for (int i10 = 0; i10 < length; i10++) {
            final JSONObject jSONObjectOptJSONObject = geofenceJson.optJSONObject(i10);
            if (jSONObjectOptJSONObject == null) {
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24851a, BrazeLogger.Priority.W, (Throwable) null, false, new Ka.a() { // from class: b3.f1
                        @Override // Ka.a
                        public final Object invoke() {
                            return o.a();
                        }
                    }, 6, (Object) null);
                    G g10 = G.f62060a;
                } catch (JSONException e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24851a, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: b3.h1
                        @Override // Ka.a
                        public final Object invoke() {
                            return o.a(jSONObjectOptJSONObject);
                        }
                    }, 4, (Object) null);
                    G g11 = G.f62060a;
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f24851a, BrazeLogger.Priority.E, (Throwable) e11, false, new Ka.a() { // from class: b3.g1
                        @Override // Ka.a
                        public final Object invoke() {
                            return o.b(jSONObjectOptJSONObject);
                        }
                    }, 4, (Object) null);
                    G g12 = G.f62060a;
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
