package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ApptentiveDefaultClient.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ApptentiveDefaultClient$createMessageManager$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    ApptentiveDefaultClient$createMessageManager$1$1(Object obj) {
        super(0, obj, ApptentiveDefaultClient.class, "updateMessageCenterNotification", "updateMessageCenterNotification$apptentive_feedback_release()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m34invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m34invoke() {
        ((ApptentiveDefaultClient) ((CallableReference) this).receiver).updateMessageCenterNotification$apptentive_feedback_release();
    }
}
