package co.ujet.android.service.call;

import android.content.Context;
import android.text.TextUtils;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.lib.b;
import co.ujet.android.api.request.CallCreateRequest;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.audiblemessage.usecase.GetAudibleMessages;
import co.ujet.android.clean.domain.company.usecase.GetCompany;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetMenus;
import co.ujet.android.clean.domain.menu.usecase.SaveSelectedMenu;
import co.ujet.android.clean.entity.company.Company;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.entity.menu.channel.Channel;
import co.ujet.android.clean.entity.psa.PreSessionSmartActionSetting;
import co.ujet.android.common.EmptyTaskCallback;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.ApiRequestUtil;
import co.ujet.android.common.util.ApiRequestUtil$getCompanyForceUpdated$1;
import co.ujet.android.common.util.ApiRequestUtil$saveSelectedMenu$1;
import co.ujet.android.common.util.Functor;
import co.ujet.android.common.util.PreferredChannelUtil;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.CommunicationType;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.VirtualAgentSettings;
import co.ujet.android.internal.Injection;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.service.common.CustomDataCallback;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.service.common.CustomDataDelegate$requestSignedCustomData$1;
import co.ujet.android.smartaction.data.VerificationType;
import co.ujet.android.smartaction.manager.SmartActionManager;
import co.ujet.android.smartaction.manager.VerificationManager;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationExtension;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/call/CallManager;", "", "CallStatusListener", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallManager {
    public final ApiManager a;
    public final CallFactory b;
    public int c;
    public CallStatusListener d;
    public Call e;
    public int f;
    public int g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallManager$CallStatusListener;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface CallStatusListener {
        void a();

        void a(int i);

        void a(Call call);

        void a(Call call, CallFailReason callFailReason, String str);

        void a(VirtualAgentSettings virtualAgentSettings, Call call);

        void a(String str, int i, String str2);

        void b();

        void b(int i);

        void b(Call call);

        void e();

        void onError();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/service/call/CallManager$Companion;", "", "", "RETRY_COUNT", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static CallTransportFactory a(String str) {
            Object next;
            Iterator it = EntryPointFactory.INSTANCE.provideEntryPoints(CallTransportFactory.class).iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((CallTransportFactory) next).getTransportType(), str)) {
                    return (CallTransportFactory) next;
                }
            }
            next = null;
            return (CallTransportFactory) next;
        }
    }

    public CallManager(ApiManager apiManager, CallFactory callFactory) {
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(callFactory, "callFactory");
        this.a = apiManager;
        this.b = callFactory;
    }

    public static final void a(CallManager callManager, Call call) {
        callManager.getClass();
        int id = call.getId();
        Call call2 = callManager.e;
        if (id < (call2 != null ? call2.getId() : 0)) {
            return;
        }
        callManager.e = call;
        if (callManager.k) {
            callManager.i = true;
            callManager.b();
            callManager.k = false;
        }
        if (call.getId() == callManager.f) {
            callManager.f = 0;
        }
        CallStatusListener callStatusListener = callManager.d;
        if (callStatusListener != null) {
            callStatusListener.a(call);
        }
        int iG = call.g();
        String language = call.getLanguage();
        ApiManager apiManager = callManager.a;
        CallManager$getVirtualAgentSettings$1 callback = new CallManager$getVirtualAgentSettings$1(iG, language, callManager);
        apiManager.getClass();
        Intrinsics.checkNotNullParameter("voice_call", "channelType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "menus/{menuId}/virtual_agent_settings", HttpMethod.Get).a("menuId", Integer.valueOf(iG)).b("lang", language).b("channel", "voice_call").a(), VirtualAgentSettings.class, callback);
        if (call.z()) {
            callManager.a(call, CallFailReason.a(call.getFailReason()), (String) null);
        }
    }

    public static final void b(CallManager callManager, Call call) {
        Call call2 = callManager.e;
        if (call2 == null || call2.getId() != call.getId()) {
            return;
        }
        Call call3 = callManager.e;
        if (call3 == null || call3.t() != call.t()) {
            int iT = call.t();
            String language = call.getLanguage();
            ApiManager apiManager = callManager.a;
            CallManager$getVirtualAgentSettings$1 callback = new CallManager$getVirtualAgentSettings$1(iT, language, callManager);
            apiManager.getClass();
            Intrinsics.checkNotNullParameter("voice_call", "channelType");
            Intrinsics.checkNotNullParameter(callback, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "menus/{menuId}/virtual_agent_settings", HttpMethod.Get).a("menuId", Integer.valueOf(iT)).b("lang", language).b("channel", "voice_call").a(), VirtualAgentSettings.class, callback);
        }
        callManager.e = call;
        if (callManager.k) {
            callManager.i = true;
            callManager.b();
            callManager.k = false;
        }
        CallStatusListener callStatusListener = callManager.d;
        if (callStatusListener != null) {
            callStatusListener.b(call);
        }
        if (call.z()) {
            callManager.a(call, CallFailReason.a(call.getFailReason()), (String) null);
        }
    }

    public final void a(final int i, final String str, final String recordingPermission) {
        Intrinsics.checkNotNullParameter(recordingPermission, "recordingPermission");
        if (i == 0) {
            CallStatusListener callStatusListener = this.d;
            if (callStatusListener != null) {
                callStatusListener.a("No menu id to create a call", 0, (String) null);
                return;
            }
            return;
        }
        if (this.g == i && TextUtils.isEmpty(this.h) == TextUtils.isEmpty(str)) {
            Logger.e("Already creating a call with menu: %d, voicemail: %s", Integer.valueOf(i), str);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.d("Create a call with menu id: %d", Integer.valueOf(i));
        } else {
            Logger.d("Create a voicemail with menu id: %d, voicemail: %s", Integer.valueOf(i), str);
        }
        this.g = i;
        this.h = str;
        Runnable runnable = new Runnable() { // from class: co.ujet.android.service.call.CallManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CallManager.a(this.f$0, i, str, recordingPermission);
            }
        };
        if (this.e == null) {
            runnable.run();
        } else {
            a((CallFailReason) null, (String) null, runnable);
        }
    }

    public final void b() {
        CallStatus callStatusU;
        if (this.i) {
            Call call = this.e;
            MainLooper.postDelayed(new Runnable() { // from class: co.ujet.android.service.call.CallManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallManager.a(this.f$0);
                }
            }, ((call == null || (callStatusU = call.u()) == null) ? -1 : callStatusU.b) < 6 ? ConfigurationExtension.CONFIG_DOWNLOAD_RETRY_ATTEMPT_DELAY_MS : 30000L);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [co.ujet.android.service.call.CallManager$createCall$1, java.lang.Object] */
    public static final void a(final CallManager this$0, final int i, final String str, final String recordingPermission) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(recordingPermission, "$recordingPermission");
        if (this$0.g == i && TextUtils.isEmpty(this$0.h) == TextUtils.isEmpty(str)) {
            final CallFactory callFactory = this$0.b;
            final ?? callback = new CallFactory.Callback() { // from class: co.ujet.android.service.call.CallManager$createCall$1
                @Override // co.ujet.android.service.call.CallFactory.Callback
                public final void a(int i2, String str2) {
                    CallManager callManager = this.a;
                    callManager.g = 0;
                    callManager.h = null;
                    CallManager.CallStatusListener callStatusListener = callManager.d;
                    if (callStatusListener != null) {
                        callStatusListener.a("Failed to create a call", i2, str2);
                    }
                }

                @Override // co.ujet.android.service.call.CallFactory.Callback
                public final void b() {
                    CallManager callManager = this.a;
                    callManager.g = 0;
                    callManager.h = null;
                    CallManager.CallStatusListener callStatusListener = callManager.d;
                    if (callStatusListener != null) {
                        callStatusListener.b();
                    }
                }

                @Override // co.ujet.android.service.call.CallFactory.Callback
                public final void a(Call call) {
                    CallStatus callStatus;
                    Intrinsics.checkNotNullParameter(call, "call");
                    CallManager callManager = this.a;
                    int i2 = i;
                    String str2 = str;
                    if (callManager.g == i2 && TextUtils.isEmpty(callManager.h) == TextUtils.isEmpty(str2)) {
                        CallManager callManager2 = this.a;
                        callManager2.g = 0;
                        callManager2.h = null;
                        CallManager.a(callManager2, call);
                        if (this.a.j) {
                            Logger.f("Finish the call %d after service destroyed", Integer.valueOf(call.getId()));
                            CallManager callManager3 = this.a;
                            if (callManager3.e == null) {
                                return;
                            }
                            callManager3.a((CallFailReason) null, (String) null, (Runnable) null);
                            return;
                        }
                        return;
                    }
                    Logger.f("Creating an another call with menu %d, voicemail: %s", Integer.valueOf(this.a.g), this.a.h);
                    CallStatus callStatusU = call.u();
                    if (callStatusU != null && (callStatusU == (callStatus = CallStatus.Scheduled) || callStatusU == CallStatus.Queued || callStatusU == CallStatus.Assigned)) {
                        ApiManager apiManager = this.a.a;
                        int id = call.getId();
                        CallStatus callStatus2 = CallStatus.Failed;
                        CallStatus callStatusU2 = call.u();
                        apiManager.a(id, new CallUpdateRequest(callStatus2, (callStatusU2 == null || callStatusU2 != callStatus) ? CallFailReason.EndUserAbandoned : CallFailReason.EndUserCanceled, "behind call"), (ApiCallback) null);
                        return;
                    }
                    ApiManager apiManager2 = this.a.a;
                    int id2 = call.getId();
                    EmptyTaskCallback callback2 = new EmptyTaskCallback();
                    apiManager2.getClass();
                    Intrinsics.checkNotNullParameter(callback2, "callback");
                    CallStatus callStatus3 = CallStatus.Finished;
                    Intrinsics.checkNotNullParameter(callStatus3, "callStatus");
                    Intrinsics.checkNotNullParameter(callback2, "callback");
                    apiManager2.a(id2, new CallUpdateRequest(callStatus3, null, null), new TaskCallbackWrapper(callback2));
                }

                @Override // co.ujet.android.service.call.CallFactory.Callback
                public final void a() {
                    CallManager.CallStatusListener callStatusListener = this.a.d;
                    if (callStatusListener != null) {
                        callStatusListener.a();
                    }
                }
            };
            callFactory.getClass();
            Intrinsics.checkNotNullParameter(recordingPermission, "recordingPermission");
            Intrinsics.checkNotNullParameter(callback, "callback");
            CallFactory.VoipProviderCallback voipProviderCallback = new CallFactory.VoipProviderCallback() { // from class: co.ujet.android.service.call.CallFactory$createInstantCall$1
                @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                public final void a() {
                    callback.a();
                }

                @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                public final void b() {
                    callback.b();
                }

                @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                public final void c() {
                    callback.a(0, null);
                }

                @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                public final void a(final CallTransportFactory callTransportFactory) {
                    Intrinsics.checkNotNullParameter(callTransportFactory, "callTransportFactory");
                    final CallFactory callFactory2 = callFactory;
                    CustomDataDelegate customDataDelegate = callFactory2.g;
                    if (customDataDelegate != null) {
                        final int i2 = i;
                        final String str2 = str;
                        final String str3 = recordingPermission;
                        final CallManager$createCall$1 callManager$createCall$1 = (CallManager$createCall$1) callback;
                        CustomDataCallback customDataCallback = new CustomDataCallback() { // from class: co.ujet.android.service.call.CallFactory$createInstantCall$1$onCallTransportAvailable$1
                            @Override // co.ujet.android.service.common.CustomDataCallback
                            public final void a(final String str4) {
                                VerificationType verificationType;
                                final CallFactory callFactory3 = callFactory2;
                                final int i3 = i2;
                                final String str5 = str2;
                                final String str6 = str3;
                                final CallTransportFactory callTransportFactory2 = callTransportFactory;
                                final CallFactory.Callback callback2 = callManager$createCall$1;
                                VerificationManager verificationManager = new VerificationManager(callFactory3.a);
                                if (verificationManager.a()) {
                                    verificationType = VerificationType.BIOMETRICS;
                                } else {
                                    verificationType = verificationManager.b() != null ? VerificationType.KEYGUARD : VerificationType.NONE;
                                }
                                final boolean z = verificationType != VerificationType.NONE;
                                Functor<String, Void> functor = new Functor<String, Void>() { // from class: co.ujet.android.service.call.CallFactory$buildInstantCallRequest$1
                                    @Override // co.ujet.android.common.util.Functor
                                    public final Object a(Object obj) {
                                        CallCreateRequest callCreateRequest;
                                        String language = (String) obj;
                                        String reason = str5;
                                        if (reason == null) {
                                            int i4 = i3;
                                            String voipProvider = callTransportFactory2.getTransportType();
                                            if (language != null) {
                                                String str7 = callFactory3.b.d;
                                                boolean z2 = z;
                                                String recordingPermission2 = str6;
                                                boolean zIsEnabled = Cobrowse.INSTANCE.isEnabled();
                                                String str8 = str4;
                                                UjetCustomData ujetCustomData = callFactory3.b.e;
                                                Map<String, Map<String, Object>> data = ujetCustomData != null ? ujetCustomData.getData() : null;
                                                Intrinsics.checkNotNullParameter(voipProvider, "voipProvider");
                                                Intrinsics.checkNotNullParameter(language, "language");
                                                Intrinsics.checkNotNullParameter(recordingPermission2, "recordingPermission");
                                                callCreateRequest = new CallCreateRequest();
                                                callCreateRequest.call.g(voipProvider);
                                                callCreateRequest.call.a(Integer.valueOf(i4));
                                                callCreateRequest.call.b(language);
                                                callCreateRequest.call.a("app_instant_call");
                                                callCreateRequest.call.e(str7);
                                                callCreateRequest.call.c(recordingPermission2);
                                                callCreateRequest.call.getCustomData().a(str8);
                                                callCreateRequest.call.getCustomData().a(data);
                                                callCreateRequest.verifiable = z2;
                                                callCreateRequest.cobrowsable = zIsEnabled;
                                                CallFactory.a(callFactory3, callCreateRequest, callback2);
                                            }
                                        } else {
                                            int i5 = i3;
                                            String voipProvider2 = callTransportFactory2.getTransportType();
                                            String str9 = callFactory3.b.d;
                                            boolean z3 = z;
                                            if (language != null) {
                                                String recordingPermission3 = str6;
                                                Intrinsics.checkNotNullParameter(reason, "reason");
                                                Intrinsics.checkNotNullParameter(voipProvider2, "voipProvider");
                                                Intrinsics.checkNotNullParameter(language, "language");
                                                Intrinsics.checkNotNullParameter(recordingPermission3, "recordingPermission");
                                                callCreateRequest = new CallCreateRequest();
                                                callCreateRequest.call = new CallCreateRequest.Call();
                                                callCreateRequest.call.a(Integer.valueOf(i5));
                                                callCreateRequest.call.b(language);
                                                callCreateRequest.call.f(reason);
                                                callCreateRequest.call.g(voipProvider2);
                                                callCreateRequest.call.a("app_instant_call");
                                                callCreateRequest.call.e(str9);
                                                callCreateRequest.call.c(recordingPermission3);
                                                callCreateRequest.verifiable = z3;
                                                CallFactory.a(callFactory3, callCreateRequest, callback2);
                                            }
                                        }
                                        return null;
                                    }
                                };
                                String str7 = callFactory3.h;
                                if (str7 != null) {
                                    functor.a(str7);
                                } else {
                                    callFactory3.e.a(callFactory3.d, new ChooseLanguage.RequestValues(), new CallFactory$getLanguageCode$1(callFactory3, functor));
                                }
                            }
                        };
                        customDataDelegate.a(customDataCallback);
                        UjetInternal.getUjetRequestListener().onSignPayloadRequest(new HashMap(), UjetPayloadType.CustomData, new CustomDataDelegate$requestSignedCustomData$1(customDataDelegate, customDataCallback));
                    }
                }
            };
            ApiManager apiManager = callFactory.c;
            CallFactory$getAvailableVoipProvider$1 callback2 = new CallFactory$getAvailableVoipProvider$1(voipProviderCallback, callFactory);
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(callback2, "callback");
            apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/voip_providers", HttpMethod.Get).a(), String[].class, callback2);
        }
    }

    public final void a(final CallFailReason callFailReason, final String str, final Runnable runnable) {
        CallStatus callStatusU;
        Call call = this.e;
        if (call == null || call.z()) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        Call call2 = this.e;
        final Integer numValueOf = call2 != null ? Integer.valueOf(call2.getId()) : null;
        Logger.d("Finish the ongoing call %d", numValueOf);
        ApiCallback<Call> apiCallback = new ApiCallback<Call>() { // from class: co.ujet.android.service.call.CallManager$finishCurrentCall$apiCallback$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable throwable) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Logger.b(throwable, "Failed to cancel the call %d", numValueOf);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0027  */
            /* JADX WARN: Code duplicated, block: B:25:0x005f A[PHI: r7
  0x005f: PHI (r7v4 java.lang.Runnable) = (r7v3 java.lang.Runnable), (r7v5 java.lang.Runnable) binds: [B:24:0x005d, B:21:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse response) {
                Runnable runnable2;
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(response, "response");
                Call call3 = (Call) response.c;
                if (call3 != null) {
                    CallManager.CallStatusListener callStatusListener = this.a.d;
                    if (callStatusListener != null) {
                        callStatusListener.b(call3);
                    }
                    CallStatus callStatusU2 = call3.u();
                    if (callStatusU2 == null || callStatusU2 == CallStatus.Finished || callStatusU2 == CallStatus.Failed) {
                        runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    } else {
                        CallManager callManager = this.a;
                        int i = callManager.c;
                        callManager.c = i + 1;
                        if (i < 3) {
                            CallFailReason callFailReason2 = callFailReason;
                            String str2 = str;
                            int id = call3.getId();
                            CallStatus callStatusU3 = call3.u();
                            if (callStatusU3 == null) {
                                return;
                            } else {
                                callManager.a(callFailReason2, str2, id, callStatusU3, this);
                            }
                        } else {
                            runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    }
                } else {
                    Logger.f("Failed to cancel the call %d by %s", numValueOf, response.d);
                    runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
                SessionManagerUtil.a();
            }
        };
        Call call3 = this.e;
        if (call3 != null) {
            int id = call3.getId();
            Call call4 = this.e;
            if (call4 == null || (callStatusU = call4.u()) == null) {
                return;
            }
            a(callFailReason, str, id, callStatusU, apiCallback);
            Call call5 = this.e;
            if (call5 == null) {
                return;
            }
            a(call5, callFailReason, str);
        }
    }

    public final void a(Call call, CallFailReason callFailReason, String str) {
        CallStatusListener callStatusListener;
        if (this.f > 0) {
            Logger.d("Call %d finished, next call %d", Integer.valueOf(call.getId()), Integer.valueOf(this.f));
        } else if (this.g > 0) {
            Logger.d("Call %d finished, creating next call with menu %d, voicemail %s", Integer.valueOf(call.getId()), Integer.valueOf(this.g), this.h);
        } else {
            Integer numValueOf = Integer.valueOf(call.getId());
            CallStatus callStatusU = call.u();
            Logger.d("Call %d finished as %s", numValueOf, callStatusU != null ? callStatusU.a : null, call.getFailReason());
        }
        this.i = false;
        if (this.f == 0 && this.g == 0 && (callStatusListener = this.d) != null) {
            callStatusListener.a(this.e, callFailReason, str);
        }
        this.e = null;
    }

    public final void a(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Call call2 = this.e;
        if (call2 == null || call2.getId() != call.getId()) {
            return;
        }
        Call call3 = this.e;
        a(call, CallFailReason.a(call3 != null ? call3.getFailReason() : null), (String) null);
    }

    public final void a() {
        ApiManager apiManager = this.a;
        Call call = this.e;
        if (call != null) {
            int id = call.getId();
            TaskCallback<Call> callback = new TaskCallback<Call>() { // from class: co.ujet.android.service.call.CallManager$refresh$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    CallManager.CallStatusListener callStatusListener = this.a.d;
                    if (callStatusListener != null) {
                        callStatusListener.a("Failed to get the ongoing call", 0, (String) null);
                    }
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(Call call2) {
                    Call refreshedCall = call2;
                    Intrinsics.checkNotNullParameter(refreshedCall, "refreshedCall");
                    CallManager.b(this.a, refreshedCall);
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            apiManager.a(id, new TaskCallbackWrapper(callback));
        }
    }

    public final void a(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UseCaseHandler useCaseHandler = ApiRequestUtil.a;
        Intrinsics.checkNotNullParameter(context, "context");
        UseCaseHandler useCaseHandler2 = ApiRequestUtil.a;
        Intrinsics.checkNotNullParameter(context, "context");
        useCaseHandler2.a(new GetAudibleMessages(Injection.b(context), Injection.i(context)), new GetAudibleMessages.RequestValues(true));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Function1<GetCompany.ResponseValue, Unit> onSuccess = new Function1<GetCompany.ResponseValue, Unit>() { // from class: co.ujet.android.service.call.CallManager$requestCompanyAndMenus$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, co.ujet.android.clean.entity.company.Company] */
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(GetCompany.ResponseValue responseValue) {
                GetCompany.ResponseValue companyResponse = responseValue;
                Intrinsics.checkNotNullParameter(companyResponse, "companyResponse");
                objectRef.element = companyResponse.a;
                return Unit.INSTANCE;
            }
        };
        CallManager$requestCompanyAndMenus$2 onError = new Function0<Unit>() { // from class: co.ujet.android.service.call.CallManager$requestCompanyAndMenus$2
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Unit invoke() {
                return Unit.INSTANCE;
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Intrinsics.checkNotNullParameter(context, "context");
        useCaseHandler2.a(new GetCompany(Injection.d(context)), new GetCompany.RequestValues(true), new ApiRequestUtil$getCompanyForceUpdated$1(onSuccess, onError));
        ApiRequestUtil.a(context, new Function1<GetMenus.ResponseValue, Unit>() { // from class: co.ujet.android.service.call.CallManager$requestCompanyAndMenus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(GetMenus.ResponseValue responseValue) {
                GetMenus.ResponseValue menusResponse = responseValue;
                Intrinsics.checkNotNullParameter(menusResponse, "menusResponse");
                if (menusResponse.b) {
                    boolean zAreEqual = false;
                    Menu selectedMenu = menusResponse.a[0];
                    Channel channelA = PreferredChannelUtil.a(selectedMenu.getChannels().a((Company) objectRef.element), Injection.m(context).f);
                    UseCaseHandler useCaseHandler3 = ApiRequestUtil.a;
                    Context context2 = context;
                    Intrinsics.checkNotNullExpressionValue(selectedMenu, "dapMenu");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(selectedMenu, "selectedMenu");
                    UseCaseHandler useCaseHandler4 = ApiRequestUtil.a;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    useCaseHandler4.b(new SaveSelectedMenu(Injection.k(context2)), new SaveSelectedMenu.RequestValues(selectedMenu.getId(), Injection.m(context2).c), new ApiRequestUtil$saveSelectedMenu$1(context2));
                    if (channelA != null) {
                        PreSessionSmartActionSetting preSessionSmartActionSettingB = selectedMenu.getSdkMenuSetting().b();
                        if (preSessionSmartActionSettingB != null ? preSessionSmartActionSettingB.a(selectedMenu, channelA) : false) {
                            SmartActionManager.b(preSessionSmartActionSettingB);
                            SmartActionManager.a(preSessionSmartActionSettingB);
                            if (preSessionSmartActionSettingB != null && preSessionSmartActionSettingB.e()) {
                                zAreEqual = true;
                            }
                            SmartActionManager.o = zAreEqual;
                            SmartActionManager.r = CommunicationType.IncomingCall;
                            CallManager.CallStatusListener callStatusListener = this.d;
                            if (callStatusListener != null) {
                                callStatusListener.a(selectedMenu.getId());
                            }
                        } else {
                            CallManager callManager = this;
                            String recordingOption = selectedMenu.getRecordingOption();
                            callManager.getClass();
                            if (recordingOption != null && recordingOption.length() != 0) {
                                zAreEqual = Intrinsics.areEqual("record_ask_user", recordingOption);
                            }
                            if (zAreEqual) {
                                CallManager.CallStatusListener callStatusListener2 = this.d;
                                if (callStatusListener2 != null) {
                                    callStatusListener2.b(selectedMenu.getId());
                                }
                            } else {
                                this.a(selectedMenu.getId(), (String) null, RecordingPermissionUtils.Companion.c(context));
                            }
                        }
                    } else {
                        CallManager.CallStatusListener callStatusListener3 = this.d;
                        if (callStatusListener3 != null) {
                            callStatusListener3.e();
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: co.ujet.android.service.call.CallManager$requestCompanyAndMenus$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Unit invoke() {
                CallManager.CallStatusListener callStatusListener = this.a.d;
                if (callStatusListener != null) {
                    callStatusListener.onError();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void a(final CallManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.i) {
            Call call = this$0.e;
            int id = call != null ? call.getId() : 0;
            if (id <= 0) {
                this$0.k = true;
                return;
            }
            ApiManager apiManager = this$0.a;
            TaskCallback<Call> callback = new TaskCallback<Call>() { // from class: co.ujet.android.service.call.CallManager$schedulePolling$1$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    CallManager.CallStatusListener callStatusListener;
                    CallManager callManager = this.a;
                    if (!callManager.i || (callStatusListener = callManager.d) == null) {
                        return;
                    }
                    callStatusListener.a("Failed to get the ongoing call", 0, (String) null);
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(Call call2) {
                    Call refreshedCall = call2;
                    Intrinsics.checkNotNullParameter(refreshedCall, "refreshedCall");
                    CallManager callManager = this.a;
                    if (callManager.i) {
                        CallManager.b(callManager, refreshedCall);
                        this.a.b();
                    }
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            apiManager.a(id, new TaskCallbackWrapper(callback));
        }
    }

    public final void a(CallFailReason callFailReason, String str, int i, CallStatus callStatus, ApiCallback apiCallback) {
        if (callStatus != CallStatus.Queued && callStatus != CallStatus.Assigned) {
            if (callStatus == CallStatus.Connected || callStatus == CallStatus.VaConnected) {
                this.a.a(i, new CallUpdateRequest(CallStatus.Finished, null, null), apiCallback);
                return;
            }
            if (callFailReason != null) {
                this.a.a(i, new CallUpdateRequest(CallStatus.Failed, callFailReason, str), apiCallback);
                return;
            } else if (callStatus == CallStatus.Scheduled) {
                this.a.a(i, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserCanceled, null), apiCallback);
                return;
            } else {
                this.a.a(i, new CallUpdateRequest(CallStatus.Finished, null, null), apiCallback);
                return;
            }
        }
        this.a.a(i, new CallUpdateRequest(CallStatus.Failed, CallFailReason.EndUserAbandoned, str), apiCallback);
    }

    public final void a(final int i) {
        Integer numValueOf = Integer.valueOf(i);
        Call call = this.e;
        Logger.b("Validating the call %d, current: %d, concerned: %d", numValueOf, Integer.valueOf(call == null ? 0 : call.getId()), Integer.valueOf(this.f));
        Call call2 = this.e;
        if (call2 == null) {
            this.f = i;
            ApiManager apiManager = this.a;
            TaskCallback<Call> callback = new TaskCallback<Call>() { // from class: co.ujet.android.service.call.CallManager$validate$1
                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskFailure() {
                    CallManager callManager = this.a;
                    callManager.f = 0;
                    CallManager.CallStatusListener callStatusListener = callManager.d;
                    if (callStatusListener != null) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        callStatusListener.a(b.a(new Object[]{Integer.valueOf(i)}, 1, Locale.US, "Call %d doesn't exists", "format(...)"), 0, (String) null);
                    }
                }

                @Override // co.ujet.android.common.TaskCallback
                public final void onTaskSuccess(Call call3) {
                    Call newCall = call3;
                    Intrinsics.checkNotNullParameter(newCall, "newCall");
                    CallManager.a(this.a, newCall);
                }
            };
            apiManager.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            apiManager.a(i, new TaskCallbackWrapper(callback));
            return;
        }
        if (call2.getId() == i) {
            a();
            return;
        }
        this.f = i;
        ApiManager apiManager2 = this.a;
        CallManager$validate$2 callback2 = new CallManager$validate$2(this, i);
        apiManager2.getClass();
        Intrinsics.checkNotNullParameter(callback2, "callback");
        apiManager2.a(i, new TaskCallbackWrapper(callback2));
    }
}
