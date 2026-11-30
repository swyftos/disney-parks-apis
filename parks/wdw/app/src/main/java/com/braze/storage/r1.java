package com.braze.storage;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.StringUtils;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.security.NoSuchAlgorithmException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
public final class r1 {
    public final SharedPreferences a;

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public r1(Context context, String str, String str2) throws NoWhenBranchMatchedException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context.getSharedPreferences("com.appboy.storage.session_storage" + StringUtils.getCacheFileSuffix(context, str, str2), 0);
    }

    public static final String b() {
        return "Could not create new mutable session for open session.";
    }

    public static final String d() {
        return "Failed to set end time to now for session json data";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(com.braze.models.p pVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pVar, "session");
        String str = pVar.a.b;
        JSONObject propertiesJSONObject = pVar.getPropertiesJSONObject();
        SharedPreferences.Editor editorEdit = this.a.edit();
        a(propertiesJSONObject);
        editorEdit.putString(str, propertiesJSONObject == null ? propertiesJSONObject.toString() : JSONObjectInstrumentation.toString(propertiesJSONObject));
        if (!pVar.d) {
            editorEdit.putString("current_open_session", str);
        } else if (Intrinsics.areEqual(this.a.getString("current_open_session", ResidentOffersDataFactory.EMPTY_STRING), str)) {
            editorEdit.remove("current_open_session");
        }
        editorEdit.apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.braze.models.p c() throws NoWhenBranchMatchedException {
        String str = ResidentOffersDataFactory.EMPTY_STRING;
        if (!this.a.contains("current_open_session")) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Function0() { // from class: ag.o4
                public final Object invoke() {
                    return com.braze.storage.r1.a();
                }
            }, 7, (Object) null);
            return null;
        }
        try {
            String string = this.a.getString(this.a.getString("current_open_session", ResidentOffersDataFactory.EMPTY_STRING), ResidentOffersDataFactory.EMPTY_STRING);
            if (string != null) {
                str = string;
            }
            return new com.braze.models.p(new JSONObject(str));
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.p4
                public final Object invoke() {
                    return com.braze.storage.r1.b();
                }
            }, 4, (Object) null);
            return null;
        }
    }

    public static final String a() {
        return "No stored open session in storage.";
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "sessionId");
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.remove(str);
        if (Intrinsics.areEqual(str, this.a.getString("current_open_session", null))) {
            editorEdit.remove("current_open_session");
        }
        editorEdit.apply();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(JSONObject jSONObject) throws NoWhenBranchMatchedException {
        if (jSONObject.has("end_time")) {
            return;
        }
        try {
            jSONObject.put("end_time", DateTimeUtils.nowInSecondsPrecise());
        } catch (JSONException e) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e, false, new Function0() { // from class: ag.n4
                public final Object invoke() {
                    return com.braze.storage.r1.d();
                }
            }, 4, (Object) null);
        }
    }
}
