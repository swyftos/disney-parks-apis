package apptentive.com.android.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class ApptentiveDefaultClient$createMessageManager$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    ApptentiveDefaultClient$createMessageManager$1$1(Object obj) {
        super(0, obj, ApptentiveDefaultClient.class, "updateMessageCenterNotification", "updateMessageCenterNotification$apptentive_feedback_release()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m37invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m37invoke() {
        ((ApptentiveDefaultClient) ((CallableReference) this).receiver).updateMessageCenterNotification$apptentive_feedback_release();
    }
}
