package com.onetrust.otpublishers.headless.cmp.api;

import androidx.work.WorkInfo;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class m extends Lambda implements Function1<WorkInfo, Unit> {
    public final /* synthetic */ Ref.ObjectRef<OTNetworkRequestCallback> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Ref.ObjectRef<OTNetworkRequestCallback> objectRef) {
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
