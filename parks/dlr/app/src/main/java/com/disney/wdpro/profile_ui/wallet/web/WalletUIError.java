package com.disney.wdpro.profile_ui.wallet.web;

import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIError;", "", "<init>", "(Ljava/lang/String;I)V", "NETWORK_ERROR", "WEBVIEW_ERROR", "AUTH_ERROR", "HIGHTRUST_EXPIRED", ResidencyVerificationResponse.UNKNOWN_ERROR, "CANCEL_SIGNIN", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WalletUIError {
    NETWORK_ERROR,
    WEBVIEW_ERROR,
    AUTH_ERROR,
    HIGHTRUST_EXPIRED,
    UNKNOWN_ERROR,
    CANCEL_SIGNIN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<WalletUIError> getEntries() {
        return $ENTRIES;
    }
}
