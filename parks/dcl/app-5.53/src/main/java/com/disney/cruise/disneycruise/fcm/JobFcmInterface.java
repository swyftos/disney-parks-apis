package com.disney.cruise.disneycruise.fcm;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobFcmInterface.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface;", "", "prepareSaveFcmToken", "", "context", "Landroid/content/Context;", C4Replicator.REPLICATOR_AUTH_TOKEN, "", FeatureFlag.ID, "fetchFcmToken", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface JobFcmInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: JobFcmInterface.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/cruise/disneycruise/fcm/JobFcmInterface$Companion;", "", "<init>", "()V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    default void prepareSaveFcmToken(Context context, String token, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(token, C4Replicator.REPLICATOR_AUTH_TOKEN);
        Intrinsics.checkNotNullParameter(id, FeatureFlag.ID);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("KEY_FCM_TOKEN", token);
        persistableBundle.putString("KEY_FCM_ID", id);
        JobInfo jobInfoBuild = new JobInfo.Builder(C4Constants.DocumentFlags.EXISTS, new ComponentName(context, (Class<?>) RegistrationIntentService.class)).setExtras(persistableBundle).setRequiredNetworkType(1).setBackoffCriteria(500L, 0).build();
        Object systemService = context.getSystemService("jobscheduler");
        JobScheduler jobScheduler = systemService instanceof JobScheduler ? (JobScheduler) systemService : null;
        if (jobScheduler != null) {
            jobScheduler.schedule(jobInfoBuild);
        }
    }

    default void fetchFcmToken(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Task instanceId = FirebaseInstanceId.getInstance().getInstanceId();
        final Function1 function1 = new Function1() { // from class: com.disney.cruise.disneycruise.fcm.JobFcmInterface$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return JobFcmInterface.fetchFcmToken$lambda$1(this.f$0, context, (InstanceIdResult) obj);
            }
        };
        instanceId.addOnSuccessListener(new OnSuccessListener() { // from class: com.disney.cruise.disneycruise.fcm.JobFcmInterface$$ExternalSyntheticLambda1
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Unit fetchFcmToken$lambda$1(JobFcmInterface jobFcmInterface, Context context, InstanceIdResult instanceIdResult) {
        String token = instanceIdResult.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        String id = instanceIdResult.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        jobFcmInterface.prepareSaveFcmToken(context, token, id);
        return Unit.INSTANCE;
    }
}
