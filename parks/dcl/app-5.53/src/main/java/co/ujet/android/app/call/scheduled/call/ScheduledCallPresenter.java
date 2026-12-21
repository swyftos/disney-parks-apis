package co.ujet.android.app.call.scheduled.call;

import android.content.Context;
import co.ujet.android.R;
import co.ujet.android.api.ApiManager;
import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.TaskCallbackWrapper;
import co.ujet.android.api.lib.a;
import co.ujet.android.api.request.CallUpdateRequest;
import co.ujet.android.common.TaskCallback;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.common.util.TimeUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.constant.KVSType;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/ScheduledCallPresenter;", "Lco/ujet/android/app/call/scheduled/call/ScheduledCallContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScheduledCallPresenter implements ScheduledCallContract.Presenter {
    public final Context a;
    public final ScheduledCallContract.View b;
    public final LocalRepository c;
    public final ApiManager d;
    public boolean e;

    public ScheduledCallPresenter(Context context, ScheduledCallContract.View view, LocalRepository localRepository, ApiManager apiManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        this.a = context;
        this.b = view;
        this.c = localRepository;
        this.d = apiManager;
    }

    public final void a() {
        if (this.e) {
            Logger.b("Already canceling", new Object[0]);
            return;
        }
        this.e = true;
        Logger.b("cancel call", new Object[0]);
        Call call = this.c.getCall();
        if (call == null) {
            b();
            return;
        }
        ApiManager apiManager = this.d;
        int id = call.getId();
        CallStatus callStatus = CallStatus.Failed;
        CallFailReason callFailReason = CallFailReason.EndUserCanceled;
        TaskCallback<Call> taskCallback = new TaskCallback<Call>() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallPresenter$cancelCall$1
            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskFailure() {
                this.a.b();
            }

            @Override // co.ujet.android.common.TaskCallback
            public final void onTaskSuccess(Call call2) {
                Intrinsics.checkNotNullParameter(call2, "result");
                this.a.b();
            }
        };
        apiManager.getClass();
        Intrinsics.checkNotNullParameter(callStatus, "callStatus");
        Intrinsics.checkNotNullParameter(taskCallback, "callback");
        apiManager.a(id, new CallUpdateRequest(callStatus, callFailReason, "The scheduled call is canceled by end user"), new TaskCallbackWrapper(taskCallback));
    }

    public final void b() {
        Logger.b("clear and restart", new Object[0]);
        this.c.setCall(null);
        this.c.setPreferredVoipProvider(null);
        if (this.b.isActive()) {
            this.b.I();
        }
    }

    public final void c() {
        Call call = this.c.getCall();
        String string = this.a.getString(R.string.ujet_scheduled_call_content);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(string…t_scheduled_call_content)");
        String strI = call != null ? call.i() : null;
        Date dateA = TimeUtil.a(call != null ? call.getScheduledAt() : null);
        String strA = TimeUtil.a(dateA, LocaleUtil.a(this.a));
        String strA2 = TimeUtil.a(this.a, TimeUtil.a(new Date(), dateA));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strA3 = a.a(new Object[]{strI, strA + " " + strA2}, 2, string, "format(...)");
        if (this.b.isActive()) {
            this.b.s(strA3);
            this.b.t0();
        }
    }

    public final void d() {
        Call call = this.c.getCall();
        if (call != null) {
            this.d.a(call.getId(), new ApiCallback<Call>() { // from class: co.ujet.android.app.call.scheduled.call.ScheduledCallPresenter$checkCallAvailable$1
                @Override // co.ujet.android.api.lib.ApiCallback
                public final void a(HttpRequest httpRequest, Throwable th) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(th, "throwable");
                    this.a.a();
                }

                /* JADX WARN: Code restructure failed: missing block: B:39:0x006d, code lost:
                
                    if ((r3 != null ? r3.u() : null) == co.ujet.android.data.constant.CallStatus.VaAssigned) goto L40;
                 */
                @Override // co.ujet.android.api.lib.ApiCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
                    Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                    Intrinsics.checkNotNullParameter(apiResponse, "response");
                    if (apiResponse.a == 200) {
                        Call call2 = (Call) apiResponse.c;
                        this.a.c.setCall(call2);
                        if ((call2 != null ? call2.u() : null) != CallStatus.Scheduled) {
                            if ((call2 != null ? call2.u() : null) != CallStatus.Queued) {
                                if ((call2 != null ? call2.u() : null) != CallStatus.Assigned) {
                                    if ((call2 != null ? call2.u() : null) != CallStatus.Connected) {
                                        if ((call2 != null ? call2.u() : null) != CallStatus.Connecting) {
                                            if ((call2 != null ? call2.u() : null) != CallStatus.VaConnected) {
                                            }
                                        }
                                    }
                                    if (this.a.b.isActive()) {
                                        this.a.b.G();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        this.a.c();
                        return;
                    }
                    this.a.a();
                }
            });
            return;
        }
        if (this.c.getKVS(KVSType.IncomingCallCanceled) == null) {
            b();
            return;
        }
        Logger.b("reschedule call", new Object[0]);
        this.c.setCall(null);
        this.c.setPreferredVoipProvider(null);
        if (this.b.isActive()) {
            this.b.F();
        }
    }
}
