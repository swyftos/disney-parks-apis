package com.disney.wdpro.park.model;

import com.disney.wdpro.facility.model.LinkToAccountRowItem;
import com.disney.wdpro.facility.model.TextProperties;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/park/model/DefaultContactUsValidator;", "Lcom/disney/wdpro/park/model/ContactUsValidator;", "<init>", "()V", "isNotValidModel", "", "contactUs", "Lcom/disney/wdpro/park/model/ContactUs;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DefaultContactUsValidator implements ContactUsValidator {
    public static final int $stable = 0;

    @Override // com.disney.wdpro.park.model.ContactUsValidator
    public boolean isNotValidModel(ContactUs contactUs) {
        String errorTitle;
        String errorMessage;
        TextProperties title;
        TextProperties title2;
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
        LinkToAccountRowItem errorAcceptCTA = contactUs.getErrorAcceptCTA();
        String url3 = errorAcceptCTA != null ? errorAcceptCTA.getUrl() : null;
        if (url3 == null || url3.length() == 0) {
            return true;
        }
        LinkToAccountRowItem errorAcceptCTA2 = contactUs.getErrorAcceptCTA();
        String text2 = (errorAcceptCTA2 == null || (title2 = errorAcceptCTA2.getTitle()) == null) ? null : title2.getText();
        if (text2 == null || text2.length() == 0) {
            return true;
        }
        LinkToAccountRowItem errorCancelCTA = contactUs.getErrorCancelCTA();
        String url4 = errorCancelCTA != null ? errorCancelCTA.getUrl() : null;
        if (url4 == null || url4.length() == 0) {
            return true;
        }
        LinkToAccountRowItem errorCancelCTA2 = contactUs.getErrorCancelCTA();
        if (errorCancelCTA2 != null && (title = errorCancelCTA2.getTitle()) != null) {
            text = title.getText();
        }
        return text == null || text.length() == 0;
    }
}
