package co.ujet.android.service.call;

import co.ujet.android.common.TaskCallback;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/call/CallManager$validate$2", "Lco/ujet/android/common/TaskCallback;", "Lco/ujet/android/data/model/Call;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallManager$validate$2 implements TaskCallback<Call> {
    public final /* synthetic */ CallManager a;
    public final /* synthetic */ int b;

    public CallManager$validate$2(CallManager callManager, int i) {
        this.a = callManager;
        this.b = i;
    }

    public static final void a(CallManager callManager, Call call) {
        Intrinsics.checkNotNullParameter(callManager, "this$0");
        Intrinsics.checkNotNullParameter(call, "$newCall");
        CallManager.a(callManager, call);
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskFailure() {
        CallManager.CallStatusListener callStatusListener;
        CallManager callManager = this.a;
        callManager.f = 0;
        if (callManager.e == null && (callStatusListener = callManager.d) != null) {
            callStatusListener.a((Call) null, (CallFailReason) null, (String) null);
        }
        Logger.f("Ignore the new call %d because not exists", Integer.valueOf(this.b));
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskSuccess(final Call call) {
        Intrinsics.checkNotNullParameter(call, "newCall");
        if (call.C() || call.z()) {
            this.a.f = 0;
            Integer numValueOf = Integer.valueOf(call.getId());
            CallStatus callStatusU = call.u();
            Logger.d("Skip the call %d because %s", numValueOf, callStatusU != null ? callStatusU.name() : null);
            return;
        }
        Call call2 = this.a.e;
        if (call2 != null && call2.C()) {
            CallManager.a(this.a, call);
        } else {
            final CallManager callManager = this.a;
            callManager.a((CallFailReason) null, (String) null, new Runnable() { // from class: co.ujet.android.service.call.CallManager$validate$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallManager$validate$2.a(callManager, call);
                }
            });
        }
    }
}
