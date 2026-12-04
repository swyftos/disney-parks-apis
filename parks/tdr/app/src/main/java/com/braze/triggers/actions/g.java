package com.braze.triggers.actions;

import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.triggers.actions.g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.config.c f15399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f15400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.braze.triggers.utils.b f15401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f15402e;

    public g(JSONObject jSONObject) throws JSONException {
        t.f(jSONObject, "json");
        ArrayList arrayList = new ArrayList();
        this.f15402e = arrayList;
        this.f15398a = jSONObject.getString("id");
        this.f15399b = new com.braze.triggers.config.c(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            com.braze.triggers.utils.c cVar = com.braze.triggers.utils.c.f15490a;
            t.c(jSONArray);
            arrayList.addAll(com.braze.triggers.utils.c.a(jSONArray));
        }
        this.f15400c = jSONObject.optBoolean("prefetch", true);
    }

    public static final String a(g gVar, com.braze.triggers.events.b bVar) {
        return "Triggered action " + gVar.f15398a + " not eligible to be triggered by " + bVar.a() + " event. Current device time outside triggered action time window.";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[RETURN] */
    public final boolean b(final com.braze.triggers.events.b bVar) throws NoWhenBranchMatchedException {
        t.f(bVar, "event");
        if ((this.f15399b.f15423a != -1 && DateTimeUtils.nowInSeconds() <= this.f15399b.f15423a) || (this.f15399b.f15424b != -1 && DateTimeUtils.nowInSeconds() >= this.f15399b.f15424b)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: e3.l
                public final Object invoke() {
                    return g.a(this.f17271a, bVar);
                }
            }, 7, (Object) null);
            return false;
        }
        Iterator it = this.f15402e.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            if (((com.braze.triggers.conditions.d) it.next()).a(bVar)) {
                if (i5 != -1) {
                    return true;
                }
                return false;
            }
            i5++;
        }
        i5 = -1;
        if (i5 != -1) {
            return true;
        }
        return false;
    }

    public final String c() {
        return this.f15398a;
    }

    public final com.braze.triggers.config.c d() {
        return this.f15399b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public JSONObject getJsonKey() throws NoWhenBranchMatchedException {
        try {
            JSONObject jsonKey = this.f15399b.getJsonKey();
            if (jsonKey == null) {
                return null;
            }
            jsonKey.put("id", this.f15398a);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f15402e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.d) it.next()).getJsonKey());
            }
            jsonKey.put("trigger_condition", jSONArray);
            jsonKey.put("prefetch", this.f15400c);
            return jsonKey;
        } catch (JSONException unused) {
            return null;
        }
    }
}
