package ll;

import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.OnePlatformActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity;
import com.disney.hkdlfulfillment.view.order.OrderHistoryActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lll/a;", C4Constants.LogDomain.DEFAULT, "a", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ll.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lll/a$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "context", C4Constants.LogDomain.DEFAULT, OnePlatformActivity.KEY_SUB_FEATURE, C4Constants.LogDomain.DEFAULT, "parameters", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String subFeature, Map<String, String> parameters) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (Intrinsics.areEqual(subFeature, "orderhistory")) {
                return OrderHistoryActivity.INSTANCE.a(context, parameters != null ? parameters.get(WebPaymentActivity.INTENT_KEY_ORDER_ID) : null, parameters != null ? parameters.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) : null);
            }
            if (Intrinsics.areEqual(subFeature, "myexperience")) {
                return MyExperienceActivity.INSTANCE.a(context, parameters != null ? parameters.get("transactionId") : null, parameters != null ? parameters.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) : null);
            }
            return null;
        }

        private Companion() {
        }
    }
}
