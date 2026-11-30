package tl;

import android.os.Bundle;
import androidx.navigation.y;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class d implements y {
    private final HashMap a = new HashMap();

    private d() {
    }

    public static d fromBundle(Bundle bundle) {
        d dVar = new d();
        bundle.setClassLoader(d.class.getClassLoader());
        if (!bundle.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID)) {
            throw new IllegalArgumentException("Required argument \"orderId\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString(WebPaymentActivity.INTENT_KEY_ORDER_ID);
        if (string == null) {
            throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
        }
        dVar.a.put(WebPaymentActivity.INTENT_KEY_ORDER_ID, string);
        if (!bundle.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            throw new IllegalArgumentException("Required argument \"entryPoint\" is missing and does not have an android:defaultValue");
        }
        String string2 = bundle.getString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
        if (string2 == null) {
            throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
        }
        dVar.a.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, string2);
        return dVar;
    }

    public String a() {
        return (String) this.a.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT);
    }

    public String b() {
        return (String) this.a.get(WebPaymentActivity.INTENT_KEY_ORDER_ID);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.a.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID) != dVar.a.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID)) {
            return false;
        }
        if (b() == null ? dVar.b() != null : !b().equals(dVar.b())) {
            return false;
        }
        if (this.a.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != dVar.a.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
            return false;
        }
        return a() == null ? dVar.a() == null : a().equals(dVar.a());
    }

    public int hashCode() {
        return (((b() != null ? b().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0);
    }

    public String toString() {
        return "OrderHistoryDetailFragmentArgs{orderId=" + b() + ", entryPoint=" + a() + "}";
    }
}
