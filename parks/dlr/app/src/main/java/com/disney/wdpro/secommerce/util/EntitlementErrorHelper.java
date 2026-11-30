package com.disney.wdpro.secommerce.util;

import androidx.fragment.app.r;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.support.dialog.c;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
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

    private c.b getGenericErrorWithRetryFromThrowable() {
        return c.i(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).B().g();
    }

    private c.b getGenericErrorWithoutRetryFromThrowable() {
        return c.i(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_NO_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).g();
    }

    public c.b getBuilderFromException(Throwable th) {
        if (th instanceof j0) {
            return getBuilderFromException((j0) th);
        }
        if (th instanceof ConnectException) {
            return getBuilderFromException((ConnectException) th);
        }
        return (th == null || android.text.TextUtils.isEmpty(th.getMessage()) || !th.getMessage().contains(SpecialEventCommerceConstants.EMPTY_LIST)) ? getGenericErrorWithRetryFromThrowable() : getGenericErrorWithoutRetryFromThrowable();
    }

    private c.b getBuilderFromException(j0 j0Var) {
        return getGenericErrorWithRetryFromThrowable();
    }

    private c.b getBuilderFromException(SocketTimeoutException socketTimeoutException) {
        return c.i(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_RETRY_MESSAGE), this.tag, this.fragmentActivity).C(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.COMMON_ERROR_TITLE)).B();
    }

    private c.b getBuilderFromException(ConnectException connectException) {
        return c.i(this.cbCommerceSpecialEventsManager.getErrorString(CBSpecialEventsConstants.NO_INTERNET_ERROR), this.tag, this.fragmentActivity).x(c.EnumC0012c.NETWORK_ERROR).w(c.a.ERROR);
    }
}
