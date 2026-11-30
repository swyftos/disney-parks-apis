package com.disney.wdpro.paymentsui.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "provider", "<init>", "(Ljavax/inject/Provider;)V", "", "clearViewModel", "()V", "Landroidx/lifecycle/ViewModel;", "T", "Ljava/lang/Class;", "modelClass", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "Ljavax/inject/Provider;", "getProvider", "()Ljavax/inject/Provider;", "", "viewModel", "Ljava/lang/Object;", "getViewModel$dpay_ui_release", "()Ljava/lang/Object;", "setViewModel$dpay_ui_release", "(Ljava/lang/Object;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PaymentViewModelFactory implements ViewModelProvider.Factory {
    private final Provider<PaymentViewModel> provider;
    private Object viewModel;

    public PaymentViewModelFactory(Provider<PaymentViewModel> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.provider = provider;
    }

    public final void clearViewModel() {
        this.viewModel = null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Object obj = this.viewModel;
        if (obj != null) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create$lambda$0");
            T t = (T) obj;
            if (t != null) {
                return t;
            }
        }
        PaymentViewModel paymentViewModel = this.provider.get();
        Intrinsics.checkNotNull(paymentViewModel, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create$lambda$1");
        PaymentViewModel paymentViewModel2 = paymentViewModel;
        this.viewModel = paymentViewModel2;
        Intrinsics.checkNotNull(paymentViewModel2, "null cannot be cast to non-null type T of com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory.create$lambda$1");
        return paymentViewModel2;
    }
}
