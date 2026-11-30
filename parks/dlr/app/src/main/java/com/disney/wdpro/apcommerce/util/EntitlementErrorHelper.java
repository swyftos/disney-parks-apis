package com.disney.wdpro.apcommerce.util;

import androidx.fragment.app.r;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.support.dialog.c;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class EntitlementErrorHelper {
    private String assistancePhoneNumber;
    private r fragmentActivity;
    private PassesResourceManager passesResourceManager;
    private String tag;

    public EntitlementErrorHelper(String str, String str2, r rVar, PassesResourceManager passesResourceManager) {
        this.assistancePhoneNumber = str;
        this.tag = str2;
        this.fragmentActivity = rVar;
        this.passesResourceManager = passesResourceManager;
    }

    private String getCopy(int i) {
        return this.fragmentActivity.getString(i);
    }

    private String getCopyWithAssistanceNumber(int i) {
        return String.format(this.fragmentActivity.getString(i), this.assistancePhoneNumber);
    }

    public c.b getBuilderFromException(Throwable th) {
        if (th instanceof j0) {
            return getBuilderFromException((j0) th);
        }
        if (th instanceof ConnectException) {
            return getBuilderFromException((ConnectException) th);
        }
        return th instanceof SocketTimeoutException ? getBuilderFromException((SocketTimeoutException) th) : getGenericErrorFromThrowable();
    }

    public c.b getGenericErrorFromThrowable() {
        return c.i(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_ERROR_MESSAGE), this.tag, this.fragmentActivity).B().g();
    }

    public c.b getBuilderFromException(j0 j0Var) {
        int statusCode = j0Var.getStatusCode();
        if (statusCode == 500) {
            return c.i(getCopyWithAssistanceNumber(R.string.ap_guest_selection_server_error), this.tag, this.fragmentActivity).B();
        }
        if (statusCode != 503) {
            return getGenericErrorFromThrowable();
        }
        return c.i(getCopyWithAssistanceNumber(R.string.ap_guest_selection_service_unavailable), this.tag, this.fragmentActivity).B();
    }

    public c.b getBuilderFromException(SocketTimeoutException socketTimeoutException) {
        return c.i(getCopyWithAssistanceNumber(R.string.ap_guest_selection_server_error), this.tag, this.fragmentActivity).B();
    }

    public c.b getBuilderFromException(ConnectException connectException) {
        return c.i(getCopy(R.string.common_no_internet_connection), this.tag, this.fragmentActivity).x(c.c.NETWORK_ERROR).w(c.a.ERROR);
    }
}
