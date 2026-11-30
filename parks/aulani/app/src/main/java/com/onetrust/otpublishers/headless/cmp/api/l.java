package com.onetrust.otpublishers.headless.cmp.api;

import androidx.work.WorkInfo;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class l extends Lambda implements Function1<WorkInfo, Unit> {
    public final /* synthetic */ Ref.ObjectRef<OTNetworkRequestCallback> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Ref.ObjectRef<OTNetworkRequestCallback> objectRef) {
        super(1);
        this.a = objectRef;
    }

    public final Object invoke(Object obj) {
        WorkInfo workInfo = (WorkInfo) obj;
        if (workInfo != null) {
            WorkInfo.State state = workInfo.getState();
            if (state.isFinished()) {
                ((OTNetworkRequestCallback) this.a.element).onCompletion(state == WorkInfo.State.SUCCEEDED);
            }
        }
        return Unit.INSTANCE;
    }
}
