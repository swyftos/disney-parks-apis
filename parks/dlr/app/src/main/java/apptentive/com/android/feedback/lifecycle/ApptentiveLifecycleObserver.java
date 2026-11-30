package apptentive.com.android.feedback.lifecycle;

import ab.e;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import apptentive.com.android.feedback.ApptentiveClient;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.InternalEvent;
import fb.d;
import fb.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/lifecycle/ApptentiveLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lapptentive/com/android/feedback/ApptentiveClient;", "client", "Lab/e;", "stateExecutor", "Lkotlin/Function0;", "", "onForeground", "onBackground", "<init>", "(Lapptentive/com/android/feedback/ApptentiveClient;Lab/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/lifecycle/e0;", "owner", "onStop", "(Landroidx/lifecycle/e0;)V", "onStart", "Lapptentive/com/android/feedback/ApptentiveClient;", "getClient", "()Lapptentive/com/android/feedback/ApptentiveClient;", "Lab/e;", "Lkotlin/jvm/functions/Function0;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentiveLifecycleObserver implements DefaultLifecycleObserver {

    @NotNull
    private final ApptentiveClient client;

    @NotNull
    private final Function0<Unit> onBackground;

    @NotNull
    private final Function0<Unit> onForeground;

    @NotNull
    private final e stateExecutor;

    public ApptentiveLifecycleObserver(@NotNull ApptentiveClient apptentiveClient, @NotNull e eVar, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
        Intrinsics.checkNotNullParameter(apptentiveClient, "client");
        Intrinsics.checkNotNullParameter(eVar, "stateExecutor");
        Intrinsics.checkNotNullParameter(function0, "onForeground");
        Intrinsics.checkNotNullParameter(function1, "onBackground");
        this.client = apptentiveClient;
        this.stateExecutor = eVar;
        this.onForeground = function0;
        this.onBackground = function1;
    }

    @NotNull
    public final ApptentiveClient getClient() {
        return this.client;
    }

    public /* bridge */ /* synthetic */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ /* synthetic */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ /* synthetic */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ /* synthetic */ void onResume(@NotNull e0 e0Var) {
        super.onResume(e0Var);
    }

    public void onStart(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStart(owner);
        this.stateExecutor.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.lifecycle.ApptentiveLifecycleObserver.onStart.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m90invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m90invoke() {
                d.b(g.a.o(), "App is in foreground");
                ApptentiveLifecycleObserver.this.onForeground.invoke();
            }
        });
    }

    public void onStop(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.stateExecutor.a(new Function0<Unit>() { // from class: apptentive.com.android.feedback.lifecycle.ApptentiveLifecycleObserver.onStop.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m91invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m91invoke() {
                d.b(g.a.o(), "App is in background");
                ApptentiveClient.DefaultImpls.engage$default(ApptentiveLifecycleObserver.this.getClient(), Event.Companion.internal$default(Event.INSTANCE, InternalEvent.APP_EXIT.getLabelName(), null, 2, null), null, 2, null);
                ApptentiveLifecycleObserver.this.onBackground.invoke();
            }
        });
        super.onStop(owner);
    }
}
