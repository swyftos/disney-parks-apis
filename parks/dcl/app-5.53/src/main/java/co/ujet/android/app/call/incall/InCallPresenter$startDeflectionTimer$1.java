package co.ujet.android.app.call.incall;

import co.ujet.android.api.ApiManager;
import co.ujet.android.api.constant.HttpMethod;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.data.call.InCallState;
import co.ujet.android.data.model.CallDeflection;
import co.ujet.android.libs.logger.Logger;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/app/call/incall/InCallPresenter$startDeflectionTimer$1", "Ljava/util/TimerTask;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InCallPresenter$startDeflectionTimer$1 extends TimerTask {
    public final /* synthetic */ InCallPresenter a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public InCallPresenter$startDeflectionTimer$1(InCallPresenter inCallPresenter, int i, int i2) {
        this.a = inCallPresenter;
        this.b = i;
        this.c = i2;
    }

    public static final void a(final InCallPresenter inCallPresenter, int i, final int i2) {
        Intrinsics.checkNotNullParameter(inCallPresenter, "this$0");
        ApiManager apiManager = inCallPresenter.e;
        ApiCallback<CallDeflection> apiCallback = new ApiCallback<CallDeflection>() { // from class: co.ujet.android.app.call.incall.InCallPresenter$showEnabledDeflections$1
            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, Throwable th) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(th, "throwable");
                Logger.b(th, "Failed to get the call deflection", new Object[0]);
            }

            @Override // co.ujet.android.api.lib.ApiCallback
            public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(apiResponse, "response");
                if (apiResponse.a == 200 && inCallPresenter.d.isActive()) {
                    CallDeflection callDeflection = (CallDeflection) apiResponse.c;
                    if (callDeflection == null || !callDeflection.hasEnabledChannel()) {
                        Logger.b("No deflections for long waiting call", new Object[0]);
                    } else if (inCallPresenter.d.isActive()) {
                        inCallPresenter.d.a(i2, callDeflection);
                    }
                }
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(apiCallback, "callback");
        apiManager.c.a(new HttpRequest.Builder(apiManager.d, "calls/{call_id}/deflections", HttpMethod.Get).a("call_id", Integer.valueOf(i)).a(), CallDeflection.class, apiCallback);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        final InCallPresenter inCallPresenter = this.a;
        final int i = this.b;
        final int i2 = this.c;
        MainLooper.post(new Runnable() { // from class: co.ujet.android.app.call.incall.InCallPresenter$startDeflectionTimer$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InCallPresenter$startDeflectionTimer$1.a(inCallPresenter, i, i2);
            }
        });
        InCallState inCallState = this.a.l;
        if (inCallState != null) {
            inCallState.a(true);
        }
        this.a.a();
    }
}
