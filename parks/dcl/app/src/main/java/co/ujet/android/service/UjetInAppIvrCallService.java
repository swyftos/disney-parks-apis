package co.ujet.android.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Build;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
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
        @Override // kotlin.jvm.functions.Function0
        public final IVRCallPushEventProvider invoke() {
            PushEventProviderImpl pushEventProviderImpl = PushEventProviderImpl.a;
            return new IVRCallPushEventProviderImpl();
        }
    });
    public final Lazy q = LazyKt.lazy(new Function0<TelephonyManager>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$telephonyService$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final TelephonyManager invoke() {
            Object systemService = this.a.getApplicationContext().getSystemService("phone");
            if (systemService instanceof TelephonyManager) {
                return (TelephonyManager) systemService;
            }
            return null;
        }
    });
    public final UjetInAppIvrCallService$mediaUploadListener$1 r = new MediaUploader.MediaUploadListener() { // from class: co.ujet.android.service.UjetInAppIvrCallService$mediaUploadListener$1
        @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
        public final void a(MediaFile[] successMediaFiles, MediaFile[] failedMediaFiles) {
            Intrinsics.checkNotNullParameter(successMediaFiles, "successMediaFiles");
            Intrinsics.checkNotNullParameter(failedMediaFiles, "failedMediaFiles");
            Logger.e("%d files uploaded, %d files failed", Integer.valueOf(successMediaFiles.length), Integer.valueOf(failedMediaFiles.length));
        }

        @Override // co.ujet.android.service.common.MediaUploader.MediaUploadListener
        public final void a(MediaFile[] mediaFiles) {
            Intrinsics.checkNotNullParameter(mediaFiles, "mediaFiles");
            Logger.e("Start uploading %d media files", Integer.valueOf(mediaFiles.length));
        }
    };

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/service/UjetInAppIvrCallService$CallStateListener;", "Landroid/telephony/TelephonyCallback;", "Landroid/telephony/TelephonyCallback$CallStateListener;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public final class CallStateListener extends TelephonyCallback implements TelephonyCallback.CallStateListener {
        public CallStateListener() {
        }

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
                public final void a(HttpRequest httpRequest, ApiResponse response) {
                    Call call;
                    CallStatus callStatusU;
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.a == 200 && (call = (Call) response.c) != null && (callStatusU = call.u()) != null && callStatusU.b()) {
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
        public final void onCallStateChanged(int i, String incomingNumber) {
            Intrinsics.checkNotNullParameter(incomingNumber, "incomingNumber");
            UjetInAppIvrCallService.a(UjetInAppIvrCallService.this, i);
        }
    }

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
    public final void b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager = this.j;
        if (inAppIvrCallNotificationManager != null) {
            inAppIvrCallNotificationManager.a(10003, message);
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

    @Override // co.ujet.android.service.UjetCommunicationService, androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        UjetInAppIvrCallService$mediaUploadListener$1 ujetInAppIvrCallService$mediaUploadListener$1 = this.r;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new UjetInAppIvrCallService$initializePushEvents$1(this, null), 3, null);
        Lazy lazy = SmartActionManager.a;
        SmartActionManager.a(this, LifecycleOwnerKt.getLifecycleScope(this), this, ujetInAppIvrCallService$mediaUploadListener$1);
        if (!Configuration.Companion.a().s) {
            if (Build.VERSION.SDK_INT >= 31) {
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
            } else {
                this.g = new PhoneStateListenerDelegate();
                TelephonyManager telephonyManager2 = (TelephonyManager) this.q.getValue();
                if (telephonyManager2 != null) {
                    telephonyManager2.listen(this.g, 32);
                }
            }
        }
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager = new InAppIvrCallNotificationManager(this);
        this.j = inAppIvrCallNotificationManager;
        inAppIvrCallNotificationManager.b(10003);
        InAppIvrCallNotificationManager inAppIvrCallNotificationManager2 = this.j;
        if (inAppIvrCallNotificationManager2 != null && !inAppIvrCallNotificationManager2.e) {
            Notification notificationBuild = inAppIvrCallNotificationManager2.a("ujet_support_call_channel").setContentTitle(ApplicationUtil.c(inAppIvrCallNotificationManager2.c)).setContentText(inAppIvrCallNotificationManager2.c.getString(R.string.ujet_incall_connecting)).setPriority(0).setVisibility(1).setOngoing(true).setSmallIcon(R.drawable.ujet_ic_call_white_img).setContentIntent(inAppIvrCallNotificationManager2.a(10004)).setCategory("call").build();
            if (Build.VERSION.SDK_INT > 33) {
                inAppIvrCallNotificationManager2.d.startForeground(10004, notificationBuild, 128);
            } else {
                inAppIvrCallNotificationManager2.d.startForeground(10004, notificationBuild);
            }
            Logger.d("Start InAppIvrCallService as a foreground", new Object[0]);
            inAppIvrCallNotificationManager2.e = true;
        }
        this.m = Injection.d();
        Intrinsics.checkNotNullParameter(this, "context");
        this.n = new InvalidateInAppIvrCallArgs(Injection.h(this));
        Intrinsics.checkNotNullParameter(this, "context");
        GetInAppIvrCallArgs useCase = new GetInAppIvrCallArgs(Injection.h(this));
        UseCaseHandler useCaseHandler = this.m;
        if (useCaseHandler != null) {
            GetInAppIvrCallArgs.RequestValues requestValue = new GetInAppIvrCallArgs.RequestValues();
            Function1<GetInAppIvrCallArgs.ResponseValue, Unit> onSuccess = new Function1<GetInAppIvrCallArgs.ResponseValue, Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.1
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(GetInAppIvrCallArgs.ResponseValue responseValue) {
                    InAppIvrCallArgs inAppIvrCallArgs = responseValue.a;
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
                            TaskCallback<Call> callback = new TaskCallback<Call>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$setCallId$1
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
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            apiManagerB.a(iA, new TaskCallbackWrapper(callback));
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
            Function0<Unit> onError = new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.2
                @Override // kotlin.jvm.functions.Function0
                public final Unit invoke() {
                    Logger.f("In-app IVR call doesn't exist", new Object[0]);
                    SessionManagerUtil.a();
                    UjetInAppIvrCallService.this.stopSelf();
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(useCaseHandler, "<this>");
            Intrinsics.checkNotNullParameter(useCase, "useCase");
            Intrinsics.checkNotNullParameter(requestValue, "requestValue");
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onError, "onError");
            useCaseHandler.a(useCase, requestValue, new UseCaseHandlerKtxKt$execute$3(onSuccess, onError));
        }
        NetworkConnectionReceiver networkConnectionReceiver = new NetworkConnectionReceiver(new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.3
            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                Logger.f("Network disconnected", new Object[0]);
                InAppIvrCallStateListener inAppIvrCallStateListener = UjetInAppIvrCallService.this.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.i();
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.UjetInAppIvrCallService.onCreate.4
            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                Logger.b("Network reconnected", new Object[0]);
                InAppIvrCallStateListener inAppIvrCallStateListener = UjetInAppIvrCallService.this.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.h();
                }
                return Unit.INSTANCE;
            }
        });
        this.o = networkConnectionReceiver;
        networkConnectionReceiver.a(this);
        Logger.b("Initialized in-app ivr call service", new Object[0]);
    }

    @Override // co.ujet.android.service.UjetCommunicationService, androidx.lifecycle.LifecycleService, android.app.Service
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
            if (Build.VERSION.SDK_INT >= 31) {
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
            } else {
                TelephonyManager telephonyManager2 = (TelephonyManager) this.q.getValue();
                if (telephonyManager2 != null) {
                    telephonyManager2.listen(this.g, 0);
                }
                this.g = null;
            }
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
            networkConnectionReceiver.b(this);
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

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        return 2;
    }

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
        EmptyApiCallback<String> callback = new EmptyApiCallback<String>() { // from class: co.ujet.android.service.UjetInAppIvrCallService$setSmartActionEnabled$1
            @Override // co.ujet.android.api.lib.EmptyApiCallback, co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse response) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                InAppIvrCallStateListener inAppIvrCallStateListener = this.a.i;
                if (inAppIvrCallStateListener != null) {
                    inAppIvrCallStateListener.a();
                }
            }
        };
        apiManagerB.getClass();
        Intrinsics.checkNotNullParameter(verifiableRequest, "verifiableRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        HttpRequest.Builder builderA = new HttpRequest.Builder(apiManagerB.d, "calls/{callId}/smart_actions", HttpMethod.Post).a("callId", Integer.valueOf(id));
        builderA.g = apiManagerB.b.serialize(verifiableRequest);
        builderA.a("Content-Type", "application/json; charset=UTF-8");
        apiManagerB.c.a(builderA.a(), String.class, callback);
        ujetInAppIvrCallService.e().getRateRepository().a(call);
        SmartActionManager.a(call);
        InAppIvrCallStateListener inAppIvrCallStateListener = ujetInAppIvrCallService.i;
        if (inAppIvrCallStateListener != null) {
            inAppIvrCallStateListener.e();
        }
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final boolean a() {
        return (ApplicationUtil.d(this) && UjetInternal.INSTANCE.isAnyActivityRunning(UjetInAppIvrActivity.class)) ? false : true;
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String sessionCode, String deviceId) {
        Intrinsics.checkNotNullParameter(sessionCode, "sessionCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
    }

    @Override // co.ujet.android.smartaction.SmartActionListener
    public final void a(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
