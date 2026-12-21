package com.onetrust.otpublishers.headless.cmp.api;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import com.google.common.util.concurrent.ListenableFuture;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class a {
    public final Context a;

    /* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.api.a$a, reason: collision with other inner class name */
    public static final class C0061a implements Observer<WorkInfo> {
        public final /* synthetic */ LiveData<WorkInfo> a;
        public final /* synthetic */ Lambda b;
        public final /* synthetic */ a c;
        public final /* synthetic */ Context d;
        public final /* synthetic */ String e;
        public final /* synthetic */ com.onetrust.otpublishers.headless.Internal.Preferences.e f;

        public C0061a(LiveData<WorkInfo> liveData, Function0<Unit> function0, a aVar, Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
            this.a = liveData;
            this.b = (Lambda) function0;
            this.c = aVar;
            this.d = context;
            this.e = str;
            this.f = eVar;
        }

        public final void onChanged(Object obj) throws JSONException {
            WorkInfo workInfo = (WorkInfo) obj;
            Intrinsics.checkNotNullParameter(workInfo, "workInfo");
            if (workInfo.getState().isFinished()) {
                this.a.removeObserver(this);
                this.b.invoke();
                return;
            }
            if (workInfo.getState() == WorkInfo.State.RUNNING) {
                OTLogger.a("CPWorker", 3, "Work is still running");
                return;
            }
            a aVar = this.c;
            Context context = this.d;
            String str = this.e;
            com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = this.f;
            aVar.getClass();
            a.a(context, str, eVar);
            this.a.removeObserver(this);
            this.b.invoke();
        }
    }

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "callerContext");
        this.a = context;
    }

    public static final /* synthetic */ boolean a(a aVar, String str) {
        aVar.getClass();
        return a(str);
    }

    public static final Object a(a aVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, f fVar) {
        aVar.getClass();
        return CoroutineScopeKt.coroutineScope(new b(str, aVar, oTPublishersHeadlessSDK, null), fVar);
    }

    public static final Object a(a aVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, j jVar) {
        aVar.getClass();
        return BuildersKt.withContext(Dispatchers.getIO(), new e(str, aVar, oTPublishersHeadlessSDK, null), jVar);
    }

    public static boolean a(String str) {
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
                    OTLogger.c("CoroutineUtil", "Error parsing json data: " + e.getMessage());
                }
            } catch (Exception e2) {
                OTLogger.c("CoroutineUtil", "Error parsing json data: " + e2.getMessage());
            }
        }
        return true;
    }

    public static final Object a(a aVar, List list, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, h hVar) {
        return CoroutineScopeKt.coroutineScope(new c(list, aVar, str, oTPublishersHeadlessSDK, null), hVar);
    }

    public final void a(Context context, LifecycleOwner lifecycleOwner, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "onReady");
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_ID", null);
        if (string != null) {
            UUID uuidFromString = UUID.fromString(string);
            if (lifecycleOwner != null) {
                LiveData workInfoByIdLiveData = WorkManager.getInstance(context).getWorkInfoByIdLiveData(uuidFromString);
                Intrinsics.checkNotNullExpressionValue(workInfoByIdLiveData, "getWorkInfoByIdLiveData(...)");
                workInfoByIdLiveData.observe(lifecycleOwner, new C0061a(workInfoByIdLiveData, function0, this, context, string, eVar));
                return;
            } else {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                WorkManager workManager = WorkManager.getInstance(context);
                Intrinsics.checkNotNullExpressionValue(workManager, "getInstance(...)");
                a(workManager, uuidFromString, executorServiceNewSingleThreadExecutor, function0, this, context, string, eVar);
                return;
            }
        }
        function0.invoke();
    }

    public static final void a(final WorkManager workManager, final UUID uuid, final ExecutorService executorService, final Function0 function0, final a aVar, final Context context, final String str, final com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) {
        final ListenableFuture workInfoById = workManager.getWorkInfoById(uuid);
        Intrinsics.checkNotNullExpressionValue(workInfoById, "getWorkInfoById(...)");
        final boolean z = true;
        workInfoById.addListener(new Runnable() { // from class: com.onetrust.otpublishers.headless.cmp.api.a$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                a.a(workInfoById, function0, z, aVar, context, str, eVar, workManager, uuid, executorService);
            }
        }, executorService);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.onetrust.otpublishers.headless.cmp.api.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [kotlin.jvm.functions.Function0] */
    public static final void a(ListenableFuture listenableFuture, Function0 function0, boolean z, a aVar, Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar, WorkManager workManager, UUID uuid, ExecutorService executorService) {
        WorkInfo.State state;
        Intrinsics.checkNotNullParameter(listenableFuture, "$future");
        Intrinsics.checkNotNullParameter(function0, "$onReady");
        Intrinsics.checkNotNullParameter((Object) aVar, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(eVar, "$prefs");
        Intrinsics.checkNotNullParameter(workManager, "$workManager");
        try {
            WorkInfo workInfo = (WorkInfo) listenableFuture.get();
            if (workInfo != null && (state = workInfo.getState()) != null && state.isFinished()) {
                function0.invoke();
                return;
            }
            try {
                if ((workInfo != null ? workInfo.getState() : null) == WorkInfo.State.RUNNING && z) {
                    Thread.sleep(300L);
                    a(workManager, uuid, executorService, function0, aVar, context, str, eVar);
                } else {
                    aVar.getClass();
                    a(context, str, eVar);
                    function0.invoke();
                }
            } catch (Exception unused) {
                aVar.invoke();
            }
        } catch (Exception unused2) {
            aVar = function0;
        }
    }

    public static void a(Context context, String str, com.onetrust.otpublishers.headless.Internal.Preferences.e eVar) throws JSONException {
        OTLogger.a("CPWorker", 3, "Force consent logging");
        String string = eVar.b().getString("OT_CMP_SDK_LAST_WORKER_PAYLOAD", null);
        if (string == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(string);
        if (StringsKt.equals(str, jSONObject.optString("OT_CMP_SDK_LAST_WORKER_ID"), true)) {
            String string2 = jSONObject.getString("ot_cmp_consent_log_end_point");
            String string3 = jSONObject.getString("ot_cmp_payload_id");
            if (string2 != null && string2.length() != 0 && string3 != null && string3.length() != 0) {
                Intrinsics.checkNotNull(string2);
                Intrinsics.checkNotNull(string3);
                if (a(context, string2, string3)) {
                    WorkManager.getInstance(context).cancelWorkById(UUID.fromString(str));
                    SharedPreferences.Editor editorEdit = eVar.b().edit();
                    editorEdit.remove(string3);
                    editorEdit.remove("OT_CMP_SDK_LAST_WORKER_ID");
                    editorEdit.remove("OT_CMP_SDK_LAST_WORKER_PAYLOAD").apply();
                    OTLogger.a("ConsentRetry", 4, "Retry succeeded, original WorkManager job cancelled");
                    return;
                }
                OTLogger.a("ConsentRetry", 4, "Retry failed, WorkManager will continue retry attempts");
                return;
            }
            OTLogger.a("ConsentRetry", 6, "Missing required data in workerInfo");
        }
    }

    public static boolean a(Context context, String str, String str2) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e(context, ".OT_CMP_DEFAULT_USER");
        String string = eVar.b().getString(str2, null);
        if (string == null) {
            return false;
        }
        try {
            Response<String> responseB = new p(context).b(str, string);
            if (responseB != null && l.a(responseB.code())) {
                eVar.b().edit().remove(str2).apply();
                CharSequence charSequence = (CharSequence) responseB.body();
                if (charSequence == null || charSequence.length() == 0) {
                    OTLogger.c("ConsentRetry", "Empty response body received");
                } else {
                    com.onetrust.otpublishers.headless.cmp.constants.a.a(responseB.body(), "response.body()");
                    String str3 = (String) responseB.body();
                    if (str3 != null) {
                        new com.onetrust.otpublishers.headless.cmp.b(context).a(str3, true);
                    }
                }
                OTLogger.d("ConsentRetry", "Consent logging succeeded");
                return true;
            }
            OTLogger.c("ConsentRetry", "Consent logging failed: HTTP " + (responseB != null ? Integer.valueOf(responseB.code()) : null));
            eVar.b().edit().remove(str2).apply();
            return false;
        } catch (Exception e) {
            OTLogger.c("ConsentRetry", "Exception during consent logging: " + e.getMessage());
            return false;
        }
    }
}
