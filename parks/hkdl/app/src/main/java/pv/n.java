package pv;

import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.park.model.ContactUs;
import com.disney.wdpro.park.model.ContactUsValidator;
import com.disney.wdpro.park.model.ZendeskUrl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpv/n;", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "<init>", "()V", "Lcom/disney/wdpro/park/model/ContactUs;", "contactUs", "", "isNotValidModel", "(Lcom/disney/wdpro/park/model/ContactUs;)Z", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class n implements ContactUsValidator {
    public boolean isNotValidModel(ContactUs contactUs) {
        String errorTitle;
        String errorMessage;
        TextProperties title;
        Intrinsics.checkNotNullParameter(contactUs, "contactUs");
        ZendeskUrl url = contactUs.getUrl();
        String text = null;
        String prod = url != null ? url.getProd() : null;
        if (prod == null || prod.length() == 0) {
            return true;
        }
        ZendeskUrl url2 = contactUs.getUrl();
        String strNonProd = url2 != null ? url2.nonProd("") : null;
        if (strNonProd == null || strNonProd.length() == 0 || (errorTitle = contactUs.getErrorTitle()) == null || errorTitle.length() == 0 || (errorMessage = contactUs.getErrorMessage()) == null || errorMessage.length() == 0) {
            return true;
        }
        LinkToAccountRowItem errorCancelCTA = contactUs.getErrorCancelCTA();
        String url3 = errorCancelCTA != null ? errorCancelCTA.getUrl() : null;
        if (url3 == null || url3.length() == 0) {
            return true;
        }
        LinkToAccountRowItem errorCancelCTA2 = contactUs.getErrorCancelCTA();
        if (errorCancelCTA2 != null && (title = errorCancelCTA2.getTitle()) != null) {
            text = title.getText();
        }
        return text == null || text.length() == 0;
    }
}
