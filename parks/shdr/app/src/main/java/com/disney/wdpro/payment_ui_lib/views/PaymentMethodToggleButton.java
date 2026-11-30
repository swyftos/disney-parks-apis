package com.disney.wdpro.payment_ui_lib.views;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.payment_ui_lib.di.PaymentComponentProvider;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.PaymentMsg;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class PaymentMethodToggleButton extends LinearLayout {

    @Inject
    ACPUtils acpUtils;
    private Drawable drawable;
    private RadioButton installmentPaymentToggleButton;
    private RadioButton oneTimePaymentToggleButton;
    private PaymentMethodToggleButtonActions paymentMethodToggleButtonActionsListener;

    public interface PaymentMethodToggleButtonActions {
        void onInstallmentPaymentToggleButtonSelected();

        void onOneTimePaymentToggleButtonSelected();
    }

    /* JADX INFO: renamed from: $r8$lambda$GNU8CB6yVL-C3nNL3DQj5H-Ecus, reason: not valid java name */
    public static /* synthetic */ void m2647$r8$lambda$GNU8CB6yVLC3nNL3DQj5HEcus(PaymentMethodToggleButton paymentMethodToggleButton, View view) {
        paymentMethodToggleButton.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        paymentMethodToggleButton.setToggleButtonBgStyle(paymentMethodToggleButton.oneTimePaymentToggleButton, true);
        paymentMethodToggleButton.setToggleButtonBgStyle(paymentMethodToggleButton.installmentPaymentToggleButton, false);
        PaymentMethodToggleButtonActions paymentMethodToggleButtonActions = paymentMethodToggleButton.paymentMethodToggleButtonActionsListener;
        if (paymentMethodToggleButtonActions != null) {
            paymentMethodToggleButtonActions.onOneTimePaymentToggleButtonSelected();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public static /* synthetic */ void $r8$lambda$Jr4qDzlT4gyi3iYabzm_himibt4(PaymentMethodToggleButton paymentMethodToggleButton, View view) {
        paymentMethodToggleButton.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        paymentMethodToggleButton.setToggleButtonBgStyle(paymentMethodToggleButton.oneTimePaymentToggleButton, false);
        paymentMethodToggleButton.setToggleButtonBgStyle(paymentMethodToggleButton.installmentPaymentToggleButton, true);
        PaymentMethodToggleButtonActions paymentMethodToggleButtonActions = paymentMethodToggleButton.paymentMethodToggleButtonActionsListener;
        if (paymentMethodToggleButtonActions != null) {
            paymentMethodToggleButtonActions.onInstallmentPaymentToggleButtonSelected();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    public PaymentMethodToggleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ((PaymentComponentProvider) context.getApplicationContext()).getPaymentComponent().inject(this);
        PaymentMsg paymentMsg = this.acpUtils.getPaymentMsg();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.payment_method_toggle_button, (ViewGroup) this, true);
        this.oneTimePaymentToggleButton = (RadioButton) viewInflate.findViewById(R.id.toggle_button_one_time);
        if (paymentMsg != null && !TextUtils.isEmpty(paymentMsg.getOneTimePayment())) {
            this.oneTimePaymentToggleButton.setText(paymentMsg.getOneTimePayment());
        }
        this.installmentPaymentToggleButton = (RadioButton) viewInflate.findViewById(R.id.toggle_button_installment);
        if (paymentMsg != null && !TextUtils.isEmpty(paymentMsg.getInstallments())) {
            this.installmentPaymentToggleButton.setText(paymentMsg.getInstallments());
        }
        Drawable drawable = getResources().getDrawable(R.drawable.payment_method_toggle_btn_line);
        this.drawable = drawable;
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), this.drawable.getMinimumHeight());
        setToggleButtonBgStyle(this.oneTimePaymentToggleButton, true);
        this.oneTimePaymentToggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodToggleButton.m2647$r8$lambda$GNU8CB6yVLC3nNL3DQj5HEcus(this.f$0, view);
            }
        });
        this.installmentPaymentToggleButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaymentMethodToggleButton.$r8$lambda$Jr4qDzlT4gyi3iYabzm_himibt4(this.f$0, view);
            }
        });
    }

    private void setToggleButtonBgStyle(RadioButton radioButton, boolean z) {
        radioButton.getPaint().setFakeBoldText(z);
        radioButton.setCompoundDrawables(null, null, null, z ? this.drawable : null);
    }

    public void hidePaymentMethodTab() {
        this.oneTimePaymentToggleButton.setVisibility(8);
        this.installmentPaymentToggleButton.setVisibility(8);
    }

    public void setInstallmentToggleChecked(boolean z) {
        if (z) {
            this.installmentPaymentToggleButton.performClick();
        }
    }

    public void setPaymentMethodToggleButtonActionsListener(PaymentMethodToggleButtonActions paymentMethodToggleButtonActions) {
        this.paymentMethodToggleButtonActionsListener = paymentMethodToggleButtonActions;
    }
}
