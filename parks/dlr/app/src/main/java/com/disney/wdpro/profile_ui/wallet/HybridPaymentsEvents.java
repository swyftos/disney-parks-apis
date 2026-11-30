package com.disney.wdpro.profile_ui.wallet;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/HybridPaymentsEvents;", "", "<init>", "()V", "ACCOUNT_PAYMENT_REMOVE", "", "ACCOUNT_PAYMENT_EDIT", "ACCOUNT_PAYMENT_EDIT_PAYMENT_CANCEL", "ACCOUNT_PAYMENT_MAKE_DEFAULT", "ACCOUNT_PAYMENT_ADD", "ACCOUNT_PAYMENT_EDIT_CONFIRM", "ACCOUNT_PAYMENT_ADD_CONFIRM", "ACCOUNT_PAYMENT_ADD_CANCEL", "ACCOUNT_PAYMENT_ERROR", "ACCOUNT_PAYMENT_DONE", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HybridPaymentsEvents {

    @NotNull
    public static final String ACCOUNT_PAYMENT_ADD = "Account_Payment_Add";

    @NotNull
    public static final String ACCOUNT_PAYMENT_ADD_CANCEL = "Account_Payment_AddPaymentCancel";

    @NotNull
    public static final String ACCOUNT_PAYMENT_ADD_CONFIRM = "Account_Payment_AddPaymentConfirm";

    @NotNull
    public static final String ACCOUNT_PAYMENT_DONE = "Account_Payment_Done";

    @NotNull
    public static final String ACCOUNT_PAYMENT_EDIT = "Account_Payment_Edit";

    @NotNull
    public static final String ACCOUNT_PAYMENT_EDIT_CONFIRM = "Account_Payment_EditPaymentConfirm";

    @NotNull
    public static final String ACCOUNT_PAYMENT_EDIT_PAYMENT_CANCEL = "Account_Payment_EditPaymentCancel";

    @NotNull
    public static final String ACCOUNT_PAYMENT_ERROR = "Account_Payment_Error";

    @NotNull
    public static final String ACCOUNT_PAYMENT_MAKE_DEFAULT = "Account_Payment_MakeDefault";

    @NotNull
    public static final String ACCOUNT_PAYMENT_REMOVE = "Account_Payment_Remove";

    @NotNull
    public static final HybridPaymentsEvents INSTANCE = new HybridPaymentsEvents();

    private HybridPaymentsEvents() {
    }
}
