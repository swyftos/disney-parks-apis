package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.paymentsui.activities.DpayBarcodeScanner;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import com.disney.wdpro.paymentsui.fragments.AddEditAddressCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCardFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditCreditCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment;
import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment;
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
import com.disney.wdpro.paymentsui.fragments.WalletFragment;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: PaymentsComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Subcomponent
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\fH&¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000eH&¢\u0006\u0004\b\u0005\u0010\u000fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0005\u0010\u0011J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0012H&¢\u0006\u0004\b\u0005\u0010\u0013J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0014H&¢\u0006\u0004\b\u0005\u0010\u0015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0016H&¢\u0006\u0004\b\u0005\u0010\u0017J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0018H&¢\u0006\u0004\b\u0005\u0010\u0019J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001aH&¢\u0006\u0004\b\u0005\u0010\u001bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001cH&¢\u0006\u0004\b\u0005\u0010\u001dJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u001eH&¢\u0006\u0004\b\u0005\u0010\u001fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020 H&¢\u0006\u0004\b\u0005\u0010!J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\"H&¢\u0006\u0004\b\u0005\u0010#J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020$H&¢\u0006\u0004\b\u0005\u0010%J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020&H&¢\u0006\u0004\b\u0005\u0010'J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020(H&¢\u0006\u0004\b\u0005\u0010)J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020*H&¢\u0006\u0004\b\u0005\u0010+J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020,H&¢\u0006\u0004\b\u0005\u0010-J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020.H&¢\u0006\u0004\b\u0005\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/paymentsui/di/PaymentsComponent;", "", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;", "fragment", "", "inject", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment;)V", "Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;", "activity", "(Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;)V", "Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;", "(Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;)V", "Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner;", "(Lcom/disney/wdpro/paymentsui/activities/DpayBarcodeScanner;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCardFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditCreditCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentCheckoutFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentDetailsFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditAddressCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/PaymentOptionsFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/WalletFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment;)V", "Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;", "(Lcom/disney/wdpro/paymentsui/fragments/SaveDvicFragment;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PaymentsComponent {
    void inject(AddCreditCardActivity activity);

    void inject(DpayBarcodeScanner activity);

    void inject(DpayOpenWalletActivity activity);

    void inject(AddEditAddressCompactFragment fragment);

    void inject(AddEditCreditCardFragment fragment);

    void inject(AddEditCreditCompactFragment fragment);

    void inject(AddEditGiftCardCompactFragment fragment);

    void inject(AddEditGiftCardFragment fragment);

    void inject(AddEditRewardsCardFragment fragment);

    void inject(AddEditSVCardCompactFragment fragment);

    void inject(AddEditSVCardFragment fragment);

    void inject(AddressListCompactFragment fragment);

    void inject(PaymentCheckoutFragment fragment);

    void inject(PaymentCompactFragment fragment);

    void inject(PaymentDetailsFragment fragment);

    void inject(PaymentFragment fragment);

    void inject(PaymentOneClickFragment fragment);

    void inject(PaymentOptionsFragment fragment);

    void inject(SaveDvicFragment fragment);

    void inject(StoredValueFragment fragment);

    void inject(WalletFragment fragment);
}
