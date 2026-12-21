package apptentive.com.android.feedback;

import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.util.Result;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ApptentiveDefaultClient$start$2 extends FunctionReferenceImpl implements Function1<Result<? extends PayloadData>, Unit> {
    ApptentiveDefaultClient$start$2(Object obj) {
        super(1, obj, ApptentiveDefaultClient.class, "onPayloadSendFinish", "onPayloadSendFinish(Lapptentive/com/android/util/Result;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Result<PayloadData>) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Result<PayloadData> result) {
        Intrinsics.checkNotNullParameter(result, "p0");
        ((ApptentiveDefaultClient) ((CallableReference) this).receiver).onPayloadSendFinish(result);
    }
}
