package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import com.disney.wdpro.paymentsui.activities.WalletMergeActivity;
import com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCheckoutFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentCompactFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentDetailsFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOneClickFragment;
import com.disney.wdpro.paymentsui.fragments.PaymentOptionsFragment;
import com.disney.wdpro.paymentsui.fragments.SaveDvicFragment;
import com.disney.wdpro.paymentsui.fragments.StoredValueFragment;
import com.disney.wdpro.paymentsui.fragments.WalletConsentFragment;
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'J\b\u0010\"\u001a\u00020#H'J\b\u0010$\u001a\u00020%H'J\b\u0010&\u001a\u00020'H'J\b\u0010(\u001a\u00020)H'J\b\u0010*\u001a\u00020+H'J\b\u0010,\u001a\u00020-H'J\b\u0010.\u001a\u00020/H'J\b\u00100\u001a\u000201H'J\b\u00102\u001a\u000203H'J\b\u00104\u001a\u000205H'¨\u00066"}, d2 = {"Lcom/disney/wdpro/paymentsui/di/PaymentAbstractUiModule;", "", "<init>", "()V", "contributesPaymentFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "contributesDpayOpenWalletActivity", "Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;", "contributesAddCreditCardActivity", "Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;", "contributesAddStoredValueActivity", "Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity;", "contributesWalletMergeActivity", "Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity;", "contributesDpayBarcodeScanner", "Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner;", "contributesAddEditCreditCardFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "contributesAddEditCreditCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "contributesAddEditGiftCardFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "contributesAddEditRewardsCardFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "contributesAddEditSVCardFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "contributesPaymentCheckoutFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "contributesPaymentCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "contributesPaymentOneClickFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "contributesPaymentDetailsFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment;", "contributesStoredValueFragment", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "contributesAddEditAddressCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "contributesPaymentOptionsFragment", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "contributesAddressListCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "contributesWalletFragment", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "contributesAddEditSVCardCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "contributesAddEditGiftCardCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment;", "contributesAddEditRewardsCardCompactFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardCompactFragment;", "contributesSaveDvicFragment", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "contributesWalletConsentFragment", "Lcom/disney/wdpro/paymentsui/fragments/WalletConsentFragment;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PaymentAbstractUiModule {
    @NotNull
    public abstract AddCreditCardActivity contributesAddCreditCardActivity();

    @NotNull
    public abstract AddEditAddressCompactFragment contributesAddEditAddressCompactFragment();

    @NotNull
    public abstract AddEditCreditCardFragment contributesAddEditCreditCardFragment();

    @NotNull
    public abstract AddEditCreditCompactFragment contributesAddEditCreditCompactFragment();

    @NotNull
    public abstract AddEditGiftCardCompactFragment contributesAddEditGiftCardCompactFragment();

    @NotNull
    public abstract AddEditGiftCardFragment contributesAddEditGiftCardFragment();

    @NotNull
    public abstract AddEditRewardsCardCompactFragment contributesAddEditRewardsCardCompactFragment();

    @NotNull
    public abstract AddEditRewardsCardFragment contributesAddEditRewardsCardFragment();

    @NotNull
    public abstract AddEditSVCardCompactFragment contributesAddEditSVCardCompactFragment();

    @NotNull
    public abstract AddEditSVCardFragment contributesAddEditSVCardFragment();

    @NotNull
    public abstract AddStoredValueActivity contributesAddStoredValueActivity();

    @NotNull
    public abstract AddressListCompactFragment contributesAddressListCompactFragment();

    @NotNull
    public abstract DpayBarcodeScanner contributesDpayBarcodeScanner();

    @NotNull
    public abstract DpayOpenWalletActivity contributesDpayOpenWalletActivity();

    @NotNull
    public abstract PaymentCheckoutFragment contributesPaymentCheckoutFragment();

    @NotNull
    public abstract PaymentCompactFragment contributesPaymentCompactFragment();

    @NotNull
    public abstract PaymentDetailsFragment contributesPaymentDetailsFragment();

    @NotNull
    public abstract PaymentFragment contributesPaymentFragment();

    @NotNull
    public abstract PaymentOneClickFragment contributesPaymentOneClickFragment();

    @NotNull
    public abstract PaymentOptionsFragment contributesPaymentOptionsFragment();

    @NotNull
    public abstract SaveDvicFragment contributesSaveDvicFragment();

    @NotNull
    public abstract StoredValueFragment contributesStoredValueFragment();

    @NotNull
    public abstract WalletConsentFragment contributesWalletConsentFragment();

    @NotNull
    public abstract WalletFragment contributesWalletFragment();

    @NotNull
    public abstract WalletMergeActivity contributesWalletMergeActivity();
}
