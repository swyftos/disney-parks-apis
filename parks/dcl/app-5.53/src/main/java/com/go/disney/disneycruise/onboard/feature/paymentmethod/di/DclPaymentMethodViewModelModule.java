package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodActivityViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodFAQViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodModifyViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentMethodViewModel;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.viewmodels.PaymentRichTextScreenViewModel;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclPaymentMethodViewModelModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH'J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000fH'J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0011H'J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0013H'¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/di/DclPaymentMethodViewModelModule;", "", "<init>", "()V", "bindViewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryFolio", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/di/DclPaymentMethodViewModelFactory;", "bindPaymentMethodActivityViewModel", "Landroidx/lifecycle/ViewModel;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodActivityViewModel;", "bindPaymentMethodViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodViewModel;", "bindPaymentRichTextScreenViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentRichTextScreenViewModel;", "bindPaymentMethodFAQViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodFAQViewModel;", "bindPaymentMethodModifyViewModel", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/viewmodels/PaymentMethodModifyViewModel;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public abstract class DclPaymentMethodViewModelModule {
    @ViewModelMapKey(key = PaymentMethodActivityViewModel.class)
    @Binds
    public abstract ViewModel bindPaymentMethodActivityViewModel(PaymentMethodActivityViewModel viewModel);

    @ViewModelMapKey(key = PaymentMethodFAQViewModel.class)
    @Binds
    public abstract ViewModel bindPaymentMethodFAQViewModel(PaymentMethodFAQViewModel viewModel);

    @ViewModelMapKey(key = PaymentMethodModifyViewModel.class)
    @Binds
    public abstract ViewModel bindPaymentMethodModifyViewModel(PaymentMethodModifyViewModel viewModel);

    @ViewModelMapKey(key = PaymentMethodViewModel.class)
    @Binds
    public abstract ViewModel bindPaymentMethodViewModel(PaymentMethodViewModel viewModel);

    @ViewModelMapKey(key = PaymentRichTextScreenViewModel.class)
    @Binds
    public abstract ViewModel bindPaymentRichTextScreenViewModel(PaymentRichTextScreenViewModel viewModel);

    @Binds
    public abstract ViewModelProvider.Factory bindViewModelFactory(DclPaymentMethodViewModelFactory factoryFolio);
}
