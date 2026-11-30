package com.disney.wdpro.hybrid_framework.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponent;
import com.disney.wdpro.hybrid_framework.di.HybridWebViewComponentProvider;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.hybrid_framework.model.ErrorCodeMessage;
import com.disney.wdpro.hybrid_framework.model.HybridPaymentModel;
import com.disney.wdpro.hybrid_framework.model.ProductInfoModel;
import com.disney.wdpro.hybrid_framework.ui.activity.HybridWebViewActivity;
import com.disney.wdpro.hybrid_framework.ui.analytics.PaymentAnalyticsConstants;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridWebViewManager;
import com.disney.wdpro.hybrid_framework.ui.util.HybridNetworkUtils;
import com.disney.wdpro.hybrid_framework.utils.SafeLinkMovementMethod;
import com.disney.wdpro.payment.PaymentSession;
import com.disney.wdpro.payment.Price;
import com.disney.wdpro.payment.TicketServerError;
import com.disney.wdpro.payment_ui_lib.PaymentUtil;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.disney.wdpro.payment_ui_lib.model.WebPaymentSession;
import com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup;
import com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.PaymentMsg;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.views.AvenirTextView;
import com.google.android.material.R$id;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PaymentPopupFragment extends BottomSheetDialogFragment implements StickyEventListener, PaymentMethodToggleButton.PaymentMethodToggleButtonActions, TermsAndConditionsFragmentAction {
    private static final String HOME_ACTIVITY_NAME = "FinderActivity";
    private static final String KEY_ARG_INSTALLMENT_PAYMENT_TYPE = "key_arg_installment_payment_type";
    private static final String KEY_ARG_ONE_TIME_PAYMENT_TYPE = "key_arg_one_time_payment_type";
    private static final String KEY_ARG_PAYMENT_DATA = "key_arg_payment_data";
    private static final String KEY_ARG_PRODUCT_INFO = "key_arg_product_info";
    private static final String KEY_POLICIES_FULL_AP_T_AND_C = "fullAPTandC";
    private static final String KEY_POLICIES_FULL_INSTALLMENT_POLICY = "fullInstallmentPolicy";
    private static final String KEY_POLICIES_INSTALLMENT_POLICY_HYPERLINK = "installmentPolicyHyperlink";
    private static final String KEY_POLICIES_INSTALLMENT_SHORTEN_AGREEMENT = "installmentShortenAgreement";
    private static final String KEY_POLICIES_IS_SHOPPING_CART_T_AND_C = "isShoppingCartTandC";
    private static final String KEY_POLICIES_NEEDS_SHOW_T_AND_C_IN_PAYMENT = "needsShowTandCInPayment";
    private static final String KEY_POLICIES_ONE_TIME_SHORTEN_AGREEMENT = "oneTimeShortenAgreement";
    private static final String KEY_POLICIES_SHOPPING_CART_HYPERLINK = "shoppingCartHyperlink";
    private static final String KEY_POLICIES_SHOPPING_CART_SHORTEN_AGREEMENT = "shoppingCartShortenAgreement";
    private static final String KEY_POLICIES_SHOPPING_CART_T_AND_C_ARRAY = "shoppingCartTandCArray";
    private static final String KEY_POLICIES_T_AND_C_HYPERLINK = "tandCHyperlink";
    private static final String REGULATION_END_FLAG = "</a>";
    private static final String REGULATION_START_FLAG = ">";
    private static final int SC_PIS_COUPON_LOCKED = 2036;
    private static final int SC_PMW_PAYMENT_DUPLICATE = 2014;
    private static final int SC_PMW_PAYMENT_EXPIRED = 2015;
    private static final int SC_PMW_PAYMENT_SC_CONFLICT = 409;

    @Inject
    ACPUtils acpUtils;
    private PaymentPopupAction action;
    private AnalyticsHelper analyticsHelper;
    private BottomSheetBehavior behavior;
    private StickyEventBus bus;
    private PaymentType currentInstallmentPaymentType;
    private PaymentType currentOneTimePaymentType;
    private String fullAPTandC;
    private String fullInstallmentPolicy;
    private HybridPaymentModel hybridPaymentModel;
    private HybridWebViewManager hybridWebViewManager;
    private PaymentMethodRadioGroup installmentPaymentMethodRadioGroup;
    private String installmentPolicyHyperlink;
    private CheckBox installmentTermsAndConditionsCheckBox;
    private SpannableString installmentTermsAndConditionsSpannable;
    private boolean isBlocked;
    private boolean isInstallment;
    private boolean isShoppingCart;
    private LinearLayout loaderBlocking;
    private ArrayList<Map<String, String>> multiTandCList;
    private SpannableString multiTermsAndConditionsSpannable;
    private PaymentMethodRadioGroup oneTimePaymentMethodRadioGroup;
    private CheckBox oneTimePaymentTermsAndConditionsCheckBox;
    private SpannableString oneTimeTermsAndConditionsSpannable;
    private PaymentMethodToggleButton paymentMethodToggleButton;
    private Map<String, String> policies;
    private ProductInfoModel productInfo;
    private Button purchaseButton;
    private String rulesAndRegulationsHyperlink;
    private String rulesAndRegulationsUrl;
    private ArrayList<PaymentType> supportedInstallPaymentTypeList;
    private ArrayList<PaymentType> supportedOneTimePaymentTypeList;
    private ArrayList<PaymentType> supportedPaymentTypeList;
    private HashMap<PaymentType, PaymentTypeRes> supportedPaymentTypeMap;
    private String tAndCHyperlink;
    private TextView termsConditionsErrorText;
    private TextView termsConditionsText;
    private final String TRANSACTION_TIMEOUT = "30";
    private long lastLaunchRulesTime = 0;
    private boolean needsShowTandCInPayment = true;
    private final CompoundButton.OnCheckedChangeListener termsCheckBoxOnCheckedChangeListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.3
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        @SensorsDataInstrumented
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            PaymentPopupFragment.this.setPurchaseButtonEnabled(PaymentPopupFragment.this.isTermsAndConditionsChecked(compoundButton.isChecked()));
            if (PaymentPopupFragment.this.needsShowTandCInPayment && compoundButton.isChecked()) {
                PaymentPopupFragment.this.termsConditionsErrorText.setText("");
            }
            SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
        }
    };
    private BottomSheetBehavior.BottomSheetCallback mBottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.4
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View view, int i) {
            if (i == 1) {
                PaymentPopupFragment.this.behavior.setState(3);
            }
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType;

        static {
            int[] iArr = new int[PaymentType.values().length];
            $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType = iArr;
            try {
                iArr[PaymentType.CUP_QUICKPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.MOBILE_PAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.ICBC_DOMESTIC_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.WECHATPAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.ALIPAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.FOREIGN_CARD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.CUP_INSTALLMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.ALIPAY_HUABEI.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface PaymentPopupAction {
        void callPayment(PaymentType paymentType, String str, boolean z);

        void callWebPayment(PaymentType paymentType, WebPaymentSession webPaymentSession);

        void onHybridCallBack(String str, String str2, int i, String str3);

        void showTermsAndConditionsScreen(Fragment fragment, boolean z, String str, String str2, ArrayList<Map<String, String>> arrayList);
    }

    public static /* synthetic */ void $r8$lambda$Cswi69fEcPbdhnlhQ2__3RaVE7M(PaymentPopupFragment paymentPopupFragment, View view) {
        paymentPopupFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!HybridNetworkUtils.isAnyNetworkAvailable(paymentPopupFragment.requireContext())) {
            MulanBanner.from(paymentPopupFragment.getString(R.string.ticket_sales_no_internet_connection), paymentPopupFragment.getActivity()).cancelable().withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).modal().show();
        } else {
            if (paymentPopupFragment.needsShowTandCInPayment && !paymentPopupFragment.getTermsAndConditionsCheckBox().isChecked()) {
                paymentPopupFragment.termsConditionsErrorText.setText(paymentPopupFragment.getString(R.string.terms_conditions_error_msg));
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            PaymentType currentPaymentType = paymentPopupFragment.getCurrentPaymentType();
            if (currentPaymentType == null || currentPaymentType.isBlocked()) {
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else if (PaymentType.WECHATPAY != currentPaymentType || PaymentUtil.isWechatAppInstalled(paymentPopupFragment.getActivity())) {
                paymentPopupFragment.showLoaderBlocking();
                paymentPopupFragment.trackPurchase();
                if (PaymentUtil.isWebPaymentType(currentPaymentType)) {
                    paymentPopupFragment.hybridWebViewManager.callWebPaymentMiddlewareForTransaction(paymentPopupFragment.hybridPaymentModel.getSessionId(), currentPaymentType, paymentPopupFragment.getInstallmentPeriod(), paymentPopupFragment.hybridPaymentModel.getCoupons(), paymentPopupFragment.hybridPaymentModel.getTransExtendParams());
                } else {
                    paymentPopupFragment.hybridWebViewManager.callPaymentMiddlewareForTransaction(paymentPopupFragment.hybridPaymentModel.getSessionId(), currentPaymentType, paymentPopupFragment.getInstallmentPeriod(), paymentPopupFragment.hybridPaymentModel.getCoupons(), paymentPopupFragment.hybridPaymentModel.getTransExtendParams());
                }
            } else {
                MulanBanner.from(paymentPopupFragment.getString(com.disney.wdpro.payment_ui_lib.R.string.wechat_app_not_installed), paymentPopupFragment.getActivity()).cancelable().withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).modal().show();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$Lk6mIbw3443gTlNKasIhZvdqzVw(PaymentPopupFragment paymentPopupFragment, View view) {
        paymentPopupFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        paymentPopupFragment.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: renamed from: $r8$lambda$tArvqqLufuP984o-J0j-TB9l4Ck, reason: not valid java name */
    public static /* synthetic */ void m2302$r8$lambda$tArvqqLufuP984oJ0jTB9l4Ck(PaymentPopupFragment paymentPopupFragment, boolean z, PaymentType paymentType) {
        if (z) {
            paymentPopupFragment.currentInstallmentPaymentType = paymentType;
        } else {
            paymentPopupFragment.currentOneTimePaymentType = paymentType;
        }
        paymentPopupFragment.isBlocked = paymentType.isBlocked();
        paymentPopupFragment.setPurchaseButtonStyle(paymentPopupFragment.isTermsAndConditionsChecked(paymentPopupFragment.getTermsAndConditionsCheckBox().isChecked()));
    }

    private SpannableString formatDisplayPrice(String str) {
        SpannableString spannableString = new SpannableString(str);
        int iIndexOf = str.indexOf(".");
        spannableString.setSpan(new RelativeSizeSpan(2.0f), 0, iIndexOf, 33);
        spannableString.setSpan(new RelativeSizeSpan(1.12f), iIndexOf, str.length(), 33);
        return spannableString;
    }

    private PaymentType getCurrentPaymentType() {
        return this.isInstallment ? this.currentInstallmentPaymentType : this.currentOneTimePaymentType;
    }

    private String getCurrentPaymentTypeAnalyticsString() {
        PaymentType currentPaymentType = getCurrentPaymentType();
        if (currentPaymentType == null) {
            return null;
        }
        switch (AnonymousClass5.$SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[currentPaymentType.ordinal()]) {
            case 1:
                return PaymentAnalyticsConstants.CUP_QUICK_PASS;
            case 2:
                if (MobilePayManager.getMobilePayPaymentType(currentPaymentType).equals(PaymentConstants.XIAOMI_PAYMENT_TYPE)) {
                    return PaymentAnalyticsConstants.XIAOMI_PAY;
                }
                if (MobilePayManager.getMobilePayPaymentType(currentPaymentType).equals(PaymentConstants.HUAWEI_PAYMENT_TYPE)) {
                    return PaymentAnalyticsConstants.HUAWEI_PAY;
                }
                if (MobilePayManager.getMobilePayPaymentType(currentPaymentType).equals(PaymentConstants.VIVO_PAYMENT_TYPE)) {
                    return PaymentAnalyticsConstants.VIVO_PAY;
                }
                return MobilePayManager.getMobilePayPaymentType(currentPaymentType).equals(PaymentConstants.OPPO_PAYMENT_TYPE) ? PaymentAnalyticsConstants.OPPO_PAY : "";
            case 3:
                return PaymentAnalyticsConstants.UNION_PAY;
            case 4:
                return PaymentAnalyticsConstants.WECHAT_PAY;
            case 5:
                return PaymentAnalyticsConstants.ALIPAY;
            case 6:
                return PaymentAnalyticsConstants.INTERNATIONAL_CARD;
            case 7:
                return PaymentAnalyticsConstants.UNIONPAY_INSTALLMENT;
            case 8:
                return PaymentAnalyticsConstants.HUABEI_INSTALLMENT;
            default:
                return "";
        }
    }

    private String getCustomErrorMessageOrDefault(List<ErrorCodeMessage> list, int i, String str) {
        if (list != null && !list.isEmpty()) {
            for (ErrorCodeMessage errorCodeMessage : list) {
                if (errorCodeMessage.getCode() == i) {
                    return errorCodeMessage.getMsg();
                }
            }
        }
        return str;
    }

    private static PaymentType getDefaultPaymentType(ArrayList<PaymentType> arrayList, boolean z) {
        return PaymentUtil.getDefaultPaymentMethod(arrayList, z);
    }

    private String getInstallmentPeriod() {
        if (this.isInstallment) {
            return this.installmentPaymentMethodRadioGroup.getChosenInstallmentPeriod(this.currentInstallmentPaymentType);
        }
        return null;
    }

    private String getIsInstallments() {
        ProductInfoModel productInfoModel = this.productInfo;
        if (productInfoModel == null || !productInfoModel.isInstallmentSupported()) {
            return null;
        }
        return this.isInstallment ? "yes" : "no";
    }

    private SpannableString getMultiTermsAndConditionsSpannable(String str) {
        PaymentPopupFragment paymentPopupFragment;
        String str2;
        ArrayList<Map<String, String>> arrayList;
        SpannableString spannableString = new SpannableString(str);
        if (TextUtils.isEmpty(this.tAndCHyperlink) || (arrayList = this.multiTandCList) == null || arrayList.isEmpty()) {
            paymentPopupFragment = this;
            str2 = str;
        } else {
            String str3 = this.tAndCHyperlink;
            paymentPopupFragment = this;
            str2 = str;
            paymentPopupFragment.setTermsHyperLinkView(spannableString, str2, str3, str3, "", this.multiTandCList);
        }
        if (!TextUtils.isEmpty(paymentPopupFragment.rulesAndRegulationsUrl) && !TextUtils.isEmpty(paymentPopupFragment.rulesAndRegulationsHyperlink)) {
            paymentPopupFragment.setRulesAndRegulationHyperLinkView(spannableString, str2);
        }
        return spannableString;
    }

    private String getPageNameValue() {
        return !TextUtils.isEmpty(this.hybridPaymentModel.getProductSubcategory()) ? String.format(PaymentAnalyticsConstants.PAYMENT_NAME_WITH_SUBCATEGORY_VALUE, this.hybridPaymentModel.getProductCategory(), this.hybridPaymentModel.getProductSubcategory()) : String.format(PaymentAnalyticsConstants.PAYMENT_NAME_VALUE, this.hybridPaymentModel.getProductCategory());
    }

    private String getRulesAndRegulationsContent(String str) {
        try {
            return (str.contains(REGULATION_START_FLAG) && str.contains(REGULATION_END_FLAG)) ? str.substring(str.indexOf(REGULATION_START_FLAG) + 1, str.indexOf(REGULATION_END_FLAG)) : "";
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return "";
        }
    }

    private String getRulesAndRegulationsUrl(String str) {
        Matcher matcher = Patterns.WEB_URL.matcher(str);
        return matcher.find() ? matcher.group(0) : "";
    }

    private String getShortenAgreement(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].contains(this.rulesAndRegulationsHyperlink)) {
                sb.append(getString(R.string.split_and) + this.rulesAndRegulationsHyperlink);
            } else {
                sb.append(strArr[i]);
            }
            if (i != strArr.length - 1) {
                sb.append(getString(R.string.split_comma));
            } else if (!sb.toString().contains(getString(R.string.period_at_end_of_sentence))) {
                sb.append(getString(R.string.period_at_end_of_sentence));
            }
        }
        return sb.toString();
    }

    private CheckBox getTermsAndConditionsCheckBox() {
        return this.isInstallment ? this.installmentTermsAndConditionsCheckBox : this.oneTimePaymentTermsAndConditionsCheckBox;
    }

    private SpannableString getTermsAndConditionsSpannableHyperLink(String str, boolean z) {
        PaymentPopupFragment paymentPopupFragment;
        String str2;
        SpannableString spannableString = new SpannableString(str);
        if (TextUtils.isEmpty(this.tAndCHyperlink) || TextUtils.isEmpty(this.fullAPTandC)) {
            paymentPopupFragment = this;
            str2 = str;
        } else {
            String str3 = this.tAndCHyperlink;
            paymentPopupFragment = this;
            str2 = str;
            paymentPopupFragment.setTermsHyperLinkView(spannableString, str2, str3, str3, this.fullAPTandC, null);
        }
        if (z && !TextUtils.isEmpty(paymentPopupFragment.installmentPolicyHyperlink) && !TextUtils.isEmpty(paymentPopupFragment.fullInstallmentPolicy)) {
            String str4 = paymentPopupFragment.installmentPolicyHyperlink;
            paymentPopupFragment.setTermsHyperLinkView(spannableString, str2, str4, str4, paymentPopupFragment.fullInstallmentPolicy, null);
        }
        if (!TextUtils.isEmpty(paymentPopupFragment.rulesAndRegulationsUrl) && !TextUtils.isEmpty(paymentPopupFragment.rulesAndRegulationsHyperlink)) {
            paymentPopupFragment.setRulesAndRegulationHyperLinkView(spannableString, str2);
        }
        return spannableString;
    }

    private void hideLoaderBlocking() {
        this.loaderBlocking.setVisibility(8);
    }

    private SpannableString initMultiTermsConditionsContents() {
        String shortenAgreement = this.policies.containsKey(KEY_POLICIES_SHOPPING_CART_SHORTEN_AGREEMENT) ? this.policies.get(KEY_POLICIES_SHOPPING_CART_SHORTEN_AGREEMENT) : "";
        this.rulesAndRegulationsHyperlink = getRulesAndRegulationsContent(shortenAgreement);
        this.rulesAndRegulationsUrl = getRulesAndRegulationsUrl(shortenAgreement);
        if (shortenAgreement.contains(getString(R.string.split_comma))) {
            shortenAgreement = getShortenAgreement(shortenAgreement.split(getString(R.string.split_comma)));
        }
        this.tAndCHyperlink = this.policies.containsKey(KEY_POLICIES_SHOPPING_CART_HYPERLINK) ? this.policies.get(KEY_POLICIES_SHOPPING_CART_HYPERLINK) : "";
        String str = this.policies.containsKey(KEY_POLICIES_SHOPPING_CART_T_AND_C_ARRAY) ? this.policies.get(KEY_POLICIES_SHOPPING_CART_T_AND_C_ARRAY) : "";
        if (!TextUtils.isEmpty(str)) {
            this.multiTandCList = new ArrayList<>();
            Gson gson = new Gson();
            JsonParser jsonParser = new JsonParser();
            if (jsonParser.parse(str).isJsonArray()) {
                Iterator it = jsonParser.parse(str).getAsJsonArray().iterator();
                while (it.hasNext()) {
                    this.multiTandCList.add((Map) gson.fromJson((JsonElement) it.next(), Map.class));
                }
            }
        }
        SpannableString multiTermsAndConditionsSpannable = getMultiTermsAndConditionsSpannable(shortenAgreement);
        this.multiTermsAndConditionsSpannable = multiTermsAndConditionsSpannable;
        return multiTermsAndConditionsSpannable;
    }

    private void initNotificationView(View view, String str) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.third_party_site_redirection_notification_ll);
        AvenirTextView avenirTextView = (AvenirTextView) view.findViewById(R.id.third_party_site_redirection_notification_tv);
        if (TextUtils.isEmpty(str)) {
            linearLayout.setVisibility(8);
        } else {
            avenirTextView.setText(str);
            linearLayout.setVisibility(0);
        }
    }

    private PaymentMethodRadioGroup initPaymentMethodRadioGroup(View view, int i, final boolean z) {
        PaymentMethodRadioGroup paymentMethodRadioGroup = (PaymentMethodRadioGroup) view.findViewById(i);
        paymentMethodRadioGroup.setIsSupportInternationalCard(this.hybridPaymentModel.getIsSupportInternationalCard());
        paymentMethodRadioGroup.setInternationalCardNotice(this.hybridPaymentModel.getInternationalCardNotice());
        paymentMethodRadioGroup.setPaymentMethodChangedListener(new PaymentMethodRadioGroup.OnPaymentMethodChangedListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup.OnPaymentMethodChangedListener
            public final void onPaymentMethodChanged(PaymentType paymentType) {
                PaymentPopupFragment.m2302$r8$lambda$tArvqqLufuP984oJ0jTB9l4Ck(this.f$0, z, paymentType);
            }
        });
        if (!paymentMethodRadioGroup.initPaymentMethodList(this.supportedPaymentTypeList, z ? this.currentInstallmentPaymentType : this.currentOneTimePaymentType, this.supportedPaymentTypeMap, z, z ? this.hybridPaymentModel.getPrice().getValue() : null)) {
            paymentMethodRadioGroup.setVisibility(0);
            return paymentMethodRadioGroup;
        }
        this.paymentMethodToggleButton.hidePaymentMethodTab();
        paymentMethodRadioGroup.setVisibility(8);
        return paymentMethodRadioGroup;
    }

    private void initPaymentMethodsUI(View view) {
        this.isInstallment = false;
        this.paymentMethodToggleButton = (PaymentMethodToggleButton) view.findViewById(R.id.payment_method_toggle_btn);
        PaymentMethodRadioGroup paymentMethodRadioGroupInitPaymentMethodRadioGroup = initPaymentMethodRadioGroup(view, R.id.radio_group_one_time_payment_method, false);
        this.oneTimePaymentMethodRadioGroup = paymentMethodRadioGroupInitPaymentMethodRadioGroup;
        paymentMethodRadioGroupInitPaymentMethodRadioGroup.hideLastItemBottomLine();
        ProductInfoModel productInfoModel = this.productInfo;
        if (productInfoModel == null || !productInfoModel.isInstallmentSupported()) {
            return;
        }
        this.paymentMethodToggleButton.setVisibility(0);
        this.paymentMethodToggleButton.setPaymentMethodToggleButtonActionsListener(this);
        PaymentMethodRadioGroup paymentMethodRadioGroupInitPaymentMethodRadioGroup2 = initPaymentMethodRadioGroup(view, R.id.radio_group_installment_payment_method, true);
        this.installmentPaymentMethodRadioGroup = paymentMethodRadioGroupInitPaymentMethodRadioGroup2;
        paymentMethodRadioGroupInitPaymentMethodRadioGroup2.hideLastItemBottomLine();
        if (this.oneTimePaymentMethodRadioGroup.getVisibility() == 0) {
            this.installmentPaymentMethodRadioGroup.setVisibility(8);
        } else if (this.installmentPaymentMethodRadioGroup.getVisibility() == 0) {
            this.installmentPaymentMethodRadioGroup.focusOnInterestsView(this.currentInstallmentPaymentType);
            this.isInstallment = true;
        }
    }

    private void initPriceView(View view, Price price) {
        TextView textView = (TextView) view.findViewById(R.id.ticket_sales_total_payment_due_price);
        if (price == null || TextUtils.isEmpty(price.getDisplayPrice()) || price.getDisplayPrice().length() <= 1) {
            return;
        }
        textView.setText(formatDisplayPrice(price.getDisplayPrice().substring(1)));
    }

    private void initReminderView(View view, String str) {
        TextView textView = (TextView) view.findViewById(R.id.payment_reminder);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    private SpannableString initTermsConditionsContents() {
        String string = this.policies.containsKey(KEY_POLICIES_ONE_TIME_SHORTEN_AGREEMENT) ? this.policies.get(KEY_POLICIES_ONE_TIME_SHORTEN_AGREEMENT) : getString(R.string.onetime_shorten_tnc);
        String string2 = this.policies.containsKey(KEY_POLICIES_INSTALLMENT_SHORTEN_AGREEMENT) ? this.policies.get(KEY_POLICIES_INSTALLMENT_SHORTEN_AGREEMENT) : getString(R.string.installment_shorten_tnc);
        this.rulesAndRegulationsHyperlink = getRulesAndRegulationsContent(string);
        this.rulesAndRegulationsUrl = getRulesAndRegulationsUrl(string);
        if (string.contains(getString(R.string.split_comma))) {
            string = getShortenAgreement(string.split(getString(R.string.split_comma)));
        }
        if (string2.contains(getString(R.string.split_comma))) {
            string2 = getShortenAgreement(string2.split(getString(R.string.split_comma)));
        }
        this.tAndCHyperlink = this.policies.containsKey(KEY_POLICIES_T_AND_C_HYPERLINK) ? this.policies.get(KEY_POLICIES_T_AND_C_HYPERLINK) : "";
        this.installmentPolicyHyperlink = this.policies.containsKey(KEY_POLICIES_INSTALLMENT_POLICY_HYPERLINK) ? this.policies.get(KEY_POLICIES_INSTALLMENT_POLICY_HYPERLINK) : "";
        this.fullAPTandC = this.policies.containsKey(KEY_POLICIES_FULL_AP_T_AND_C) ? this.policies.get(KEY_POLICIES_FULL_AP_T_AND_C) : "";
        this.fullInstallmentPolicy = this.policies.containsKey(KEY_POLICIES_FULL_INSTALLMENT_POLICY) ? this.policies.get(KEY_POLICIES_FULL_INSTALLMENT_POLICY) : "";
        this.installmentTermsAndConditionsSpannable = getTermsAndConditionsSpannableHyperLink(string2, true);
        SpannableString termsAndConditionsSpannableHyperLink = getTermsAndConditionsSpannableHyperLink(string, false);
        this.oneTimeTermsAndConditionsSpannable = termsAndConditionsSpannableHyperLink;
        return this.isInstallment ? this.installmentTermsAndConditionsSpannable : termsAndConditionsSpannableHyperLink;
    }

    private void initTermsConditionsView(View view) {
        Map<String, String> map = this.policies;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (this.policies.containsKey(KEY_POLICIES_NEEDS_SHOW_T_AND_C_IN_PAYMENT)) {
            this.needsShowTandCInPayment = Boolean.valueOf(this.policies.get(KEY_POLICIES_NEEDS_SHOW_T_AND_C_IN_PAYMENT)).booleanValue();
        }
        this.termsConditionsText = (TextView) view.findViewById(R.id.terms_and_conditions_text);
        this.oneTimePaymentTermsAndConditionsCheckBox = (CheckBox) view.findViewById(R.id.onetime_payment_terms_and_conditions_check_box);
        this.installmentTermsAndConditionsCheckBox = (CheckBox) view.findViewById(R.id.installment_terms_and_conditions_check_box);
        this.termsConditionsErrorText = (TextView) view.findViewById(R.id.terms_and_conditions_error_text);
        this.isShoppingCart = this.policies.containsKey(KEY_POLICIES_IS_SHOPPING_CART_T_AND_C) && Boolean.valueOf(this.policies.get(KEY_POLICIES_IS_SHOPPING_CART_T_AND_C)).booleanValue();
        initMultiTermsConditionsContents();
        initTermsConditionsContents();
        this.termsConditionsText.setText(this.isShoppingCart ? initMultiTermsConditionsContents() : initTermsConditionsContents());
        this.termsConditionsText.setMovementMethod(SafeLinkMovementMethod.getInstance());
        this.oneTimePaymentTermsAndConditionsCheckBox.setOnCheckedChangeListener(this.termsCheckBoxOnCheckedChangeListener);
        this.installmentTermsAndConditionsCheckBox.setOnCheckedChangeListener(this.termsCheckBoxOnCheckedChangeListener);
        if (this.needsShowTandCInPayment) {
            return;
        }
        ((LinearLayout) view.findViewById(R.id.termsAndConditionsLayout)).setVisibility(8);
        this.termsConditionsErrorText.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTermsAndConditionsChecked(boolean z) {
        if (this.needsShowTandCInPayment) {
            return z;
        }
        return true;
    }

    public static PaymentPopupFragment newInstance(ArrayList<PaymentType> arrayList, HashMap<PaymentType, PaymentTypeRes> map, HybridPaymentModel hybridPaymentModel, ProductInfoModel productInfoModel, Context context) {
        PaymentPopupFragment paymentPopupFragment = new PaymentPopupFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES, arrayList);
        bundle.putSerializable(KEY_ARG_ONE_TIME_PAYMENT_TYPE, getDefaultPaymentType(arrayList, false));
        if (productInfoModel != null) {
            bundle.putSerializable(KEY_ARG_PRODUCT_INFO, productInfoModel);
            if (productInfoModel.isInstallmentSupported()) {
                bundle.putSerializable(KEY_ARG_INSTALLMENT_PAYMENT_TYPE, getDefaultPaymentType(arrayList, true));
            }
        }
        bundle.putSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES, map);
        bundle.putSerializable(KEY_ARG_PAYMENT_DATA, hybridPaymentModel);
        paymentPopupFragment.setArguments(bundle);
        return paymentPopupFragment;
    }

    private void parseAndDisplayPaymentErrors(Throwable th) {
        String string = getString(R.string.ticket_sales_common_error_message, Integer.valueOf(R.string.ticket_sales_helpdesk_phone_number));
        String string2 = null;
        if (th != null) {
            if (th instanceof UnSuccessStatusException) {
                UnSuccessStatusException unSuccessStatusException = (UnSuccessStatusException) th;
                if (409 == unSuccessStatusException.getStatusCode() && (unSuccessStatusException.getServiceError() instanceof TicketServerError)) {
                    TicketServerError ticketServerError = (TicketServerError) unSuccessStatusException.getServiceError();
                    int errorCode = ticketServerError.getErrorCode();
                    if (SC_PMW_PAYMENT_DUPLICATE == errorCode) {
                        string2 = getString(R.string.hybrid_already_paid_title);
                        string = getCustomErrorMessageOrDefault(this.hybridPaymentModel.getErrorCodeTable(), errorCode, getString(R.string.hybrid_please_wait_order));
                    } else if (SC_PMW_PAYMENT_EXPIRED == errorCode) {
                        string2 = getString(R.string.ticket_sales_session_expired_title);
                        string = getCustomErrorMessageOrDefault(this.hybridPaymentModel.getErrorCodeTable(), errorCode, getString(R.string.ticket_sales_session_expire_error_message, "30"));
                    } else if (SC_PIS_COUPON_LOCKED == errorCode) {
                        this.action.onHybridCallBack(HybridActionConstants.ACTION_PAY, String.valueOf(errorCode), 1001, ticketServerError.getErrorText());
                        dismiss();
                        return;
                    }
                    String.format("Error: PMW() - Title: %s - Message: %s - Http Status code %s", string2, string, Integer.valueOf(unSuccessStatusException.getStatusCode()));
                }
            } else if (th instanceof IOException) {
                String.format("Error IO: PMW() - Exception: %s - Exception Message: %s", th.toString(), th.getMessage());
            } else {
                String.format("Error Unknown: PMW() - Exception: %s - Exception Message: %s", th.toString(), th.getMessage());
            }
        }
        MulanBanner.from(string, getActivity()).withTitle(string2).cancelable().withMessageMultiLine().setBannerType(MulanBanner.BannerType.ERROR).modal().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPurchaseButtonEnabled(boolean z) {
        setPurchaseButtonStyle(z);
        boolean z2 = this.isInstallment;
        if (!z2 && this.currentOneTimePaymentType == null) {
            this.purchaseButton.setEnabled(false);
        } else if (z2 && this.currentInstallmentPaymentType == null) {
            this.purchaseButton.setEnabled(false);
        }
    }

    private void setPurchaseButtonStyle(boolean z) {
        this.purchaseButton.setEnabled(!this.isBlocked && z);
    }

    private void setRulesAndRegulationHyperLinkView(SpannableString spannableString, String str) {
        int iIndexOf = str.indexOf(this.rulesAndRegulationsHyperlink);
        if (iIndexOf == -1) {
            return;
        }
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.2
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - PaymentPopupFragment.this.lastLaunchRulesTime > 1000) {
                    PaymentPopupFragment.this.lastLaunchRulesTime = jCurrentTimeMillis;
                    Intent intent = new Intent();
                    intent.setData(Uri.parse(PaymentPopupFragment.this.rulesAndRegulationsUrl));
                    intent.setAction("android.intent.action.VIEW");
                    PaymentPopupFragment.this.getContext().startActivity(intent);
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(PaymentPopupFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
                textPaint.setUnderlineText(false);
            }
        }, iIndexOf, this.rulesAndRegulationsHyperlink.length() + iIndexOf, 33);
    }

    private void setTermsHyperLinkView(SpannableString spannableString, String str, String str2, final String str3, final String str4, final ArrayList<Map<String, String>> arrayList) {
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf == -1) {
            return;
        }
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment.1
            @Override // android.text.style.ClickableSpan
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                PaymentPopupFragment.this.action.showTermsAndConditionsScreen(PaymentPopupFragment.this, false, str3, str4, arrayList);
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(PaymentPopupFragment.this.getResources().getColor(com.disney.wdpro.support.R.color.shdr_mulan_activate_blue));
                textPaint.setUnderlineText(false);
            }
        }, iIndexOf, str2.length() + iIndexOf, 33);
    }

    private void showLoaderBlocking() {
        this.loaderBlocking.setVisibility(0);
    }

    private void trackPurchase() {
        this.analyticsHelper.trackEvent(PaymentAnalyticsConstants.CONFIRM_PAYMENT_CLICK, Maps.immutableEntry("screen_type", PaymentAnalyticsConstants.COMMERCE_PAYMENT), Maps.immutableEntry("page_name", getPageNameValue()), Maps.immutableEntry(PaymentAnalyticsConstants.COMMERCE_ID, this.hybridPaymentModel.getCommerceId()), Maps.immutableEntry(PaymentAnalyticsConstants.ORDER_ID, this.hybridPaymentModel.getOrderId()), Maps.immutableEntry(PaymentAnalyticsConstants.CART_ORDER_ID, this.hybridPaymentModel.getCartOrderId()), Maps.immutableEntry(PaymentAnalyticsConstants.ORDER_GROSSREV, String.valueOf(this.hybridPaymentModel.getOrderGrossrev())), Maps.immutableEntry(PaymentAnalyticsConstants.ORDER_NETREV, String.valueOf(this.hybridPaymentModel.getPrice().getValue())), Maps.immutableEntry(PaymentAnalyticsConstants.CURRENCY_CODE, PaymentAnalyticsConstants.CURRENCY_SYMBOL), Maps.immutableEntry(PaymentAnalyticsConstants.PAYMENT_METHOD, getCurrentPaymentTypeAnalyticsString()), Maps.immutableEntry(PaymentAnalyticsConstants.IS_INSTALLMENT, getIsInstallments()), Maps.immutableEntry(PaymentAnalyticsConstants.NUMBER_OF_INSTALLMENTS, getInstallmentPeriod()), Maps.immutableEntry(PaymentAnalyticsConstants.PRODUCT_QUANTITY, String.valueOf(this.hybridPaymentModel.getProductQuantity())), Maps.immutableEntry("product_category", this.hybridPaymentModel.getProductCategory()), Maps.immutableEntry(PaymentAnalyticsConstants.PRODUCT_SUBCATEGORY, this.hybridPaymentModel.getProductSubcategory()), Maps.immutableEntry("product_type", this.hybridPaymentModel.getProductType()), Maps.immutableEntry(PaymentAnalyticsConstants.PRODUCT_GROUP, this.hybridPaymentModel.getProductGroup()), Maps.immutableEntry(PaymentAnalyticsConstants.IF_USE_COUPON, this.hybridPaymentModel.getIfUseCoupon()));
    }

    private void updatePurchaseButton() {
        setPurchaseButtonStyle(isTermsAndConditionsChecked(getTermsAndConditionsCheckBox().isChecked()));
    }

    private void updateTermsConditions() {
        if (this.needsShowTandCInPayment) {
            if (TextUtils.isEmpty(this.termsConditionsText.getText())) {
                this.termsConditionsText.setText(this.isInstallment ? this.installmentTermsAndConditionsSpannable : this.oneTimeTermsAndConditionsSpannable);
            }
            setPurchaseButtonStyle(getTermsAndConditionsCheckBox().isChecked());
            this.termsConditionsErrorText.setText("");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return getClass().getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if ((context instanceof HybridWebViewActivity) || context.getClass().getSimpleName().equals(HOME_ACTIVITY_NAME)) {
            this.action = (PaymentPopupAction) context;
            return;
        }
        throw new ClassCastException(context.toString() + " must implement " + PaymentPopupAction.class.getSimpleName());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        HybridWebViewComponent hybridWebViewComponent = ((HybridWebViewComponentProvider) getActivity().getApplication()).getHybridWebViewComponent();
        hybridWebViewComponent.inject(this);
        this.hybridWebViewManager = hybridWebViewComponent.getHybridWebViewManager();
        CommonsComponent commonsComponent = ((CommonsComponentProvider) getActivity().getApplication()).getCommonsComponent();
        this.bus = commonsComponent.getStickyEventBus();
        this.analyticsHelper = commonsComponent.getAnalyticsHelper();
        if (bundle != null) {
            this.supportedPaymentTypeList = (ArrayList) bundle.getSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
            this.supportedPaymentTypeMap = (HashMap) bundle.getSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES);
            this.currentOneTimePaymentType = (PaymentType) bundle.getSerializable(KEY_ARG_ONE_TIME_PAYMENT_TYPE);
            if (bundle.containsKey(KEY_ARG_INSTALLMENT_PAYMENT_TYPE)) {
                this.currentInstallmentPaymentType = (PaymentType) bundle.getSerializable(KEY_ARG_INSTALLMENT_PAYMENT_TYPE);
            }
            if (bundle.containsKey(KEY_ARG_PRODUCT_INFO)) {
                this.productInfo = (ProductInfoModel) bundle.getSerializable(KEY_ARG_PRODUCT_INFO);
            }
            this.hybridPaymentModel = (HybridPaymentModel) bundle.getSerializable(KEY_ARG_PAYMENT_DATA);
        } else if (arguments != null) {
            this.supportedPaymentTypeList = (ArrayList) arguments.getSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES);
            this.supportedPaymentTypeMap = (HashMap) arguments.getSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES);
            this.currentOneTimePaymentType = (PaymentType) arguments.getSerializable(KEY_ARG_ONE_TIME_PAYMENT_TYPE);
            if (arguments.containsKey(KEY_ARG_INSTALLMENT_PAYMENT_TYPE)) {
                this.currentInstallmentPaymentType = (PaymentType) arguments.getSerializable(KEY_ARG_INSTALLMENT_PAYMENT_TYPE);
            }
            if (arguments.containsKey(KEY_ARG_PRODUCT_INFO)) {
                this.productInfo = (ProductInfoModel) arguments.getSerializable(KEY_ARG_PRODUCT_INFO);
            }
            this.hybridPaymentModel = (HybridPaymentModel) arguments.getSerializable(KEY_ARG_PAYMENT_DATA);
        }
        this.supportedOneTimePaymentTypeList = new ArrayList<>();
        this.supportedInstallPaymentTypeList = new ArrayList<>();
        for (PaymentType paymentType : this.supportedPaymentTypeList) {
            if (paymentType.supportInstallment()) {
                this.supportedInstallPaymentTypeList.add(paymentType);
            } else {
                this.supportedOneTimePaymentTypeList.add(paymentType);
            }
        }
        this.policies = this.hybridPaymentModel.getPolicies();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_payment_popup, (ViewGroup) null);
        this.loaderBlocking = (LinearLayout) viewInflate.findViewById(R.id.progress_loader_blocking);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ic_back_button);
        initPaymentMethodsUI(viewInflate);
        initPriceView(viewInflate, this.hybridPaymentModel.getPrice());
        PaymentMsg paymentMsg = this.acpUtils.getPaymentMsg();
        if (paymentMsg != null) {
            String countDownMsg = paymentMsg.getCountDownMsg();
            if (this.hybridPaymentModel.getCustomCountDownMsg() != null) {
                countDownMsg = this.hybridPaymentModel.getCustomCountDownMsg();
            }
            initReminderView(viewInflate, countDownMsg);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentPopupFragment.$r8$lambda$Lk6mIbw3443gTlNKasIhZvdqzVw(this.f$0, view);
            }
        });
        initTermsConditionsView(viewInflate);
        this.purchaseButton = (Button) viewInflate.findViewById(R.id.btn_purchase);
        if (paymentMsg != null && !TextUtils.isEmpty(paymentMsg.getConfirmAndPay())) {
            this.purchaseButton.setText(paymentMsg.getConfirmAndPay());
        }
        updatePurchaseButton();
        if (this.currentOneTimePaymentType == null) {
            this.purchaseButton.setEnabled(false);
        }
        this.purchaseButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.hybrid_framework.ui.fragment.PaymentPopupFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentPopupFragment.$r8$lambda$Cswi69fEcPbdhnlhQ2__3RaVE7M(this.f$0, view);
            }
        });
        if (paymentMsg != null) {
            initNotificationView(viewInflate, paymentMsg.getAlertMsg());
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton.PaymentMethodToggleButtonActions
    public void onInstallmentPaymentToggleButtonSelected() {
        this.isInstallment = true;
        this.installmentPaymentMethodRadioGroup.setVisibility(0);
        this.oneTimePaymentMethodRadioGroup.setVisibility(8);
        this.installmentPaymentMethodRadioGroup.focusOnInterestsView(this.currentInstallmentPaymentType);
        PaymentType paymentType = this.currentInstallmentPaymentType;
        if (paymentType != null) {
            this.isBlocked = paymentType.isBlocked();
        }
        updateTermsConditions();
        updatePurchaseButton();
        if (this.currentInstallmentPaymentType == null) {
            this.purchaseButton.setEnabled(false);
        }
        if (this.needsShowTandCInPayment) {
            this.installmentTermsAndConditionsCheckBox.setVisibility(0);
            this.oneTimePaymentTermsAndConditionsCheckBox.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton.PaymentMethodToggleButtonActions
    public void onOneTimePaymentToggleButtonSelected() {
        this.isInstallment = false;
        this.oneTimePaymentMethodRadioGroup.setVisibility(0);
        this.installmentPaymentMethodRadioGroup.setVisibility(8);
        this.installmentPaymentMethodRadioGroup.focusOnInterestsView(this.currentInstallmentPaymentType);
        PaymentType paymentType = this.currentOneTimePaymentType;
        if (paymentType != null) {
            this.isBlocked = paymentType.isBlocked();
        }
        updateTermsConditions();
        updatePurchaseButton();
        if (this.currentOneTimePaymentType == null) {
            this.purchaseButton.setEnabled(false);
        }
        if (this.needsShowTandCInPayment) {
            this.oneTimePaymentTermsAndConditionsCheckBox.setVisibility(0);
            this.installmentTermsAndConditionsCheckBox.setVisibility(8);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onPause() {
        super.onPause();
        this.bus.unregister(this);
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentPause(this);
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Subscribe
    public void onPaymentResultEvent(HybridWebViewManager.PaymentResultEvent paymentResultEvent) {
        hideLoaderBlocking();
        PaymentSession.RedirectInfo payload = paymentResultEvent.getPayload();
        paymentResultEvent.isSuccess();
        if (!paymentResultEvent.isSuccess()) {
            parseAndDisplayPaymentErrors(paymentResultEvent.getThrowable());
            return;
        }
        HybridPaymentModel hybridPaymentModel = this.hybridPaymentModel;
        this.action.callPayment(getCurrentPaymentType(), payload.getRedirectInfoParam().getResponseText(), hybridPaymentModel != null ? hybridPaymentModel.getNeedWechatPayResult() : false);
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", PaymentAnalyticsConstants.COMMERCE_PAYMENT), Maps.immutableEntry("page_name", getPageNameValue()));
        this.bus.register(this);
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_TYPES, this.supportedPaymentTypeList);
        bundle.putSerializable(PaymentConstants.KEY_ARG_SUPPORTED_PAYMENT_RES, this.supportedPaymentTypeMap);
        bundle.putSerializable(KEY_ARG_ONE_TIME_PAYMENT_TYPE, this.currentOneTimePaymentType);
        PaymentType paymentType = this.currentInstallmentPaymentType;
        if (paymentType != null) {
            bundle.putSerializable(KEY_ARG_INSTALLMENT_PAYMENT_TYPE, paymentType);
        }
        ProductInfoModel productInfoModel = this.productInfo;
        if (productInfoModel != null) {
            bundle.putSerializable(KEY_ARG_PRODUCT_INFO, productInfoModel);
        }
        bundle.putSerializable(KEY_ARG_PAYMENT_DATA, this.hybridPaymentModel);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        if (getDialog() != null) {
            getDialog().getWindow().setWindowAnimations(R.style.left_out_animation);
            ((View) getView().getParent()).setBackgroundColor(0);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(((BottomSheetDialog) getDialog()).getDelegate().findViewById(R$id.design_bottom_sheet));
            this.behavior = bottomSheetBehaviorFrom;
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            this.behavior.setState(3);
            this.behavior.setBottomSheetCallback(this.mBottomSheetCallback);
        }
        PaymentType defaultPaymentType = getDefaultPaymentType(this.supportedPaymentTypeList, true);
        if (defaultPaymentType != null && defaultPaymentType.supportInstallment()) {
            this.paymentMethodToggleButton.setInstallmentToggleChecked(true);
        }
        if (this.currentInstallmentPaymentType == null && this.supportedInstallPaymentTypeList.size() == 1) {
            this.installmentPaymentMethodRadioGroup.clickPaymentRadioButton(this.supportedInstallPaymentTypeList.get(0).getPaymentType());
        }
        if (this.currentOneTimePaymentType == null && this.supportedOneTimePaymentTypeList.size() == 1) {
            this.oneTimePaymentMethodRadioGroup.clickPaymentRadioButton(this.supportedOneTimePaymentTypeList.get(0).getPaymentType());
        } else if (this.currentOneTimePaymentType != null && this.supportedOneTimePaymentTypeList.size() > 1) {
            this.oneTimePaymentMethodRadioGroup.clickPaymentRadioButton(this.currentOneTimePaymentType.getPaymentType());
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.hybrid_framework.ui.fragment.TermsAndConditionsFragmentAction
    public void onTermsAndConditionsAccepted(boolean z) {
        getTermsAndConditionsCheckBox().setChecked(z);
        setPurchaseButtonStyle(z);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Subscribe
    public void onWebPaymentResultEvent(HybridWebViewManager.WebPaymentResultEvent webPaymentResultEvent) {
        hideLoaderBlocking();
        webPaymentResultEvent.isSuccess();
        if (!webPaymentResultEvent.isSuccess()) {
            parseAndDisplayPaymentErrors(webPaymentResultEvent.getThrowable());
            return;
        }
        this.action.callWebPayment(getCurrentPaymentType(), webPaymentResultEvent.getPayload());
        dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        if (isAdded() || isVisible()) {
            return;
        }
        if (getActivity() == null || !getActivity().isFinishing()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(this, str);
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
