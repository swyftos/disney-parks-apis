package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.work.t0;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class b {

    @NotNull
    public final Context a;

    public static final class a implements s0<androidx.work.s0> {
        public final /* synthetic */ m0<androidx.work.s0> a;
        public final /* synthetic */ Lambda b;
        public final /* synthetic */ b c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ String e;
        public final /* synthetic */ com.onetrust.otpublishers.headless.Internal.Preferences.e f;

        public a(m0<androidx.work.s0> m0Var, Function0<Unit> function0, b bVar, Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
            this.a = m0Var;
            this.b = (Lambda) function0;
            this.c = bVar;
            this.d = context;
            this.e = str;
            this.f = eVar;
        }

        public final void onChanged(Object obj) throws JSONException {
            androidx.work.s0 s0Var = (androidx.work.s0) obj;
            Intrinsics.checkNotNullParameter(s0Var, "workInfo");
            if (s0Var.c().isFinished()) {
                this.a.removeObserver(this);
                this.b.invoke();
                return;
            }
            if (s0Var.c() == androidx.work.s0.c.RUNNING) {
                OTLogger.a("CPWorker", 3, "Work is still running");
                return;
            }
            b bVar = this.c;
            Context context = this.d;
            String str = this.e;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.f;
            bVar.getClass();
            b.f(context, str, eVar);
            this.a.removeObserver(this);
            this.b.invoke();
        }
    }

    public b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "callerContext");
        this.a = context;
    }

    public static final Object b(b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, k kVar) {
        bVar.getClass();
        return kotlinx.coroutines.i.g(g1.b(), new f(str, bVar, oTPublishersHeadlessSDK, null), kVar);
    }

    public static final Object c(b bVar, String str, g gVar) {
        bVar.getClass();
        return q0.g(new c(str, bVar, null), gVar);
    }

    public static final Object d(b bVar, List list, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, i iVar) {
        return q0.g(new d(list, bVar, str, oTPublishersHeadlessSDK, null), iVar);
    }

    public static void f(Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) throws JSONException {
        OTLogger.a("CPWorker", 3, "Force consent logging");
        String string = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_PAYLOAD", null);
        if (string == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(string);
        if (StringsKt.equals(str, jSONObject.optString("OT_CMP_SDK_LAST_WORKER_ID"), true)) {
            String string2 = jSONObject.getString("ot_cmp_consent_log_end_point");
            String string3 = jSONObject.getString("ot_cmp_payload_id");
            if (string2 == null || string2.length() == 0 || string3 == null || string3.length() == 0) {
                OTLogger.a("ConsentRetry", 6, "Missing required data in workerInfo");
                return;
            }
            Intrinsics.checkNotNull(string2);
            Intrinsics.checkNotNull(string3);
            if (!i(context, string2, string3)) {
                OTLogger.a("ConsentRetry", 4, "Retry failed, WorkManager will continue retry attempts");
                return;
            }
            t0.j(context).d(UUID.fromString(str));
            SharedPreferences.Editor editorEdit = eVar.b().edit();
            editorEdit.remove(string3);
            editorEdit.remove("OT_CMP_SDK_LAST_WORKER_ID");
            editorEdit.remove("OT_CMP_SDK_LAST_WORKER_PAYLOAD").apply();
            OTLogger.a("ConsentRetry", 4, "Retry succeeded, original WorkManager job cancelled");
        }
    }

    public static final void g(final t0 t0Var, final UUID uuid, final ExecutorService executorService, final Function0 function0, final b bVar, final Context context, final String str, final com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        final com.google.common.util.concurrent.p pVarK = t0Var.k(uuid);
        Intrinsics.checkNotNullExpressionValue(pVarK, "getWorkInfoById(...)");
        final boolean z = true;
        pVarK.addListener(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.api.a
            @Override // java.lang.Runnable
            public final void run() {
                b.h(pVarK, function0, z, bVar, context, str, eVar, t0Var, uuid, executorService);
            }
        }, executorService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.onetrust.otpublishers.headless.cmp.api.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.jvm.functions.Function0] */
    public static final void h(com.google.common.util.concurrent.p pVar, Function0 function0, boolean z, b bVar, Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, t0 t0Var, UUID uuid, ExecutorService executorService) {
        androidx.work.s0.c cVarC;
        Intrinsics.checkNotNullParameter(pVar, "$future");
        Intrinsics.checkNotNullParameter(function0, "$onReady");
        Intrinsics.checkNotNullParameter((Object) bVar, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(eVar, "$prefs");
        Intrinsics.checkNotNullParameter(t0Var, "$workManager");
        try {
            androidx.work.s0 s0Var = (androidx.work.s0) pVar.get();
            if (s0Var != null && (cVarC = s0Var.c()) != null && cVarC.isFinished()) {
                function0.invoke();
                return;
            }
            try {
                if ((s0Var != null ? s0Var.c() : null) == androidx.work.s0.c.RUNNING && z) {
                    Thread.sleep(300L);
                    g(t0Var, uuid, executorService, function0, bVar, context, str, eVar);
                } else {
                    bVar.getClass();
                    f(context, str, eVar);
                    function0.invoke();
                }
            } catch (Exception unused) {
                bVar.invoke();
            }
        } catch (Exception unused2) {
            bVar = function0;
        }
    }

    public static boolean i(Context context, String str, String str2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString(str2, null);
        if (string == null) {
            return false;
        }
        try {
            Response<String> responseS = new v(context).s(str, string);
            if (responseS == null || !com.onetrust.otpublishers.headless.Internal.Network.b.a(responseS.code())) {
                OTLogger.g("ConsentRetry", "Consent logging failed: HTTP " + (responseS != null ? Integer.valueOf(responseS.code()) : null));
                eVar.b().edit().remove(str2).apply();
                return false;
            }
            eVar.b().edit().remove(str2).apply();
            CharSequence charSequence = (CharSequence) responseS.body();
            if (charSequence == null || charSequence.length() == 0) {
                OTLogger.g("ConsentRetry", "Empty response body received");
            } else {
                com.onetrust.otpublishers.headless.cmp.constants.a.a(responseS.body(), "response.body()");
                String str3 = (String) responseS.body();
                if (str3 != null) {
                    new com.onetrust.otpublishers.headless.cmp.a(context).l(str3);
                }
            }
            OTLogger.h("ConsentRetry", "Consent logging succeeded");
            return true;
        } catch (Exception e) {
            OTLogger.g("ConsentRetry", "Exception during consent logging: " + e.getMessage());
            return false;
        }
    }

    public static final /* synthetic */ boolean j(b bVar, String str) {
        bVar.getClass();
        return k(str);
    }

    public static boolean k(String str) {
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("errors");
                if (jSONObject.length() == 0) {
                    return true;
                }
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                    return (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.length() : 0) > 0;
                } catch (Exception e) {
                    OTLogger.g("CoroutineUtil", "Error parsing json data: " + e.getMessage());
                }
            } catch (Exception e2) {
                OTLogger.g("CoroutineUtil", "Error parsing json data: " + e2.getMessage());
            }
        }
        return true;
    }

    public final void e(Context context, e0 e0Var, Function0<Unit> function0) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_ID", null);
        if (string == null) {
            function0.invoke();
            return;
        }
        UUID uuidFromString = UUID.fromString(string);
        if (e0Var != null) {
            m0 m0VarL = t0.j(context).l(uuidFromString);
            Intrinsics.checkNotNullExpressionValue(m0VarL, "getWorkInfoByIdLiveData(...)");
            m0VarL.observe(e0Var, new a(m0VarL, function0, this, context, string, eVar));
        } else {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            t0 t0VarJ = t0.j(context);
            Intrinsics.checkNotNullExpressionValue(t0VarJ, "getInstance(...)");
            g(t0VarJ, uuidFromString, executorServiceNewSingleThreadExecutor, function0, this, context, string, eVar);
        }
    }
}
