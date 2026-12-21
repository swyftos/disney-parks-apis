package co.ujet.android.app.call.incall;

import co.ujet.android.commons.util.MainLooper;
import co.ujet.android.smartaction.data.SmartActionType;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/app/call/incall/InCallFragment$startTimerWaitingForScreenUnlock$1", "Ljava/util/TimerTask;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class InCallFragment$startTimerWaitingForScreenUnlock$1 extends TimerTask {
    public final /* synthetic */ InCallFragment a;

    public InCallFragment$startTimerWaitingForScreenUnlock$1(InCallFragment inCallFragment) {
        this.a = inCallFragment;
    }

    public static final void a(InCallFragment inCallFragment) {
        Intrinsics.checkNotNullParameter(inCallFragment, "this$0");
        if (inCallFragment.y == null || inCallFragment.q0()) {
            return;
        }
        Timer timer = inCallFragment.y;
        if (timer != null) {
            timer.cancel();
        }
        inCallFragment.y = null;
        InCallPresenter inCallPresenter = inCallFragment.f;
        if (inCallPresenter != null) {
            InCallContract.View view = inCallPresenter.d;
            SmartActionType ongoingSmartAction = inCallPresenter.c.getOngoingSmartAction();
            if (ongoingSmartAction == null) {
                return;
            }
            view.a(ongoingSmartAction);
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        final InCallFragment inCallFragment = this.a;
        MainLooper.post(new Runnable() { // from class: co.ujet.android.app.call.incall.InCallFragment$startTimerWaitingForScreenUnlock$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InCallFragment$startTimerWaitingForScreenUnlock$1.a(inCallFragment);
            }
        });
    }
}
