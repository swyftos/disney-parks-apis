package com.disney.wdpro.paymentsui.di;

import androidx.lifecycle.u1;
import com.disney.wdpro.paymentsui.activities.WalletMergeActivity;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.manager.PaymentsManager;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\b\u0010\fJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\b\u0010\u000fJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\b\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/di/PaymentsComponent;", "", "Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "getPaymentsManager", "()Lcom/disney/wdpro/paymentsui/manager/PaymentsManager;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "", "inject", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_CHECKOUT, "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$Checkout;)V", "Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity;", "walletMergeActivity", "(Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentsComponent {
    @NotNull
    PaymentsManager getPaymentsManager();

    void inject(@NotNull u1.c viewModelFactory);

    void inject(@NotNull WalletMergeActivity walletMergeActivity);

    void inject(@NotNull PaymentFragment.Checkout checkout);

    void inject(@NotNull PaymentViewModel viewModel);
}
