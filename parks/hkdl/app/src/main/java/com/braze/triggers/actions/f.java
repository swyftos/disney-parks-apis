package com.braze.triggers.actions;

import android.content.Context;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.braze.managers.q;
import com.braze.requests.x;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f extends h {
    public final q g;
    public final String h;
    public final ArrayList i;
    public long j;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(final JSONObject jSONObject, q qVar) throws JSONException, NoWhenBranchMatchedException {
        super(jSONObject);
        Intrinsics.checkNotNullParameter(jSONObject, BodyData.TYPE_JSON);
        Intrinsics.checkNotNullParameter(qVar, "brazeManager");
        this.i = new ArrayList();
        this.j = -1L;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: yf.k
            public final Object invoke() {
                return com.braze.triggers.actions.f.a(jSONObject);
            }
        }, 7, (Object) null);
        this.g = qVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        this.h = jSONObject2.getString("trigger_id");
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

    public static final String d() {
        return "Could not convert TemplatedTriggeredAction to JSON";
    }

    @Override // com.braze.triggers.actions.a
    public final ArrayList a() {
        return new ArrayList(this.i);
    }

    public final String e() {
        return this.h;
    }

    public final long f() {
        return this.j;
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
            jSONObject.put("trigger_id", this.h);
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            for (com.braze.triggers.utils.a aVar : this.i) {
                int iOrdinal = aVar.a.ordinal();
                if (iOrdinal == 0) {
                    jSONArray2.put(aVar.b);
                } else if (iOrdinal == 1) {
                    jSONArray.put(aVar.b);
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jSONArray3.put(aVar.b);
                }
            }
            jSONObject.put("prefetch_image_urls", jSONArray);
            jSONObject.put("prefetch_zip_urls", jSONArray2);
            jSONObject.put("prefetch_file_urls", jSONArray3);
            key.put("data", jSONObject);
            return key;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: yf.j
                public final Object invoke() {
                    return com.braze.triggers.actions.f.d();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String a(JSONObject jSONObject) {
        return "Parsing templated triggered action with JSON: " + JsonUtils.getPrettyPrintedString(jSONObject);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e eVar, com.braze.triggers.events.b bVar, long j) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "internalEventPublisher");
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        this.j = j;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: yf.i
            public final Object invoke() {
                return com.braze.triggers.actions.f.a(this.a);
            }
        }, 7, (Object) null);
        q qVar = this.g;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(this, "templatedTriggeredAction");
        Intrinsics.checkNotNullParameter(bVar, "triggerEvent");
        qVar.a(new x(qVar.f, qVar.e.getBaseUrlForRequests(), this, bVar, qVar.b));
    }

    public static final String a(f fVar) {
        return "Posting templating request after delay of " + fVar.c().c() + " seconds.";
    }

    public final void a(JSONArray jSONArray, com.braze.triggers.enums.b bVar) {
        Iterator it = SequencesKt.map(SequencesKt.filter(CollectionsKt.asSequence(RangesKt.until(0, jSONArray.length())), new d(jSONArray)), new e(jSONArray)).iterator();
        while (it.hasNext()) {
            this.i.add(new com.braze.triggers.utils.a(bVar, (String) it.next()));
        }
    }
}
