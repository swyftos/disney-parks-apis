package apptentive.com.android.feedback;

import apptentive.com.android.feedback.payload.PayloadData;
import fb.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ApptentiveDefaultClient$start$2 extends FunctionReferenceImpl implements Function1<l<? extends PayloadData>, Unit> {
    ApptentiveDefaultClient$start$2(Object obj) {
        super(1, obj, ApptentiveDefaultClient.class, "onPayloadSendFinish", "onPayloadSendFinish(Lapptentive/com/android/util/Result;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((l<PayloadData>) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull l<PayloadData> lVar) {
        Intrinsics.checkNotNullParameter(lVar, "p0");
        ((ApptentiveDefaultClient) ((CallableReference) this).receiver).onPayloadSendFinish(lVar);
    }
}
