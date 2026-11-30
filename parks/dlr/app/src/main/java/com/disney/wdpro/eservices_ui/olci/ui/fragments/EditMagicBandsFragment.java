package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentEditMagicBandOrderBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditMagicBandsPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016J\u0018\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J \u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u001fH\u0016J\b\u0010%\u001a\u00020\u001fH\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\u0010\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\fH\u0016J\u0006\u0010)\u001a\u00020\u0010J\u0006\u0010*\u001a\u00020\u0010R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditMagicBandsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditMagicBandsView;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditMagicBandsPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditMagicBandsPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditMagicBandsPresenter;)V", "magicBandsOptedOut", "", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditMagicBandOrderBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onResume", "onDestroyView", "setTitleAndContentDescription", "title", "", "contentDescription", "setContent", "intro", "checkBoxText", "continueButtonText", "getAnalyticsPageName", "goBack", "setMagicBandsChecked", "magicBandsOptOut", "trackBackButton", "trackDismissButton", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditMagicBandsFragment extends OlciBaseFragment implements EditMagicBandsView {
    private FragmentEditMagicBandOrderBinding binding;
    private boolean magicBandsOptedOut;

    @Inject
    public EditMagicBandsPresenter presenter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditMagicBandsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditMagicBandsFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EditMagicBandsFragment newInstance() {
            return new EditMagicBandsFragment();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final EditMagicBandsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(EditMagicBandsFragment editMagicBandsFragment, View view) {
        editMagicBandsFragment.getPresenter().onContinueButtonPressed(editMagicBandsFragment.magicBandsOptedOut);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final EditMagicBandsPresenter getPresenter() {
        EditMagicBandsPresenter editMagicBandsPresenter = this.presenter;
        if (editMagicBandsPresenter != null) {
            return editMagicBandsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        ResortCheckInActivity resortCheckInActivity = activity instanceof ResortCheckInActivity ? activity : null;
        if (resortCheckInActivity != null) {
            resortCheckInActivity.goBack();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentEditMagicBandOrderBinding fragmentEditMagicBandOrderBindingInflate = FragmentEditMagicBandOrderBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentEditMagicBandOrderBindingInflate, "inflate(...)");
        fragmentEditMagicBandOrderBindingInflate.requiredMagicBandsCell.setOnCheckedChangeListener(new MagicBandsOptOutUpdate.Listener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.e
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate.Listener
            public final void onCheckedChanged(boolean z) {
                this.a.magicBandsOptedOut = z;
            }
        });
        fragmentEditMagicBandOrderBindingInflate.saveMagicBandButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditMagicBandsFragment.onCreateView$lambda$0$1(this.a, view);
            }
        });
        this.binding = fragmentEditMagicBandOrderBindingInflate;
        UIUtils.hideKeyboardOnViewsTap(requireActivity(), getView());
        FragmentEditMagicBandOrderBinding fragmentEditMagicBandOrderBinding = this.binding;
        if (fragmentEditMagicBandOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditMagicBandOrderBinding = null;
        }
        RelativeLayout root = fragmentEditMagicBandOrderBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView(null);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        super.onResume();
        getPresenter().loadData();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView
    public void setContent(@NotNull String intro, @NotNull String checkBoxText, @NotNull String continueButtonText) {
        Intrinsics.checkNotNullParameter(intro, "intro");
        Intrinsics.checkNotNullParameter(checkBoxText, "checkBoxText");
        Intrinsics.checkNotNullParameter(continueButtonText, "continueButtonText");
        FragmentEditMagicBandOrderBinding fragmentEditMagicBandOrderBinding = this.binding;
        if (fragmentEditMagicBandOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditMagicBandOrderBinding = null;
        }
        fragmentEditMagicBandOrderBinding.requiredMagicBandsCell.setContent(intro, checkBoxText);
        fragmentEditMagicBandOrderBinding.saveMagicBandButton.setText(continueButtonText);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView
    public void setMagicBandsChecked(boolean magicBandsOptOut) {
        this.magicBandsOptedOut = magicBandsOptOut;
        FragmentEditMagicBandOrderBinding fragmentEditMagicBandOrderBinding = this.binding;
        if (fragmentEditMagicBandOrderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditMagicBandOrderBinding = null;
        }
        fragmentEditMagicBandOrderBinding.requiredMagicBandsCell.setChecked(magicBandsOptOut);
    }

    public final void setPresenter(@NotNull EditMagicBandsPresenter editMagicBandsPresenter) {
        Intrinsics.checkNotNullParameter(editMagicBandsPresenter, "<set-?>");
        this.presenter = editMagicBandsPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView, com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView
    public void setTitleAndContentDescription(@NotNull String title, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        super.setTitleAndContentDescription(title, contentDescription);
    }

    public final void trackBackButton() {
        getPresenter().trackMagicBandsEditOrderBackButton();
    }

    public final void trackDismissButton() {
        getPresenter().trackMagicBandsEditOrderDismissButton();
    }
}
