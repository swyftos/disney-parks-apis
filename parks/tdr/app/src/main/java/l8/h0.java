package L8;

import android.content.Intent;
import java.io.Serializable;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;

/* JADX INFO: compiled from: StartServiceResultType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"LL8/h0;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "d", "e", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public enum h0 {
    MOBILE_ORDER_CHANGED,
    MOBILE_ORDER_CANCELED,
    MOBILE_ORDER_ADDED,
    STANDBY_PASS_OR_PREMIER_ACCESS_ADDED,
    TVC2_NEW_RESERVATION;

    private static final /* synthetic */ Ea.a h = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: L8.h0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StartServiceResultType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"LL8/h0$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "LL8/h0;", "b", "(Landroid/content/Intent;)LL8/h0;", "c", "d", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        private final h0 b(Intent intent) {
            Serializable serializableExtra = intent.getSerializableExtra("key_mobile_order_result");
            if (serializableExtra instanceof h0) {
                return (h0) serializableExtra;
            }
            return null;
        }

        private final h0 c(Intent intent) {
            if (intent.getStringExtra("key_service_offered_entitlement_id") != null) {
                return h0.STANDBY_PASS_OR_PREMIER_ACCESS_ADDED;
            }
            return null;
        }

        private final h0 d(Intent intent) {
            if (intent.getStringExtra("key_result_new_reservation_receipt_no") != null) {
                return h0.TVC2_NEW_RESERVATION;
            }
            return null;
        }

        public final h0 a(Intent intent) {
            if (intent == null) {
                return null;
            }
            h0 h0VarB = b(intent);
            return (h0VarB == null && (h0VarB = c(intent)) == null) ? d(intent) : h0VarB;
        }

        private Companion() {
        }
    }
}
