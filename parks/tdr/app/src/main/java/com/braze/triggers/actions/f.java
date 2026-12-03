package com.braze.triggers.actions;

import Ta.m;
import android.content.Context;
import com.braze.managers.r;
import com.braze.requests.y;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.triggers.actions.f;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.jvm.internal.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f15394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f15395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f15396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f15397j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(final JSONObject jSONObject, r rVar) throws JSONException, NoWhenBranchMatchedException {
        super(jSONObject);
        t.f(jSONObject, "json");
        t.f(rVar, "brazeManager");
        this.f15396i = new ArrayList();
        this.f15397j = -1L;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: e3.i
            public final Object invoke() {
                return f.a(jSONObject);
            }
        }, 7, (Object) null);
        this.f15394g = rVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject(Guest.DATA);
        this.f15395h = jSONObject2.getString("trigger_id");
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("prefetch_image_urls");
        if (jSONArrayOptJSONArray != null) {
            a(jSONArrayOptJSONArray, com.braze.triggers.enums.b.IMAGE);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("prefetch_zip_urls");
        if (jSONArrayOptJSONArray2 != null) {
            a(jSONArrayOptJSONArray2, com.braze.triggers.enums.b.ZIP);
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("prefetch_file_urls");
        if (jSONArrayOptJSONArray3 != null) {
            a(jSONArrayOptJSONArray3, com.braze.triggers.enums.b.FILE);
        }
    }

    public static final String a(JSONObject jSONObject) {
        return "Parsing templated triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    public static final String e() {
        return "Could not convert TemplatedTriggeredAction to JSON";
    }

    @Override // com.braze.triggers.actions.a
    public final ArrayList b() {
        return new ArrayList(this.f15396i);
    }

    public final String f() {
        return this.f15395h;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.g, com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: forJsonPut */
    public final JSONObject getKey() throws NoWhenBranchMatchedException {
        try {
            JSONObject key = super.getKey();
            if (key == null) {
                return null;
            }
            key.put("type", "templated_iam");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger_id", this.f15395h);
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (com.braze.triggers.utils.a aVar : this.f15396i) {
                int iOrdinal = aVar.f15486a.ordinal();
                if (iOrdinal == 0) {
                    jSONArray2.put(aVar.f15487b);
                } else if (iOrdinal == 1) {
                    jSONArray.put(aVar.f15487b);
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jSONArray3.put(aVar.f15487b);
                }
            }
            jSONObject.put("prefetch_image_urls", jSONArray);
            jSONObject.put("prefetch_zip_urls", jSONArray2);
            jSONObject.put("prefetch_file_urls", jSONArray3);
            key.put(Guest.DATA, jSONObject);
            return key;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: e3.k
                public final Object invoke() {
                    return f.e();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public final long g() {
        return this.f15397j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e eVar, com.braze.triggers.events.b bVar, long j5) throws NoWhenBranchMatchedException {
        t.f(context, "context");
        t.f(eVar, "internalEventPublisher");
        t.f(bVar, "triggerEvent");
        this.f15397j = j5;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: e3.j
            public final Object invoke() {
                return f.a(this.f17270a);
            }
        }, 7, (Object) null);
        r rVar = this.f15394g;
        rVar.getClass();
        t.f(this, "templatedTriggeredAction");
        t.f(bVar, "triggerEvent");
        rVar.a(new y(rVar.f14702f, rVar.f14701e.getBaseUrlForRequests(), this, bVar, rVar.f14698b));
    }

    public static final String a(f fVar) {
        return "Posting templating request after delay of " + fVar.d().d() + " seconds.";
    }

    public final void a(JSONArray jSONArray, com.braze.triggers.enums.b bVar) {
        Iterator it = m.I(m.y(q.Y(Pa.f.k(0, jSONArray.length())), new d(jSONArray)), new e(jSONArray)).iterator();
        while (it.hasNext()) {
            this.f15396i.add(new com.braze.triggers.utils.a(bVar, (String) it.next()));
        }
    }
}
