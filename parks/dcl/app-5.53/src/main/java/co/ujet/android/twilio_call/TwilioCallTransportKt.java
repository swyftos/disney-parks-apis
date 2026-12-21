package co.ujet.android.twilio_call;

import co.ujet.android.modulemanager.entrypoints.call.FailureReason;
import kotlin.Metadata;

/* JADX INFO: compiled from: TwilioCallTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toFailureReason", "Lco/ujet/android/modulemanager/entrypoints/call/FailureReason;", "", "twilio_call_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TwilioCallTransportKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final FailureReason toFailureReason(int i) {
        if (i == 31005) {
            return FailureReason.CONNECTION_FAILURE;
        }
        if (i != 31009) {
            switch (i) {
                case 31000:
                case 31001:
                case 31002:
                case 31003:
                    return FailureReason.GENERIC_FAILURE;
                default:
                    return FailureReason.UNKNOWN_FAILURE;
            }
        }
        return FailureReason.TRANSPORT_FAILURE;
    }
}
