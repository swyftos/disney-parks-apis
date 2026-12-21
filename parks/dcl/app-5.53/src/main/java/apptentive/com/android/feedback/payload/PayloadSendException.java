package apptentive.com.android.feedback.payload;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PayloadSendException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0010\u0018\u0000 \f2\u00060\u0001j\u0002`\u0002:\u0001\fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadSendException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "detailMessage", "", "cause", "", "(Lapptentive/com/android/feedback/payload/PayloadData;Ljava/lang/String;Ljava/lang/Throwable;)V", "getPayload", "()Lapptentive/com/android/feedback/payload/PayloadData;", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class PayloadSendException extends Exception {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final PayloadData payload;

    public /* synthetic */ PayloadSendException(PayloadData payloadData, String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(payloadData, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : th);
    }

    public final PayloadData getPayload() {
        return this.payload;
    }

    /* JADX INFO: compiled from: PayloadSendException.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0002¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadSendException$Companion;", "", "()V", "createMessage", "", AssuranceConstants.AssuranceEventKeys.PAYLOAD, "Lapptentive/com/android/feedback/payload/PayloadData;", "detailMessage", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String createMessage(PayloadData payload, String detailMessage) {
            if (detailMessage != null) {
                return "Payload sending failed " + payload + ": " + detailMessage;
            }
            return "Payload sending failed " + payload;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayloadSendException(PayloadData payloadData, String str, Throwable th) {
        super(INSTANCE.createMessage(payloadData, str), th);
        Intrinsics.checkNotNullParameter(payloadData, AssuranceConstants.AssuranceEventKeys.PAYLOAD);
        this.payload = payloadData;
    }
}
