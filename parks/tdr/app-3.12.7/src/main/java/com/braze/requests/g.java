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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.braze.models.outgoing.k f24503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SdkFlavor f24504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.braze.models.outgoing.l f24505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.braze.models.b f24506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public EnumSet f24507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f24508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f24509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final n f24510r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b3 serverConfigStorageProvider, String urlBase, com.braze.models.outgoing.k outboundRespondWith) {
        super(new com.braze.requests.util.d(urlBase + Guest.DATA), (String) null, serverConfigStorageProvider, 10);
        C4448t.f(serverConfigStorageProvider, "serverConfigStorageProvider");
        C4448t.f(urlBase, "urlBase");
        C4448t.f(outboundRespondWith, "outboundRespondWith");
        this.f24503k = outboundRespondWith;
        this.f24510r = n.V3_DATA;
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
        arrayList.add(this.f24430i);
        arrayList.add(this.f24505m);
        arrayList.add(this.f24506n);
        arrayList.add(this.f24503k);
        if (!arrayList.isEmpty()) {
            for (com.braze.models.m mVar : arrayList) {
                if (mVar != null && !mVar.isEmpty()) {
                    return false;
                }
            }
        }
        ArrayList<com.braze.models.m> arrayList2 = new ArrayList();
        arrayList2.add(this.f24430i);
        for (com.braze.models.m mVar2 : arrayList2) {
            if (mVar2 != null && !mVar2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() {
        com.braze.models.outgoing.l lVar;
        com.braze.models.outgoing.h hVar = this.f24430i;
        if (hVar == null || !hVar.getKey().has(DeviceKey.NOTIFICATIONS_ENABLED.getKey()) || ((lVar = this.f24505m) != null && lVar.f24310a.has(DataStoreKey.PUSH_TOKEN.getKey()))) {
            com.braze.models.outgoing.h hVar2 = this.f24430i;
            if (hVar2 != null) {
                hVar2.f24301m = true;
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: W2.C
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.g.d();
                }
            }, 7, (Object) null);
            com.braze.models.outgoing.h hVar3 = this.f24430i;
            if (hVar3 != null) {
                hVar3.f24301m = false;
            }
        }
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            String str = this.f24508p;
            if (str != null) {
                jSONObjectB.put("app_version", str);
            }
            String str2 = this.f24509q;
            if (str2 != null && !Ua.s.i0(str2)) {
                jSONObjectB.put("app_version_code", this.f24509q);
            }
            com.braze.models.outgoing.l lVar2 = this.f24505m;
            if (lVar2 != null && !lVar2.isEmpty()) {
                JSONArray jsonArrayForJsonPut = lVar2.f24311b;
                C4448t.e(jsonArrayForJsonPut, "jsonArrayForJsonPut");
                jSONObjectB.put("attributes", jsonArrayForJsonPut);
            }
            com.braze.models.b bVar = this.f24506n;
            if (bVar != null && !bVar.f24242b) {
                jSONObjectB.put("events", JsonUtils.constructJsonArray(bVar.f24241a));
            }
            SdkFlavor sdkFlavor = this.f24504l;
            if (sdkFlavor != null) {
                jSONObjectB.put("sdk_flavor", sdkFlavor.getKey());
            }
            EnumSet set = this.f24507o;
            if (set != null) {
                BrazeSdkMetadata.Companion.getClass();
                C4448t.f(set, "set");
                ArrayList arrayList = new ArrayList(C4423q.v(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((BrazeSdkMetadata) it.next()).jsonKey);
                }
                jSONObjectB.put("sdk_metadata", new JSONArray((Collection) C4423q.S0(arrayList)));
            }
            jSONObjectB.put("respond_with", this.f24503k.getKey());
            return jSONObjectB;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.W, (Throwable) e10, false, new Ka.a() { // from class: W2.D
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.g.l();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f24510r;
    }

    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.d internalPublisher) {
        C4448t.f(internalPublisher, "internalPublisher");
        if (this.f24503k.c()) {
            internalPublisher.b(new d0(this), d0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e internalPublisher) {
        C4448t.f(internalPublisher, "internalPublisher");
        if (this.f24503k.c()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: W2.E
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.requests.g.m();
                }
            }, 7, (Object) null);
            ((com.braze.events.d) internalPublisher).b(new c0(this), c0.class);
        }
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(HashMap existingHeaders) {
        C4448t.f(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        if (!this.f24503k.isEmpty() && this.f24503k.c()) {
            existingHeaders.put("X-Braze-TriggersRequest", "true");
            existingHeaders.put("X-Braze-DataRequest", "true");
        }
    }
}
