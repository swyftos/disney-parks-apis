package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentEditServiceYourWayBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayConditionsDescriptionSectionBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.ServiceYourWayRequiredSectionBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditServiceYourWayPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.NavigationHandler;
import com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ServiceYourWayViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.OlciOpenWebLinkListener;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\tJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ServiceYourWayFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ServiceYourWayView;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onActivityCreated", "setContent", "onResume", "onPause", "onDestroyView", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "viewModel", "setViewModel", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;)V", "setServiceYourWayOptIn", "Landroid/net/Uri;", "learnMoreUri", "openWebPage", "(Landroid/net/Uri;)V", "goBack", "Lgp/x;", com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM, "navigateToFinderDetailWithFacility", "(Lgp/x;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "additionalDetailView", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ServiceYourWayConditionsDescriptionSectionBinding;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/ServiceYourWayViewModel;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditServiceYourWayBinding;", "_binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditServiceYourWayBinding;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter;", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditServiceYourWayPresenter;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "olciOpenWebLinkListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ServiceYourWayFragment extends OlciBaseFragment implements ServiceYourWayView {

    @Nullable
    private FragmentEditServiceYourWayBinding _binding;
    private ServiceYourWayConditionsDescriptionSectionBinding additionalDetailView;

    @Nullable
    private OlciOpenWebLinkListener olciOpenWebLinkListener;

    @Inject
    public EditServiceYourWayPresenter presenter;
    private ServiceYourWayViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ServiceYourWayFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ServiceYourWayFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ServiceYourWayFragment newInstance() {
            return new ServiceYourWayFragment();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final ServiceYourWayFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(ServiceYourWayFragment serviceYourWayFragment, ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding, View view) {
        EditServiceYourWayPresenter presenter = serviceYourWayFragment.getPresenter();
        boolean zIsChecked = serviceYourWayRequiredSectionBinding.buttonNoHouseKeeping.isChecked();
        androidx.fragment.app.r rVarRequireActivity = serviceYourWayFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        presenter.updateDailyHousekeeping(zIsChecked, rVarRequireActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$2(ServiceYourWayFragment serviceYourWayFragment, ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding, FragmentEditServiceYourWayBinding fragmentEditServiceYourWayBinding, RadioGroup radioGroup, int i) {
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        ServiceYourWayViewModel serviceYourWayViewModel = serviceYourWayFragment.viewModel;
        if (serviceYourWayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            serviceYourWayViewModel = null;
        }
        if (Intrinsics.areEqual(serviceYourWayViewModel.getHaveReducedDailyHousekeeping(), Boolean.valueOf(serviceYourWayRequiredSectionBinding.buttonNoHouseKeeping.isChecked()))) {
            return;
        }
        fragmentEditServiceYourWayBinding.btnContinue.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$3(ServiceYourWayFragment serviceYourWayFragment, View view) {
        serviceYourWayFragment.getPresenter().onStandardTap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$4(ServiceYourWayFragment serviceYourWayFragment, View view) {
        serviceYourWayFragment.getPresenter().onNoHouseKeepingTap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$5(ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding, ServiceYourWayFragment serviceYourWayFragment, View view) {
        serviceYourWayRequiredSectionBinding.buttonStandardServices.setChecked(true);
        serviceYourWayFragment.getPresenter().onStandardTap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$6(ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding, ServiceYourWayFragment serviceYourWayFragment, View view) {
        serviceYourWayRequiredSectionBinding.buttonNoHouseKeeping.setChecked(true);
        serviceYourWayFragment.getPresenter().onNoHouseKeepingTap();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final EditServiceYourWayPresenter getPresenter() {
        EditServiceYourWayPresenter editServiceYourWayPresenter = this.presenter;
        if (editServiceYourWayPresenter != null) {
            return editServiceYourWayPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void goBack() {
        ResortCheckInActivity resortCheckInActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(resortCheckInActivityRequireActivity, "requireActivity(...)");
        if (resortCheckInActivityRequireActivity instanceof ResortCheckInActivity) {
            resortCheckInActivityRequireActivity.goBack();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void navigateToFinderDetailWithFacility(@NotNull gp.x facility) {
        Intrinsics.checkNotNullParameter(facility, com.disney.wdpro.facilityui.fragments.detail.n.FACILITY_PARAM);
        this.navigationHandler.navigateToFacility(facility);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.olciOpenWebLinkListener = (OlciOpenWebLinkListener) context;
            try {
                this.navigationHandler = (NavigationHandler) context;
            } catch (ClassCastException unused) {
                throw new ClassCastException("Activity must implement NavigationHandler interface");
            }
        } catch (ClassCastException unused2) {
            throw new ClassCastException("Activity must implement OlciOpenWebLinkListener interface");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final FragmentEditServiceYourWayBinding fragmentEditServiceYourWayBindingInflate = FragmentEditServiceYourWayBinding.inflate(inflater, container, false);
        this._binding = fragmentEditServiceYourWayBindingInflate;
        if (fragmentEditServiceYourWayBindingInflate != null) {
            final ServiceYourWayRequiredSectionBinding serviceYourWayRequiredSectionBinding = fragmentEditServiceYourWayBindingInflate.selectSyw;
            Intrinsics.checkNotNullExpressionValue(serviceYourWayRequiredSectionBinding, "selectSyw");
            TextView textView = serviceYourWayRequiredSectionBinding.txtServiceYourWayHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "txtServiceYourWayHeader");
            RadioGroup radioGroup = serviceYourWayRequiredSectionBinding.radioGroupServices;
            Intrinsics.checkNotNullExpressionValue(radioGroup, "radioGroupServices");
            textView.setVisibility(8);
            textView.setImportantForAccessibility(2);
            ServiceYourWayConditionsDescriptionSectionBinding serviceYourWayConditionsDescriptionSectionBindingInflate = ServiceYourWayConditionsDescriptionSectionBinding.inflate(LayoutInflater.from(requireContext()), serviceYourWayRequiredSectionBinding.getRoot(), false);
            Intrinsics.checkNotNullExpressionValue(serviceYourWayConditionsDescriptionSectionBindingInflate, "inflate(...)");
            this.additionalDetailView = serviceYourWayConditionsDescriptionSectionBindingInflate;
            serviceYourWayRequiredSectionBinding.additionalDetailsHeader.e();
            fragmentEditServiceYourWayBindingInflate.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ServiceYourWayFragment.onCreateView$lambda$0$1(this.a, serviceYourWayRequiredSectionBinding, view);
                }
            });
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.h0
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    ServiceYourWayFragment.onCreateView$lambda$0$2(this.a, serviceYourWayRequiredSectionBinding, fragmentEditServiceYourWayBindingInflate, radioGroup2, i);
                }
            });
            serviceYourWayRequiredSectionBinding.buttonStandardServices.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ServiceYourWayFragment.onCreateView$lambda$0$3(this.a, view);
                }
            });
            serviceYourWayRequiredSectionBinding.buttonNoHouseKeeping.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ServiceYourWayFragment.onCreateView$lambda$0$4(this.a, view);
                }
            });
            serviceYourWayRequiredSectionBinding.txtStandardServicesDescription.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ServiceYourWayFragment.onCreateView$lambda$0$5(serviceYourWayRequiredSectionBinding, this, view);
                }
            });
            serviceYourWayRequiredSectionBinding.txtNoHouseKeepingDescription.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ServiceYourWayFragment.onCreateView$lambda$0$6(serviceYourWayRequiredSectionBinding, this, view);
                }
            });
        }
        FragmentEditServiceYourWayBinding fragmentEditServiceYourWayBinding = this._binding;
        if (fragmentEditServiceYourWayBinding != null) {
            return fragmentEditServiceYourWayBinding.getRoot();
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onPause() {
        super.onPause();
        EditServiceYourWayPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.unregister(stickyEventBus);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        super.onResume();
        EditServiceYourWayPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.register(stickyEventBus);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
        EditServiceYourWayPresenter presenter = getPresenter();
        String simpleName = ServiceYourWayFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        presenter.onEditServiceYourWayVisible(simpleName);
        getPresenter().loadData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void openWebPage(@NotNull Uri learnMoreUri) {
        Intrinsics.checkNotNullParameter(learnMoreUri, "learnMoreUri");
        OlciOpenWebLinkListener olciOpenWebLinkListener = this.olciOpenWebLinkListener;
        if (olciOpenWebLinkListener != null) {
            olciOpenWebLinkListener.openWebPage(learnMoreUri);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void setContent() {
    }

    public final void setPresenter(@NotNull EditServiceYourWayPresenter editServiceYourWayPresenter) {
        Intrinsics.checkNotNullParameter(editServiceYourWayPresenter, "<set-?>");
        this.presenter = editServiceYourWayPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void setServiceYourWayOptIn() {
        ServiceYourWayViewModel serviceYourWayViewModel = this.viewModel;
        if (serviceYourWayViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            serviceYourWayViewModel = null;
        }
        Boolean haveReducedDailyHousekeeping = serviceYourWayViewModel.getHaveReducedDailyHousekeeping();
        boolean zBooleanValue = haveReducedDailyHousekeeping != null ? haveReducedDailyHousekeeping.booleanValue() : false;
        FragmentEditServiceYourWayBinding fragmentEditServiceYourWayBinding = this._binding;
        if (fragmentEditServiceYourWayBinding != null) {
            fragmentEditServiceYourWayBinding.selectSyw.buttonStandardServices.setChecked(!zBooleanValue);
            fragmentEditServiceYourWayBinding.selectSyw.buttonNoHouseKeeping.setChecked(zBooleanValue);
            fragmentEditServiceYourWayBinding.btnContinue.setEnabled(false);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.ServiceYourWayView
    public void setViewModel(@NotNull ServiceYourWayViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }
}
