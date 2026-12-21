package com.braze.push;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.braze.Constants;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.support.BrazeLogger;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationTrampolineActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014J\b\u0010\u0007\u001a\u00020\u0004H\u0014J\b\u0010\b\u001a\u00020\u0004H\u0014¨\u0006\t"}, d2 = {"Lcom/braze/push/NotificationTrampolineActivity;", "Landroid/app/Activity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "android-sdk-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class NotificationTrampolineActivity extends Activity implements TraceFieldInterface {
    public Trace _nr_trace;

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("NotificationTrampolineActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "NotificationTrampolineActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "NotificationTrampolineActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onCreate.1
            public final String invoke() {
                return "NotificationTrampolineActivity created";
            }
        }, 2, (Object) null);
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    protected void onResume() {
        NotificationTrampolineActivity notificationTrampolineActivity;
        super.onResume();
        try {
            final Intent intent = getIntent();
            try {
                if (intent == null) {
                    try {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.1
                            public final String invoke() {
                                return "Notification trampoline activity received null intent. Doing nothing.";
                            }
                        }, 3, (Object) null);
                        finish();
                        return;
                    } catch (Exception e) {
                        e = e;
                        notificationTrampolineActivity = this;
                    }
                } else {
                    notificationTrampolineActivity = this;
                    String action = intent.getAction();
                    if (action == null) {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, notificationTrampolineActivity, (BrazeLogger.Priority) null, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.2
                            public final String invoke() {
                                return "Notification trampoline activity received intent with null action. Doing nothing.";
                            }
                        }, 3, (Object) null);
                        notificationTrampolineActivity.finish();
                        return;
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, notificationTrampolineActivity, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public final String invoke() {
                            return "Notification trampoline activity received intent: " + intent;
                        }
                    }, 2, (Object) null);
                    Intent intent2 = new Intent(action).setClass(notificationTrampolineActivity, BrazeNotificationUtils.getNotificationReceiverClass());
                    Intrinsics.checkNotNullExpressionValue(intent2, "Intent(action).setClass(…otificationReceiverClass)");
                    Bundle extras = intent.getExtras();
                    if (extras != null) {
                        intent2.putExtras(extras);
                    }
                    if (Constants.isAmazonDevice()) {
                        BrazePushReceiver.Companion.handleReceivedIntent$default(BrazePushReceiver.INSTANCE, notificationTrampolineActivity, intent2, false, 4, null);
                    } else {
                        BrazePushReceiver.INSTANCE.handleReceivedIntent(notificationTrampolineActivity, intent2, false);
                    }
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, notificationTrampolineActivity, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.6
                        public final String invoke() {
                            return "Notification trampoline activity finished processing. Delaying before finishing activity.";
                        }
                    }, 2, (Object) null);
                    BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200, null, notificationTrampolineActivity.new AnonymousClass7(null), 2, null);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            notificationTrampolineActivity = this;
        }
        BrazeLogger.INSTANCE.brazelog(notificationTrampolineActivity, BrazeLogger.Priority.E, e, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.5
            public final String invoke() {
                return "Failed to route intent to notification receiver";
            }
        });
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, notificationTrampolineActivity, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.6
            public final String invoke() {
                return "Notification trampoline activity finished processing. Delaying before finishing activity.";
            }
        }, 2, (Object) null);
        BrazeCoroutineScope.launchDelayed$default(BrazeCoroutineScope.INSTANCE, 200, null, notificationTrampolineActivity.new AnonymousClass7(null), 2, null);
    }

    /* JADX INFO: renamed from: com.braze.push.NotificationTrampolineActivity$onResume$7, reason: invalid class name */
    /* JADX INFO: compiled from: NotificationTrampolineActivity.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.braze.push.NotificationTrampolineActivity$onResume$7", f = "NotificationTrampolineActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass7 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return NotificationTrampolineActivity.this.new AnonymousClass7(continuation);
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, NotificationTrampolineActivity.this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onResume.7.1
                public final String invoke() {
                    return "Delay complete. Finishing Notification trampoline activity now";
                }
            }, 2, (Object) null);
            NotificationTrampolineActivity.this.finish();
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new Function0<String>() { // from class: com.braze.push.NotificationTrampolineActivity.onPause.1
            public final String invoke() {
                return "Notification trampoline activity paused and finishing";
            }
        }, 2, (Object) null);
        finish();
    }
}
