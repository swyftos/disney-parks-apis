package co.ujet.android.service;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import co.ujet.android.R;
import co.ujet.android.UjetRequestListener;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.EmptyApiCallback;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.request.VerifiableRequest;
import co.ujet.android.app.call.inappivr.incall.InAppIvrCallStateListener;
import co.ujet.android.app.call.inappivr.incall.UjetInAppIvrActivity;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.UseCaseHandlerKtxKt$execute$3;
import co.ujet.android.clean.domain.inappivrcall.usecase.GetInAppIvrCallArgs;
import co.ujet.android.clean.domain.inappivrcall.usecase.InvalidateInAppIvrCallArgs;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.ApplicationUtil;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.commons.domain.MediaFile;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.push.inappivrcall.IVRCallPushEventProvider;
import co.ujet.android.push.inappivrcall.IVRCallPushEventProviderImpl;
import co.ujet.android.receiver.NetworkConnectionReceiver;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.service.inappivrcall.InAppIvrCallNotificationManager;
import co.ujet.android.smartaction.SmartActionListener;
import co.ujet.android.smartaction.data.VerificationType;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.manager.VerificationManager;
import co.ujet.android.smartaction.ui.cobrowse.CoBrowseUI;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\t"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService;", "Lco/ujet/android/service/UjetCommunicationService;", "Lco/ujet/android/smartaction/SmartActionListener;", "<init>", "()V", "CallStateListener", "Companion", "InAppIvrCallUpdateTask", "PhoneStateListenerDelegate", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetInAppIvrCallService extends UjetCommunicationService implements SmartActionListener {
    public static final /* synthetic */ int s = 0;
    public PhoneStateListenerDelegate g;
    public CallStateListener h;
    public InAppIvrCallStateListener i;
    public InAppIvrCallNotificationManager j;
    public int k;
    public Timer l;
    public UseCaseHandler m;
    public InvalidateInAppIvrCallArgs n;
    public NetworkConnectionReceiver o;
    public final Lazy p = LazyKt.lazy(new Function0<IVRCallPushEventProvider>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$ivrCallPushEventProvider$2
        public final Object invoke() {
            PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
            return new IVRCallPushEventProviderImpl();
        }
    });
    public final Lazy q = LazyKt.lazy(new Function0<TelephonyManager>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$telephonyService$2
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
    public final UjetInAppIvrCallService$mediaUploadListener$1 r = new MediaUploader.MediaUploadListener() { // from class: co.ujet.android.service.UjetInAppIvrCallService$mediaUploadListener$1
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService$CallStateListener;", "Landroid/telephony/TelephonyCallback;", "Landroid/telephony/TelephonyCallback$CallStateListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class CallStateListener extends TelephonyCallback implements TelephonyCallback.CallStateListener {
        public CallStateListener() {
        }

        @Override // android.telephony.TelephonyCallback.CallStateListener
        public final void onCallStateChanged(int i) {
            UjetInAppIvrCallService.a(UjetInAppIvrCallService.this, i);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService$InAppIvrCallUpdateTask;", "Ljava/util/TimerTask;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class InAppIvrCallUpdateTask extends TimerTask {
        public InAppIvrCallUpdateTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            UjetInAppIvrCallService ujetInAppIvrCallService = UjetInAppIvrCallService.this;
            if (ujetInAppIvrCallService.k == 0) {
                return;
            }
            ApiManager apiManagerB = ujetInAppIvrCallService.b();
            final UjetInAppIvrCallService ujetInAppIvrCallService2 = UjetInAppIvrCallService.this;
            apiManagerB.a(ujetInAppIvrCallService2.k, new EmptyApiCallback<Call>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$InAppIvrCallUpdateTask$run$1
                @Override // co.ujet.android.api.lib.EmptyApiCallback, co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Call call;
                    CallStatus callStatusU;
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    if (apiResponse.a == 200 && (call = (Call) apiResponse.c) != null && (callStatusU = call.u()) != null && callStatusU.b()) {
                        UjetInAppIvrCallService ujetInAppIvrCallService3 = ujetInAppIvrCallService2;
                        int i = UjetInAppIvrCallService.s;
                        ujetInAppIvrCallService3.k();
                    }
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService$PhoneStateListenerDelegate;", "Landroid/telephony/PhoneStateListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class PhoneStateListenerDelegate extends PhoneStateListener {
        public PhoneStateListenerDelegate() {
        }

        @Override // android.telephony.PhoneStateListener
        public final void onCallStateChanged(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "incomingNumber");
            UjetInAppIvrCallService.a(UjetInAppIvrCallService.this, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetInAppIvrCallService ujetInAppIvrCallService, int i) {
        if (i != 0) {
            ujetInAppIvrCallService.getClass();
            return;
        }
        Object systemService = ujetInAppIvrCallService.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getMode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return;
        }
        Logger.b("Call ended: No ongoing communications", new Object[0]);
        ujetInAppIvrCallService.k();
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager = this.j;
        if (inAppIvrCallNotificationManager != null) {
            inAppIvrCallNotificationManager.a(10003, str);
        }
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final FragmentManager c() {
        InAppIvrCallStateListener inAppIvrCallStateListener = this.i;
        if (inAppIvrCallStateListener != null) {
            return inAppIvrCallStateListener.c();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final CoBrowseUI d() {
        InAppIvrCallStateListener inAppIvrCallStateListener = this.i;
        if (inAppIvrCallStateListener != null) {
            return inAppIvrCallStateListener.d();
        }
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final View f() {
        return null;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void g() {
        InAppIvrCallStateListener inAppIvrCallStateListener = this.i;
        if (inAppIvrCallStateListener != null) {
            inAppIvrCallStateListener.g();
        }
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void i() {
        e().getRateRepository().c(false);
        k();
    }

    @Override // co.ujet.android.service.UjetCommunicationService
    public final void j() {
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        Logger.b("Ended in-app ivr call", new Object[0]);
        SessionManagerUtil.a();
        stopSelf();
        InAppIvrCallStateListener inAppIvrCallStateListener = this.i;
        if (inAppIvrCallStateListener != null) {
            inAppIvrCallStateListener.b();
        }
        this.i = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onCreate() {
        super.onCreate();
        UjetInAppIvrCallService$mediaUploadListener$1 ujetInAppIvrCallService$mediaUploadListener$1 = this.r;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new UjetInAppIvrCallService$initializePushEvents$1(this, null), 3, (Object) null);
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, LifecycleOwnerKt.getLifecycleScope(this), this, ujetInAppIvrCallService$mediaUploadListener$1);
        if (!Configuration.Companion.a().s) {
            this.h = new CallStateListener();
            TelephonyManager telephonyManager = (TelephonyManager) this.q.getValue();
            if (telephonyManager != null) {
                Executor mainExecutor = getApplicationContext().getMainExecutor();
                CallStateListener callStateListener = this.h;
                if (callStateListener == null) {
                    return;
                } else {
                    telephonyManager.registerTelephonyCallback(mainExecutor, callStateListener);
                }
            }
        }
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager = new InAppIvrCallNotificationManager(this);
        this.j = inAppIvrCallNotificationManager;
        inAppIvrCallNotificationManager.b(10003);
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager2 = this.j;
        if (inAppIvrCallNotificationManager2 != null && !inAppIvrCallNotificationManager2.e) {
            inAppIvrCallNotificationManager2.d.startForeground(10004, inAppIvrCallNotificationManager2.a("ujet_support_call_channel").setContentTitle(ApplicationUtil.c(inAppIvrCallNotificationManager2.c)).setContentText(inAppIvrCallNotificationManager2.c.getString(R.string.ujet_incall_connecting)).setPriority(0).setVisibility(1).setOngoing(true).setSmallIcon(R.drawable.ujet_ic_call_white_img).setContentIntent(inAppIvrCallNotificationManager2.a(10004)).setCategory("call").build(), 128);
            Logger.d("Start InAppIvrCallService as a foreground", new Object[0]);
            inAppIvrCallNotificationManager2.e = true;
        }
        this.m = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        this.n = new InvalidateInAppIvrCallArgs(Injection.h(this));
        Intrinsics.checkNotNullParameter(this, "context");
        GetInAppIvrCallArgs getInAppIvrCallArgs = new GetInAppIvrCallArgs(Injection.h(this));
        UseCaseHandler useCaseHandler = this.m;
        if (useCaseHandler != null) {
            GetInAppIvrCallArgs.RequestValues requestValues = new GetInAppIvrCallArgs.RequestValues();
            Function1<GetInAppIvrCallArgs.ResponseValue, Unit> function1 = new Function1<GetInAppIvrCallArgs.ResponseValue, Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.1
                public final Object invoke(Object obj) {
                    InAppIvrCallArgs inAppIvrCallArgs = ((GetInAppIvrCallArgs.ResponseValue) obj).a;
                    if (inAppIvrCallArgs == null || inAppIvrCallArgs.a() == 0) {
                        Logger.f("Call id not exists", new Object[0]);
                        SessionManagerUtil.a();
                        UjetInAppIvrCallService.this.stopSelf();
                    } else {
                        final UjetInAppIvrCallService ujetInAppIvrCallService = UjetInAppIvrCallService.this;
                        int iA = inAppIvrCallArgs.a();
                        if (iA == 0) {
                            int i = UjetInAppIvrCallService.s;
                            ujetInAppIvrCallService.getClass();
                            Logger.f("Call id should be not zero", new Object[0]);
                        } else {
                            ujetInAppIvrCallService.k = iA;
                            Logger.b("Set the call id to %d", Integer.valueOf(iA));
                            ApiManager apiManagerB = ujetInAppIvrCallService.b();
                            TaskCallback<Call> taskCallback = new TaskCallback<Call>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$setCallId$1
                                @Override // co.ujet.android.common.TaskCallback
                                public final void onTaskFailure() {
                                    UjetInAppIvrCallService ujetInAppIvrCallService2 = ujetInAppIvrCallService;
                                    int i2 = UjetInAppIvrCallService.s;
                                    ujetInAppIvrCallService2.k();
                                }

                                @Override // co.ujet.android.common.TaskCallback
                                public final void onTaskSuccess(Call call) {
                                    Call call2 = call;
                                    Intrinsics.checkNotNullParameter(call2, "call");
                                    UjetInAppIvrCallService.a(ujetInAppIvrCallService, call2);
                                }
                            };
                            apiManagerB.getClass();
                            Intrinsics.checkNotNullParameter(taskCallback, "callback");
                            apiManagerB.a(iA, new TaskCallbackWrapper(taskCallback));
                            if (ujetInAppIvrCallService.l == null) {
                                Timer timer = new Timer();
                                ujetInAppIvrCallService.l = timer;
                                timer.schedule(ujetInAppIvrCallService.new InAppIvrCallUpdateTask(), 0L, ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            Function0<Unit> function0 = new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.2
                public final Object invoke() {
                    Logger.f("In-app IVR call doesn't exist", new Object[0]);
                    SessionManagerUtil.a();
                    UjetInAppIvrCallService.this.stopSelf();
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
            Intrinsics.checkNotNullParameter(getInAppIvrCallArgs, "useCase");
            Intrinsics.checkNotNullParameter(requestValues, "requestValue");
            Intrinsics.checkNotNullParameter(function1, "onSuccess");
            Intrinsics.checkNotNullParameter(function0, "onError");
            useCaseHandler.a(getInAppIvrCallArgs, requestValues, new UseCaseHandlerKtxKt$execute$3(function1, function0));
        }
        NetworkConnectionReceiver networkConnectionReceiver = new NetworkConnectionReceiver(new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.3
            public final Object invoke() {
                Logger.f("Network disconnected", new Object[0]);
                InAppIvrCallStateListener inAppIvrCallStateListener = UjetInAppIvrCallService.this.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.i();
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.4
            public final Object invoke() {
                Logger.b("Network reconnected", new Object[0]);
                InAppIvrCallStateListener inAppIvrCallStateListener = UjetInAppIvrCallService.this.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.h();
                }
                return Unit.INSTANCE;
            }
        });
        this.o = networkConnectionReceiver;
        networkConnectionReceiver.a((Context) this);
        Logger.b("Initialized in-app ivr call service", new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.service.UjetCommunicationService
    public final void onDestroy() {
        Logger.b("Destroyed in-app ivr call service", new Object[0]);
        Timer timer = this.l;
        if (timer != null) {
            timer.cancel();
        }
        this.l = null;
        UseCaseHandler useCaseHandler = this.m;
        if (useCaseHandler != null) {
            InvalidateInAppIvrCallArgs invalidateInAppIvrCallArgs = this.n;
            if (invalidateInAppIvrCallArgs == null) {
                return;
            } else {
                useCaseHandler.a(invalidateInAppIvrCallArgs, new InvalidateInAppIvrCallArgs.RequestValues());
            }
        }
        e().setCall(null);
        InAppIvrCallStateListener inAppIvrCallStateListener = this.i;
        if (inAppIvrCallStateListener != null) {
            inAppIvrCallStateListener.b();
        }
        this.i = null;
        if (!Configuration.Companion.a().s) {
            TelephonyManager telephonyManager = (TelephonyManager) this.q.getValue();
            if (telephonyManager != null) {
                CallStateListener callStateListener = this.h;
                if (callStateListener == null) {
                    return;
                } else {
                    telephonyManager.unregisterTelephonyCallback(callStateListener);
                }
            }
            this.h = null;
        }
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager = this.j;
        if (inAppIvrCallNotificationManager != null) {
            inAppIvrCallNotificationManager.b(10003);
            if (inAppIvrCallNotificationManager.e) {
                Logger.a("Hide sticky call notification");
                NotificationManager notificationManager = (NotificationManager) inAppIvrCallNotificationManager.c.getSystemService("notification");
                if (notificationManager != null) {
                    notificationManager.cancel(10004);
                }
                inAppIvrCallNotificationManager.d.stopForeground(true);
                inAppIvrCallNotificationManager.e = false;
            }
        }
        this.j = null;
        NetworkConnectionReceiver networkConnectionReceiver = this.o;
        if (networkConnectionReceiver != null) {
            networkConnectionReceiver.b((Context) this);
        }
        this.o = null;
        SessionManagerUtil.a = null;
        Lazy lazy = SmartActionManager.a;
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

    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final UjetInAppIvrCallService ujetInAppIvrCallService, Call call) {
        VerificationType verificationType;
        ujetInAppIvrCallService.getClass();
        CallStatus callStatusU = call.u();
        if (callStatusU != null && callStatusU.b()) {
            ujetInAppIvrCallService.k();
            return;
        }
        Call call2 = ujetInAppIvrCallService.e().getCall();
        if (call2 == null || call2.getId() != call.getId()) {
            ujetInAppIvrCallService.e().setCall(call);
            if (!(ujetInAppIvrCallService.getApplication() instanceof UjetRequestListener)) {
                Logger.b("doesn't have callback", new Object[0]);
            }
        }
        Context applicationContext = ujetInAppIvrCallService.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        VerificationManager verificationManager = new VerificationManager(applicationContext);
        if (verificationManager.a()) {
            verificationType = VerificationType.BIOMETRICS;
        } else {
            verificationType = verificationManager.b() != null ? VerificationType.KEYGUARD : VerificationType.NONE;
        }
        boolean z = verificationType != VerificationType.NONE;
        ApiManager apiManagerB = ujetInAppIvrCallService.b();
        int id = call.getId();
        VerifiableRequest verifiableRequest = new VerifiableRequest(z);
        EmptyApiCallback<String> emptyApiCallback = new EmptyApiCallback<String>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$setSmartActionEnabled$1
            @Override // co.ujet.android.api.lib.EmptyApiCallback, co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                InAppIvrCallStateListener inAppIvrCallStateListener = this.a.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.a();
                }
            }
        };
        apiManagerB.getClass();
        Intrinsics.checkNotNullParameter(verifiableRequest, "verifiableRequest");
        Intrinsics.checkNotNullParameter(emptyApiCallback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManagerB.d, "calls/{callId}/smart_actions", HttpMethod.Post).a("callId", Integer.valueOf(id));
        builderA.g = apiManagerB.b.serialize(verifiableRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManagerB.c.a(builderA.a(), String.class, emptyApiCallback);
        ujetInAppIvrCallService.e().getRateRepository().a(call);
        SmartActionManager.a(call);
        InAppIvrCallStateListener inAppIvrCallStateListener = ujetInAppIvrCallService.i;
        if (inAppIvrCallStateListener != null) {
            inAppIvrCallStateListener.e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.smartaction.SmartActionListener
    public final boolean a() {
        return (ApplicationUtil.d(this) && UjetInternal.INSTANCE.isAnyActivityRunning(UjetInAppIvrActivity.class)) ? false : true;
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
