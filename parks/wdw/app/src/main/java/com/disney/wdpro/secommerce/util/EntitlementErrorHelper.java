package com.disney.wdpro.secommerce.util;

import androidx.fragment.app.r;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.support.dialog.Banner;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes27.dex */
public class EntitlementErrorHelper {
    private String assistancePhoneNumber;
    private CBCommerceSpecialEventsManager cbCommerceSpecialEventsManager;
    private r fragmentActivity;
    private String tag;

    public EntitlementErrorHelper(String str, String str2, r rVar, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        this.assistancePhoneNumber = str;
        this.tag = str2;
        this.fragmentActivity = rVar;
        this.cbCommerceSpecialEventsManager = cBCommerceSpecialEventsManager;
    }

    private String getCopy(int i) {
        return this.fragmentActivity.getString(i);
    }

    private String getCopyWithAssistanceNumber(int i) {
        return String.format(this.fragmentActivity.getString(i), this.assistancePhoneNumber);
    }

    private Banner.b getGenericErrorWithRetryFromThrowable() {
        return Banner.from(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).B().g();
    }

    private Banner.b getGenericErrorWithoutRetryFromThrowable() {
        return Banner.from(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_NO_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).g();
    }

    public Banner.b getBuilderFromException(Throwable th) {
        if (th instanceof i0) {
            return getBuilderFromException((i0) th);
        }
        if (th instanceof ConnectException) {
            return getBuilderFromException((ConnectException) th);
        }
        return (th == null || android.text.TextUtils.isEmpty(th.getMessage()) || !th.getMessage().contains(SpecialEventCommerceConstants.EMPTY_LIST)) ? getGenericErrorWithRetryFromThrowable() : getGenericErrorWithoutRetryFromThrowable();
    }

    private Banner.b getBuilderFromException(i0 i0Var) {
        return getGenericErrorWithRetryFromThrowable();
    }

    private Banner.b getBuilderFromException(SocketTimeoutException socketTimeoutException) {
        return Banner.from(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).B();
    }

    private Banner.b getBuilderFromException(ConnectException connectException) {
        return Banner.from(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.NO_INTERNET_ERROR), this.tag, this.fragmentActivity).x(Banner.c.NETWORK_ERROR).w(Banner.a.ERROR);
    }
}
