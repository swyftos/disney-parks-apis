package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.TicketOrder;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutComponent;
import com.disney.wdpro.ap_commerce_checkout.di.APCommerceCheckoutProvider;
import com.disney.wdpro.ap_commerce_checkout.errors.BookingApiErrorMessageProviderAPRenewal;
import com.disney.wdpro.ap_commerce_checkout.ui.APTicketBrickUiHelper;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketSalesCheckoutManager;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.FocusAwareListeners;
import com.disney.wdpro.base_sales_ui_lib.ui.NonUnderlinedClickableSpan;
import com.disney.wdpro.base_sales_ui_lib.utils.DisplayPriceFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.SafeLinkMovementMethod;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.utils.URLSpanNoUnderline;
import com.disney.wdpro.base_sales_ui_lib.views.NorgieView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderFormBuilder;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyDescription;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.assemblerapi.model.PolicyImpl;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseOrderSummaryManagersFragment;
import com.google.common.base.l;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APBaseOrderSummaryFragment extends BaseOrderSummaryManagersFragment implements ViewAndSignAgreementFragment.OnAgreementSignedCallback, APTicketBrickUiHelper.TicketOrderProvider {
    private static final String ANALYTICS_PRODUCT_STRING = "ANALYTICS_PRODUCT_STRING";
    private static final String FAKE_TERMS_AND_CONDITIONS_ID = "fake-terms-and-conditions-id";
    private static final String PAYMENT_PLAN = "AP_ORDER_SUMMARY_PAYMENT_PLAN";
    private static final String TICKET_ITEMS = "AP_ORDER_SUMMARY_TICKET_ITEMS";
    protected APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions actionListener;
    private ImageView agreementSignedCheckMark;
    private TextView agreementSignedTextView;
    protected String analyticsProductString;
    protected APCommerceCheckoutManager apCommerceCheckoutManager;
    private BookingApiErrorMessageInterface bookingApiErrorMessageProvider;
    protected View consentOpacityLayer;
    private TextView monthlyPaymentAgreement;
    private ViewGroup monthlyPaymentAgreementGroup;
    protected View monthlyPaymentOpacityLayer;
    protected ApPassHolderDemographicDataManager passHolderDemographicDataManager;
    protected ViewGroup passholderDetailsViewGroup;
    protected TextView passholderErrorMessage;
    protected boolean paymentPlan;
    protected ViewGroup signatureConsentGroup;
    protected HashMap<String, PersonName> ticketItemEntitlementIdToNameMap;
    protected ArrayList<TicketItem> ticketItems;
    private TextView viewAndSignButton;
    protected final View.OnClickListener opacityLayerClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.d
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.lambda$new$0(view);
        }
    };
    protected View.OnClickListener detailsClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.6
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.e(view instanceof NorgieView, "details click listener can only be applied to Norgie View");
            NorgieView norgieView = (NorgieView) view;
            if (!norgieView.isDetailsOpen()) {
                norgieView.setImportantForAccessibility(2);
                norgieView.setFocusable(false);
                norgieView.setTitle(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_passholder_norgie_title));
                norgieView.setTitleContentDescription(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_passholder_norgie_title));
                norgieView.setContentDescription(APBaseOrderSummaryFragment.this.getString(R.string.ticekt_sales_review_and_purchase_view_details_accessibility));
                return;
            }
            norgieView.setImportantForAccessibility(1);
            norgieView.setFocusable(true);
            norgieView.setTitle(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_passholder_norgie_title_open_state));
            norgieView.setTitleContentDescription(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_passholder_norgie_title_open_state));
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(APBaseOrderSummaryFragment.this.getContext());
            dVar.f(norgieView.getTitle().toString());
            dVar.m(norgieView.getDetails1().toString());
            dVar.m(norgieView.getDetails2().toString());
            norgieView.setContentDescription(dVar.toString().substring(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_passholder_norgie_title_open_state).length() + 1, dVar.toString().length()));
            APBaseOrderSummaryFragment.this.trackNorgieAnalyticsAction();
        }
    };

    protected static class ApBaseOrderSummaryArgumentBuilder extends BaseOrderSummaryFragment.ArgumentBuilder<ApBaseOrderSummaryArgumentBuilder> {
        private String analyticsProductString;
        private boolean paymentPlan;
        private ArrayList<TicketItem> ticketItems;

        protected ApBaseOrderSummaryArgumentBuilder() {
        }

        public static ApBaseOrderSummaryArgumentBuilder createNewInstance() {
            return new ApBaseOrderSummaryArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundleBuild = super.build();
            bundleBuild.putBoolean(APBaseOrderSummaryFragment.PAYMENT_PLAN, this.paymentPlan);
            bundleBuild.putSerializable(APBaseOrderSummaryFragment.TICKET_ITEMS, this.ticketItems);
            bundleBuild.putString(APBaseOrderSummaryFragment.ANALYTICS_PRODUCT_STRING, this.analyticsProductString);
            return bundleBuild;
        }

        public ApBaseOrderSummaryArgumentBuilder withAnalyticsProductString(String str) {
            this.analyticsProductString = str;
            return this;
        }

        public ApBaseOrderSummaryArgumentBuilder withPaymentPlan(boolean z) {
            this.paymentPlan = z;
            return this;
        }

        public ApBaseOrderSummaryArgumentBuilder withTicketItems(ArrayList<TicketItem> arrayList) {
            this.ticketItems = arrayList;
            return this;
        }
    }

    protected final class PriceInfoHelper {
        private String cdPauseDelimiter;
        private StringBuilder contentDescription = new StringBuilder();
        private LayoutInflater inflater;
        private LinearLayout priceInfo;

        public PriceInfoHelper(LinearLayout linearLayout, LayoutInflater layoutInflater, String str) {
            this.priceInfo = linearLayout;
            this.inflater = layoutInflater;
            this.cdPauseDelimiter = str;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private View createPriceView(CharSequence charSequence, CharSequence charSequence2) {
            ViewGroup viewGroup = (ViewGroup) this.inflater.inflate(R.layout.ap_price_item_layout, (ViewGroup) this.priceInfo, false);
            TextView textView = (TextView) viewGroup.findViewById(R.id.ap_price_text);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.ap_price_value);
            textView.setText(charSequence);
            if (charSequence.equals(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_ticket_value_label))) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(APBaseOrderSummaryFragment.this.getString(R.string.ticket_sales_cd_hyphen));
                spannableStringBuilder.append(charSequence2);
                textView2.setText(spannableStringBuilder);
            } else {
                textView2.setText(charSequence2);
            }
            StringBuilder sb = this.contentDescription;
            sb.append(this.cdPauseDelimiter);
            sb.append(charSequence);
            sb.append(this.cdPauseDelimiter);
            if (charSequence.equals(APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_ticket_value_label))) {
                charSequence2 = APBaseOrderSummaryFragment.this.getString(R.string.ap_commerce_subtract_word) + ((Object) charSequence2);
            }
            sb.append(charSequence2);
            return viewGroup;
        }

        private View createTotalView(CharSequence charSequence, CharSequence charSequence2) {
            ViewGroup viewGroup = (ViewGroup) this.inflater.inflate(R.layout.ap_commerce_total_price_item_layout, (ViewGroup) this.priceInfo, false);
            TextView textView = (TextView) viewGroup.findViewById(R.id.ap_total_price_text);
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.ap_total_price_value);
            textView.setText(charSequence);
            textView2.setText(charSequence2);
            StringBuilder sb = this.contentDescription;
            sb.append(this.cdPauseDelimiter);
            sb.append(charSequence);
            sb.append(this.cdPauseDelimiter);
            sb.append(charSequence2);
            return viewGroup;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void addPriceItemIfExist(int i, Price price) {
            if (price != null) {
                this.priceInfo.addView(createPriceView(APBaseOrderSummaryFragment.this.getString(i), DisplayPriceFormatter.formatDisplayPrice(price)));
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void addPriceSummaryFooter(boolean z, Price price) {
            if (price == null) {
                return;
            }
            String name = price.getCurrency().getName();
            ViewGroup viewGroup = (ViewGroup) this.inflater.inflate(R.layout.ap_commerce_price_summary_footer, (ViewGroup) this.priceInfo, false);
            TextView textView = (TextView) viewGroup.findViewById(R.id.text_prices_are_in_currency);
            textView.setText(APBaseOrderSummaryFragment.this.getString(R.string.ticket_sales_prices_are_in_currency, name));
            TextView textView2 = (TextView) viewGroup.findViewById(R.id.ap_first_payment_notice);
            textView2.setVisibility(z ? 0 : 8);
            this.priceInfo.addView(viewGroup);
            if (textView2.getVisibility() == 0) {
                this.contentDescription.append(this.cdPauseDelimiter);
                this.contentDescription.append(textView2.getText());
            }
            StringBuilder sb = this.contentDescription;
            sb.append(this.cdPauseDelimiter);
            sb.append(textView.getText());
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void addTotalPriceItemIfExist(int i, Price price) {
            if (price != null) {
                this.priceInfo.addView(createTotalView(APBaseOrderSummaryFragment.this.getString(i), DisplayPriceFormatter.formatDisplayPrice(price)));
            }
        }

        public StringBuilder getContentDescription() {
            return this.contentDescription;
        }
    }

    private void createEntitlementIdToNameMap() {
        this.ticketItemEntitlementIdToNameMap = q1.t();
        for (TicketItem ticketItem : this.ticketItems) {
            this.ticketItemEntitlementIdToNameMap.put(ticketItem.getEntitlementId(), (PersonName) ticketItem.getGuestName().h());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public v0<Policy> getFlexTermsAndConditionsPolicies() {
        v0.a aVarM = v0.m();
        String flexPassTermsAndCondition = this.apCommerceCheckoutManager.getFlexPassTermsAndCondition(getTicketOrderForm().getFormId());
        LinkedHashMap linkedHashMapX = q1.x();
        linkedHashMapX.put(FAKE_TERMS_AND_CONDITIONS_ID, new PolicyDescription(FAKE_TERMS_AND_CONDITIONS_ID, FAKE_TERMS_AND_CONDITIONS_ID, (String) null, flexPassTermsAndCondition != null ? flexPassTermsAndCondition.toString() : "", "WDPRO Mobile"));
        aVarM.i(new PolicyImpl(PolicyGroup.GUEST_POLICY, PolicyGroup.PolicySubGroup.MOBILE_RESTRICTION, linkedHashMapX));
        return aVarM.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void inflateAndSetElectronicallySignedText() {
        this.agreementSignedTextView = (TextView) this.monthlyPaymentAgreementGroup.findViewById(R.id.ap_commerce_electronically_signed_text);
        this.agreementSignedCheckMark = (ImageView) this.monthlyPaymentAgreementGroup.findViewById(R.id.ap_checkmark_takeover_view);
        this.agreementSignedTextView.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.4
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TicketOrderForm ticketOrderForm = APBaseOrderSummaryFragment.this.getTicketOrderForm();
                ?? r1 = APBaseOrderSummaryFragment.this;
                r1.actionListener.showMonthlyPaymentAgreement(r1, ticketOrderForm);
            }
        }));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(getString(R.string.ap_commerce_electronically_signed_text_brackets), new StyleSpan(1), 33);
        spannableStringBuilder.append((CharSequence) (getString(R.string.ticket_sales_non_breaking_space) + (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId()) ? getString(R.string.ap_commerce_electronically_signed_text_wdw) : getString(R.string.ap_commerce_electronically_signed_text_dlr))));
        spannableStringBuilder.append(getString(R.string.ap_commerce_electronically_signed_link), FocusAwareListeners.newClickableSpan(new NonUnderlinedClickableSpan() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.5
            public void onClick(View view) {
            }
        }), 33);
        this.agreementSignedTextView.setText(spannableStringBuilder);
        this.agreementSignedTextView.setHighlightColor(0);
        this.agreementSignedTextView.setMovementMethod(SafeLinkMovementMethod.getInstance());
        this.agreementSignedTextView.setContentDescription(l.k(getString(R.string.ticket_sales_comma)).g(spannableStringBuilder, getString(R.string.ap_commerce_cd_pronounce_button), new Object[0]));
    }

    private void inflateMonthlyPaymentAgreementSection(View view, LayoutInflater layoutInflater) {
        if (this.paymentPlan) {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.monthly_payment_agreement_container);
            frameLayout.removeAllViews();
            frameLayout.setVisibility(0);
            ViewGroup viewGroup = (ViewGroup) layoutInflater.inflate(R.layout.ap_commerce_monthly_payment_agreement, (ViewGroup) frameLayout, true);
            this.monthlyPaymentAgreementGroup = viewGroup;
            this.monthlyPaymentAgreement = (TextView) viewGroup.findViewById(R.id.monthly_payment_agreement);
            TextView textView = (TextView) this.monthlyPaymentAgreementGroup.findViewById(R.id.btn_view_and_sign);
            this.viewAndSignButton = textView;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$inflateMonthlyPaymentAgreementSection$3(view2);
                }
            });
            View viewFindViewById = this.monthlyPaymentAgreementGroup.findViewById(R.id.ap_mothly_payment_opacity_layer);
            this.monthlyPaymentOpacityLayer = viewFindViewById;
            viewFindViewById.setOnClickListener(this.opacityLayerClickListener);
            inflateAndSetElectronicallySignedText();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$createTicketBrickUiHelper$4(TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper, View view) {
        Map defaultContext = ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ticketSalesAnalyticsHelper.trackAction("ImportantDetails", defaultContext);
        this.actionListener.showLegalCopyScreen(StringLegalCopyConfig.builder().title(getString(R.string.ap_commerce_important_details)).legalStringCopy(((BaseOrderSummaryFragment) this).selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS).toString()).ticketOrderForm(getTicketOrderForm()).hideScreenHeader().build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$inflateMonthlyPaymentAgreementSection$3(View view) {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        Set setValidateForContractGeneration = ticketOrderForm.validateForContractGeneration(((BaseOrderSummaryFragment) this).supportedPaymentTypeMap.keySet());
        if (!setValidateForContractGeneration.isEmpty()) {
            displayValidationError(((BaseOrderSummaryFragment) this).validationErrorHolder.getValidationError(setValidateForContractGeneration));
            return;
        }
        applySelectedCardToOrder();
        Phone billingPhone = getBillingPhone();
        if (billingPhone != null) {
            ticketOrderForm.setPaymentBillingPhone(billingPhone);
        }
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction("ViewAgreement", defaultContext);
        this.actionListener.showMonthlyPaymentAgreement(this, ticketOrderForm);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        getAndShowTopError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$populateSignatureConsent$1(View view) {
        getTicketOrderForm().acceptElectronicSignatureConsent(((CheckBox) view).isChecked());
        setUiState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$populateSignatureConsent$2(View view) {
        String string;
        String string2;
        if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
            string = getString(R.string.ap_commerce_electronic_signature_consent_wdw);
            string2 = getString(R.string.ap_commerce_electronic_signature_consent_title_wdw);
        } else if (WebStoreId.isDLR(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
            string = getString(R.string.ap_commerce_electronic_signature_consent_dlr);
            string2 = getString(R.string.ap_commerce_electronic_signature_consent_title_dlr);
        } else {
            ((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId();
            string = "";
            string2 = "";
        }
        this.actionListener.showLegalCopyScreen(StringLegalCopyConfig.builder().title(string2).legalStringCopy(string).ticketOrderForm(getTicketOrderForm()).enableSaveAndShare().build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void populateSignatureConsent(View view, LayoutInflater layoutInflater) {
        if (this.paymentPlan) {
            FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.electronic_signature_consent_container);
            frameLayout.setVisibility(0);
            this.signatureConsentGroup = (ViewGroup) layoutInflater.inflate(R.layout.ap_commerce_consent_to_use_electronic_signatures, (ViewGroup) frameLayout, true);
            CheckBox checkBox = (CheckBox) frameLayout.findViewById(R.id.electronic_signature_check_box);
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$populateSignatureConsent$1(view2);
                }
            });
            TextView textView = (TextView) this.signatureConsentGroup.findViewById(R.id.electronic_signature_link);
            String string = getString(R.string.ap_commerce_electronic_signature_consent_text_link);
            textView.setText(getString(R.string.ap_commerce_electronic_signature_consent_text, string));
            textView.setOnClickListener(FocusAwareListeners.newViewClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$populateSignatureConsent$2(view2);
                }
            }));
            String string2 = textView.getText().toString();
            SpannableString spannableString = new SpannableString(textView.getText());
            spannableString.setSpan(FocusAwareListeners.newClickableSpan(new NonUnderlinedClickableSpan() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.1
                public void onClick(View view2) {
                }
            }), string2.indexOf(string), string2.indexOf(string) + string.length(), 33);
            textView.setText(spannableString);
            textView.setHighlightColor(0);
            textView.setMovementMethod(SafeLinkMovementMethod.getInstance());
            com.disney.wdpro.support.util.b.g(textView, spannableString.toString());
            checkBox.setContentDescription(string);
            View viewFindViewById = this.signatureConsentGroup.findViewById(R.id.ap_commerce_consent_to_use_electronic_signatures_opacity_layer);
            this.consentOpacityLayer = viewFindViewById;
            viewFindViewById.setOnClickListener(this.opacityLayerClickListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean updateMonthlyAgreementUiState(boolean z) {
        if (!this.paymentPlan) {
            return z;
        }
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        if (ticketOrderForm == null || !ticketOrderForm.isMonthlyContractSigned()) {
            this.viewAndSignButton.setVisibility(0);
            this.agreementSignedTextView.setVisibility(8);
            this.agreementSignedCheckMark.setVisibility(8);
        } else {
            this.viewAndSignButton.setVisibility(8);
            this.agreementSignedTextView.setVisibility(0);
            this.agreementSignedCheckMark.setVisibility(0);
        }
        boolean z2 = z && ticketOrderForm != null && ticketOrderForm.isElectronicSignatureConsentAccepted();
        if (z2) {
            this.monthlyPaymentAgreement.setText(getString(R.string.ap_commerce_monthly_payment_agreement_text_active));
            this.viewAndSignButton.setContentDescription(getString(R.string.ap_commerce_cd_review_and_sign_agreement_button_dimmed_accessibility));
            this.viewAndSignButton.setEnabled(true);
            this.monthlyPaymentOpacityLayer.setVisibility(8);
            return z2;
        }
        this.monthlyPaymentAgreement.setText(getString(R.string.ap_commerce_monthly_payment_agreement_text_inactive));
        StringBuilder sb = new StringBuilder();
        sb.append(getString(R.string.ap_commerce_cd_review_and_sign_agreement_button_dimmed_accessibility));
        sb.append(getString(R.string.ticket_sales_non_breaking_space));
        sb.append(getString(R.string.ap_commerce_monthly_payment_agreement_text_inactive));
        this.viewAndSignButton.setContentDescription(sb);
        this.viewAndSignButton.setEnabled(false);
        this.monthlyPaymentOpacityLayer.setVisibility(0);
        return z2;
    }

    private boolean updateSignatureConsentOpacity(boolean z) {
        boolean z2 = z && isCVVlengthGood();
        View view = this.consentOpacityLayer;
        if (view != null) {
            view.setVisibility(z2 ? 8 : 0);
        }
        return z2;
    }

    private boolean updateTotalSectionOpaque(boolean z) {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        if (this.paymentPlan) {
            z = z && ticketOrderForm != null && ticketOrderForm.isElectronicSignatureConsentAccepted() && ticketOrderForm.isMonthlyContractSigned();
        }
        View view = ((BaseOrderSummaryFragment) this).priceOpacityLayer;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
        return z;
    }

    protected TicketOrderForm buildOrder(TicketSalesCheckoutManager ticketSalesCheckoutManager, SelectedTicketProducts selectedTicketProducts) {
        TicketOrderFormBuilder ticketOrderFormBuilderNewTicketOrderFormBuilder = ticketSalesCheckoutManager.newTicketOrderFormBuilder(getWebStoreId(), ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType());
        if (selectedTicketProducts == null || ((SalesBaseFragment) this).purchaseFlowType != PurchaseFlowType.PURCHASE_ANNUAL_PASS_RENEWAL) {
            ticketSalesCheckoutManager.populateOrderBuilder(ticketOrderFormBuilderNewTicketOrderFormBuilder, selectedTicketProducts, ((f) this).authenticationManager.getUserSwid());
        } else {
            ticketOrderFormBuilderNewTicketOrderFormBuilder.addTickets(this.ticketItems).setSessionId(selectedTicketProducts.getSessionId()).setPurchaserSwid(((f) this).authenticationManager.getUserSwid()).setDestinationId(selectedTicketProducts.getDestinationId()).setPaymentPlan(this.paymentPlan).setSellableOnDate(((BaseOrderSummaryFragment) this).sellableOnDate);
        }
        return ticketOrderFormBuilderNewTicketOrderFormBuilder.build();
    }

    protected void createOrderOnServer() {
        if (getTicketOrderForm() == null || this.apCommerceCheckoutManager.getSafeOrderId(Long.valueOf(getTicketOrderForm().getFormId())) == null) {
            this.apCommerceCheckoutManager.createTicketOrder(getTicketOrderForm(), ((SalesBaseFragment) this).productCategoryDetails);
            startProgressCreateOrder();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, final TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        return APTicketBrickUiHelper.from(getContext()).paymentPlanProvider(this).importantAnnualPassDetailsClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$createTicketBrickUiHelper$4(ticketSalesAnalyticsHelper, view);
            }
        }).build();
    }

    protected void getAndShowTopError() {
        Set setValidateForContractGeneration = getTicketOrderForm().validateForContractGeneration(((BaseOrderSummaryFragment) this).supportedPaymentTypeMap.keySet());
        if (setValidateForContractGeneration.isEmpty()) {
            return;
        }
        displayValidationError(((BaseOrderSummaryFragment) this).validationErrorHolder.getValidationError(setValidateForContractGeneration));
    }

    protected BookingApiErrorMessageInterface getErrorMessageProvider() {
        return this.bookingApiErrorMessageProvider;
    }

    protected v0<Policy> getTermsAndConditionsPolicies(Set<PolicyGroup> set, Set<PolicyGroup.PolicySubGroup> set2) {
        v0.a aVarM = v0.m();
        CharSequence policy = ((BaseOrderSummaryFragment) this).selectedTicketProducts.getPolicy(SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_TERMS_AND_CONDITIONS);
        LinkedHashMap linkedHashMapX = q1.x();
        linkedHashMapX.put(FAKE_TERMS_AND_CONDITIONS_ID, new PolicyDescription(FAKE_TERMS_AND_CONDITIONS_ID, FAKE_TERMS_AND_CONDITIONS_ID, (String) null, policy != null ? policy.toString() : "", "WDPRO Mobile"));
        aVarM.i(new PolicyImpl(PolicyGroup.GUEST_POLICY, PolicyGroup.PolicySubGroup.MOBILE_RESTRICTION, linkedHashMapX));
        return aVarM.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected SpannableString getTermsAndConditionsString(BaseOrderSummaryFragment.SpannableCallback spannableCallback) {
        String string;
        String string2 = getContext().getString(R.string.ticket_sales_terms_of_conditions_ticket_sales);
        String string3 = getContext().getString(R.string.ap_commerce_terms_and_conditions_check, string2);
        if (y.b(this.apCommerceCheckoutManager.getFlexPassTermsAndCondition(getTicketOrderForm().getFormId()))) {
            string = null;
        } else {
            string2 = getActivity().getString(R.string.ticket_sales_terms_of_conditions_ticket_sales);
            string3 = getActivity().getString(R.string.ap_commerce_terms_and_conditions_flex_pass_check, string2);
            string = getContext().getString(R.string.ap_commerce_terms_and_conditions_flex_pass);
        }
        URLSpanNoUnderline uRLSpanNoUnderline = new URLSpanNoUnderline(string3) { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.2
            public void onClick(View view) {
                ((BaseOrderSummaryFragment) APBaseOrderSummaryFragment.this).termsAndConditionsHelper.showTermsAndConditionsScreen();
            }
        };
        SpannableString spannableString = new SpannableString(string3);
        spannableString.setSpan(uRLSpanNoUnderline, string3.indexOf(string2), string3.indexOf(string2) + string2.length(), 33);
        if (!y.b(string)) {
            spannableString.setSpan(new URLSpanNoUnderline(string3) { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment.3
                public void onClick(View view) {
                    ((BaseOrderSummaryFragment) APBaseOrderSummaryFragment.this).termsAndConditionsHelper.showTermsAndConditionsScreen(APBaseOrderSummaryFragment.this.getFlexTermsAndConditionsPolicies());
                }
            }, string3.indexOf(string), string3.indexOf(string) + string.length(), 33);
        }
        return spannableString;
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.ui.APTicketBrickUiHelper.TicketOrderProvider
    public TicketOrder getTicketOrder() {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        if (ticketOrderForm == null) {
            return null;
        }
        return this.apCommerceCheckoutManager.getTicketOrder(ticketOrderForm.getFormId(), ticketOrderForm.getProductCategoryType());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected CharSequence getTitle() {
        return getText(R.string.ap_commerce_order_summary_title);
    }

    protected void moveToConfirmationScreen() {
        this.actionListener.showOrderConfirmationScreen(((BaseOrderSummaryFragment) this).selectedTicketProducts, Long.valueOf(getTicketOrderForm().getFormId()), this.passHolderDemographicDataManager.getPassholderItemList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onActivityCreated(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onActivityCreated(bundle);
        this.bookingApiErrorMessageProvider = new BookingApiErrorMessageProviderAPRenewal(getContext(), ((SalesBaseFragment) this).formatters);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ViewAndSignAgreementFragment.OnAgreementSignedCallback
    public void onAgreementSigned(boolean z) {
        getTicketOrderForm().signMonthlyContract(z);
        getActivity().getSupportFragmentManager().h1();
        trackOrderSummaryState(((BaseOrderSummaryFragment) this).selectedTicketProducts);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onAttach(activity);
        try {
            this.actionListener = (APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.getClass().getName() + " must implement " + APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions.class.getSimpleName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (bundle != null) {
            ((SalesBaseFragment) this).productCategoryDetails = bundle.getSerializable("key_product_category_details");
            this.paymentPlan = bundle.getBoolean(PAYMENT_PLAN);
            this.ticketItems = (ArrayList) bundle.getSerializable(TICKET_ITEMS);
            this.analyticsProductString = bundle.getString(ANALYTICS_PRODUCT_STRING);
        } else if (arguments != null) {
            ((SalesBaseFragment) this).productCategoryDetails = arguments.getSerializable("key_product_category_details");
            this.paymentPlan = arguments.getBoolean(PAYMENT_PLAN);
            this.ticketItems = (ArrayList) arguments.getSerializable(TICKET_ITEMS);
            this.analyticsProductString = arguments.getString(ANALYTICS_PRODUCT_STRING);
        }
        APCommerceCheckoutComponent aPCommerceCheckoutComponent = ((APCommerceCheckoutProvider) getActivity().getApplication()).getAPCommerceCheckoutComponent();
        this.apCommerceCheckoutManager = aPCommerceCheckoutComponent.getAPCommerceCheckoutManager();
        this.passHolderDemographicDataManager = aPCommerceCheckoutComponent.getApPassHolderDemographicDataManager();
        createEntitlementIdToNameMap();
        verifyProductType();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
        layoutInflater.inflate(R.layout.ap_commerce_fragment_passholders_details, (ViewGroup) viewOnCreateView.findViewById(R.id.order_summary_assign_purchaser_container), true);
        this.passholderDetailsViewGroup = (ViewGroup) viewOnCreateView.findViewById(R.id.passholders_view_group);
        this.passholderErrorMessage = (TextView) viewOnCreateView.findViewById(R.id.passholders_txt_error);
        populateSignatureConsent(viewOnCreateView, layoutInflater);
        inflateMonthlyPaymentAgreementSection(viewOnCreateView, layoutInflater);
        ((BaseOrderSummaryFragment) this).priceOpacityLayer.setOnClickListener(this.opacityLayerClickListener);
        return viewOnCreateView;
    }

    protected void onPaymentMethodsUpdated() {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onPaymentMethodsUpdated();
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        if (ticketOrderForm != null) {
            ticketOrderForm.signMonthlyContract(false);
        }
        setUiState();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onSaveInstanceState(bundle);
        bundle.putBoolean(PAYMENT_PLAN, this.paymentPlan);
        bundle.putSerializable(TICKET_ITEMS, this.ticketItems);
        bundle.putSerializable("key_product_category_details", ((SalesBaseFragment) this).productCategoryDetails);
        bundle.putString(ANALYTICS_PRODUCT_STRING, this.analyticsProductString);
    }

    protected abstract void populateFullPaymentView(PriceInfoHelper priceInfoHelper);

    protected abstract void populateMonthlyPaymentView(PriceInfoHelper priceInfoHelper);

    /* JADX WARN: Multi-variable type inference failed */
    protected void populatePriceView(View view) {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.footer_price_container);
        frameLayout.removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(R.layout.ap_commerce_fragment_price_footer, (ViewGroup) frameLayout, false);
        PriceInfoHelper priceInfoHelper = new PriceInfoHelper(linearLayout, layoutInflaterFrom, getString(R.string.ticket_sales_comma));
        if (this.paymentPlan) {
            populateMonthlyPaymentView(priceInfoHelper);
        } else {
            if (WebStoreId.isWDW(getWebStoreId())) {
                view.findViewById(R.id.price_summary_title).setVisibility(8);
            }
            populateFullPaymentView(priceInfoHelper);
        }
        frameLayout.addView(linearLayout);
        frameLayout.setContentDescription(priceInfoHelper.getContentDescription());
    }

    protected void populateTicketAssignList(SelectedTicketProducts selectedTicketProducts, TicketSalesConfigManager ticketSalesConfigManager) {
        renderPassHolderItems();
        getTicketOrderForm().setDemographicDataAvailableForAllGuests(this.passHolderDemographicDataManager.hasDemographicDataForAllGuests());
    }

    protected abstract void renderPassHolderItems();

    protected void setUiState() {
        updateTotalSectionOpaque(updateMonthlyAgreementUiState(updateSignatureConsentOpacity(setUiStateDelegate())));
    }

    protected abstract boolean setUiStateDelegate();

    protected abstract void trackNorgieAnalyticsAction();

    protected void trackOrderSummaryState(SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(com.disney.wdpro.analytics.f.KEY_PRODUCTS, this.analyticsProductString);
        defaultContext.put("party.size", String.valueOf(selectedTicketProducts.getGenericTickets().size()));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM(((SalesBaseFragment) this).analyticsManager.getOrderSummaryState(), getClass().getSimpleName(), defaultContext);
    }

    protected void trackPurchase(SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(selectedTicketProducts));
        defaultContext.put(com.disney.wdpro.analytics.f.KEY_PRODUCTS, this.analyticsProductString);
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(((SalesBaseFragment) this).analyticsManager.getPurchaseAction(), defaultContext);
    }

    protected void validateForm() {
    }

    protected abstract void verifyProductType() throws IllegalArgumentException;
}
