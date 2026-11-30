package v00;

import com.disney.wdpro.service.util.CreditCardUtils;
import com.google.common.base.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class n {
    public static CreditCardUtils.CreditCardType a(String str, CreditCardUtils.BrandName brandName) {
        CreditCardUtils.CreditCardType fromShortName = CreditCardUtils.CreditCardType.getFromShortName(str);
        if (fromShortName == null && (fromShortName = CreditCardUtils.CreditCardType.getFromName(str)) == null) {
            fromShortName = b(str);
        }
        return (CreditCardUtils.CreditCardType.VISA.equals(fromShortName) && CreditCardUtils.BrandName.DISNEY.equals(brandName)) ? CreditCardUtils.CreditCardType.VISA_DISNEY : fromShortName;
    }

    public static CreditCardUtils.CreditCardType b(String str) {
        if ("VIS".equals(str)) {
            return CreditCardUtils.CreditCardType.VISA;
        }
        if ("MAS".equals(str)) {
            return CreditCardUtils.CreditCardType.MASTERCARD;
        }
        if ("DNN".equals(str)) {
            return CreditCardUtils.CreditCardType.DISCOVER;
        }
        if ("AMX".equals(str)) {
            return CreditCardUtils.CreditCardType.AMERICAN_EXPRESS;
        }
        if ("DIN".equals(str)) {
            return CreditCardUtils.CreditCardType.DINERS_CLUB;
        }
        if ("JCB".equals(str)) {
            return CreditCardUtils.CreditCardType.JCB;
        }
        return null;
    }

    public static CreditCardUtils.CreditCardType c(String str, String str2) {
        if (v.b(str) || v.b(str2)) {
            return null;
        }
        CreditCardUtils.CreditCardType creditCardTypeB = b(str);
        return (creditCardTypeB != null && str2.equalsIgnoreCase("DISNEY_VISA") && creditCardTypeB.equals(CreditCardUtils.CreditCardType.VISA)) ? CreditCardUtils.CreditCardType.VISA_DISNEY : creditCardTypeB;
    }
}
