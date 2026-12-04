package com.braze.requests;

import com.braze.managers.d1;
import com.braze.storage.b3;
import com.braze.support.BrazeLogger;
import com.disney.id.android.Guest;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class x extends b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f15093k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f15094l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b3 b3Var, String str, String str2, ArrayList arrayList) {
        super(new com.braze.requests.util.d(str + "debugger/log", true), str2, b3Var, 8);
        kotlin.jvm.internal.t.f(b3Var, "serverConfigStorageProvider");
        kotlin.jvm.internal.t.f(str, "urlBase");
        kotlin.jvm.internal.t.f(arrayList, "logs");
        this.f15093k = arrayList;
        this.f15094l = n.SDK_DEBUGGER_LOG;
    }

    public static final String d() {
        return "Experienced JSONException while creating SDK Debugger Log request. Returning null.";
    }

    @Override // com.braze.requests.o
    public final boolean a() {
        return this.f15093k.isEmpty();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.o
    public final JSONObject b() throws NoWhenBranchMatchedException {
        JSONObject jSONObjectB = super.b();
        if (jSONObjectB == null) {
            return null;
        }
        try {
            String str = this.f14945b;
            if (str != null && !Ua.s.i0(str)) {
                jSONObjectB.put("user_id", this.f14945b);
            }
            JSONArray jSONArray = new JSONArray();
            for (com.braze.models.o oVar : this.f15093k) {
                oVar.getClass();
                jSONArray.put(new JSONObject().put("log", oVar.f14795a).put("time", oVar.f14796b));
            }
            jSONObjectB.put(Guest.DATA, new JSONArray().put(new JSONObject().put("type", "sdk_event_log").put(Guest.DATA, jSONArray)));
            return jSONObjectB;
        } catch (JSONException e5) {
            BrazeLogger.INSTANCE.brazelog((Object) this, BrazeLogger.Priority.E, (Throwable) e5, true, new Ka.a() { // from class: X2.T
                public final Object invoke() {
                    return com.braze.requests.x.d();
                }
            });
            return null;
        }
    }

    @Override // com.braze.requests.o
    public final n c() {
        return this.f15094l;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.braze.requests.b, com.braze.requests.p
    public final void a(com.braze.events.e eVar, com.braze.events.e eVar2, final com.braze.models.response.d dVar) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(eVar, "internalPublisher");
        kotlin.jvm.internal.t.f(eVar2, "externalPublisher");
        kotlin.jvm.internal.t.f(dVar, "responseError");
        super.a(eVar, eVar2, dVar);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, new Ka.a() { // from class: X2.U
            public final Object invoke() {
                return com.braze.requests.x.a(dVar);
            }
        }, 3, (Object) null);
        ((com.braze.events.d) eVar).b(new com.braze.events.internal.t(new d1()), com.braze.events.internal.t.class);
    }

    public static final String a(com.braze.models.response.d dVar) {
        return "SDK Debugger Log Request failed " + dVar.a() + ". Disabling SDK Debugger.";
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(HashMap map) {
        kotlin.jvm.internal.t.f(map, "existingHeaders");
        super.a(map);
        map.put("X-Braze-Rec-Auth-Code", this.f14946c.y());
    }
}
