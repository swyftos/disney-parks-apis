package co.ujet.android.service;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleService;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import co.ujet.android.R;
import co.ujet.android.UjetErrorCode;
import co.ujet.android.UjetEventType;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.b;
import co.ujet.android.app.call.CallListener;
import co.ujet.android.app.call.incall.UjetCallActivity;
import co.ujet.android.app.common.MenuData;
import co.ujet.android.app.common.SessionEventData;
import co.ujet.android.clean.domain.EmptyUseCaseCallback;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetQueueLevelAudibleMessages;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.clean.entity.audiblemessages.AudibleMessages;
import co.ujet.android.clean.entity.audiblemessages.QueueLevelAudibleMessages;
import co.ujet.android.clean.entity.enduser.EndUser;
import co.ujet.android.common.audio.AudioPlayer;
import co.ujet.android.common.audio.AudioRouter;
import co.ujet.android.common.audio.CallAudioFocusManager;
import co.ujet.android.common.log.LoggerImpl;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.commons.domain.agent.Agent;
import co.ujet.android.commons.libs.graffiti.cache.BitmapMemCache;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetEventNotificationManager;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.call.CallTransport;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportListener;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportState;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import co.ujet.android.modulemanager.entrypoints.call.FailureReason;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.call.CallAccessTokenFetcherImpl;
import co.ujet.android.service.call.CallAudibleMessageManager;
import co.ujet.android.service.call.CallAudibleMessagePlayer;
import co.ujet.android.service.call.CallFactory;
import co.ujet.android.service.call.CallManager;
import co.ujet.android.service.call.CallNotificationManager;
import co.ujet.android.service.call.push.CallPushEventProvider;
import co.ujet.android.service.call.push.CallPushEventProviderImpl;
import co.ujet.android.service.common.AgentManager;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseHandler;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lco/ujet/android/service/UjetCallService;", "Lco/ujet/android/service/UjetCommunicationService;", "Lco/ujet/android/modulemanager/entrypoints/call/CallTransportListener;", "Lco/ujet/android/smartaction/SmartActionListener;", "<init>", "()V", "Companion", "PhoneStateListenerDelegate", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetCallService extends UjetCommunicationService implements CallTransportListener, SmartActionListener {
    public static final /* synthetic */ int K = 0;
    public CallTransport A;
    public boolean B;
    public UjetCallService$registerAudioRecordingCallback$1 C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final UjetCallService$callStatusListener$1 G;
    public final UjetCallService$callAudioFocusListener$1 H;
    public final UjetCallService$audioRouterListener$1 I;
    public final UjetCallService$mediaUploadListener$1 J;
    public final AgentManager g;
    public final InCallState h;
    public CallManager i;
    public CallNotificationManager j;
    public CustomDataDelegate k;
    public AudioManager l;
    public AudioRouter m;
    public CallAudioFocusManager n;
    public CallAudibleMessageManager o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public String t;
    public CallListener u;
    public NetworkConnectionReceiver v;
    public int w;
    public PhoneStateListenerDelegate x;
    public Job y;
    public boolean z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lco/ujet/android/service/UjetCallService$Companion;", "", "", "CALL_INTERRUPTED_DETAIL", "Ljava/lang/String;", "DISCONNECT_FAIL_DETAIL", "EXTRA_CALL_ID", "EXTRA_DAP_WITH_PREFERRED_CHANNEL_ENABLED", "EXTRA_DEFLECTED_TO_VOICEMAIL", "EXTRA_MENU_ID", "EXTRA_VOICEMAIL_REASON", "", "VOICEMAIL_STATUS_CONNECTING", "I", "VOICEMAIL_STATUS_CREATED", "VOICEMAIL_STATUS_DEFAULT", "VOICEMAIL_STATUS_RECORDED", "VOICEMAIL_STATUS_RECORDING", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Activity activity, int i, String str, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "context");
            Intent intent = new Intent(activity, (Class<?>) UjetCallService.class);
            intent.putExtra("menu_id", i);
            intent.putExtra("voicemail_reason", str);
            intent.putExtra("deflected_to_voicemail", z);
            ContextCompat.startForegroundService(activity, intent);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/UjetCallService$PhoneStateListenerDelegate;", "Landroid/telephony/PhoneStateListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class PhoneStateListenerDelegate extends PhoneStateListener {
        public PhoneStateListenerDelegate() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "incomingNumber");
            if (i == 2) {
                UjetCallService.a(UjetCallService.this);
            }
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CallStatus.values().length];
            try {
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[5] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[6] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[7] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[9] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[10] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[13] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[14] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[15] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            a = iArr;
            int[] iArr2 = new int[FailureReason.values().length];
            try {
                iArr2[FailureReason.GENERIC_FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[FailureReason.CONNECTION_FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[FailureReason.TRANSPORT_FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            b = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [co.ujet.android.service.UjetCallService$mediaUploadListener$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [co.ujet.android.service.UjetCallService$callStatusListener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [co.ujet.android.service.UjetCallService$callAudioFocusListener$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [co.ujet.android.service.UjetCallService$audioRouterListener$1] */
    public UjetCallService() {
        AgentManager agentManager = new AgentManager();
        this.g = agentManager;
        this.h = new InCallState(agentManager);
        this.D = LazyKt.lazy(new UjetCallService$audioModeListener$2(this));
        this.E = LazyKt.lazy(new Function0<CallPushEventProvider>() { // from class: co.ujet.android.service.UjetCallService$callPushEventProvider$2
            public final Object invoke() {
                PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
                return new CallPushEventProviderImpl();
            }
        });
        this.F = LazyKt.lazy(new Function0<TelephonyManager>() { // from class: co.ujet.android.service.UjetCallService$telephonyService$2
            {
                super(0);
            }

            public final Object invoke() {
                Object systemService = this.a.getApplicationContext().getSystemService("phone");
                if (systemService instanceof TelephonyManager) {
                    return (TelephonyManager) systemService;
                }
                return null;
            }
        });
        this.G = new CallManager.CallStatusListener() { // from class: co.ujet.android.service.UjetCallService$callStatusListener$1
            public long a = -1;

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a(Call call, CallFailReason callFailReason, String str) {
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.j();
                }
                if (call != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                    boolean z = callFailReason == CallFailReason.EndUserAbandoned || callFailReason == CallFailReason.EndUserCanceled || callFailReason == CallFailReason.EndUserRejected;
                    UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
                    UjetCallService ujetCallService = this.b;
                    UjetEventType ujetEventType = UjetEventType.SessionEnded;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    ujetEventNotificationManagerC.a(UjetCallService.a(ujetCallService, ujetEventType, call, b.a(new Object[]{Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis))}, 1, Locale.US, "%02d seconds", "format(...)"), z ? "end_user" : "agent"));
                    AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
                    Object systemService = this.b.getSystemService("accessibility");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
                    String string = this.b.getString(R.string.ujet_call_notification_ended);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_call_notification_ended)");
                    accessibilityUtil.invokeTalkbackAnnouncementEvent((AccessibilityManager) systemService, string);
                }
                this.b.e().setCall(null);
                this.b.e().setPreferredVoipProvider(null);
                Logger.d("Next call doesn't exist and stop the call service", new Object[0]);
                if (str == null || str.length() == 0 || !StringsKt.contains$default(str, "VOICEMAIL", false, 2, (Object) null)) {
                    CoBrowseUI coBrowseUIE = SmartActionManager.e();
                    if (coBrowseUIE != null) {
                        Intrinsics.checkNotNullParameter(coBrowseUIE, "coBrowseUI");
                        ((CoBrowseHandler) coBrowseUIE.f.getValue()).a();
                    }
                    this.b.stopSelf();
                }
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void b(Call call) {
                Intrinsics.checkNotNullParameter(call, "call");
                UjetCallService ujetCallService = this.b;
                int i = UjetCallService.K;
                ujetCallService.c(call);
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void e() {
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.k();
                }
                this.b.stopSelf();
                int i = UjetActivity.p;
                UjetActivity.Companion.a((Context) this.b, (Bundle) null);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [android.content.Context, co.ujet.android.service.UjetCallService] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void onError() {
                ?? r0 = this.b;
                CallListener callListener = r0.u;
                if (callListener != null) {
                    callListener.a(r0.getString(R.string.ujet_error_call_create_fail_android));
                }
                CallListener callListener2 = this.b.u;
                if (callListener2 != null) {
                    callListener2.k();
                }
                this.b.stopSelf();
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void b() {
                Injection.n(this.b).a(UjetErrorCode.VOIP_LIBRARY_NOT_FOUND.getErrorCode());
                this.b.stopSelf();
                SessionManagerUtil.a();
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void b(int i) {
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.b(i);
                }
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a() {
                Unit unit;
                String string = this.b.getString(R.string.ujet_not_supported_error_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_…_supported_error_message)");
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.b(string);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    Context applicationContext = this.b.getApplicationContext();
                    if (applicationContext == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "context ?: return");
                    Toast.makeText(applicationContext, string, 1).show();
                    Intrinsics.checkNotNullParameter(applicationContext, "context");
                    LocalBroadcastManager.getInstance(applicationContext).sendBroadcast(new Intent("co.ujet.broadcast.close_sdk"));
                }
                CallAudibleMessageManager callAudibleMessageManager = this.b.o;
                if (callAudibleMessageManager != null) {
                    callAudibleMessageManager.a();
                }
                this.b.stopSelf();
                SessionManagerUtil.a();
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a(Call call) {
                LifecycleService lifecycleService;
                int i;
                Intrinsics.checkNotNullParameter(call, "call");
                this.a = System.currentTimeMillis();
                Injection.c().b(UjetCallService.a(this.b, UjetEventType.SessionCreated, call, null, null));
                UjetCallService ujetCallService = this.b;
                InCallState inCallState = ujetCallService.h;
                inCallState.d = 0L;
                inCallState.e = false;
                ujetCallService.e().setCall(call);
                UjetCallService ujetCallService2 = this.b;
                if (!ujetCallService2.z) {
                    ujetCallService2.e().getRateRepository().a();
                }
                if (call.C() && this.b.p < call.getId()) {
                    this.b.p = call.getId();
                    this.b.q = 1;
                }
                if (call.C()) {
                    lifecycleService = this.b;
                    i = R.string.ujet_call_notification_recording_voicemail;
                } else {
                    lifecycleService = this.b;
                    i = R.string.ujet_call_notification_ongoing_call;
                }
                String string = lifecycleService.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "if (call.isVoicemail) {\n…going_call)\n            }");
                CallNotificationManager callNotificationManager = this.b.j;
                if (callNotificationManager != null) {
                    Intrinsics.checkNotNullParameter(string, "contentText");
                    if (callNotificationManager.e) {
                        Object systemService = callNotificationManager.c.getSystemService("notification");
                        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                        if (notificationManager != null) {
                            notificationManager.notify(100012, callNotificationManager.b(string));
                        }
                    } else {
                        callNotificationManager.c(string);
                    }
                }
                this.b.c(call);
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a(String str, int i, String str2) {
                Unit unit;
                Intrinsics.checkNotNullParameter(str, "reason");
                UjetCallService ujetCallService = this.b;
                CallListener callListener = ujetCallService.u;
                if (callListener != null) {
                    NetworkConnectionReceiver networkConnectionReceiver = ujetCallService.v;
                    if (!(networkConnectionReceiver != null ? networkConnectionReceiver.d : false)) {
                        callListener.a(str, i, str2);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    LifecycleService lifecycleService = this.b;
                    int i2 = UjetCallActivity.j;
                    Intrinsics.checkNotNullParameter(lifecycleService, "context");
                    Intrinsics.checkNotNullParameter(str, "reason");
                    Intent intent = new Intent((Context) lifecycleService, (Class<?>) UjetCallActivity.class);
                    intent.putExtra("error_reason", str);
                    intent.putExtra("error_code", i);
                    intent.putExtra("error_message", str2);
                    intent.addFlags(268435456);
                    intent.addFlags(131072);
                    lifecycleService.startActivity(intent);
                }
                NetworkConnectionReceiver networkConnectionReceiver2 = this.b.v;
                if (networkConnectionReceiver2 != null ? networkConnectionReceiver2.d : false) {
                    return;
                }
                Logger.f("Call failed with reason: [%s]", str);
                this.b.stopSelf();
                SessionManagerUtil.a();
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a(VirtualAgentSettings virtualAgentSettings, Call call) {
                Intrinsics.checkNotNullParameter(call, "call");
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.a(virtualAgentSettings, call);
                }
            }

            @Override // co.ujet.android.service.call.CallManager.CallStatusListener
            public final void a(int i) {
                CallListener callListener = this.b.u;
                if (callListener != null) {
                    callListener.a(i);
                }
            }
        };
        this.H = new CallAudioFocusManager.Listener() { // from class: co.ujet.android.service.UjetCallService$callAudioFocusListener$1
            public boolean a;

            @Override // co.ujet.android.common.audio.CallAudioFocusManager.Listener
            public final void a() {
                this.a = true;
            }

            @Override // co.ujet.android.common.audio.CallAudioFocusManager.Listener
            public final void b() {
                if (this.a) {
                    UjetCallService ujetCallService = this.b;
                    int i = UjetCallService.K;
                    ujetCallService.k();
                    this.b.l();
                }
                this.a = false;
            }
        };
        this.I = new AudioRouter.Listener() { // from class: co.ujet.android.service.UjetCallService$audioRouterListener$1
            @Override // co.ujet.android.common.audio.AudioRouter.Listener
            public final void a() {
                UjetCallService ujetCallService = this.a;
                int i = UjetCallService.K;
                ujetCallService.k();
                this.a.l();
            }

            @Override // co.ujet.android.common.audio.AudioRouter.Listener
            public final void b() {
                UjetCallService ujetCallService = this.a;
                int i = UjetCallService.K;
                ujetCallService.k();
                this.a.l();
            }

            @Override // co.ujet.android.common.audio.AudioRouter.Listener
            public final void a(AudioRouter.RouteTarget routeTarget) {
                Intrinsics.checkNotNullParameter(routeTarget, "routeTarget");
                Logger.e("Audio is routed to %s", routeTarget.name());
            }
        };
        this.J = new MediaUploader.MediaUploadListener() { // from class: co.ujet.android.service.UjetCallService$mediaUploadListener$1
            @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
            public final void a(MediaFile[] mediaFileArr, MediaFile[] mediaFileArr2) {
                Intrinsics.checkNotNullParameter(mediaFileArr, "successMediaFiles");
                Intrinsics.checkNotNullParameter(mediaFileArr2, "failedMediaFiles");
                Logger.e("%d files uploaded, %d files failed", Integer.valueOf(mediaFileArr.length), Integer.valueOf(mediaFileArr2.length));
            }

            @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
            public final void a(MediaFile[] mediaFileArr) {
                Intrinsics.checkNotNullParameter(mediaFileArr, "mediaFiles");
                Logger.e("Start uploading %d media files", Integer.valueOf(mediaFileArr.length));
            }
        };
    }

    public static final SessionEventData a(UjetCallService ujetCallService, UjetEventType ujetEventType, Call call, String str, String str2) {
        ujetCallService.getClass();
        if (ujetEventType != UjetEventType.SessionEnded) {
            MenuData menuData = new MenuData(String.valueOf(call.g()), call.h(), call.i(), ujetCallService.h().c);
            String strValueOf = String.valueOf(call.getId());
            EndUser endUser = call.getEndUser();
            return new SessionEventData(menuData, "call", strValueOf, endUser != null ? endUser.c() : null, 0, 0, null, null, str, ujetCallService.h().f);
        }
        MenuData menuData2 = new MenuData(String.valueOf(call.g()), call.h(), call.i(), ujetCallService.h().c);
        String strValueOf2 = String.valueOf(call.getId());
        EndUser endUser2 = call.getEndUser();
        String strC = endUser2 != null ? endUser2.c() : null;
        Agent agent = call.getAgent();
        return new SessionEventData(menuData2, "call", strValueOf2, strC, 0, 0, agent != null ? agent.getDisplayName() : null, str2, str, ujetCallService.h().f);
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        CallNotificationManager callNotificationManager = this.j;
        if (callNotificationManager != null) {
            callNotificationManager.a(100011, str);
        }
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final FragmentManager c() {
        CallListener callListener = this.u;
        if (callListener != null) {
            return callListener.c();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final CoBrowseUI d() {
        CallListener callListener = this.u;
        if (callListener != null) {
            return callListener.d();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r7.getId() == r0.c) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(final Call call) {
        CallAudibleMessageManager callAudibleMessageManager;
        if (this.o == null || CallAudibleMessageManager.a(call)) {
            CallAudibleMessageManager callAudibleMessageManager2 = this.o;
            if (callAudibleMessageManager2 == null) {
                callAudibleMessageManager = this.o;
                if (callAudibleMessageManager != null) {
                    Intrinsics.checkNotNullParameter(call, "call");
                }
                if (this.w == 0) {
                    UseCaseHandler useCaseHandlerD = Injection.d();
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
                    Intrinsics.checkNotNullParameter(applicationContext, "context");
                    useCaseHandlerD.b(new GetSelectedMenuId(Injection.k(applicationContext)), new GetSelectedMenuId.RequestValues(h().c), new EmptyUseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.service.UjetCallService$getCachedMenuId$1
                        @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                            Intrinsics.checkNotNullParameter(responseValue, "response");
                            this.a.w = responseValue.a;
                        }

                        @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                            Logger.f("Couldn't get cached menu id", new Object[0]);
                        }
                    });
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                UseCaseHandler useCaseHandlerD2 = Injection.d();
                Intrinsics.checkNotNullParameter(this, "context");
                useCaseHandlerD2.b(new GetQueueLevelAudibleMessages(Injection.b(this), Injection.i(this)), new GetQueueLevelAudibleMessages.RequestValues(this.w), new UseCase.UseCaseCallback<GetQueueLevelAudibleMessages.ResponseValue>() { // from class: co.ujet.android.service.UjetCallService$playAudibleMessages$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        AudibleMessages.AudibleMessage waiting;
                        GetQueueLevelAudibleMessages.ResponseValue responseValue = (GetQueueLevelAudibleMessages.ResponseValue) obj;
                        String strA = null;
                        QueueLevelAudibleMessages queueLevelAudibleMessages = responseValue != null ? responseValue.a : null;
                        Ref.ObjectRef objectRef2 = objectRef;
                        if (queueLevelAudibleMessages != null && (waiting = queueLevelAudibleMessages.getWaiting()) != null) {
                            strA = waiting.a();
                        }
                        objectRef2.element = strA;
                        UjetCallService.a(this, call, (String) objectRef.element);
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        Logger.f("Couldn't get audible message data", new Object[0]);
                        UjetCallService.a(this, call, (String) objectRef.element);
                    }
                });
                return true;
            }
            Intrinsics.checkNotNullParameter(call, "call");
            if (!callAudibleMessageManager2.b.get(call.getId(), false)) {
                callAudibleMessageManager = this.o;
                if (callAudibleMessageManager != null) {
                    Intrinsics.checkNotNullParameter(call, "call");
                }
                if (this.w == 0) {
                    UseCaseHandler useCaseHandlerD3 = Injection.d();
                    Context applicationContext2 = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "this.applicationContext");
                    Intrinsics.checkNotNullParameter(applicationContext2, "context");
                    useCaseHandlerD3.b(new GetSelectedMenuId(Injection.k(applicationContext2)), new GetSelectedMenuId.RequestValues(h().c), new EmptyUseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.service.UjetCallService$getCachedMenuId$1
                        @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void a(Object obj) {
                            GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                            Intrinsics.checkNotNullParameter(responseValue, "response");
                            this.a.w = responseValue.a;
                        }

                        @Override // co.ujet.android.clean.domain.EmptyUseCaseCallback, co.ujet.android.clean.domain.UseCase.UseCaseCallback
                        public final void onError() {
                            Logger.f("Couldn't get cached menu id", new Object[0]);
                        }
                    });
                }
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                UseCaseHandler useCaseHandlerD4 = Injection.d();
                Intrinsics.checkNotNullParameter(this, "context");
                useCaseHandlerD4.b(new GetQueueLevelAudibleMessages(Injection.b(this), Injection.i(this)), new GetQueueLevelAudibleMessages.RequestValues(this.w), new UseCase.UseCaseCallback<GetQueueLevelAudibleMessages.ResponseValue>() { // from class: co.ujet.android.service.UjetCallService$playAudibleMessages$1
                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void a(Object obj) {
                        AudibleMessages.AudibleMessage waiting;
                        GetQueueLevelAudibleMessages.ResponseValue responseValue = (GetQueueLevelAudibleMessages.ResponseValue) obj;
                        String strA = null;
                        QueueLevelAudibleMessages queueLevelAudibleMessages = responseValue != null ? responseValue.a : null;
                        Ref.ObjectRef objectRef3 = objectRef2;
                        if (queueLevelAudibleMessages != null && (waiting = queueLevelAudibleMessages.getWaiting()) != null) {
                            strA = waiting.a();
                        }
                        objectRef3.element = strA;
                        UjetCallService.a(this, call, (String) objectRef2.element);
                    }

                    @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                    public final void onError() {
                        Logger.f("Couldn't get audible message data", new Object[0]);
                        UjetCallService.a(this, call, (String) objectRef2.element);
                    }
                });
                return true;
            }
        }
        return false;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final View f() {
        CallListener callListener = this.u;
        if (callListener != null) {
            return callListener.f();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void g() {
        CallListener callListener = this.u;
        if (callListener != null) {
            callListener.g();
        }
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void i() {
        e().getRateRepository().c(false);
        a(CallFailReason.EndUserCanceled, "SDK receives disconnect request");
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void j() {
        a(CallFailReason.EndUserCanceled, "SDK interrupted");
    }

    public final void k() {
        boolean z = this.h.b;
        Logger.b("Mute: %s", Boolean.valueOf(z));
        AudioManager audioManager = this.l;
        if (audioManager != null) {
            audioManager.setMicrophoneMute(z);
        }
        CallTransport callTransport = this.A;
        if (z) {
            if (callTransport != null) {
                callTransport.mute();
            }
        } else if (callTransport != null) {
            callTransport.unMute();
        }
        CallListener callListener = this.u;
        if (callListener != null) {
            callListener.b(z);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        r1.d();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l() {
        boolean z = this.h.c;
        Logger.b("Speaker: %s", Boolean.valueOf(z));
        AudioRouter audioRouter = this.m;
        if (z) {
            if (audioRouter != null) {
                audioRouter.e();
            }
        } else if (audioRouter != null) {
        }
        CallListener callListener = this.u;
        if (callListener != null) {
            callListener.a(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean m() {
        return (ApplicationUtil.d(this) && UjetInternal.INSTANCE.isAnyActivityRunning(UjetCallActivity.class)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.media.AudioManager$AudioRecordingCallback, co.ujet.android.service.UjetCallService$registerAudioRecordingCallback$1] */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onCreate() {
        AudioManager audioManager;
        super.onCreate();
        Logger.e("UjetCallService created", new Object[0]);
        Object systemService = getSystemService("audio");
        AudioManager audioManager2 = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.l = audioManager2;
        if (audioManager2 == null) {
            Logger.f("Audio is not available on this device", new Object[0]);
        }
        ?? r0 = new AudioManager.AudioRecordingCallback() { // from class: co.ujet.android.service.UjetCallService$registerAudioRecordingCallback$1
            @Override // android.media.AudioManager.AudioRecordingCallback
            public final void onRecordingConfigChanged(List list) {
                if ((list != null ? list.size() : 0) > 1) {
                    UjetCallService.a(this.a);
                }
            }
        };
        this.C = r0;
        AudioManager audioManager3 = this.l;
        if (audioManager3 != 0) {
            audioManager3.registerAudioRecordingCallback(r0, null);
        }
        if (!Configuration.Companion.a().s && (audioManager = this.l) != null) {
            audioManager.addOnModeChangedListener(getMainExecutor(), (AudioManager.OnModeChangedListener) this.D.getValue());
        }
        CallAudioFocusManager callAudioFocusManager = new CallAudioFocusManager(this, this.H);
        this.n = callAudioFocusManager;
        if (callAudioFocusManager.b != null && !callAudioFocusManager.d) {
            AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(callAudioFocusManager).build();
            callAudioFocusManager.c = audioFocusRequestBuild;
            callAudioFocusManager.b.requestAudioFocus(audioFocusRequestBuild);
            callAudioFocusManager.b.setMode(3);
            callAudioFocusManager.d = true;
        }
        this.m = new AudioRouter(this, this.I);
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        this.o = new CallAudibleMessageManager(this, useCaseHandlerD, new GetAudibleMessages(Injection.b(this), Injection.i(this)));
        CallNotificationManager callNotificationManager = new CallNotificationManager(this);
        this.j = callNotificationManager;
        callNotificationManager.b(100011);
        CallNotificationManager callNotificationManager2 = this.j;
        if (callNotificationManager2 != null) {
            String string = getString(R.string.ujet_incall_connecting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.ujet_incall_connecting)");
            callNotificationManager2.c(string);
        }
        this.k = new CustomDataDelegate();
        ApiManager apiManagerA = Injection.a(this);
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        UjetContext ujetContextM = Injection.m(this);
        ApiManager apiManagerA2 = Injection.a(this);
        Intrinsics.checkNotNullParameter(this, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(this));
        UseCaseHandler useCaseHandlerD2 = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        LocalRepository localRepository = LocalRepository.getInstance(this, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        CallManager callManager = new CallManager(apiManagerA, new CallFactory(applicationContext, ujetContextM, apiManagerA2, chooseLanguage, useCaseHandlerD2, localRepository, this.k));
        this.i = callManager;
        callManager.d = this.G;
        callManager.i = true;
        callManager.b();
        UjetCallService$mediaUploadListener$1 ujetCallService$mediaUploadListener$1 = this.J;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new UjetCallService$initializePushEvents$1(this, null), 3, (Object) null);
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, LifecycleOwnerKt.getLifecycleScope(this), this, ujetCallService$mediaUploadListener$1);
        k();
        l();
        if (!Configuration.Companion.a().n) {
            int i = UjetCallActivity.j;
            Intrinsics.checkNotNullParameter(this, "context");
            Intent intent = new Intent((Context) this, (Class<?>) UjetCallActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            startActivity(intent);
        }
        NetworkConnectionReceiver networkConnectionReceiver = new NetworkConnectionReceiver(new Function0<Unit>() { // from class: co.ujet.android.service.UjetCallService.onCreate.1
            public final Object invoke() {
                Logger.f("Network disconnected", new Object[0]);
                CallListener callListener = UjetCallService.this.u;
                if (callListener != null) {
                    callListener.i();
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.UjetCallService.onCreate.2
            public final Object invoke() {
                Logger.b("Network reconnected", new Object[0]);
                CallListener callListener = UjetCallService.this.u;
                if (callListener != null) {
                    callListener.h();
                }
                return Unit.INSTANCE;
            }
        });
        this.v = networkConnectionReceiver;
        networkConnectionReceiver.a((Context) this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onDestroy() {
        AudioManager audioManager;
        UjetCallService$registerAudioRecordingCallback$1 ujetCallService$registerAudioRecordingCallback$1;
        Logger.b("Call service destroy", new Object[0]);
        stopForeground(true);
        NetworkConnectionReceiver networkConnectionReceiver = this.v;
        if (networkConnectionReceiver != null) {
            networkConnectionReceiver.b((Context) this);
        }
        this.v = null;
        this.k = null;
        CallTransport callTransport = this.A;
        if (callTransport != null) {
            callTransport.disconnect();
        }
        this.A = null;
        CallManager callManager = this.i;
        if (callManager != null) {
            callManager.d = null;
        }
        if (callManager != null) {
            callManager.i = false;
        }
        if (callManager != null) {
            callManager.j = true;
            callManager.i = false;
            if (callManager.e != null) {
                callManager.a((CallFailReason) null, (String) null, (Runnable) null);
            }
        }
        this.i = null;
        CallNotificationManager callNotificationManager = this.j;
        if (callNotificationManager != null) {
            callNotificationManager.b(100011);
            if (callNotificationManager.e) {
                Logger.b("Hide sticky call notification", new Object[0]);
                try {
                    callNotificationManager.c.unregisterReceiver(callNotificationManager.f);
                } catch (IllegalArgumentException unused) {
                }
                Object systemService = callNotificationManager.c.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null) {
                    notificationManager.cancel(100012);
                }
                callNotificationManager.d.stopForeground(true);
                callNotificationManager.e = false;
            }
        }
        this.j = null;
        CallAudibleMessageManager callAudibleMessageManager = this.o;
        if (callAudibleMessageManager != null) {
            callAudibleMessageManager.a();
        }
        this.o = null;
        AudioRouter audioRouter = this.m;
        if (audioRouter != null) {
            audioRouter.b();
        }
        this.m = null;
        CallAudioFocusManager callAudioFocusManager = this.n;
        if (callAudioFocusManager != null) {
            callAudioFocusManager.a();
        }
        this.n = null;
        AudioManager audioManager2 = this.l;
        if (audioManager2 != null && (ujetCallService$registerAudioRecordingCallback$1 = this.C) != null) {
            audioManager2.unregisterAudioRecordingCallback(ujetCallService$registerAudioRecordingCallback$1);
        }
        if (!Configuration.Companion.a().s && (audioManager = this.l) != null) {
            audioManager.removeOnModeChangedListener((AudioManager.OnModeChangedListener) this.D.getValue());
        }
        this.l = null;
        this.u = null;
        e().setCall(null);
        e().setPreferredVoipProvider(null);
        Context applicationContext = getApplicationContext();
        if (applicationContext != null) {
            RecordingPermissionUtils.Companion.a(applicationContext);
        }
        BitmapMemCache.INSTANCE.clear();
        SmartActionManager.b();
        SmartActionResultsDelegate.d = null;
        SmartActionManager.b();
        MediaUploader mediaUploader = SmartActionResultsDelegate.c;
        if (mediaUploader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaUploader");
            mediaUploader = null;
        }
        mediaUploader.c = null;
        SmartActionManager.e = null;
        SmartActionManager.k = null;
        SmartActionManager.s = false;
        SmartActionManager.r = null;
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("is_dap_with_preferred_channel_enabled", false) : false;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        String strC = RecordingPermissionUtils.Companion.c(applicationContext);
        int intExtra = intent != null ? intent.getIntExtra("call_id", 0) : 0;
        int intExtra2 = intent != null ? intent.getIntExtra("menu_id", 0) : 0;
        this.w = intExtra2;
        if (booleanExtra) {
            CallManager callManager = this.i;
            if (callManager != null) {
                callManager.a((Context) this);
            }
        } else if (intExtra > 0) {
            CallManager callManager2 = this.i;
            if (callManager2 != null) {
                callManager2.a(intExtra);
            }
        } else if (intExtra2 > 0) {
            this.t = intent != null ? intent.getStringExtra("voicemail_reason") : null;
            this.z = intent != null ? intent.getBooleanExtra("deflected_to_voicemail", false) : false;
            CallManager callManager3 = this.i;
            if (callManager3 != null) {
                callManager3.a(this.w, this.t, strC);
            }
        } else {
            Logger.f("Invalid arguments: call id and menu id don't exists", new Object[0]);
        }
        super.onStartCommand(intent, i, i2);
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x011c A[PHI: r0 r1 r7
  0x011c: PHI (r0v15 co.ujet.android.data.constant.CallFailReason) = (r0v13 co.ujet.android.data.constant.CallFailReason), (r0v17 co.ujet.android.data.constant.CallFailReason) binds: [B:73:0x011a, B:58:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r1v3 co.ujet.android.app.call.CallListener) = (r1v2 co.ujet.android.app.call.CallListener), (r1v5 co.ujet.android.app.call.CallListener) binds: [B:73:0x011a, B:58:0x00dd] A[DONT_GENERATE, DONT_INLINE]
  0x011c: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v8 java.lang.String) binds: [B:73:0x011a, B:58:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // co.ujet.android.modulemanager.entrypoints.call.CallTransportListener
    public final void onTransportStateChanged(CallTransportState callTransportState) {
        String strA;
        CallFailReason callFailReason;
        CallListener callListener;
        Call call;
        Call call2;
        Intrinsics.checkNotNullParameter(callTransportState, "state");
        if (Intrinsics.areEqual(callTransportState, CallTransportState.Connected.INSTANCE)) {
            CallManager callManager = this.i;
            if (callManager == null || (call2 = callManager.e) == null) {
                Logger.f("Call connected but current call is null", new Object[0]);
                return;
            }
            CallAudibleMessageManager callAudibleMessageManager = this.o;
            if (callAudibleMessageManager != null) {
                callAudibleMessageManager.a();
            }
            if (call2.C()) {
                Logger.d("Connected voip for voicemail %d", Integer.valueOf(call2.getId()));
                this.B = true;
                c(call2);
                return;
            } else {
                CallManager callManager2 = this.i;
                if (callManager2 != null) {
                    callManager2.a();
                }
                Logger.d("Connected voip", new Object[0]);
                return;
            }
        }
        if (Intrinsics.areEqual(callTransportState, CallTransportState.Disconnected.INSTANCE)) {
            CallManager callManager3 = this.i;
            if (callManager3 == null || (call = callManager3.e) == null) {
                Logger.d("Call disconnected but current call is null", new Object[0]);
                return;
            }
            if (this.p == call.getId()) {
                Logger.d("Disconnected voip for voicemail %d", Integer.valueOf(this.p));
                this.q = 4;
                c(call);
                return;
            } else {
                CallManager callManager4 = this.i;
                if (callManager4 != null) {
                    callManager4.a();
                }
                Logger.d("Disconnected voip", new Object[0]);
                return;
            }
        }
        if (Intrinsics.areEqual(callTransportState, CallTransportState.Connecting.INSTANCE)) {
            CallManager callManager5 = this.i;
            if ((callManager5 != null ? callManager5.e : null) == null) {
                Logger.f("Call connecting but current call is null", new Object[0]);
                return;
            }
            return;
        }
        if (callTransportState instanceof CallTransportState.Error) {
            strA = a(((CallTransportState.Error) callTransportState).getFailureReason());
            callFailReason = CallFailReason.EndUserPhoneDenied;
            CallManager callManager6 = this.i;
            if ((callManager6 != null ? callManager6.e : null) == null) {
                Logger.d("Call failed but current call is null", new Object[0]);
                return;
            }
            Logger.f("Call error: %s", strA);
            callListener = this.u;
            if (callListener != null) {
                callListener.a(strA);
            }
        } else {
            if (!(callTransportState instanceof CallTransportState.Failed)) {
                return;
            }
            strA = a(((CallTransportState.Failed) callTransportState).getFailureReason());
            callFailReason = Intrinsics.areEqual(e().getPreferredVoipProvider(), Constants.VOIP_PROVIDER_NEXMO) ? CallFailReason.VoipNexmoError : CallFailReason.VoipTwilioError;
            CallManager callManager7 = this.i;
            if ((callManager7 != null ? callManager7.e : null) == null) {
                Logger.d("Call failed but current call is null", new Object[0]);
                return;
            }
            Logger.f("Call error: %s", strA);
            callListener = this.u;
            if (callListener != null) {
                callListener.a(strA);
            }
        }
        a(callFailReason, "Call connection error");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[FALL_THROUGH] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Call call) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        CallStatus callStatusU = call.u();
        switch (callStatusU == null ? -1 : WhenMappings.a[callStatusU.ordinal()]) {
            case 1:
                z = !call.y();
                z2 = false;
                z3 = z2;
                z4 = z3;
                break;
            case 2:
                z = true;
                z2 = false;
                z3 = z2;
                z4 = z3;
                break;
            case 3:
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
            case 5:
                z2 = true;
                z = false;
                z3 = false;
                z4 = z3;
                break;
            case 6:
            case 7:
                CallAudibleMessageManager callAudibleMessageManager = this.o;
                if (callAudibleMessageManager != null) {
                    callAudibleMessageManager.a();
                }
                e().getCallRepository().a(0);
                e().getCallRepository().b(0L);
                e().getRateRepository().a(call);
                SmartActionManager.a(call);
                z3 = true;
                z = false;
                z2 = false;
                z4 = false;
                break;
            case 8:
                String failReason = call.getFailReason();
                if (failReason == null) {
                    failReason = "Unknown";
                }
                Logger.f("Call status. Call failed with reason: %s", failReason);
                CallFailReason callFailReasonA = CallFailReason.a(call.getFailReason());
                if (callFailReasonA != null && callFailReasonA.a()) {
                    Injection.n(this).a(UjetErrorCode.VOIP_CONNECTION_ERROR.getErrorCode());
                    break;
                }
            case 9:
            case 10:
            case 12:
            case 13:
                z4 = true;
                z = false;
                z2 = false;
                z3 = false;
                break;
            case 11:
                int i = this.q;
                if (i == 0 || i == 1) {
                    this.q = 2;
                } else if (i != 2) {
                    if (i == 3) {
                        CallTransport callTransport = this.A;
                        if (Intrinsics.areEqual(callTransport != null ? callTransport.getState() : null, CallTransportState.Disconnected.INSTANCE)) {
                            this.q = 4;
                            z4 = true;
                            z = false;
                            z2 = false;
                            z3 = false;
                        }
                        z = false;
                        z2 = false;
                        z3 = z2;
                    } else if (i == 4) {
                        z4 = true;
                        z = false;
                        z2 = false;
                        z3 = false;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = z2;
                    }
                    z4 = z3;
                } else if (this.B) {
                    this.q = 3;
                    z3 = true;
                    z = false;
                    z2 = false;
                    z4 = false;
                }
                z2 = true;
                z = false;
                z3 = false;
                z4 = z3;
                break;
            default:
                Logger.d("Call status is " + call.u(), new Object[0]);
                z = false;
                z2 = false;
                z3 = z2;
                z4 = z3;
                break;
        }
        if (z) {
            e(call);
        }
        if (z2) {
            a(call);
        }
        if (z3 && this.h.a() == 0) {
            this.h.a(SystemClock.elapsedRealtime());
        }
        if (z4) {
            CallAudibleMessageManager callAudibleMessageManager2 = this.o;
            if (callAudibleMessageManager2 != null) {
                callAudibleMessageManager2.a();
            }
            CallTransport callTransport2 = this.A;
            if (callTransport2 != null) {
                callTransport2.disconnect();
            }
            if (call.C()) {
                CallManager callManager = this.i;
                if (callManager != null) {
                    callManager.a(call);
                }
                this.p = 0;
            }
        }
        boolean z5 = this.r == call.getId();
        this.s = z5;
        if (z5) {
            this.r = 0;
            Agent agent = call.getAgent();
            if (agent != null) {
                this.g.a(agent);
            }
        }
        this.h.b(call.y());
    }

    public final void c(Call call) {
        List participants = call.getParticipants();
        if (participants != null) {
            AgentManager agentManager = this.g;
            agentManager.getClass();
            Intrinsics.checkNotNullParameter(participants, "agents");
            agentManager.c.clear();
            agentManager.c.addAll(participants);
        }
        e().getRateRepository().b(call);
        b(call);
        d(call);
    }

    public final void d(Call call) {
        if (this.u == null) {
            return;
        }
        CallStatus callStatusU = call.u();
        switch (callStatusU == null ? -1 : WhenMappings.a[callStatusU.ordinal()]) {
            case 1:
                if (!call.y()) {
                    CallListener callListener = this.u;
                    if (callListener != null) {
                        callListener.i(call);
                    }
                    Logger.e("Call is queued", new Object[0]);
                } else {
                    CallListener callListener2 = this.u;
                    if (callListener2 != null) {
                        callListener2.f(call);
                    }
                    Logger.e("Call is queued (escalating)", new Object[0]);
                }
                break;
            case 2:
                CallListener callListener3 = this.u;
                if (callListener3 != null) {
                    callListener3.g(call);
                }
                Logger.e("Call is assigned", new Object[0]);
                break;
            case 3:
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                CallListener callListener4 = this.u;
                if (callListener4 != null) {
                    callListener4.e(call);
                }
                Logger.e("Call is connecting", new Object[0]);
                break;
            case 5:
                CallListener callListener5 = this.u;
                if (callListener5 != null) {
                    callListener5.h(call);
                }
                Logger.e("Call is switching", new Object[0]);
                break;
            case 6:
            case 7:
                this.g.getClass();
                Agent agentA = AgentManager.a(call);
                if (call.y()) {
                    CallListener callListener6 = this.u;
                    if (callListener6 != null) {
                        callListener6.f(call);
                    }
                    Logger.e("Call is connected (escalating)", new Object[0]);
                } else if (agentA != null) {
                    CallListener callListener7 = this.u;
                    if (callListener7 != null) {
                        callListener7.a(call, agentA);
                    }
                    Logger.e("Call is connected", new Object[0]);
                }
                break;
            case 8:
                CallListener callListener8 = this.u;
                if (callListener8 != null) {
                    callListener8.k(call);
                }
                String failReason = call.getFailReason();
                if (failReason == null) {
                    failReason = "Unknown";
                }
                Logger.e("Call failed. Reason: %s", failReason);
                break;
            case 9:
                CallListener callListener9 = this.u;
                if (callListener9 != null) {
                    callListener9.l(call);
                }
                Logger.e("Call is finished", new Object[0]);
                break;
            case 10:
                CallListener callListener10 = this.u;
                if (callListener10 != null) {
                    callListener10.c(call);
                }
                Logger.e("Call is recovered", new Object[0]);
                break;
            case 11:
                int i = this.q;
                if (i == 2) {
                    CallListener callListener11 = this.u;
                    if (callListener11 != null) {
                        callListener11.b(call);
                    }
                    Logger.e("Voicemail is connecting", new Object[0]);
                } else if (i == 3) {
                    CallListener callListener12 = this.u;
                    if (callListener12 != null) {
                        callListener12.d(call);
                    }
                    Logger.e("Voicemail is recording", new Object[0]);
                } else if (i == 4) {
                    CallListener callListener13 = this.u;
                    if (callListener13 != null) {
                        callListener13.a(call);
                    }
                    Logger.e("Voicemail is recorded", new Object[0]);
                }
                break;
            case 12:
            case 13:
                CallListener callListener14 = this.u;
                if (callListener14 != null) {
                    callListener14.a(call);
                }
                Logger.e("Voicemail is recorded", new Object[0]);
                break;
            default:
                Logger.d("Call status is " + call.u(), new Object[0]);
                break;
        }
        if (this.s) {
            this.g.getClass();
            Agent agentA2 = AgentManager.a(call);
            if (agentA2 != null) {
                CallListener callListener15 = this.u;
                if (callListener15 != null) {
                    callListener15.b(call, agentA2);
                }
                Logger.e("Call is transferred", new Object[0]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetCallService ujetCallService) {
        String strI;
        Call call;
        Call call2;
        ujetCallService.getClass();
        Logger.b("Call ended: VoiP call is interrupted", new Object[0]);
        CallManager callManager = ujetCallService.i;
        if (callManager == null || (call2 = callManager.e) == null || (strI = call2.i()) == null) {
            strI = "";
        }
        CallManager callManager2 = ujetCallService.i;
        int iG = (callManager2 == null || (call = callManager2.e) == null) ? 0 : call.g();
        if (strI.length() > 0 && iG > 0) {
            CallManager callManager3 = ujetCallService.i;
            if (callManager3 != null) {
                callManager3.i = false;
            }
            ujetCallService.e().getRateRepository().a();
            int i = UjetCallActivity.j;
            Intrinsics.checkNotNullParameter(ujetCallService, "context");
            Intrinsics.checkNotNullParameter(strI, "path");
            Intent intent = new Intent((Context) ujetCallService, (Class<?>) UjetCallActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            intent.putExtra("ujet_message_extra", strI);
            intent.putExtra("ujet_menu_id", iG);
            ujetCallService.startActivity(intent);
        }
        ujetCallService.a(CallFailReason.EndUserCanceled, "Call interrupted");
    }

    public static final void a(final UjetCallService ujetCallService, Call call, String str) {
        MediaPlayer mediaPlayer;
        final CallAudibleMessageManager callAudibleMessageManager = ujetCallService.o;
        if (callAudibleMessageManager != null) {
            Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.service.UjetCallService$playAudibleMessages$2
                {
                    super(0);
                }

                public final Object invoke() {
                    Unit unit;
                    Call call2;
                    UjetCallService ujetCallService2 = this.a;
                    CallManager callManager = ujetCallService2.i;
                    if (callManager == null || (call2 = callManager.e) == null) {
                        unit = null;
                    } else {
                        ujetCallService2.a(call2);
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        Logger.f("No call after played connecting message", new Object[0]);
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(function0, "callback");
            if (CallAudibleMessageManager.a(call)) {
                Intrinsics.checkNotNullParameter(call, "call");
                if (call.getId() == callAudibleMessageManager.c) {
                    return;
                }
                Intrinsics.checkNotNullParameter(call, "call");
                if (callAudibleMessageManager.b.get(call.getId(), false)) {
                    return;
                }
                final int id = call.getId();
                int i = callAudibleMessageManager.c;
                if (i != 0 && id < i) {
                    Logger.e("Skipped playing audible messages for call %d", Integer.valueOf(id));
                    return;
                }
                callAudibleMessageManager.c = id;
                callAudibleMessageManager.d = function0;
                CallAudibleMessagePlayer callAudibleMessagePlayer = callAudibleMessageManager.a;
                AudioPlayer audioPlayer = callAudibleMessagePlayer.b;
                if (audioPlayer != null && (mediaPlayer = audioPlayer.a) != null && mediaPlayer.isPlaying()) {
                    AudioPlayer audioPlayer2 = callAudibleMessagePlayer.b;
                    MediaPlayer mediaPlayer2 = audioPlayer2.a;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.stop();
                        audioPlayer2.a.release();
                        audioPlayer2.a = null;
                    }
                    callAudibleMessagePlayer.b.b = null;
                }
                callAudibleMessagePlayer.c = 1;
                CallAudibleMessagePlayer callAudibleMessagePlayer2 = callAudibleMessageManager.a;
                boolean isRecordingPermitted = call.getIsRecordingPermitted();
                CallAudibleMessagePlayer.OnCompletionListener onCompletionListener = new CallAudibleMessagePlayer.OnCompletionListener() { // from class: co.ujet.android.service.call.CallAudibleMessageManager$play$1
                    @Override // co.ujet.android.service.call.CallAudibleMessagePlayer.OnCompletionListener
                    public final void a() {
                        callAudibleMessageManager.b.append(id, true);
                        CallAudibleMessageManager callAudibleMessageManager2 = callAudibleMessageManager;
                        callAudibleMessageManager2.c = 0;
                        Function0 function1 = callAudibleMessageManager2.d;
                        if (function1 != null) {
                            function1.invoke();
                        }
                    }
                };
                if (callAudibleMessagePlayer2.c != 1) {
                    return;
                }
                callAudibleMessagePlayer2.d = isRecordingPermitted;
                callAudibleMessagePlayer2.n = str;
                callAudibleMessagePlayer2.o = onCompletionListener;
                callAudibleMessagePlayer2.c = 2;
                callAudibleMessagePlayer2.b();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Call call) {
        CallTransport callTransport = this.A;
        if (callTransport != null && !Intrinsics.areEqual(callTransport.getState(), CallTransportState.Disconnected.INSTANCE)) {
            int id = call.getId();
            CallTransport callTransport2 = this.A;
            Logger.d("Can't connect call " + id + " because existing transport state is " + (callTransport2 != null ? callTransport2.getState() : null), new Object[0]);
            return;
        }
        if (e(call)) {
            return;
        }
        CallTransportFactory callTransportFactoryA = CallManager.Companion.a(e().getPreferredVoipProvider());
        if (callTransportFactoryA == null) {
            Logger.c("No call transport factory found for provider type: " + e().getPreferredVoipProvider() + ", call id: " + call.getId(), new Object[0]);
            return;
        }
        CallStatus callStatusU = call.u();
        if ((callStatusU == null || !callStatusU.a()) && !(call.u() == CallStatus.Voicemail && this.q == 2)) {
            return;
        }
        CallTransport callTransportCreateCallTransport = callTransportFactoryA.createCallTransport(this, call.getRegion(), call.getId(), call.o(), this, new CallAccessTokenFetcherImpl(b(), call.getId()), LoggerImpl.a);
        if (this.h.e()) {
            callTransportCreateCallTransport.mute();
        } else {
            callTransportCreateCallTransport.unMute();
        }
        callTransportCreateCallTransport.connect();
        this.A = callTransportCreateCallTransport;
    }

    public final void a(CallFailReason callFailReason, String str) {
        String strName = callFailReason.name();
        if (strName == null) {
            strName = "Unknown";
        }
        Logger.f("Call ended. Reason: %s Detail: %s", strName, str != null ? str : "Unknown");
        CallManager callManager = this.i;
        UploadRepository uploadRepository = null;
        Call call = callManager != null ? callManager.e : null;
        if (call == null || !call.C()) {
            CallManager callManager2 = this.i;
            if (callManager2 != null && callManager2.e != null) {
                callManager2.a(callFailReason, str, (Runnable) null);
            }
        } else {
            if (this.p < call.getId()) {
                this.p = call.getId();
            }
            CallTransport callTransport = this.A;
            if (callTransport != null) {
                callTransport.disconnect();
            }
            if (str != null && str.length() != 0 && Intrinsics.areEqual(str, "SDK receives disconnect request")) {
                SessionManagerUtil.a();
            }
        }
        UploadRepository uploadRepository2 = this.d;
        if (uploadRepository2 != null) {
            uploadRepository = uploadRepository2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
        }
        uploadRepository.b();
        SmartActionManager.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String a(FailureReason failureReason) {
        String string;
        String str;
        int i = WhenMappings.b[failureReason.ordinal()];
        if (i == 1) {
            string = getString(R.string.ujet_error_call_twilio);
            str = "getString(R.string.ujet_error_call_twilio)";
        } else if (i == 2) {
            string = getString(R.string.ujet_error_call_connection);
            str = "getString(R.string.ujet_error_call_connection)";
        } else if (i != 3) {
            string = getString(R.string.ujet_error_call_unknown);
            str = "getString(R.string.ujet_error_call_unknown)";
        } else {
            string = getString(R.string.ujet_error_insufficient_data_connectivity);
            str = "getString(R.string.ujet_…icient_data_connectivity)";
        }
        Intrinsics.checkNotNullExpressionValue(string, str);
        return string;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final boolean a() {
        return m();
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "sessionCode");
        Intrinsics.checkNotNullParameter(str2, "deviceId");
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
    }
}
