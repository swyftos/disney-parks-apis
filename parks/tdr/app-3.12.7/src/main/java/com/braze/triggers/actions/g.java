package com.braze.triggers.actions;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.actions.g;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.config.c f24877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.braze.triggers.utils.b f24879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f24880e;

    public g(JSONObject json) throws JSONException {
        C4448t.f(json, "json");
        ArrayList arrayList = new ArrayList();
        this.f24880e = arrayList;
        this.f24876a = json.getString("id");
        this.f24877b = new com.braze.triggers.config.c(json);
        JSONArray jSONArray = json.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            com.braze.triggers.utils.c cVar = com.braze.triggers.utils.c.f24968a;
            C4448t.c(jSONArray);
            arrayList.addAll(com.braze.triggers.utils.c.a(jSONArray));
        }
        this.f24878c = json.optBoolean("prefetch", true);
    }

    public static final String a(g gVar, com.braze.triggers.events.b bVar) {
        return "Triggered action " + gVar.f24876a + " not eligible to be triggered by " + bVar.a() + " event. Current device time outside triggered action time window.";
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[RETURN] */
    public final boolean b(final com.braze.triggers.events.b event) {
        C4448t.f(event, "event");
        if ((this.f24877b.f24901a != -1 && DateTimeUtils.nowInSeconds() <= this.f24877b.f24901a) || (this.f24877b.f24902b != -1 && DateTimeUtils.nowInSeconds() >= this.f24877b.f24902b)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: d3.l
                @Override // Ka.a
                public final Object invoke() {
                    return g.a(this.f32778a, event);
                }
            }, 7, (Object) null);
            return false;
        }
        Iterator it = this.f24880e.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (((com.braze.triggers.conditions.d) it.next()).a(event)) {
                if (i10 != -1) {
                    return true;
                }
                return false;
            }
            i10++;
        }
        i10 = -1;
        if (i10 != -1) {
            return true;
        }
        return false;
    }

    public final String c() {
        return this.f24876a;
    }

    public final com.braze.triggers.config.c d() {
        return this.f24877b;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public JSONObject getValue() {
        try {
            JSONObject value = this.f24877b.getValue();
            if (value == null) {
                return null;
            }
            value.put("id", this.f24876a);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f24880e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.d) it.next()).getValue());
            }
            value.put("trigger_condition", jSONArray);
            value.put("prefetch", this.f24878c);
            return value;
        } catch (JSONException unused) {
            return null;
        }
    }
}
