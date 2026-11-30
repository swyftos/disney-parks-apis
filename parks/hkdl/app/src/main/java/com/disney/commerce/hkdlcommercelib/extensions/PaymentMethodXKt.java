package com.disney.commerce.hkdlcommercelib.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.hkdlcore.data.model.PaymentMethod;
import com.disney.hkdlcore.utilities.LocaleUtility;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"localizedName", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/PaymentMethod;", "fallbackImage", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PaymentMethodXKt {
    public static final int fallbackImage(PaymentMethod paymentMethod) {
        Intrinsics.checkNotNullParameter(paymentMethod, "<this>");
        Integer num = (Integer) MapsKt.mapOf(new Pair[]{TuplesKt.to("AMEX", Integer.valueOf(R.drawable.amex)), TuplesKt.to("VISA", Integer.valueOf(R.drawable.visa)), TuplesKt.to("MASTERCARD", Integer.valueOf(R.drawable.mastercard)), TuplesKt.to("CUP", Integer.valueOf(R.drawable.cup)), TuplesKt.to("WECHATPAY", Integer.valueOf(R.drawable.wechatpay))}).get(paymentMethod.getPaymentMethod());
        return num != null ? num.intValue() : R.color.white;
    }

    public static final String localizedName(PaymentMethod paymentMethod) {
        Intrinsics.checkNotNullParameter(paymentMethod, "<this>");
        String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
        int iHashCode = locale$default.hashCode();
        if (iHashCode != 3383) {
            if (iHashCode != 3428) {
                if (iHashCode != 115814250) {
                    if (iHashCode == 115814402 && locale$default.equals("zh-hk")) {
                        return paymentMethod.getNameTc();
                    }
                } else if (locale$default.equals("zh-cn")) {
                    return paymentMethod.getNameSc();
                }
            } else if (locale$default.equals("ko")) {
                return paymentMethod.getNameKo();
            }
        } else if (locale$default.equals("ja")) {
            return paymentMethod.getNameJa();
        }
        return paymentMethod.getNameEn();
    }
}
