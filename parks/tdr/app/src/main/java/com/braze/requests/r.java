package com.braze.requests;

import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f15057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f15058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f15059m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b3 b3Var, String str, String str2, ArrayList arrayList) {
        super(new com.braze.requests.util.d(str + "push/delivery_events"), str2, b3Var, 8);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(arrayList, "pushDeliveryEvents");
        this.f15057k = arrayList;
        this.f15058l = arrayList.isEmpty();
        this.f15059m = n.PUSH_DELIVERY_EVENTS;
    }

    public static final String d() {
        return "Experienced JSONException while creating PushDeliverySendRequest. Returning null.";
    }

    @Override // com.braze.requests.o
    public final boolean a() {
        return this.f15058l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (com.braze.models.push.a aVar : this.f15057k) {
                aVar.f14804e.setValue(aVar, com.braze.models.outgoing.event.b.f14799h[0], this.f14945b);
                jSONArray.put(aVar.getKey());
            }
            jSONObjectB.put("events", jSONArray);
            String str = this.f14945b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f14945b);
            }
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.N
                public final Object invoke() {
                    return com.braze.requests.r.d();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15059m;
    }
}
