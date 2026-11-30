package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.commons.address.ui.AddressFormView;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ReservationAddressModalSection;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentAddressInfoBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditAddressPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.views.OlciAddressFormView;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.disney.wdpro.profile_ui.ui.views.AccessibilityStatefulBehavior;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.support.dialog.Banner;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0017J\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\u0014\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\fH\u0002J\u001a\u0010#\u001a\u00020\u00122\b\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0016J\u0012\u0010(\u001a\u00020\u00122\b\b\u0001\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020\u0012H\u0016J\b\u0010,\u001a\u00020\u0012H\u0016J\b\u0010-\u001a\u00020\u0012H\u0016J\b\u0010.\u001a\u00020\u0012H\u0016J\u0010\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020&H\u0016J\u0018\u00101\u001a\u00020\u00122\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020&H\u0016J\u001a\u00105\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020&H\u0016J\b\u00107\u001a\u00020\u0012H\u0016J\u0006\u00108\u001a\u00020\u0012J\u0006\u00109\u001a\u00020\u0012R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditAddressFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditAddressView;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditAddressPresenter;)V", "billingAddressFormView", "Lcom/disney/wdpro/eservices_ui/olci/ui/views/OlciAddressFormView;", "saveProfileButtonBehavior", "Lcom/disney/wdpro/profile_ui/ui/views/AccessibilityStatefulBehavior;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentAddressInfoBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onDestroyView", "onResume", "onPause", "getAddressFromForm", "Lcom/disney/wdpro/service/model/Address;", "addressForm", "fillFormAddressAndSetListeners", "profileAddress", "countryCode", "", "getAnalyticsPageName", "showErrorBanner", CallDialogFragment.MESSAGE_ARGS, "", "showInvalidAddressBanner", "showNetworkError", "enableSaveButton", "disableSaveButton", "disableSaveButtonWithAccessibilityError", ResortConfigurationModel.ERROR_KEY, "setStaticContent", "reservationAddressModalSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ReservationAddressModalSection;", "continueButtonText", "populateAddressInfo", "address", "goBack", "trackBackButton", "trackDismissButton", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditAddressFragment extends OlciBaseFragment implements EditAddressView {

    @Nullable
    private OlciAddressFormView billingAddressFormView;
    private FragmentAddressInfoBinding binding;

    @Inject
    public EditAddressPresenter presenter;

    @Nullable
    private AccessibilityStatefulBehavior saveProfileButtonBehavior;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditAddressFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditAddressFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EditAddressFragment newInstance() {
            return new EditAddressFragment();
        }

        private Companion() {
        }
    }

    private final void fillFormAddressAndSetListeners(Address profileAddress, String countryCode) {
        OlciAddressFormView olciAddressFormView;
        if (profileAddress != null) {
            OlciAddressFormView olciAddressFormView2 = this.billingAddressFormView;
            if (olciAddressFormView2 != null) {
                olciAddressFormView2.populateWithExistingAddress(profileAddress, countryCode);
            }
        } else if (countryCode.length() != 0 && (olciAddressFormView = this.billingAddressFormView) != null) {
            olciAddressFormView.setCountryField(countryCode);
        }
        OlciAddressFormView olciAddressFormView3 = this.billingAddressFormView;
        if (olciAddressFormView3 != null) {
            getContext();
            olciAddressFormView3.setAddressChangeListener(new AddressFormView.AddressFormChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.EditAddressFragment$fillFormAddressAndSetListeners$1$1$1
                public void onAddressChanged(boolean valid) {
                    EditAddressPresenter presenter = this.this$0.getPresenter();
                    OlciAddressFormView olciAddressFormView4 = this.this$0.billingAddressFormView;
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    presenter.validateFields(olciAddressFormView4, contextRequireContext);
                }
            });
            EditAddressPresenter presenter = getPresenter();
            OlciAddressFormView olciAddressFormView4 = this.billingAddressFormView;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            presenter.validateFields(olciAddressFormView4, contextRequireContext);
        }
    }

    private final Address getAddressFromForm(OlciAddressFormView addressForm) {
        if (addressForm != null) {
            return addressForm.getAddress("BILLING");
        }
        return null;
    }

    @JvmStatic
    @NotNull
    public static final EditAddressFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(EditAddressFragment editAddressFragment, View view) {
        Address addressFromForm = editAddressFragment.getAddressFromForm(editAddressFragment.billingAddressFormView);
        editAddressFragment.getPresenter().updateAddress(addressFromForm);
        editAddressFragment.getPresenter().trackEditAddressContinueButton(addressFromForm != null ? addressFromForm.getPostalCode() : null, addressFromForm != null ? addressFromForm.getStateOrProvince() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$0$1$0(EditAddressFragment editAddressFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        UIUtils.clearFocusAndHideKeyboard(editAddressFragment.getActivity());
        return false;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void disableSaveButton() {
        AccessibilityStatefulBehavior accessibilityStatefulBehavior = this.saveProfileButtonBehavior;
        if (accessibilityStatefulBehavior != null) {
            accessibilityStatefulBehavior.setEnabled(false);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void disableSaveButtonWithAccessibilityError(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, ResortConfigurationModel.ERROR_KEY);
        AccessibilityStatefulBehavior accessibilityStatefulBehavior = this.saveProfileButtonBehavior;
        if (accessibilityStatefulBehavior != null) {
            accessibilityStatefulBehavior.setEnabled(false, error);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void enableSaveButton() {
        AccessibilityStatefulBehavior accessibilityStatefulBehavior = this.saveProfileButtonBehavior;
        if (accessibilityStatefulBehavior != null) {
            accessibilityStatefulBehavior.setEnabled(true);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final EditAddressPresenter getPresenter() {
        EditAddressPresenter editAddressPresenter = this.presenter;
        if (editAddressPresenter != null) {
            return editAddressPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity");
        activity.goBack();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @SuppressLint({"CutPasteId"})
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentAddressInfoBinding fragmentAddressInfoBindingInflate = FragmentAddressInfoBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentAddressInfoBindingInflate, "inflate(...)");
        this.billingAddressFormView = fragmentAddressInfoBindingInflate.billingAddressForm;
        Button button = fragmentAddressInfoBindingInflate.saveProfileButton;
        Intrinsics.checkNotNullExpressionValue(button, "saveProfileButton");
        String string = getString(R.string.empty_string);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AccessibilityStatefulBehavior accessibilityStatefulBehavior = new AccessibilityStatefulBehavior(button, "", "", string);
        this.saveProfileButtonBehavior = accessibilityStatefulBehavior;
        accessibilityStatefulBehavior.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditAddressFragment.onCreateView$lambda$0$0(this.a, view);
            }
        });
        OlciAddressFormView olciAddressFormView = this.billingAddressFormView;
        if (olciAddressFormView != null) {
            olciAddressFormView.hideAddressLineThreeField();
            olciAddressFormView.getZipCodeEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.b
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return EditAddressFragment.onCreateView$lambda$0$1$0(this.a, textView, i, keyEvent);
                }
            });
        }
        this.binding = fragmentAddressInfoBindingInflate;
        ConstraintLayout root = fragmentAddressInfoBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView(null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onPause() {
        super.onPause();
        getPresenter().stopNetworkMonitoring();
        EditAddressPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.unregister(stickyEventBus);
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
    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        super.onResume();
        EditAddressPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.register(stickyEventBus);
        getPresenter().loadData(getActivity());
        getPresenter().startNetworkMonitoring();
        AddressFormView addressFormView = this.billingAddressFormView;
        if (addressFormView != null) {
            addressFormView.setAccessibilityTraversalBefore(R.id.saveProfileButton);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void populateAddressInfo(@Nullable Address address, @NotNull String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        fillFormAddressAndSetListeners(address, countryCode);
    }

    public final void setPresenter(@NotNull EditAddressPresenter editAddressPresenter) {
        Intrinsics.checkNotNullParameter(editAddressPresenter, "<set-?>");
        this.presenter = editAddressPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void setStaticContent(@NotNull ReservationAddressModalSection reservationAddressModalSection, @NotNull String continueButtonText) {
        Intrinsics.checkNotNullParameter(reservationAddressModalSection, "reservationAddressModalSection");
        Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
        super.setTitleAndContentDescription(reservationAddressModalSection.getTitle(), reservationAddressModalSection.getTitleAccessibility());
        FragmentAddressInfoBinding fragmentAddressInfoBinding = this.binding;
        if (fragmentAddressInfoBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentAddressInfoBinding = null;
        }
        fragmentAddressInfoBinding.billingAddressDescription.setText(reservationAddressModalSection.getDescription());
        fragmentAddressInfoBinding.billingAddressRequired.setText(reservationAddressModalSection.getRequiredField());
        fragmentAddressInfoBinding.saveProfileButton.setText(continueButtonText);
        OlciAddressFormView olciAddressFormView = this.billingAddressFormView;
        if (olciAddressFormView != null) {
            olciAddressFormView.setStaticContent(reservationAddressModalSection);
        }
        AccessibilityStatefulBehavior accessibilityStatefulBehavior = this.saveProfileButtonBehavior;
        if (accessibilityStatefulBehavior != null) {
            accessibilityStatefulBehavior.setViewText(continueButtonText);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView, com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void showErrorBanner(int message) {
        new Banner.b(getString(message), "ACCOUNT_SUCCESSFULLY_UPDATED", getActivity()).A().w(Banner.a.ERROR).y();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void showInvalidAddressBanner() {
        showErrorBanner(R.string.billing_address_validation_error);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView, com.disney.wdpro.eservices_ui.olci.mvp.view.EditAddressView
    public void showNetworkError() {
    }

    public final void trackBackButton() {
        getPresenter().trackEditAddressBackButton();
    }

    public final void trackDismissButton() {
        getPresenter().trackEditAddressDismissButton();
    }
}
