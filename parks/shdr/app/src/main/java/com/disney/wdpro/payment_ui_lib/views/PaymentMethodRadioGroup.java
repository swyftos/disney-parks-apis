package com.disney.wdpro.payment_ui_lib.views;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.base_payment_lib.PaymentConstants;
import com.disney.wdpro.base_payment_lib.PaymentType;
import com.disney.wdpro.base_payment_lib.PaymentTypeRes;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.payment_ui_lib.manager.MobilePayManager;
import com.disney.wdpro.payment_ui_lib.model.InstallmentPeriod;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.input.validation.EmptyValidator;
import com.disney.wdpro.support.util.Utils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PaymentMethodRadioGroup extends RadioGroup {
    private static final int CONSTANT_OF_ONE = 1;
    private static final String FORMAT_OF_PERCENTAGE = "#.#%";
    private static final String FREE_INTEREST = "0%";
    private static final String PRICE_PATTERN = "0.00";
    private static final int ROUND_DOWN_LENGTH_OF_MONTHLY_PAY = 2;
    private ChoosePeriodsPickerTextField alipayChoosePeriodsText;
    private TextView alipayInterestsText;
    private boolean canAlipayChoosePeriods;
    private boolean canCupChoosePeriods;
    private Context context;
    private ChoosePeriodsPickerTextField cupChoosePeriodsText;
    private TextView cupInterestsText;
    private PaymentType defaultPaymentType;
    private String internationalCardNotice;
    private boolean isSupportInternationalCard;
    private int lastCheckId;
    private OnPaymentMethodChangedListener paymentMethodChangedListener;
    private HashMap<Integer, LinearLayout> paymentTypeHashMap;
    private Map<PaymentType, PaymentTypeRes> paymentTypeResMap;
    private float price;
    private HashMap<Integer, RadioButton> radioButtonHashMap;
    private ArrayList<PaymentType> supportedPaymentTypeList;

    /* JADX INFO: renamed from: com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType;

        static {
            int[] iArr = new int[PaymentType.values().length];
            $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType = iArr;
            try {
                iArr[PaymentType.ALIPAY_HUABEI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[PaymentType.CUP_INSTALLMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface OnPaymentMethodChangedListener {
        void onPaymentMethodChanged(PaymentType paymentType);
    }

    public static /* synthetic */ void $r8$lambda$B6fYUzv1JzL6URMPB_KkhHwyo8I(PaymentMethodRadioGroup paymentMethodRadioGroup, PaymentType paymentType, InstallmentPeriod installmentPeriod) {
        paymentMethodRadioGroup.getClass();
        String strCalculateInterests = paymentMethodRadioGroup.calculateInterests(installmentPeriod.getInstallmentPeriod(), paymentType);
        if (paymentMethodRadioGroup.isAliHuabei(paymentType)) {
            paymentMethodRadioGroup.alipayInterestsText.setText(strCalculateInterests);
        } else if (paymentMethodRadioGroup.isCupInstallment(paymentType)) {
            paymentMethodRadioGroup.cupInterestsText.setText(strCalculateInterests);
        }
    }

    public static /* synthetic */ void $r8$lambda$EToA9HY9YJdsDfFCmnFbNPapsz8(PaymentMethodRadioGroup paymentMethodRadioGroup, TextView textView, PaymentType paymentType, RadioButton radioButton, CompoundButton compoundButton, boolean z) {
        paymentMethodRadioGroup.getClass();
        if (!z) {
            textView.setVisibility(8);
            SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
            return;
        }
        String blockReminder = paymentType.getBlockReminder();
        if (paymentType.isBlocked() && !TextUtils.isEmpty(blockReminder)) {
            textView.setText(blockReminder);
            textView.setVisibility(0);
        }
        for (PaymentType paymentType2 : paymentMethodRadioGroup.supportedPaymentTypeList) {
            if (radioButton.getId() == paymentType2.getPaymentType()) {
                try {
                    paymentMethodRadioGroup.paymentMethodChangedListener.onPaymentMethodChanged(paymentType2);
                    break;
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                }
            }
        }
        int id = radioButton.getId();
        int i = paymentMethodRadioGroup.lastCheckId;
        if (id == i) {
            SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
            return;
        }
        if (paymentMethodRadioGroup.radioButtonHashMap.get(Integer.valueOf(i)) != null) {
            paymentMethodRadioGroup.radioButtonHashMap.get(Integer.valueOf(paymentMethodRadioGroup.lastCheckId)).setChecked(false);
        }
        RadioButton radioButton2 = paymentMethodRadioGroup.radioButtonHashMap.get(Integer.valueOf(radioButton.getId()));
        Objects.requireNonNull(radioButton2);
        radioButton2.setChecked(true);
        paymentMethodRadioGroup.lastCheckId = radioButton.getId();
        SensorsDataAutoTrackHelper.trackViewOnClick(compoundButton);
    }

    /* JADX INFO: renamed from: $r8$lambda$lf9OrU-PLZdgfMnvpaCNr8uud9s, reason: not valid java name */
    public static /* synthetic */ void m2646$r8$lambda$lf9OrUPLZdgfMnvpaCNr8uud9s(PaymentMethodRadioGroup paymentMethodRadioGroup, LinearLayout linearLayout, View view) {
        paymentMethodRadioGroup.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        int id = linearLayout.getId();
        if (id < 0) {
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        } else {
            paymentMethodRadioGroup.radioButtonHashMap.get(Integer.valueOf(id)).setChecked(true);
            SensorsDataAutoTrackHelper.trackViewOnClick(view);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public PaymentMethodRadioGroup(Context context) {
        super(context);
        this.isSupportInternationalCard = true;
        this.context = context;
    }

    public PaymentMethodRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isSupportInternationalCard = true;
        this.context = context;
    }

    private void addPaymentMethodRadioButton(final PaymentType paymentType) {
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.payment_method_option_list_item, (ViewGroup) this, false);
        final LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.payment_type_ll);
        linearLayout.setId(paymentType.getPaymentType());
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodRadioGroup.m2646$r8$lambda$lf9OrUPLZdgfMnvpaCNr8uud9s(this.f$0, linearLayout, view);
            }
        });
        this.paymentTypeHashMap.put(Integer.valueOf(paymentType.getPaymentType()), linearLayout);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.payment_icon_iv);
        if (MobilePayManager.isMobilePay(paymentType)) {
            int mobilePayImage = MobilePayManager.getMobilePayImage();
            if (mobilePayImage != 0) {
                if (MobilePayManager.getMobilePayPaymentType(paymentType).equals(PaymentConstants.XIAOMI_PAYMENT_TYPE)) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
                    layoutParams.width = this.context.getResources().getDimensionPixelSize(R.dimen.payment_icon_xiaomi_width);
                    imageView.setLayoutParams(layoutParams);
                }
                imageView.setImageResource(mobilePayImage);
            }
        } else if (TextUtils.isEmpty(paymentType.getIcon())) {
            imageView.setImageResource(this.paymentTypeResMap.get(paymentType).getDrawableResourceId());
        } else {
            Glide.with(this.context).load(paymentType.getIcon()).into(imageView);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.payment_name_tv);
        if (MobilePayManager.isMobilePay(paymentType)) {
            int mobilePayName = MobilePayManager.getMobilePayName();
            if (mobilePayName != 0) {
                textView.setText(mobilePayName);
            }
        } else if (TextUtils.isEmpty(paymentType.getTitle())) {
            textView.setText(this.paymentTypeResMap.get(paymentType).getNameResourceId());
        } else {
            textView.setText(paymentType.getTitle());
        }
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.union_pay_mark_iv);
        if (paymentType == PaymentType.CUP_QUICKPASS || MobilePayManager.isMobilePay(paymentType)) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        boolean zShouldShowRecommended = shouldShowRecommended(paymentType);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.recommend_label_tv);
        textView2.setVisibility(zShouldShowRecommended ? 0 : 8);
        if (zShouldShowRecommended) {
            textView2.setText(paymentType.getRecommendContent());
        }
        final RadioButton radioButton = (RadioButton) viewInflate.findViewById(R.id.payment_radio_btn);
        radioButton.setChecked(paymentType.isLastSuccess());
        radioButton.setId(paymentType.getPaymentType());
        if (radioButton.isChecked()) {
            this.lastCheckId = radioButton.getId();
        }
        this.radioButtonHashMap.put(Integer.valueOf(paymentType.getPaymentType()), radioButton);
        final TextView textView3 = (TextView) viewInflate.findViewById(R.id.reminder_textview);
        radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PaymentMethodRadioGroup.$r8$lambda$EToA9HY9YJdsDfFCmnFbNPapsz8(this.f$0, textView3, paymentType, radioButton, compoundButton, z);
            }
        });
        if (paymentType.supportInstallment()) {
            showInterests(viewInflate, paymentType.getSupportedPeriods(), paymentType);
        }
        String promotionContent = paymentType.getPromotionContent();
        if (!TextUtils.isEmpty(promotionContent)) {
            showPromotion(viewInflate, promotionContent);
        }
        if (isInternationalCard(paymentType) && !this.isSupportInternationalCard && !TextUtils.isEmpty(this.internationalCardNotice)) {
            viewInflate.setEnabled(false);
            radioButton.setEnabled(false);
            textView.setTextColor(getResources().getColor(com.disney.wdpro.support.R.color.text_disabled));
            textView3.setText(this.internationalCardNotice);
            textView3.setVisibility(0);
        }
        addView(viewInflate);
    }

    private String calculateInterests(String str, PaymentType paymentType) {
        float fFloatValue = Float.valueOf((paymentType.getInstallmentFeeRate() == null || !paymentType.getInstallmentFeeRate().containsKey(str)) ? this.context.getString(R.string.default_interests) : paymentType.getInstallmentFeeRate().get(str)).floatValue();
        String str2 = new DecimalFormat(FORMAT_OF_PERCENTAGE).format(fFloatValue);
        double dIntValue = (this.price * (fFloatValue + 1.0f)) / Integer.valueOf(str).intValue();
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        double dDoubleValue = new BigDecimal(dIntValue).setScale(2, 1).doubleValue();
        if (Utils.isSimplifiedChinese()) {
            return str2.equals(FREE_INTEREST) ? this.context.getString(R.string.installment_interests_free, str, decimalFormat.format(dDoubleValue)) : this.context.getString(R.string.installment_interests, str, decimalFormat.format(dDoubleValue), str2);
        }
        return this.context.getString(R.string.installment_interests, decimalFormat.format(dDoubleValue), str, str2);
    }

    private String getChosenInstallmentPeriod(boolean z, ChoosePeriodsPickerTextField choosePeriodsPickerTextField, String str) {
        return z ? choosePeriodsPickerTextField.getSelectedEntry().getInstallmentPeriod() : str;
    }

    private boolean isAliHuabei(PaymentType paymentType) {
        return PaymentType.ALIPAY_HUABEI.equals(paymentType);
    }

    private boolean isCupInstallment(PaymentType paymentType) {
        return PaymentType.CUP_INSTALLMENT.equals(paymentType);
    }

    private boolean isInternationalCard(PaymentType paymentType) {
        return PaymentType.FOREIGN_CARD.equals(paymentType);
    }

    private boolean shouldShowRecommended(PaymentType paymentType) {
        return paymentType.isRecommend();
    }

    private ChoosePeriodsPickerTextField showChooseInstallmentPeriods(View view, InstallmentPeriod[] installmentPeriodArr, final PaymentType paymentType) {
        ChoosePeriodsPickerTextField choosePeriodsPickerTextField = (ChoosePeriodsPickerTextField) view.findViewById(R.id.choose_installment_periods_text);
        choosePeriodsPickerTextField.showInstallmentPeriodsList(installmentPeriodArr);
        choosePeriodsPickerTextField.setSelectedPeriod(installmentPeriodArr[0].getInstallmentPeriod());
        choosePeriodsPickerTextField.setClearButtonEnable(false);
        choosePeriodsPickerTextField.addValidator(new EmptyValidator());
        PaymentType paymentType2 = this.defaultPaymentType;
        if (paymentType2 != null && paymentType2.equals(paymentType)) {
            choosePeriodsPickerTextField.setVisibility(0);
        }
        choosePeriodsPickerTextField.addOnEntryChangeListener(new PickerTextField.OnSelectionChangeListener() { // from class: com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup$$ExternalSyntheticLambda0
            @Override // com.disney.wdpro.support.input.PickerTextField.OnSelectionChangeListener
            public final void onSelectionChanged(Object obj) {
                PaymentMethodRadioGroup.$r8$lambda$B6fYUzv1JzL6URMPB_KkhHwyo8I(this.f$0, paymentType, (InstallmentPeriod) obj);
            }
        });
        return choosePeriodsPickerTextField;
    }

    private void showChoosePeriodsView(View view, String[] strArr, PaymentType paymentType) {
        InstallmentPeriod[] installmentPeriodArr = new InstallmentPeriod[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            installmentPeriodArr[i] = new InstallmentPeriod(str, str + this.context.getString(R.string.installment_periods_month));
        }
        if (isAliHuabei(paymentType)) {
            this.alipayChoosePeriodsText = showChooseInstallmentPeriods(view, installmentPeriodArr, paymentType);
        } else if (isCupInstallment(paymentType)) {
            this.cupChoosePeriodsText = showChooseInstallmentPeriods(view, installmentPeriodArr, paymentType);
        }
    }

    private void showInterests(View view, String[] strArr, PaymentType paymentType) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        String str = strArr[0];
        if (isAliHuabei(paymentType)) {
            this.alipayInterestsText = showInterestsInfo(view, str, paymentType);
        } else if (isCupInstallment(paymentType)) {
            this.cupInterestsText = showInterestsInfo(view, str, paymentType);
        }
        if (strArr.length > 1) {
            if (isAliHuabei(paymentType)) {
                this.canAlipayChoosePeriods = true;
            } else if (isCupInstallment(paymentType)) {
                this.canCupChoosePeriods = true;
            }
            showChoosePeriodsView(view, strArr, paymentType);
        }
    }

    private TextView showInterestsInfo(View view, String str, PaymentType paymentType) {
        TextView textView = (TextView) view.findViewById(R.id.interests_textview);
        textView.setText(calculateInterests(str, paymentType));
        if (paymentType.supportInstallment()) {
            textView.setVisibility(0);
        }
        return textView;
    }

    private void showPromotion(View view, String str) {
        TextView textView = (TextView) view.findViewById(R.id.promotion_textview);
        if (LanguageChangeManager.INSTANCE.isSimpleChinese(this.context)) {
            textView.setMaxLines(10);
        } else {
            textView.setMaxLines(15);
        }
        textView.setText(str);
        textView.setVisibility(0);
    }

    public void clickPaymentRadioButton(int i) {
        if (i <= 0 || this.paymentTypeHashMap.get(Integer.valueOf(i)) == null) {
            return;
        }
        this.paymentTypeHashMap.get(Integer.valueOf(i)).performClick();
    }

    public void focusOnInterestsView(PaymentType paymentType) {
        if (this.canAlipayChoosePeriods && isAliHuabei(paymentType)) {
            this.alipayInterestsText.requestFocus();
            this.alipayChoosePeriodsText.clearFocus();
        } else if (this.canCupChoosePeriods && isCupInstallment(paymentType)) {
            this.cupInterestsText.requestFocus();
            this.cupChoosePeriodsText.clearFocus();
        }
    }

    public String getChosenInstallmentPeriod(PaymentType paymentType) {
        String string = this.context.getString(R.string.default_installment_period);
        String string2 = this.context.getString(R.string.default_installment_period);
        if (paymentType.getInstallmentFeeRate() != null && paymentType.getInstallmentFeeRate().size() == 1) {
            string2 = paymentType.getInstallmentFeeRate().keySet().iterator().next();
        }
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_payment_lib$PaymentType[paymentType.ordinal()];
        if (i != 1) {
            return i != 2 ? string : getChosenInstallmentPeriod(this.canCupChoosePeriods, this.cupChoosePeriodsText, string2);
        }
        return getChosenInstallmentPeriod(this.canAlipayChoosePeriods, this.alipayChoosePeriodsText, string2);
    }

    public void hideLastItemBottomLine() {
        View viewFindViewById;
        int childCount = getChildCount();
        if (childCount == 0 || (viewFindViewById = getChildAt(childCount - 1).findViewById(R.id.line_bottom)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public boolean initPaymentMethodList(ArrayList<PaymentType> arrayList, PaymentType paymentType, Map<PaymentType, PaymentTypeRes> map, boolean z) {
        return initPaymentMethodList(arrayList, paymentType, map, z, null);
    }

    public boolean initPaymentMethodList(ArrayList<PaymentType> arrayList, PaymentType paymentType, Map<PaymentType, PaymentTypeRes> map, boolean z, BigDecimal bigDecimal) {
        this.supportedPaymentTypeList = arrayList;
        this.defaultPaymentType = paymentType;
        this.paymentTypeResMap = map;
        if (bigDecimal != null) {
            this.price = bigDecimal.floatValue();
        }
        this.radioButtonHashMap = new HashMap<>();
        this.paymentTypeHashMap = new HashMap<>();
        return showPaymentMethodList(z);
    }

    public void setInternationalCardNotice(String str) {
        this.internationalCardNotice = str;
    }

    public void setIsSupportInternationalCard(boolean z) {
        this.isSupportInternationalCard = z;
    }

    public void setPaymentMethodChangedListener(OnPaymentMethodChangedListener onPaymentMethodChangedListener) {
        this.paymentMethodChangedListener = onPaymentMethodChangedListener;
    }

    public boolean showPaymentMethodList(boolean z) {
        removeAllViews();
        boolean z2 = true;
        for (int i = 0; i < this.supportedPaymentTypeList.size(); i++) {
            PaymentType paymentType = this.supportedPaymentTypeList.get(i);
            if (paymentType.supportInstallment() == z && (!MobilePayManager.isMobilePay(paymentType) || MobilePayManager.isSupportMobilePay(getContext()))) {
                addPaymentMethodRadioButton(paymentType);
                z2 = false;
            }
        }
        return z2;
    }
}
