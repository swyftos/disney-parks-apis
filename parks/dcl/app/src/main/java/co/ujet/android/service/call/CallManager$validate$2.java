package co.ujet.android.service.call;

import co.ujet.android.common.TaskCallback;
import co.ujet.android.data.constant.CallFailReason;
import co.ujet.android.data.constant.CallStatus;
import co.ujet.android.data.model.Call;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/service/call/CallManager$validate$2", "Lco/ujet/android/common/TaskCallback;", "Lco/ujet/android/data/model/Call;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class CallManager$validate$2 implements TaskCallback<Call> {
    public final /* synthetic */ CallManager a;
    public final /* synthetic */ int b;

    public CallManager$validate$2(CallManager callManager, int i) {
        this.a = callManager;
        this.b = i;
    }

    public static final void a(CallManager this$0, Call newCall) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(newCall, "$newCall");
        CallManager.a(this$0, newCall);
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
    public final void onTaskSuccess(final Call newCall) {
        Intrinsics.checkNotNullParameter(newCall, "newCall");
        if (newCall.C() || newCall.z()) {
            this.a.f = 0;
            Integer numValueOf = Integer.valueOf(newCall.getId());
            CallStatus callStatusU = newCall.u();
            Logger.d("Skip the call %d because %s", numValueOf, callStatusU != null ? callStatusU.name() : null);
            return;
        }
        Call call = this.a.e;
        if (call != null && call.C()) {
            CallManager.a(this.a, newCall);
        } else {
            final CallManager callManager = this.a;
            callManager.a((CallFailReason) null, (String) null, new Runnable() { // from class: co.ujet.android.service.call.CallManager$validate$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    CallManager$validate$2.a(callManager, newCall);
                }
            });
        }
    }
}
