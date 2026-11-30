package com.braze.triggers.actions;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class g implements a {
    public final String a;
    public final com.braze.triggers.config.c b;
    public final boolean c;
    public com.braze.triggers.utils.b d;
    public final ArrayList e;

    public g(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.a = jSONObject.getString("id");
        this.b = new com.braze.triggers.config.c(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("trigger_condition");
        if (jSONArray.length() > 0) {
            com.braze.triggers.utils.c cVar = com.braze.triggers.utils.c.a;
            Intrinsics.checkNotNull(jSONArray);
            arrayList.addAll(com.braze.triggers.utils.c.a(jSONArray));
        }
        this.c = jSONObject.optBoolean("prefetch", true);
    }

    public static final String a(g gVar, com.braze.triggers.events.b bVar) {
        return "Triggered action " + gVar.a + " not eligible to be triggered by " + bVar.a() + " event. Current device time outside triggered action time window.";
    }

    public final String b() {
        return this.a;
    }

    public final com.braze.triggers.config.c c() {
        return this.b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0066 A[RETURN] */
    public final boolean b(final com.braze.triggers.events.b bVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "event");
        if ((this.b.a != -1 && DateTimeUtils.nowInSeconds() <= this.b.a) || (this.b.b != -1 && DateTimeUtils.nowInSeconds() >= this.b.b)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: yf.l
                public final Object invoke() {
                    return com.braze.triggers.actions.g.a(this.a, bVar);
                }
            }, 7, (Object) null);
            return false;
        }
        Iterator it = this.e.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((com.braze.triggers.conditions.d) it.next()).a(bVar)) {
                if (i != -1) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i != -1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public JSONObject getPropertiesJSONObject() throws NoWhenBranchMatchedException {
        try {
            JSONObject propertiesJSONObject = this.b.getPropertiesJSONObject();
            if (propertiesJSONObject == null) {
                return null;
            }
            propertiesJSONObject.put("id", this.a);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                jSONArray.put(((com.braze.triggers.conditions.d) it.next()).getPropertiesJSONObject());
            }
            propertiesJSONObject.put("trigger_condition", jSONArray);
            propertiesJSONObject.put("prefetch", this.c);
            return propertiesJSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
