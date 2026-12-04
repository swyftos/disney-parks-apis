package com.braze.requests;

import com.braze.enums.BrazeSdkMetadata;
import com.braze.enums.DataStoreKey;
import com.braze.enums.DeviceKey;
import com.braze.enums.SdkFlavor;
import com.braze.events.internal.c0;
import com.braze.events.internal.d0;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.braze.models.outgoing.k f15025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SdkFlavor f15026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.braze.models.outgoing.l f15027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.braze.models.b f15028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EnumSet f15029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f15030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f15031q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n f15032r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b3 b3Var, String str, com.braze.models.outgoing.k kVar) {
        super(new com.braze.requests.util.d(str + Guest.DATA), (String) null, b3Var, 10);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(kVar, "outboundRespondWith");
        this.f15025k = kVar;
        this.f15032r = n.V3_DATA;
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

    @Override // com.braze.requests.o
    public final boolean a() {
        ArrayList<com.braze.models.m> arrayList = new ArrayList();
        arrayList.add(this.f14952i);
        arrayList.add(this.f15027m);
        arrayList.add(this.f15028n);
        arrayList.add(this.f15025k);
        if (!arrayList.isEmpty()) {
            for (com.braze.models.m mVar : arrayList) {
                if (mVar != null && !mVar.isEmpty()) {
                    return false;
                }
            }
        }
        ArrayList<com.braze.models.m> arrayList2 = new ArrayList();
        arrayList2.add(this.f14952i);
        for (com.braze.models.m mVar2 : arrayList2) {
            if (mVar2 != null && !mVar2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() throws NoWhenBranchMatchedException {
        com.braze.models.outgoing.l lVar;
        com.braze.models.outgoing.h hVar = this.f14952i;
        if (hVar == null || !hVar.getPropertiesJSONObject().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey()) || ((lVar = this.f15027m) != null && lVar.f14832a.has(DataStoreKey.PUSH_TOKEN.getKey()))) {
            com.braze.models.outgoing.h hVar2 = this.f14952i;
            if (hVar2 != null) {
                hVar2.f14823m = true;
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: X2.C
                public final Object invoke() {
                    return com.braze.requests.g.d();
                }
            }, 7, (Object) null);
            com.braze.models.outgoing.h hVar3 = this.f14952i;
            if (hVar3 != null) {
                hVar3.f14823m = false;
            }
        }
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            String str = this.f15030p;
            if (str != null) {
                jSONObjectB.put("app_version", str);
            }
            String str2 = this.f15031q;
            if (str2 != null && !Ua.s.i0(str2)) {
                jSONObjectB.put("app_version_code", this.f15031q);
            }
            com.braze.models.outgoing.l lVar2 = this.f15027m;
            if (lVar2 != null && !lVar2.isEmpty()) {
                JSONArray jSONArray = lVar2.f14833b;
                kotlin.jvm.internal.t.e(jSONArray, "jsonArrayForJsonPut");
                jSONObjectB.put("attributes", jSONArray);
            }
            com.braze.models.b bVar = this.f15028n;
            if (bVar != null && !bVar.f14764b) {
                jSONObjectB.put("events", JsonUtils.constructJsonArray(bVar.f14763a));
            }
            SdkFlavor sdkFlavor = this.f15026l;
            if (sdkFlavor != null) {
                jSONObjectB.put("sdk_flavor", sdkFlavor.getPropertiesJSONObject());
            }
            EnumSet enumSet = this.f15029o;
            if (enumSet != null) {
                BrazeSdkMetadata.Companion.getClass();
                kotlin.jvm.internal.t.f(enumSet, "set");
                ArrayList arrayList = new ArrayList(kotlin.collections.q.v(enumSet, 10));
                Iterator it = enumSet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BrazeSdkMetadata) it.next()).jsonKey);
                }
                jSONObjectB.put("sdk_metadata", new JSONArray((Collection) kotlin.collections.q.S0(arrayList)));
            }
            jSONObjectB.put("respond_with", this.f15025k.getPropertiesJSONObject());
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e5, false, new Ka.a() { // from class: X2.D
                public final Object invoke() {
                    return com.braze.requests.g.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15032r;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(dVar, "internalPublisher");
        if (this.f15025k.c()) {
            dVar.b(new d0(this), d0.class);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e eVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        if (this.f15025k.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: X2.E
                public final Object invoke() {
                    return com.braze.requests.g.m();
                }
            }, 7, (Object) null);
            ((com.braze.events.d) eVar).b(new c0(this), c0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(HashMap map) {
        kotlin.jvm.internal.t.f(map, "existingHeaders");
        super.a(map);
        if (!this.f15025k.isEmpty() && this.f15025k.c()) {
            map.put("X-Braze-TriggersRequest", "true");
            map.put("X-Braze-DataRequest", "true");
        }
    }
}
