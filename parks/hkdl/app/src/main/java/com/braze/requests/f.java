package com.braze.requests;

import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DeviceKey;
import com.braze.enums.SdkFlavor;
import com.braze.events.internal.c0;
import com.braze.events.internal.d0;
import com.braze.models.outgoing.k;
import com.braze.storage.p1;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f extends b {
    public k j;
    public SdkFlavor k;
    public com.braze.models.outgoing.l l;
    public com.braze.models.b m;
    public EnumSet n;
    public String o;
    public String p;
    public final m q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(p1 p1Var, String str, k kVar) {
        super(new com.braze.requests.util.c(str + "data"), p1Var);
        Intrinsics.checkNotNullParameter(p1Var, "serverConfigStorageProvider");
        Intrinsics.checkNotNullParameter(str, "urlBase");
        Intrinsics.checkNotNullParameter(kVar, "outboundRespondWith");
        this.j = kVar;
        this.q = m.V3_DATA;
    }

    public static final String d() {
        return "Remote notifications enabled field set on request, but push token field not set. Not sending remote notifications enabled field.";
    }

    public static final String l() {
        return "Experienced JSONException while retrieving parameters. Returning empty object.";
    }

    public static final String m() {
        return "Trigger dispatch completed. Alerting subscribers.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        ArrayList<com.braze.models.m> arrayList = new ArrayList();
        arrayList.add(this.h);
        arrayList.add(this.l);
        arrayList.add(this.m);
        arrayList.add(this.j);
        if (!arrayList.isEmpty()) {
            for (com.braze.models.m mVar : arrayList) {
                if (mVar != null && !mVar.isEmpty()) {
                    return false;
                }
            }
        }
        ArrayList<com.braze.models.m> arrayList2 = new ArrayList();
        arrayList2.add(this.h);
        for (com.braze.models.m mVar2 : arrayList2) {
            if (mVar2 != null && !mVar2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() throws NoWhenBranchMatchedException {
        com.braze.models.outgoing.l lVar;
        com.braze.models.outgoing.h hVar = this.h;
        if (hVar == null || !hVar.getPropertiesJSONObject().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey()) || ((lVar = this.l) != null && lVar.a.has("push_token"))) {
            com.braze.models.outgoing.h hVar2 = this.h;
            if (hVar2 != null) {
                hVar2.m = true;
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: rf.c0
                public final Object invoke() {
                    return com.braze.requests.f.d();
                }
            }, 7, (Object) null);
            com.braze.models.outgoing.h hVar3 = this.h;
            if (hVar3 != null) {
                hVar3.m = false;
            }
        }
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            String str = this.o;
            if (str != null) {
                jSONObjectB.put("app_version", str);
            }
            String str2 = this.p;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                jSONObjectB.put("app_version_code", this.p);
            }
            com.braze.models.outgoing.l lVar2 = this.l;
            if (lVar2 != null && !lVar2.isEmpty()) {
                JSONArray jSONArray = lVar2.b;
                Intrinsics.checkNotNullExpressionValue(jSONArray, "jsonArrayForJsonPut");
                jSONObjectB.put("attributes", jSONArray);
            }
            com.braze.models.b bVar = this.m;
            if (bVar != null && !bVar.b) {
                jSONObjectB.put("events", JsonUtils.constructJsonArray(bVar.a));
            }
            SdkFlavor sdkFlavor = this.k;
            if (sdkFlavor != null) {
                jSONObjectB.put("sdk_flavor", sdkFlavor.getPropertiesJSONObject());
            }
            EnumSet enumSet = this.n;
            if (enumSet != null) {
                BrazeSdkMetadata.Companion.getClass();
                Intrinsics.checkNotNullParameter(enumSet, "set");
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSet, 10));
                Iterator it = enumSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BrazeSdkMetadata) it.next()).jsonKey);
                }
                jSONObjectB.put("sdk_metadata", new JSONArray((Collection) CollectionsKt.sorted(arrayList)));
            }
            jSONObjectB.put("respond_with", this.j.getPropertiesJSONObject());
            return jSONObjectB;
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e, false, new Function0() { // from class: rf.d0
                public final Object invoke() {
                    return com.braze.requests.f.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.q;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.d dVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(dVar, "internalPublisher");
        if (this.j.b()) {
            dVar.b(new d0(this), d0.class);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e eVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(eVar, "internalPublisher");
        if (this.j.b()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: rf.e0
                public final Object invoke() {
                    return com.braze.requests.f.m();
                }
            }, 7, (Object) null);
            ((com.braze.events.d) eVar).b(new c0(this), c0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap map) {
        Intrinsics.checkNotNullParameter(map, "existingHeaders");
        super.a(map);
        if (!this.j.isEmpty() && this.j.b()) {
            map.put("X-Braze-TriggersRequest", "true");
            map.put("X-Braze-DataRequest", "true");
        }
    }
}
