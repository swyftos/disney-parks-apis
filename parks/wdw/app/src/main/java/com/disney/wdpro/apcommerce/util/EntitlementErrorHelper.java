package com.disney.wdpro.apcommerce.util;

import androidx.fragment.app.r;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.support.dialog.Banner;
import java.net.ConnectException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes33.dex */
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

    public Banner.b getBuilderFromException(Throwable th) {
        if (th instanceof i0) {
            return getBuilderFromException((i0) th);
        }
        if (th instanceof ConnectException) {
            return getBuilderFromException((ConnectException) th);
        }
        return th instanceof SocketTimeoutException ? getBuilderFromException((SocketTimeoutException) th) : getGenericErrorFromThrowable();
    }

    public Banner.b getGenericErrorFromThrowable() {
        return Banner.from(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_ERROR_MESSAGE), this.tag, this.fragmentActivity).B().g();
    }

    public Banner.b getBuilderFromException(i0 i0Var) {
        int statusCode = i0Var.getStatusCode();
        if (statusCode == 500) {
            return Banner.from(getCopyWithAssistanceNumber(R.string.ap_guest_selection_server_error), this.tag, this.fragmentActivity).B();
        }
        if (statusCode != 503) {
            return getGenericErrorFromThrowable();
        }
        return Banner.from(getCopyWithAssistanceNumber(R.string.ap_guest_selection_service_unavailable), this.tag, this.fragmentActivity).B();
    }

    public Banner.b getBuilderFromException(SocketTimeoutException socketTimeoutException) {
        return Banner.from(getCopyWithAssistanceNumber(R.string.ap_guest_selection_server_error), this.tag, this.fragmentActivity).B();
    }

    public Banner.b getBuilderFromException(ConnectException connectException) {
        return Banner.from(getCopy(R.string.common_no_internet_connection), this.tag, this.fragmentActivity).x(Banner.c.NETWORK_ERROR).w(Banner.a.ERROR);
    }
}
