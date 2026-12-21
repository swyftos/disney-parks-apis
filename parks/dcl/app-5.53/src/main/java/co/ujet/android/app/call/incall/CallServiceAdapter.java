package co.ujet.android.app.call.incall;

import android.content.Context;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Escalation;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.call.CallManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/app/call/incall/CallServiceAdapter;", "Lco/ujet/android/app/call/incall/CallServiceInteractor;", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallServiceAdapter implements CallServiceInteractor {
    public UjetCallService a;

    @Override // co.ujet.android.app.call.incall.CallServiceInteractor
    public final void a(String str) {
        UjetCallService ujetCallService = this.a;
        if (ujetCallService != null) {
            CallManager callManager = ujetCallService.i;
            if (callManager != null) {
                callManager.i = false;
            }
            ujetCallService.a(CallFailReason.EndUserCanceled, str);
        }
    }

    @Override // co.ujet.android.app.call.incall.CallServiceInteractor
    public final boolean b() {
        UjetCallService ujetCallService = this.a;
        if (ujetCallService == null) {
            return false;
        }
        InCallState inCallState = ujetCallService.h;
        inCallState.c = !inCallState.c;
        ujetCallService.l();
        return true;
    }

    @Override // co.ujet.android.app.call.incall.CallServiceInteractor
    public final void c() {
        final CallManager callManager;
        final Call call;
        UjetCallService ujetCallService = this.a;
        if (ujetCallService == null || (callManager = ujetCallService.i) == null || (call = callManager.e) == null) {
            return;
        }
        ApiManager apiManager = callManager.a;
        int id = call.getId();
        ApiCallback<Escalation> apiCallback = new ApiCallback<Escalation>() { // from class: co.ujet.android.service.call.CallManager$escalateCall$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to escalate call %d", Integer.valueOf(call.getId()));
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.c != null) {
                    callManager.a();
                } else {
                    Logger.f("Failed to escalate call %d", Integer.valueOf(call.getId()));
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/{callId}/escalate", HttpMethod.Post).a("callId", Integer.valueOf(id)).a(), Escalation.class, apiCallback);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context, co.ujet.android.service.UjetCallService] */
    @Override // co.ujet.android.app.call.incall.CallServiceInteractor
    public final void d() {
        CallManager callManager;
        Call call;
        ?? r3 = this.a;
        if (r3 == 0 || (callManager = r3.i) == null || (call = callManager.e) == null || !call.C()) {
            return;
        }
        Context applicationContext = r3.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        Injection.e(applicationContext).b(call.getId(), r3.t);
    }

    @Override // co.ujet.android.app.call.incall.CallServiceInteractor
    public final boolean a() {
        UjetCallService ujetCallService = this.a;
        if (ujetCallService == null) {
            return false;
        }
        InCallState inCallState = ujetCallService.h;
        inCallState.b = !inCallState.b;
        ujetCallService.k();
        return true;
    }
}
