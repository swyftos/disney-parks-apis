package co.ujet.android.service.call;

import android.content.Context;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.request.CallCreateRequest;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.common.BulkTaskCallback;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.service.call.CallFactory$createCall$1;
import co.ujet.android.service.common.CustomDataDelegate;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/service/call/CallFactory;", "", "Callback", "VoipProviderCallback", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallFactory {
    public final Context a;
    public final UjetContext b;
    public final ApiManager c;
    public final ChooseLanguage d;
    public final UseCaseHandler e;
    public final LocalRepository f;
    public final CustomDataDelegate g;
    public String h;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallFactory$Callback;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Callback {
        void a();

        void a(int i, String str);

        void a(Call call);

        void b();
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bb\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/service/call/CallFactory$VoipProviderCallback;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface VoipProviderCallback {
        void a();

        void a(CallTransportFactory callTransportFactory);

        void b();

        void c();
    }

    public CallFactory(Context context, UjetContext ujetContext, ApiManager apiManager, ChooseLanguage chooseLanguage, UseCaseHandler useCaseHandler, LocalRepository localRepository, CustomDataDelegate customDataDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ujetContext, "ujetContext");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(chooseLanguage, "chooseLanguage");
        Intrinsics.checkNotNullParameter(useCaseHandler, "useCaseHandler");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.a = context;
        this.b = ujetContext;
        this.c = apiManager;
        this.d = chooseLanguage;
        this.e = useCaseHandler;
        this.f = localRepository;
        this.g = customDataDelegate;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.service.call.CallFactory$createCall$1, java.lang.Object] */
    public static final void a(final CallFactory callFactory, final CallCreateRequest callCreateRequest, final Callback callback) {
        callFactory.getClass();
        Logger.d("Creating call with [%s]", callCreateRequest);
        final ApiManager apiManager = callFactory.c;
        final ?? r1 = new ApiCallback<Call>() { // from class: co.ujet.android.service.call.CallFactory$createCall$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                callback.a(0, null);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                int i = apiResponse.a;
                if (i != 200) {
                    callback.a(i, apiResponse.d);
                    return;
                }
                Call call = (Call) apiResponse.c;
                if (call == null) {
                    callback.a(0, null);
                } else {
                    this.a.f.setCall(call);
                    callback.a(call);
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(callCreateRequest, "callCreateRequest");
        Intrinsics.checkNotNullParameter((Object) r1, "callback");
        HttpRequest.Builder builder = new HttpRequest.Builder(apiManager.d, "calls", HttpMethod.Post);
        builder.g = apiManager.b.serialize(callCreateRequest);
        builder.a("Content-Type", "application/json; charset=UTF-8");
        apiManager.c.a(builder.a(), Call.class, new ApiCallback<Call>() { // from class: co.ujet.android.api.ApiManager$createCall$$inlined$enqueue$ujet_basicRelease$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                r1.a(httpRequest, th);
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [co.ujet.android.api.ApiManager$createCall$1$1] */
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (!Intrinsics.areEqual("End user has a call in progress", apiResponse.d)) {
                    r1.a(httpRequest, apiResponse);
                    return;
                }
                Logger.d("End user has a call in progress", new Object[0]);
                final ApiManager apiManager2 = apiManager;
                final CallCreateRequest callCreateRequest2 = callCreateRequest;
                final CallFactory$createCall$1 callFactory$createCall$1 = (CallFactory$createCall$1) r1;
                final ?? r5 = new TaskCallback<Call[]>() { // from class: co.ujet.android.api.ApiManager$createCall$1$1
                    public final void a() {
                        HttpRequest.Builder builder2 = new HttpRequest.Builder(apiManager2.d, "calls", HttpMethod.Post);
                        builder2.g = apiManager2.b.serialize(callCreateRequest2);
                        builder2.a("Content-Type", "application/json; charset=UTF-8");
                        apiManager2.c.a(builder2.a(), Call.class, callFactory$createCall$1);
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskFailure() {
                        a();
                    }

                    @Override // co.ujet.android.common.TaskCallback
                    public final void onTaskSuccess(Call[] callArr) {
                        Intrinsics.checkNotNullParameter(callArr, "result");
                        a();
                    }
                };
                apiManager2.getClass();
                ApiCallback<Call[]> apiCallback = new ApiCallback<Call[]>() { // from class: co.ujet.android.api.ApiManager$cancelCallsInProgress$1
                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest2, Throwable th) {
                        Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                        Intrinsics.checkNotNullParameter(th, "throwable");
                        r5.onTaskFailure();
                    }

                    @Override // co.ujet.android.api.lib.ApiCallback
                    public final void a(HttpRequest httpRequest2, ApiResponse apiResponse2) {
                        CallFailReason callFailReason;
                        String str;
                        CallStatus callStatus;
                        Intrinsics.checkNotNullParameter(httpRequest2, "httpRequest");
                        Intrinsics.checkNotNullParameter(apiResponse2, "response");
                        if (apiResponse2.a != 200) {
                            r5.onTaskFailure();
                            return;
                        }
                        ApiManager apiManager3 = apiManager2;
                        Call[] callArr = (Call[]) apiResponse2.c;
                        TaskCallback taskCallback = r5;
                        apiManager3.getClass();
                        if (callArr == null || callArr.length == 0) {
                            taskCallback.onTaskSuccess(new Call[0]);
                            return;
                        }
                        final int length = callArr.length;
                        final ApiManager$createCall$1$1 apiManager$createCall$1$1 = (ApiManager$createCall$1$1) taskCallback;
                        BulkTaskCallback<Call> bulkTaskCallback = new BulkTaskCallback<Call>(length) { // from class: co.ujet.android.api.ApiManager$endCalls$waitCallback$1
                            @Override // co.ujet.android.common.TaskCallback
                            public final void onTaskFailure() {
                                apiManager$createCall$1$1.onTaskFailure();
                            }

                            @Override // co.ujet.android.common.TaskCallback
                            public final void onTaskSuccess(Object obj) {
                                Call[] callArr2 = (Call[]) obj;
                                Intrinsics.checkNotNullParameter(callArr2, "canceledCalls");
                                apiManager$createCall$1$1.onTaskSuccess(callArr2);
                            }
                        };
                        Iterator it = ArrayIteratorKt.iterator(callArr);
                        while (it.hasNext()) {
                            Call call = (Call) it.next();
                            CallStatus callStatusU = call.u();
                            if (callStatusU == null || !(callStatusU == (callStatus = CallStatus.Scheduled) || callStatusU == CallStatus.Queued || callStatusU == CallStatus.Assigned)) {
                                callFailReason = null;
                                str = null;
                            } else {
                                CallStatus callStatusU2 = call.u();
                                callFailReason = (callStatusU2 == null || callStatusU2 != callStatus) ? CallFailReason.EndUserAbandoned : CallFailReason.EndUserCanceled;
                                str = "Previous call doesn't exist in Android SDK";
                            }
                            int id = call.getId();
                            CallStatus callStatus2 = CallStatus.Failed;
                            TaskCallback taskCallbackB = bulkTaskCallback.b();
                            Intrinsics.checkNotNullExpressionValue(taskCallbackB, "waitCallback.taskCallback()");
                            Intrinsics.checkNotNullParameter(callStatus2, "callStatus");
                            Intrinsics.checkNotNullParameter(taskCallbackB, "callback");
                            apiManager3.a(id, new CallUpdateRequest(callStatus2, callFailReason, str), new TaskCallbackWrapper(taskCallbackB));
                        }
                    }
                };
                apiManager2.c.a(new HttpRequest.Builder(apiManager2.d, "calls", HttpMethod.Get).b("in_progress", Boolean.TRUE).b("device_id", "<device_id>").a(), Call[].class, apiCallback);
            }
        });
    }
}
