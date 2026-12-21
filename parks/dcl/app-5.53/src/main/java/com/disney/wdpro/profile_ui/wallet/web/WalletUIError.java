package com.disney.wdpro.profile_ui.wallet.web;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.OneIDError;
import kotlin.Metadata;

/* JADX INFO: compiled from: WalletUIWebManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIError;", "", "(Ljava/lang/String;I)V", "NETWORK_ERROR", "WEBVIEW_ERROR", "AUTH_ERROR", "HIGHTRUST_EXPIRED", OneIDError.UNKNOWN, "CANCEL_SIGNIN", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum WalletUIError {
    NETWORK_ERROR,
    WEBVIEW_ERROR,
    AUTH_ERROR,
    HIGHTRUST_EXPIRED,
    UNKNOWN_ERROR,
    CANCEL_SIGNIN
}
