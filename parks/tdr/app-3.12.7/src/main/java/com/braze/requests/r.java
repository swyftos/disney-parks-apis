package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f24535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f24537m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b3 serverConfigStorageProvider, String urlBase, String str, ArrayList pushDeliveryEvents) {
        super(new com.braze.requests.util.d(urlBase + "push/delivery_events"), str, serverConfigStorageProvider, 8);
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(urlBase, "urlBase");
        C4448t.f(pushDeliveryEvents, "pushDeliveryEvents");
        this.f24535k = pushDeliveryEvents;
        this.f24536l = pushDeliveryEvents.isEmpty();
        this.f24537m = n.PUSH_DELIVERY_EVENTS;
    }

    public static final String d() {
        return "Experienced JSONException while creating PushDeliverySendRequest. Returning null.";
    }

    @Override // com.braze.requests.o
    public final boolean a() {
        return this.f24536l;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (com.braze.models.push.a aVar : this.f24535k) {
                aVar.f24282e.setValue(aVar, com.braze.models.outgoing.event.b.f24277h[0], this.f24423b);
                jSONArray.put(aVar.getKey());
            }
            jSONObjectB.put("events", jSONArray);
            String str = this.f24423b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f24423b);
            }
            return jSONObjectB;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.N
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.r.d();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f24537m;
    }
}
