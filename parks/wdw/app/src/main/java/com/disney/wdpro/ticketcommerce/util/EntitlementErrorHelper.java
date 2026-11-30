package com.disney.wdpro.ticketcommerce.util;

import androidx.fragment.app.r;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.ticketcommerce.R;
import java.net.ConnectException;

/* JADX INFO: loaded from: classes28.dex */
public class EntitlementErrorHelper {
    public static final String MISSING_CHECKOUT_BODY_ERROR_MESSAGE = "Error creating ticket order!";
    private String assistancePhoneNumber;
    private r fragmentActivity;
    private String tag;

    public EntitlementErrorHelper(String str, String str2, r rVar) {
        this.assistancePhoneNumber = str;
        this.tag = str2;
        this.fragmentActivity = rVar;
    }

    private Banner.b getBuilderFromExceptionConnection() {
        return Banner.from(getCopy(R.string.common_no_internet_connection), this.tag, this.fragmentActivity).x(Banner.c.NETWORK_ERROR).w(Banner.a.ERROR);
    }

    private String getCopy(int i) {
        return this.fragmentActivity.getString(i);
    }

    private String getCopyWithAssistanceNumber(int i) {
        return String.format(this.fragmentActivity.getString(i), this.assistancePhoneNumber);
    }

    private Banner.b getGenericErrorFromThrowable() {
        return Banner.from(getCopyWithAssistanceNumber(R.string.ticket_sales_server_error), this.tag, this.fragmentActivity).B().g();
    }

    private static boolean isOrCausedByConnectException(Throwable th) {
        while (th != null) {
            if (th instanceof ConnectException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public Banner.b getBuilderForThrowableWithMessage(Throwable th, String str) {
        if (str == null || str.isEmpty()) {
            return getBuilderFromException(th);
        }
        return isOrCausedByConnectException(th) ? Banner.from(str, this.tag, this.fragmentActivity).x(Banner.c.NETWORK_ERROR).w(Banner.a.ERROR) : Banner.from(str, this.tag, this.fragmentActivity).B().g();
    }

    public Banner.b getBuilderFromException(Throwable th) {
        if (th instanceof i0) {
            return getBuilderFromException();
        }
        return th instanceof ConnectException ? getBuilderFromExceptionConnection() : getGenericErrorFromThrowable();
    }

    public Banner.b getBuilderWithCustomMessage(String str) {
        return Banner.from(str, this.tag, this.fragmentActivity).g();
    }

    private Banner.b getBuilderFromException() {
        return getGenericErrorFromThrowable();
    }
}
