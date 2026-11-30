package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ApsContractModulePresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ApsContractView implements ReviewAndPurchaseBaseView<ApsContractModulePresenter> {
    private View apsContractView;
    private CheckoutResourceManager checkoutResourceManager;
    private CheckBox electronicSignatureCheckbox;
    private TextView electronicSignatureLinkTextView;
    private TextView electronicSignatureTitleTextView;
    private TextView electronicallySignedText;
    private View generalOpacityLayer;
    private View layoutContractSigned;
    private View layoutInternalContainer;
    private View layoutInternalMonthlyPayment;
    private View monthlyOpacityLayer;
    private TextView monthlyPaymentAgreementTextView;
    private TextView monthlyPaymentAgreementTitleTextView;
    private View monthlyPaymentLayout;
    private ApsContractModulePresenter presenter;
    private TextView reviewAndSignButton;

    private SpannableString getSpannableString(String str, String str2) {
        SpannableString spannableString = new SpannableString(this.electronicSignatureLinkTextView.getText());
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.6
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                ApsContractView.this.presenter.onElectronicDisclosureClicked();
            }
        }, str.indexOf(str2), str.indexOf(str2) + str2.length(), 33);
        return spannableString;
    }

    private void initListeners() {
        this.electronicSignatureCheckbox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                boolean zIsChecked = ApsContractView.this.electronicSignatureCheckbox.isChecked();
                ApsContractView.this.presenter.onElectronicSignatureStatusChange(zIsChecked);
                ApsContractView.this.monthlyOpacityLayer.setVisibility(zIsChecked ? 8 : 0);
                ApsContractView.this.layoutInternalMonthlyPayment.setImportantForAccessibility(zIsChecked ? 2 : 4);
                ApsContractView.this.monthlyPaymentAgreementTextView.setText(zIsChecked ? ApsContractView.this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_UNSIGNED_DESCRIPTION_ACTIVE) : ApsContractView.this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_UNSIGNED_DESCRIPTION_INACTIVE));
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ApsContractView.this.presenter.onReviewAndSignContractButtonClicked();
            }
        };
        this.monthlyOpacityLayer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ApsContractView.this.presenter.onMonthlyOpacityLayerClicked();
            }
        });
        this.reviewAndSignButton.setOnClickListener(onClickListener);
        this.electronicallySignedText.setOnClickListener(onClickListener);
    }

    private void initView() {
        this.monthlyOpacityLayer.setVisibility(0);
        this.electronicSignatureTitleTextView.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_TITLE));
        this.monthlyPaymentAgreementTitleTextView.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_TITLE));
        this.reviewAndSignButton.setText(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_REVIEW_AND_SIGN_AGREEMENT_BUTTON_TITLE));
    }

    public void enableContractMonthlyLayer(boolean z) {
        this.monthlyOpacityLayer.setVisibility(z ? 8 : 0);
        this.monthlyPaymentAgreementTextView.setText(z ? this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_UNSIGNED_DESCRIPTION_ACTIVE) : this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_UNSIGNED_DESCRIPTION_INACTIVE));
    }

    public void enableModule(boolean z) {
        this.layoutInternalContainer.setImportantForAccessibility(z ? 2 : 4);
        this.apsContractView.setFocusableInTouchMode(z);
        this.generalOpacityLayer.setVisibility(z ? 8 : 0);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void hide() {
        this.apsContractView.setVisibility(8);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void inflate(ViewGroup viewGroup) {
        View viewFindViewById = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.commerce_consent_to_use_electronic_signatures, viewGroup, true).findViewById(R.id.ap_contract_module_view);
        this.apsContractView = viewFindViewById;
        this.monthlyOpacityLayer = viewFindViewById.findViewById(R.id.ap_mothly_payment_opacity_layer);
        this.electronicSignatureCheckbox = (CheckBox) this.apsContractView.findViewById(R.id.electronic_signature_check_box);
        this.electronicSignatureTitleTextView = (TextView) this.apsContractView.findViewById(R.id.electronic_signature_consent_title);
        this.electronicSignatureLinkTextView = (TextView) this.apsContractView.findViewById(R.id.electronic_signature_link);
        this.monthlyPaymentLayout = this.apsContractView.findViewById(R.id.layout_monthly_payment_agreement);
        this.monthlyPaymentAgreementTitleTextView = (TextView) this.apsContractView.findViewById(R.id.monthly_payment_agreement_title);
        this.monthlyPaymentAgreementTextView = (TextView) this.apsContractView.findViewById(R.id.monthly_payment_agreement);
        this.reviewAndSignButton = (TextView) this.apsContractView.findViewById(R.id.btn_view_and_sign);
        this.generalOpacityLayer = this.apsContractView.findViewById(R.id.general_opacity_layer);
        this.layoutContractSigned = this.apsContractView.findViewById(R.id.layout_contract_signed);
        this.electronicallySignedText = (TextView) this.apsContractView.findViewById(R.id.ap_commerce_electronically_signed_text);
        this.layoutInternalContainer = this.apsContractView.findViewById(R.id.layout_internal_container);
        this.layoutInternalMonthlyPayment = this.apsContractView.findViewById(R.id.layout_internal_monthly_payment);
        hide();
        initView();
        initListeners();
    }

    public void setElectronicSignatureStatus(boolean z) {
        this.electronicSignatureCheckbox.setChecked(z);
        this.layoutInternalMonthlyPayment.setImportantForAccessibility(z ? 2 : 4);
    }

    public void setElectronicSignedText(String str) {
        Context context = this.apsContractView.getContext();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_SIGNED_ELECTRONICALLY_TITLE), new StyleSpan(1), 33);
        spannableStringBuilder.append((CharSequence) (context.getString(R.string.commerce_non_breaking_space) + str));
        spannableStringBuilder.append(this.checkoutResourceManager.getAnnualPasses(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_SIGNED_VIEW_OR_SAVE), new ClickableSpan() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.4
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
            }
        }, 33);
        this.electronicallySignedText.setText(spannableStringBuilder);
        this.electronicallySignedText.setHighlightColor(0);
        this.electronicallySignedText.setMovementMethod(LinkMovementMethod.getInstance());
        this.electronicallySignedText.setContentDescription(com.google.common.base.l.k(context.getString(R.string.commerce_comma)).g(spannableStringBuilder, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.BUTTON_ACCESSIBILITY), new Object[0]));
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void show() {
        this.apsContractView.setVisibility(0);
    }

    public void showContractSignedLayout(boolean z) {
        this.reviewAndSignButton.setVisibility(z ? 8 : 0);
        this.layoutContractSigned.setVisibility(z ? 0 : 8);
    }

    public void updateElectronicSignatureLinkText(String str) {
        String checkoutDefault = this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_LINK_RANGE);
        this.electronicSignatureLinkTextView.setText(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_PRELINK) + this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_LINK_RANGE) + this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ELECTRONIC_CONSENT_DESCRIPTION));
        this.monthlyPaymentAgreementTextView.setText(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.MONTHLY_AGREEMENT_UNSIGNED_DESCRIPTION_INACTIVE));
        this.electronicSignatureLinkTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.modules.ApsContractView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ApsContractView.this.electronicSignatureCheckbox.performClick();
            }
        });
        SpannableString spannableString = getSpannableString(this.electronicSignatureLinkTextView.getText().toString(), checkoutDefault);
        this.electronicSignatureLinkTextView.setText(spannableString);
        this.electronicSignatureLinkTextView.setHighlightColor(0);
        this.electronicSignatureLinkTextView.setMovementMethod(LinkMovementMethod.getInstance());
        com.disney.wdpro.support.util.b.g(this.electronicSignatureLinkTextView, spannableString.toString());
        this.electronicSignatureCheckbox.setContentDescription(checkoutDefault);
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ReviewAndPurchaseBaseView
    public void init(ApsContractModulePresenter apsContractModulePresenter, CheckoutResourceManager checkoutResourceManager) {
        this.presenter = apsContractModulePresenter;
        this.checkoutResourceManager = checkoutResourceManager;
    }
}
