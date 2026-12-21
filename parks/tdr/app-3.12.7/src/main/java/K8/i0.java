package K8;

import android.content.Intent;
import java.io.Serializable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;

/* JADX INFO: compiled from: StartServiceResultType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"LK8/i0;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum i0 {
    MOBILE_ORDER_CHANGED,
    MOBILE_ORDER_CANCELED,
    MOBILE_ORDER_ADDED,
    STANDBY_PASS_OR_PREMIER_ACCESS_ADDED,
    TVC2_NEW_RESERVATION;


    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f4998h = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: K8.i0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StartServiceResultType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"LK8/i0$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "LK8/i0;", "b", "(Landroid/content/Intent;)LK8/i0;", "c", "d", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        private final i0 b(Intent intent) {
            Serializable serializableExtra = intent.getSerializableExtra("key_mobile_order_result");
            if (serializableExtra instanceof i0) {
                return (i0) serializableExtra;
            }
            return null;
        }

        private final i0 c(Intent intent) {
            if (intent.getStringExtra("key_service_offered_entitlement_id") != null) {
                return i0.STANDBY_PASS_OR_PREMIER_ACCESS_ADDED;
            }
            return null;
        }

        private final i0 d(Intent intent) {
            if (intent.getStringExtra("key_result_new_reservation_receipt_no") != null) {
                return i0.TVC2_NEW_RESERVATION;
            }
            return null;
        }

        public final i0 a(Intent intent) {
            if (intent == null) {
                return null;
            }
            i0 i0VarB = b(intent);
            return (i0VarB == null && (i0VarB = c(intent)) == null) ? d(intent) : i0VarB;
        }

        private Companion() {
        }
    }
}
