package com.disney.hkdlfulfillment.view.order.list;

import android.os.Bundle;
import androidx.navigation.m1;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.webview.WebPaymentActivity;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class b {

    public static class a implements m1 {
        private final HashMap a;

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
            a aVar = (a) obj;
            if (this.a.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID) != aVar.a.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID)) {
                return false;
            }
            if (b() == null ? aVar.b() != null : !b().equals(aVar.b())) {
                return false;
            }
            if (this.a.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) != aVar.a.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                return false;
            }
            if (a() == null ? aVar.a() == null : a().equals(aVar.a())) {
                return getActionId() == aVar.getActionId();
            }
            return false;
        }

        public int getActionId() {
            return zk.c.d;
        }

        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.a.containsKey(WebPaymentActivity.INTENT_KEY_ORDER_ID)) {
                bundle.putString(WebPaymentActivity.INTENT_KEY_ORDER_ID, (String) this.a.get(WebPaymentActivity.INTENT_KEY_ORDER_ID));
            }
            if (this.a.containsKey(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT)) {
                bundle.putString(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, (String) this.a.get(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT));
            }
            return bundle;
        }

        public int hashCode() {
            return (((((b() != null ? b().hashCode() : 0) + 31) * 31) + (a() != null ? a().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionOrderHistoryListFragmentToOrderHistoryDetailFragment(actionId=" + getActionId() + "){orderId=" + b() + ", entryPoint=" + a() + "}";
        }

        private a(String str, String str2) {
            HashMap map = new HashMap();
            this.a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"orderId\" is marked as non-null but was passed a null value.");
            }
            map.put(WebPaymentActivity.INTENT_KEY_ORDER_ID, str);
            if (str2 == null) {
                throw new IllegalArgumentException("Argument \"entryPoint\" is marked as non-null but was passed a null value.");
            }
            map.put(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, str2);
        }
    }

    public static a a(String str, String str2) {
        return new a(str, str2);
    }
}
