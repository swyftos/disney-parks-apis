package v00;

import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Profile;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/service/model/Profile;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/k;", "a", "(Lcom/disney/wdpro/service/model/Profile;)Lcom/disney/wdpro/opp/dine/data/services/order/model/k;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class o {
    public static final com.disney.wdpro.opp.dine.data.services.order.model.k a(Profile profile) {
        String postalCode;
        String stateOrProvince;
        String line1;
        String line2;
        String line3;
        String country;
        String str;
        String str2;
        String city;
        Address billingAddress = profile != null ? profile.getBillingAddress() : null;
        if (billingAddress == null || (postalCode = billingAddress.getPostalCode()) == null) {
            postalCode = "";
        }
        if (billingAddress == null || (stateOrProvince = billingAddress.getStateOrProvince()) == null) {
            stateOrProvince = "";
        }
        if (billingAddress == null || (line1 = billingAddress.getLine1()) == null) {
            line1 = "";
        }
        if (billingAddress == null || (line2 = billingAddress.getLine2()) == null) {
            line2 = "";
        }
        if (billingAddress == null || (line3 = billingAddress.getLine3()) == null) {
            line3 = "";
        }
        if (billingAddress == null || (country = billingAddress.getCountry()) == null) {
            country = "";
        }
        if (billingAddress == null || (city = billingAddress.getCity()) == null) {
            String str3 = country;
            str = "";
            str2 = str3;
        } else {
            str2 = country;
            str = city;
        }
        return new com.disney.wdpro.opp.dine.data.services.order.model.k(postalCode, stateOrProvince, line1, line2, line3, str2, str);
    }
}
