package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.paymentsui.utils.AddressListExtensionsKt;
import com.disney.wdpro.paymentsui.utils.FragmentUtilsKt;
import com.disney.wdpro.paymentsui.view.AddressAdapter;
import com.disney.wdpro.paymentsui.view.SimpleHorizontalDividerItemDecoration;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddressListCompactFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "", "inject", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "addressListCompactNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "paymentViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Companion", "AddressListCompactNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddressListCompactFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private AddressListCompactNavigationListener addressListCompactNavigationListener;
    private CreditCardEntryViewModel creditCardEntryViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: compiled from: AddressListCompactFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "", "navigateBack", "", "navigateToAddEditAddress", "address", "Lcom/disney/wdpro/payments/models/Address;", "updatePaymentHeader", "title", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface AddressListCompactNavigationListener {
        void navigateBack();

        void navigateToAddEditAddress(Address address);

        void updatePaymentHeader(String title);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getPayViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final ViewModelProvider.Factory getViewModelFactory() throws UninitializedPropertyAccessException {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: compiled from: AddressListCompactFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AddressListCompactFragment newInstance() {
            return new AddressListCompactFragment();
        }
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_address_list_compact, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onActivityCreated(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        AddressListCompactNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof AddressListCompactNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + AddressListCompactNavigationListener.class.getSimpleName());
            }
        } else if (requireActivity() instanceof AddressListCompactNavigationListener) {
            AddressListCompactNavigationListener addressListCompactNavigationListenerRequireActivity = requireActivity();
            if (addressListCompactNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener");
            }
            parentFragment = addressListCompactNavigationListenerRequireActivity;
        } else {
            throw new RuntimeException(getContext() + " must implement " + AddressListCompactNavigationListener.class.getSimpleName());
        }
        AddressListCompactNavigationListener addressListCompactNavigationListener = parentFragment;
        this.addressListCompactNavigationListener = addressListCompactNavigationListener;
        String string = getString(R.string.payment_address_list_section_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.payme…ress_list_section_header)");
        addressListCompactNavigationListener.updatePaymentHeader(string);
        View view = getView();
        if (view != null) {
            RecyclerView recyclerViewFindViewById = view.findViewById(R.id.addressRecyclerView);
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(recyclerViewFindViewById.getContext()));
            recyclerViewFindViewById.setHasFixedSize(true);
            Context context = recyclerViewFindViewById.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            recyclerViewFindViewById.addItemDecoration(new SimpleHorizontalDividerItemDecoration(context));
            AddressListCompactNavigationListener addressListCompactNavigationListener2 = this.addressListCompactNavigationListener;
            CreditCardEntryViewModel creditCardEntryViewModel = null;
            if (addressListCompactNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
                addressListCompactNavigationListener2 = null;
            }
            final AddressAdapter addressAdapter = new AddressAdapter(new AddressListCompactFragment$onActivityCreated$1$1$addressAdapter$1(addressListCompactNavigationListener2));
            recyclerViewFindViewById.setAdapter(addressAdapter);
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                paymentViewModel = null;
            }
            paymentViewModel.getAddressList().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment$$ExternalSyntheticLambda0
                public final void onChanged(Object obj) {
                    AddressListCompactFragment.onActivityCreated$lambda$5$lambda$4$lambda$0(addressAdapter, (List) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel2 = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
            } else {
                creditCardEntryViewModel = creditCardEntryViewModel2;
            }
            creditCardEntryViewModel.getSelectedBillingAddress().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment$$ExternalSyntheticLambda1
                public final void onChanged(Object obj) {
                    AddressListCompactFragment.onActivityCreated$lambda$5$lambda$4$lambda$1(addressAdapter, (Address) obj);
                }
            });
            ((LinearLayout) view.findViewById(R.id.addNewAddressButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment$$ExternalSyntheticLambda2
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddressListCompactFragment.onActivityCreated$lambda$5$lambda$4$lambda$2(this.f$0, view2);
                }
            });
            ((Button) view.findViewById(R.id.selectAddressButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment$$ExternalSyntheticLambda3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws UninitializedPropertyAccessException {
                    AddressListCompactFragment.onActivityCreated$lambda$5$lambda$4$lambda$3(addressAdapter, this, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$5$lambda$4$lambda$0(AddressAdapter addressAdapter, List it) {
        Intrinsics.checkNotNullParameter(addressAdapter, "$addressAdapter");
        Intrinsics.checkNotNullExpressionValue(it, "it");
        addressAdapter.setAddressList(AddressListExtensionsKt.filterAddresses(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$5$lambda$4$lambda$1(AddressAdapter addressAdapter, Address address) {
        Intrinsics.checkNotNullParameter(addressAdapter, "$addressAdapter");
        addressAdapter.setSelectedAddress(address);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$5$lambda$4$lambda$2(AddressListCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AddressListCompactNavigationListener addressListCompactNavigationListener = this$0.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener = null;
        }
        addressListCompactNavigationListener.navigateToAddEditAddress(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onActivityCreated$lambda$5$lambda$4$lambda$3(AddressAdapter addressAdapter, AddressListCompactFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(addressAdapter, "$addressAdapter");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Address selectedAddress = addressAdapter.getSelectedAddress();
        AddressListCompactNavigationListener addressListCompactNavigationListener = null;
        if (selectedAddress != null) {
            CreditCardEntryViewModel creditCardEntryViewModel = this$0.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateAddress(selectedAddress);
        }
        AddressListCompactNavigationListener addressListCompactNavigationListener2 = this$0.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            addressListCompactNavigationListener = addressListCompactNavigationListener2;
        }
        addressListCompactNavigationListener.navigateBack();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void inject() throws UninitializedPropertyAccessException {
        FragmentUtilsKt.getPaymentsComponent(this).inject(this);
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getPayViewModelFactory()).get(PaymentViewModel.class);
    }
}
