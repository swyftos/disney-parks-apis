package com.onetrust.otpublishers.headless.cmp.api;

import androidx.work.s0;
import com.onetrust.otpublishers.headless.Public.OTNetworkRequestCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class m extends Lambda implements Function1<s0, Unit> {
    public final /* synthetic */ Ref.ObjectRef<OTNetworkRequestCallback> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Ref.ObjectRef<OTNetworkRequestCallback> objectRef) {
        super(1);
        this.a = objectRef;
    }

    public final Object invoke(Object obj) {
        s0 s0Var = (s0) obj;
        if (s0Var != null) {
            s0.c cVarA = s0Var.a();
            if (cVarA.isFinished()) {
                ((OTNetworkRequestCallback) this.a.element).onCompletion(cVarA == s0.c.SUCCEEDED);
            }
        }
        return Unit.INSTANCE;
    }
}
