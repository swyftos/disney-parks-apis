package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.settings.PaymentMethodSettings;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodActivity;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFAQFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentMethodModifyFragment;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.view.PaymentRichTextScreenFragment;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclPaymentMethodComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@PaymentMethodScope
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {DclPaymentMethodViewModelModule.class})
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/di/DclPaymentMethodComponent;", "", "providePaymentMethodSettings", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/settings/PaymentMethodSettings;", "inject", "", "paymentMethodActivity", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodActivity;", "paymentMethodFragment", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFragment;", "paymentRichTextScreenFragment", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentRichTextScreenFragment;", "paymentMethodFAQFragment", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodFAQFragment;", "paymentMethodModifyFragment", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/view/PaymentMethodModifyFragment;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclPaymentMethodComponent {
    void inject(PaymentMethodActivity paymentMethodActivity);

    void inject(PaymentMethodFAQFragment paymentMethodFAQFragment);

    void inject(PaymentMethodFragment paymentMethodFragment);

    void inject(PaymentMethodModifyFragment paymentMethodModifyFragment);

    void inject(PaymentRichTextScreenFragment paymentRichTextScreenFragment);

    PaymentMethodSettings providePaymentMethodSettings();
}
