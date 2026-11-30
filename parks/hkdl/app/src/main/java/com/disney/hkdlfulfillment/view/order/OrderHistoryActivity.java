package com.disney.hkdlfulfillment.view.order;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.views.bases.BaseNavHostActivity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p4.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/OrderHistoryActivity;", "Lcom/disney/hkdlcore/views/bases/BaseNavHostActivity;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "onStop", C4Constants.LogDomain.DEFAULT, "a", "Ljava/lang/Integer;", "loaderVisibility", "getGraphResID", "()I", "graphResID", "b", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OrderHistoryActivity extends BaseNavHostActivity {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Integer loaderVisibility;

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.order.OrderHistoryActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/hkdlfulfillment/view/order/OrderHistoryActivity$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "context", C4Constants.LogDomain.DEFAULT, WebPaymentActivity.INTENT_KEY_ORDER_ID, "orderHistoryEntryPoint", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "KEY_ORDER_ID", "Ljava/lang/String;", "KEY_ENTRY_POINT", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String orderId, String orderHistoryEntryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OrderHistoryActivity.class);
            intent.putExtras(e.a(new Pair[]{new Pair(WebPaymentActivity.INTENT_KEY_ORDER_ID, orderId), new Pair(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, orderHistoryEntryPoint)}));
            return intent;
        }

        private Companion() {
        }
    }

    @Override // com.disney.hkdlcore.views.bases.BaseNavHostActivity
    public int getGraphResID() {
        return zk.e.a;
    }

    protected void onStop() {
        View viewFindViewById = findViewById(R.id.loader);
        this.loaderVisibility = viewFindViewById != null ? Integer.valueOf(viewFindViewById.getVisibility()) : null;
        super.onStop();
        if (viewFindViewById != null) {
            Integer num = this.loaderVisibility;
            viewFindViewById.setVisibility(num != null ? num.intValue() : 8);
        }
    }
}
