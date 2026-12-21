package apptentive.com.android.feedback.lifecycle;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.feedback.ApptentiveClient;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.InternalEvent;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveLifecycleObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/lifecycle/ApptentiveLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", AssuranceConstants.AssuranceEventType.CLIENT, "Lapptentive/com/android/feedback/ApptentiveClient;", "stateExecutor", "Lapptentive/com/android/concurrent/Executor;", "onForeground", "Lkotlin/Function0;", "", "onBackground", "(Lapptentive/com/android/feedback/ApptentiveClient;Lapptentive/com/android/concurrent/Executor;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getClient", "()Lapptentive/com/android/feedback/ApptentiveClient;", "onStart", "owner", "Landroidx/lifecycle/LifecycleOwner;", "onStop", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentiveLifecycleObserver implements DefaultLifecycleObserver {
    private final ApptentiveClient client;
    private final Function0<Unit> onBackground;
    private final Function0<Unit> onForeground;
    private final Executor stateExecutor;

    public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    public ApptentiveLifecycleObserver(ApptentiveClient apptentiveClient, Executor executor, Function0<Unit> function0, Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(apptentiveClient, AssuranceConstants.AssuranceEventType.CLIENT);
        Intrinsics.checkNotNullParameter(executor, "stateExecutor");
        Intrinsics.checkNotNullParameter(function0, "onForeground");
        Intrinsics.checkNotNullParameter(function1, "onBackground");
        this.client = apptentiveClient;
        this.stateExecutor = executor;
        this.onForeground = function0;
        this.onBackground = function1;
    }

    public final ApptentiveClient getClient() {
        return this.client;
    }

    public void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.stateExecutor.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.lifecycle.ApptentiveLifecycleObserver.onStop.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m88invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m88invoke() {
                Log.d(LogTags.INSTANCE.getLIFE_CYCLE_OBSERVER(), "App is in background");
                ApptentiveClient.DefaultImpls.engage$default(ApptentiveLifecycleObserver.this.getClient(), Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_EXIT.getLabelName(), null, 2, null), null, 2, null);
                ApptentiveLifecycleObserver.this.onBackground.invoke();
            }
        });
        super.onStop(owner);
    }

    public void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStart(owner);
        this.stateExecutor.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.lifecycle.ApptentiveLifecycleObserver.onStart.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m87invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m87invoke() {
                Log.d(LogTags.INSTANCE.getLIFE_CYCLE_OBSERVER(), "App is in foreground");
                ApptentiveLifecycleObserver.this.onForeground.invoke();
            }
        });
    }
}
