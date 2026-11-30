package com.disney.wdpro.profile_ui.wallet;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/WalletUIEvents;", "", "<init>", "()V", WalletUIEvents.ACCOUNT_DELETE_PAYMENT, "", WalletUIEvents.ACCOUNT_EDIT_PAYMENT, WalletUIEvents.ACCOUNT_MAKE_DEFAULT_PAYMENT, WalletUIEvents.ACCOUNT_ADD_PAYMENT, WalletUIEvents.ACCOUNT_SAVE_EDITED_PAYMENT, WalletUIEvents.ACCOUNT_SAVE_NEW_PAYMENT_TYPE, "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalletUIEvents {

    @NotNull
    public static final String ACCOUNT_ADD_PAYMENT = "ACCOUNT_ADD_PAYMENT";

    @NotNull
    public static final String ACCOUNT_DELETE_PAYMENT = "ACCOUNT_DELETE_PAYMENT";

    @NotNull
    public static final String ACCOUNT_EDIT_PAYMENT = "ACCOUNT_EDIT_PAYMENT";

    @NotNull
    public static final String ACCOUNT_MAKE_DEFAULT_PAYMENT = "ACCOUNT_MAKE_DEFAULT_PAYMENT";

    @NotNull
    public static final String ACCOUNT_SAVE_EDITED_PAYMENT = "ACCOUNT_SAVE_EDITED_PAYMENT";

    @NotNull
    public static final String ACCOUNT_SAVE_NEW_PAYMENT_TYPE = "ACCOUNT_SAVE_NEW_PAYMENT_TYPE";

    @NotNull
    public static final WalletUIEvents INSTANCE = new WalletUIEvents();

    private WalletUIEvents() {
    }
}
