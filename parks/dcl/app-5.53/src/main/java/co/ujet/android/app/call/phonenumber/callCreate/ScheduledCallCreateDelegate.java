package co.ujet.android.app.call.phonenumber.callCreate;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetPayloadType;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.request.CallCreateRequest;
import co.ujet.android.app.call.phonenumber.PhoneNumberInputContract;
import co.ujet.android.app.call.phonenumber.callCreate.ScheduledCallCreateDelegate$create$2;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.menu.usecase.GetSelectedMenuId;
import co.ujet.android.common.util.Functor;
import co.ujet.android.common.util.RecordingPermissionUtils;
import co.ujet.android.commons.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallType;
import co.ujet.android.data.model.Call;
import co.ujet.android.internal.UjetInternal;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.service.call.CallFactory;
import co.ujet.android.service.call.CallFactory$getAvailableVoipProvider$1;
import co.ujet.android.service.common.CustomDataCallback;
import co.ujet.android.service.common.CustomDataDelegate;
import co.ujet.android.service.common.CustomDataDelegate$requestSignedCustomData$1;
import co.ujet.android.smartaction.data.VerificationType;
import co.ujet.android.smartaction.manager.VerificationManager;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/phonenumber/callCreate/ScheduledCallCreateDelegate;", "Lco/ujet/android/app/call/phonenumber/callCreate/CallCreateDelegate;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduledCallCreateDelegate implements CallCreateDelegate {
    public final Context a;
    public final UjetContext b;
    public final ApiManager c;
    public final LocalRepository d;
    public final PhoneNumberInputContract.View e;
    public final UseCaseHandler f;
    public final ChooseLanguage g;
    public final GetSelectedMenuId h;
    public final String i;

    public ScheduledCallCreateDelegate(FragmentActivity fragmentActivity, UjetContext ujetContext, ApiManager apiManager, LocalRepository localRepository, PhoneNumberInputContract.View view, UseCaseHandler useCaseHandler, ChooseLanguage chooseLanguage, GetSelectedMenuId getSelectedMenuId, String str) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(getSelectedMenuId, "getSelectedMenuId");
        this.a = fragmentActivity;
        this.b = ujetContext;
        this.c = apiManager;
        this.d = localRepository;
        this.e = view;
        this.f = useCaseHandler;
        this.g = chooseLanguage;
        this.h = getSelectedMenuId;
        this.i = str;
    }

    @Override // co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate
    public final void a(final String str, String str2, final Date date) {
        this.f.b(this.h, new GetSelectedMenuId.RequestValues(this.b.c), new UseCase.UseCaseCallback<GetSelectedMenuId.ResponseValue>() { // from class: co.ujet.android.app.call.phonenumber.callCreate.ScheduledCallCreateDelegate$create$1
            /* JADX WARN: Type inference failed for: r9v1, types: [co.ujet.android.app.call.phonenumber.callCreate.ScheduledCallCreateDelegate$create$2, java.lang.Object] */
            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void a(Object obj) {
                GetSelectedMenuId.ResponseValue responseValue = (GetSelectedMenuId.ResponseValue) obj;
                Intrinsics.checkNotNullParameter(responseValue, "response");
                final int i = responseValue.a;
                final ScheduledCallCreateDelegate scheduledCallCreateDelegate = this.a;
                final String str3 = str;
                final Date date2 = date;
                Context applicationContext = scheduledCallCreateDelegate.a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                final String strC = RecordingPermissionUtils.Companion.c(applicationContext);
                Context context = scheduledCallCreateDelegate.a;
                UjetContext ujetContext = scheduledCallCreateDelegate.b;
                ApiManager apiManager = scheduledCallCreateDelegate.c;
                final CallFactory callFactory = new CallFactory(context, ujetContext, apiManager, scheduledCallCreateDelegate.g, scheduledCallCreateDelegate.f, scheduledCallCreateDelegate.d, new CustomDataDelegate());
                final ?? r9 = new CallFactory.Callback() { // from class: co.ujet.android.app.call.phonenumber.callCreate.ScheduledCallCreateDelegate$create$2
                    @Override // co.ujet.android.service.call.CallFactory.Callback
                    public final void a(int i2, String str4) {
                        String string = scheduledCallCreateDelegate.a.getString(R.string.ujet_error_call_create_fail_android);
                        Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…call_create_fail_android)");
                        scheduledCallCreateDelegate.e.a(null, string, null, null);
                    }

                    @Override // co.ujet.android.service.call.CallFactory.Callback
                    public final void b() {
                        String string = scheduledCallCreateDelegate.a.getString(R.string.ujet_error_call_create_fail_android);
                        Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…call_create_fail_android)");
                        scheduledCallCreateDelegate.e.a(null, string, null, null);
                    }

                    @Override // co.ujet.android.service.call.CallFactory.Callback
                    public final void a(Call call) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        if (scheduledCallCreateDelegate.e.isActive()) {
                            scheduledCallCreateDelegate.e.e(call.getId(), scheduledCallCreateDelegate.i);
                        }
                    }

                    @Override // co.ujet.android.service.call.CallFactory.Callback
                    public final void a() {
                        String string = scheduledCallCreateDelegate.a.getString(R.string.ujet_not_supported_error_message);
                        Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…_supported_error_message)");
                        scheduledCallCreateDelegate.e.a(null, string, null, null);
                    }
                };
                Intrinsics.checkNotNullParameter(strC, "recordingPermission");
                Intrinsics.checkNotNullParameter((Object) r9, "callback");
                if (date2 == null) {
                    r9.a(0, null);
                    return;
                }
                CallFactory$getAvailableVoipProvider$1 callFactory$getAvailableVoipProvider$1 = new CallFactory$getAvailableVoipProvider$1(new CallFactory.VoipProviderCallback() { // from class: co.ujet.android.service.call.CallFactory$createScheduledCall$1
                    @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                    public final void a() {
                        r9.a();
                    }

                    @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                    public final void b() {
                        r9.b();
                    }

                    @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                    public final void c() {
                        r9.a(0, null);
                    }

                    @Override // co.ujet.android.service.call.CallFactory.VoipProviderCallback
                    public final void a(final CallTransportFactory callTransportFactory) {
                        Intrinsics.checkNotNullParameter(callTransportFactory, "callTransportFactory");
                        final CallFactory callFactory2 = callFactory;
                        CustomDataDelegate customDataDelegate = callFactory2.g;
                        if (customDataDelegate != null) {
                            final int i2 = i;
                            final String str4 = str3;
                            final String str5 = strC;
                            final Date date3 = date2;
                            final ScheduledCallCreateDelegate$create$2 scheduledCallCreateDelegate$create$2 = (ScheduledCallCreateDelegate$create$2) r9;
                            CustomDataCallback customDataCallback = new CustomDataCallback() { // from class: co.ujet.android.service.call.CallFactory$createScheduledCall$1$onCallTransportAvailable$1
                                @Override // co.ujet.android.service.common.CustomDataCallback
                                public final void a(final String str6) {
                                    VerificationType verificationType;
                                    final CallFactory callFactory3 = callFactory2;
                                    final int i3 = i2;
                                    final String str7 = str4;
                                    final String str8 = str5;
                                    final Date date4 = date3;
                                    final CallTransportFactory callTransportFactory2 = callTransportFactory;
                                    final CallFactory.Callback callback = scheduledCallCreateDelegate$create$2;
                                    VerificationManager verificationManager = new VerificationManager(callFactory3.a);
                                    if (verificationManager.a()) {
                                        verificationType = VerificationType.BIOMETRICS;
                                    } else {
                                        verificationType = verificationManager.b() != null ? VerificationType.KEYGUARD : VerificationType.NONE;
                                    }
                                    final boolean z = verificationType != VerificationType.NONE;
                                    Functor<String, Void> functor = new Functor<String, Void>() { // from class: co.ujet.android.service.call.CallFactory$buildScheduledCallRequest$1
                                        @Override // co.ujet.android.common.util.Functor
                                        public final Object a(Object obj2) {
                                            String str9 = (String) obj2;
                                            int i4 = i3;
                                            String transportType = callTransportFactory2.getTransportType();
                                            Date date5 = date4;
                                            UjetContext ujetContext2 = callFactory3.b;
                                            String str10 = ujetContext2.d;
                                            boolean z2 = z;
                                            if (str9 != null) {
                                                String str11 = str7;
                                                String str12 = str8;
                                                String str13 = str6;
                                                UjetCustomData ujetCustomData = ujetContext2.e;
                                                Map<String, Map<String, Object>> data = ujetCustomData != null ? ujetCustomData.getData() : null;
                                                Intrinsics.checkNotNullParameter(transportType, "voipProvider");
                                                Intrinsics.checkNotNullParameter(date5, "scheduledAt");
                                                Intrinsics.checkNotNullParameter(str9, "language");
                                                Intrinsics.checkNotNullParameter(str12, "recordingPermission");
                                                CallCreateRequest callCreateRequest = new CallCreateRequest();
                                                callCreateRequest.call.a(Integer.valueOf(i4));
                                                callCreateRequest.call.b(str9);
                                                callCreateRequest.call.g(transportType);
                                                callCreateRequest.call.a("app_scheduled_call");
                                                CallCreateRequest.Call call = callCreateRequest.call;
                                                Intrinsics.checkNotNullParameter(date5, "time");
                                                call.d(TimeUtil.INSTANCE.getUjetServerFormat(date5));
                                                callCreateRequest.call.e(str10);
                                                callCreateRequest.call.getCustomData().a(str13);
                                                callCreateRequest.call.getCustomData().a(data);
                                                callCreateRequest.phoneNumber = str11;
                                                callCreateRequest.call.c(str12);
                                                callCreateRequest.verifiable = z2;
                                                CallFactory.a(callFactory3, callCreateRequest, callback);
                                            }
                                            return null;
                                        }
                                    };
                                    String str9 = callFactory3.h;
                                    if (str9 != null) {
                                        functor.a(str9);
                                    } else {
                                        callFactory3.e.a(callFactory3.d, new ChooseLanguage.RequestValues(), new CallFactory$getLanguageCode$1(callFactory3, functor));
                                    }
                                }
                            };
                            customDataDelegate.a(customDataCallback);
                            UjetInternal.getUjetRequestListener().onSignPayloadRequest(new HashMap(), UjetPayloadType.CustomData, new CustomDataDelegate$requestSignedCustomData$1(customDataDelegate, customDataCallback));
                        }
                    }
                }, callFactory);
                apiManager.getClass();
                Intrinsics.checkNotNullParameter(callFactory$getAvailableVoipProvider$1, "callback");
                apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/voip_providers", HttpMethod.Get).a(), String[].class, callFactory$getAvailableVoipProvider$1);
            }

            @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
            public final void onError() {
                String string = this.a.a.getString(R.string.ujet_error_call_create_fail_android);
                Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…call_create_fail_android)");
                this.a.e.a(null, string, null, null);
            }
        });
    }

    @Override // co.ujet.android.app.call.phonenumber.callCreate.CallCreateDelegate
    public final void a() {
        Call call = this.d.getCall();
        if (call == null || call.v() != CallType.Scheduled) {
            return;
        }
        this.e.finish();
    }
}
