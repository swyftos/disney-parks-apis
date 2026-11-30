package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.utils.AddressListExtensionsKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.view.AddressAdapter;
import com.disney.wdpro.paymentsui.view.SimpleHorizontalDividerItemDecoration;
import com.disney.wdpro.paymentsui.viewmodel.CreditCardEntryViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 22\u00020\u0001:\u000223B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "inject", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lrm/k;", "_binding", "Lrm/k;", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "addressListCompactNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "payViewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getPayViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setPayViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "creditCardEntryViewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/CreditCardEntryViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", PaymentsConstants.EXTRA_PAY_VIEWM, "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "getBinding", "()Lrm/k;", "binding", "Companion", "AddressListCompactNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressListCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressListCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n25#2,11:122\n52#2:133\n52#2:134\n1#3:135\n*S KotlinDebug\n*F\n+ 1 AddressListCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment\n*L\n56#1:122,11\n109#1:133\n110#1:134\n*E\n"})
public final class AddressListCompactFragment extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.k _binding;
    private AddressListCompactNavigationListener addressListCompactNavigationListener;
    private CreditCardEntryViewModel creditCardEntryViewModel;

    @Inject
    public PaymentViewModelFactory payViewModelFactory;
    private PaymentViewModel paymentViewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J$\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000eH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$AddressListCompactNavigationListener;", "", "navigateToAddEditAddress", "", "address", "Lcom/disney/wdpro/payments/models/Address;", "updatePaymentHeader", "title", "", "navigateBack", "trackAction", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "contextMap", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddressListCompactNavigationListener {
        void navigateBack();

        void navigateToAddEditAddress(@Nullable Address address);

        void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap);

        void updatePaymentHeader(@NotNull String title);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AddressListCompactFragment newInstance() {
            return new AddressListCompactFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.k get_binding() {
        return this._binding;
    }

    private final void inject() {
        this.creditCardEntryViewModel = (CreditCardEntryViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(CreditCardEntryViewModel.class);
        this.paymentViewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getPayViewModelFactory()).a(PaymentViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0$0$0(AddressListCompactFragment addressListCompactFragment, Address address) {
        Intrinsics.checkNotNullParameter(address, "it");
        AddressListCompactNavigationListener addressListCompactNavigationListener = addressListCompactFragment.addressListCompactNavigationListener;
        AddressListCompactNavigationListener addressListCompactNavigationListener2 = null;
        if (addressListCompactNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener = null;
        }
        addressListCompactNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSelectEditAddressListItem, MapsKt.emptyMap());
        AddressListCompactNavigationListener addressListCompactNavigationListener3 = addressListCompactFragment.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            addressListCompactNavigationListener2 = addressListCompactNavigationListener3;
        }
        addressListCompactNavigationListener2.navigateToAddEditAddress(address);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0$0$1(AddressListCompactFragment addressListCompactFragment) {
        AddressListCompactNavigationListener addressListCompactNavigationListener = addressListCompactFragment.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener = null;
        }
        addressListCompactNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSelectAddressListItem, MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0$2(AddressAdapter addressAdapter, List list) {
        Intrinsics.checkNotNull(list);
        addressAdapter.setAddressList(AddressListExtensionsKt.filterAddresses(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0$4(AddressListCompactFragment addressListCompactFragment, View view) {
        AddressListCompactNavigationListener addressListCompactNavigationListener = addressListCompactFragment.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener = null;
        }
        addressListCompactNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentAddAddressListItem, MapsKt.emptyMap());
        AddressListCompactNavigationListener addressListCompactNavigationListener2 = addressListCompactFragment.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener2 = null;
        }
        addressListCompactNavigationListener2.navigateToAddEditAddress(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0$5(AddressListCompactFragment addressListCompactFragment, AddressAdapter addressAdapter, View view) {
        AddressListCompactNavigationListener addressListCompactNavigationListener = addressListCompactFragment.addressListCompactNavigationListener;
        AddressListCompactNavigationListener addressListCompactNavigationListener2 = null;
        if (addressListCompactNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            addressListCompactNavigationListener = null;
        }
        addressListCompactNavigationListener.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentSelectAddressListItemSave, MapsKt.emptyMap());
        Address selectedAddress = addressAdapter.getSelectedAddress();
        if (selectedAddress != null) {
            CreditCardEntryViewModel creditCardEntryViewModel = addressListCompactFragment.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.updateAddress(selectedAddress);
        }
        AddressListCompactNavigationListener addressListCompactNavigationListener3 = addressListCompactFragment.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            addressListCompactNavigationListener2 = addressListCompactNavigationListener3;
        }
        addressListCompactNavigationListener2.navigateBack();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getPayViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.payViewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        LinearLayout linearLayout;
        Button button;
        TextView textView;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        AddressListCompactNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof AddressListCompactNavigationListener)) {
                throw new RuntimeException("Parent fragment must implement " + AddressListCompactNavigationListener.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof AddressListCompactNavigationListener)) {
                throw new RuntimeException(getContext() + " must implement " + AddressListCompactNavigationListener.class.getSimpleName());
            }
            AddressListCompactNavigationListener addressListCompactNavigationListenerRequireActivity = requireActivity();
            if (addressListCompactNavigationListenerRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener");
            }
            parentFragment = addressListCompactNavigationListenerRequireActivity;
        }
        AddressListCompactNavigationListener addressListCompactNavigationListener = parentFragment;
        this.addressListCompactNavigationListener = addressListCompactNavigationListener;
        addressListCompactNavigationListener.updatePaymentHeader(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_address_list_section_header"));
        rm.k kVar = get_binding();
        if (kVar != null && (textView = kVar.addNewAddressText) != null) {
            textView.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_new_address"));
        }
        rm.k kVar2 = get_binding();
        if (kVar2 != null && (button = kVar2.selectAddressButton) != null) {
            button.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_select_address_button_text"));
        }
        rm.k kVar3 = get_binding();
        if (kVar3 != null && (linearLayout = kVar3.addNewAddressButton) != null) {
            linearLayout.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_add_new_address_button"));
        }
        rm.k kVar4 = get_binding();
        AddressListCompactNavigationListener addressListCompactNavigationListener2 = null;
        if (kVar4 != null) {
            RecyclerView recyclerView = kVar4.addressRecyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.addItemDecoration(new SimpleHorizontalDividerItemDecoration(context));
            final AddressAdapter addressAdapter = new AddressAdapter(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.z5
                public final Object invoke(Object obj) {
                    return AddressListCompactFragment.onActivityCreated$lambda$0$0$0(this.a, (Address) obj);
                }
            }, new Function0() { // from class: com.disney.wdpro.paymentsui.fragments.a6
                public final Object invoke() {
                    return AddressListCompactFragment.onActivityCreated$lambda$0$0$1(this.a);
                }
            });
            recyclerView.setAdapter(addressAdapter);
            PaymentViewModel paymentViewModel = this.paymentViewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException(PaymentsConstants.EXTRA_PAY_VIEWM);
                paymentViewModel = null;
            }
            paymentViewModel.getAddressList().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.b6
                public final void onChanged(Object obj) {
                    AddressListCompactFragment.onActivityCreated$lambda$0$0$2(addressAdapter, (List) obj);
                }
            });
            CreditCardEntryViewModel creditCardEntryViewModel = this.creditCardEntryViewModel;
            if (creditCardEntryViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                creditCardEntryViewModel = null;
            }
            creditCardEntryViewModel.getSelectedBillingAddress().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.c6
                public final void onChanged(Object obj) {
                    addressAdapter.setSelectedAddress((Address) obj);
                }
            });
            kVar4.addNewAddressButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.d6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressListCompactFragment.onActivityCreated$lambda$0$0$4(this.a, view);
                }
            });
            kVar4.selectAddressButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.e6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressListCompactFragment.onActivityCreated$lambda$0$0$5(this.a, addressAdapter, view);
                }
            });
        }
        AddressListCompactNavigationListener addressListCompactNavigationListener3 = this.addressListCompactNavigationListener;
        if (addressListCompactNavigationListener3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            addressListCompactNavigationListener2 = addressListCompactNavigationListener3;
        }
        addressListCompactNavigationListener2.trackAction(PaymentsAnalyticsEvent.CheckoutPaymentAddressList, MapsKt.emptyMap());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.k.c(inflater, container, false);
        rm.k kVar = get_binding();
        if (kVar != null) {
            return kVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setPayViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.payViewModelFactory = paymentViewModelFactory;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
