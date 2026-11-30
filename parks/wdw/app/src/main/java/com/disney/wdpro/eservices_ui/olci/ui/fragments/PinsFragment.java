package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentPinsBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.PinsPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.views.PinBaseSection;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.squareup.otto.StickyEventBus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0001<B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u001a\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\u0012\u0010&\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\u001a\u0010(\u001a\u00020\u000e2\b\b\u0001\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0018H\u0016J\u0018\u0010,\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0006\u0010-\u001a\u00020\u0018H\u0016J\u0018\u0010.\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020*2\u0006\u0010/\u001a\u00020\u0018H\u0016J\u001a\u00100\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u00020*H\u0016J\u0010\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u00020*H\u0016J\u001a\u00103\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u00182\u0006\u00101\u001a\u00020*H\u0016J\u0006\u00105\u001a\u00020\u000eJ\u0006\u00106\u001a\u00020\u000eJ\u0018\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u0018H\u0016J\u0010\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u0018H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/PinsView;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/PinsPresenter;)V", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentPinsBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getAnalyticsPageName", "", "onViewCreated", "view", "onDestroyView", "onResume", "onPause", "showError", "textField", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", CallDialogFragment.MESSAGE_ARGS, "changeSaveButtonState", "isEnabled", "", "moveFocusToSaveButton", "removeError", "goBack", "addViewHeader", "headerResourceId", "", "header", "addViewYourPinHeader", "yourPinHeader", "addViewGuestPinHeader", "guestPinHeader", "addView", "position", "removeView", "updateAvatarUrl", "url", "onBackPressed", "onDismiss", "setTitleAndContentDescription", "title", "contentDescription", "setSaveButtonText", "text", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPinsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PinsFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
public final class PinsFragment extends OlciBaseFragment implements PinsView {
    private FragmentPinsBinding binding;

    @Inject
    public PinsPresenter presenter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/PinsFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final PinsFragment newInstance() {
            return new PinsFragment();
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final PinsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$0(PinsFragment pinsFragment, View view) {
        pinsFragment.getPresenter().savePinsAndReturn();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void addView(@Nullable View view, int position) {
        if (view != null) {
            FragmentPinsBinding fragmentPinsBinding = this.binding;
            if (fragmentPinsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentPinsBinding = null;
            }
            fragmentPinsBinding.pinsContainer.addView(view, position);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void addViewGuestPinHeader(int headerResourceId, @NotNull String guestPinHeader) {
        Intrinsics.checkNotNullParameter(guestPinHeader, "guestPinHeader");
        Object systemService = requireActivity().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        AppCompatTextView appCompatTextViewFindViewById = layoutInflater.inflate(headerResourceId, (ViewGroup) fragmentPinsBinding.pinsContainer, true).findViewById(R.id.txt_pins_guest_header);
        Intrinsics.checkNotNullExpressionValue(appCompatTextViewFindViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = appCompatTextViewFindViewById;
        appCompatTextView.setText(guestPinHeader);
        appCompatTextView.setContentDescription(guestPinHeader);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void addViewHeader(int headerResourceId, @NotNull String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        Object systemService = requireActivity().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        AppCompatTextView appCompatTextViewFindViewById = layoutInflater.inflate(headerResourceId, (ViewGroup) fragmentPinsBinding.pinsContainer, true).findViewById(R.id.txt_pins_header);
        Intrinsics.checkNotNullExpressionValue(appCompatTextViewFindViewById, "findViewById(...)");
        appCompatTextViewFindViewById.setText(ConversionUtilsKt.stringToHtml(header));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void addViewYourPinHeader(int headerResourceId, @NotNull String yourPinHeader) {
        Intrinsics.checkNotNullParameter(yourPinHeader, "yourPinHeader");
        Object systemService = requireActivity().getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        AppCompatTextView appCompatTextViewFindViewById = layoutInflater.inflate(headerResourceId, (ViewGroup) fragmentPinsBinding.pinsContainer, true).findViewById(R.id.txt_pins_me_header);
        Intrinsics.checkNotNullExpressionValue(appCompatTextViewFindViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = appCompatTextViewFindViewById;
        appCompatTextView.setText(yourPinHeader);
        appCompatTextView.setContentDescription(yourPinHeader);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void changeSaveButtonState(boolean isEnabled) {
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        fragmentPinsBinding.btnSave.setEnabled(isEnabled);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PinsPresenter getPresenter() {
        PinsPresenter pinsPresenter = this.presenter;
        if (pinsPresenter != null) {
            return pinsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        ResortCheckInActivity resortCheckInActivity = activity instanceof ResortCheckInActivity ? activity : null;
        if (resortCheckInActivity != null) {
            resortCheckInActivity.goBack();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void moveFocusToSaveButton() {
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        fragmentPinsBinding.btnSave.requestFocus();
    }

    public final void onBackPressed() {
        getPresenter().trackPinsBackButton();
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
        FragmentPinsBinding fragmentPinsBindingInflate = FragmentPinsBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentPinsBindingInflate, "inflate(...)");
        fragmentPinsBindingInflate.btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinsFragment.onCreateView$lambda$0$0(this.a, view);
            }
        });
        this.binding = fragmentPinsBindingInflate;
        ConstraintLayout root = fragmentPinsBindingInflate.getRoot();
        UIUtils.hideKeyboardOnViewsTap(getActivity(), root);
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        getPresenter().setView(null);
    }

    public final void onDismiss() {
        getPresenter().trackPinsDismissButton();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onPause() {
        super.onPause();
        PinsPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.unregister(stickyEventBus);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onResume() {
        super.onResume();
        PinsPresenter presenter = getPresenter();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.f) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        presenter.register(stickyEventBus);
        getPresenter().loadData();
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        fragmentPinsBinding.pinsScroll.setAccessibilityTraversalBefore(R.id.btn_save);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getPresenter().setView(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void removeError(@Nullable FloatLabelTextField textField) {
        if (textField != null) {
            textField.displayValidationStatus();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void removeView(int position) {
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        fragmentPinsBinding.pinsContainer.removeViewAt(position);
    }

    public final void setPresenter(@NotNull PinsPresenter pinsPresenter) {
        Intrinsics.checkNotNullParameter(pinsPresenter, "<set-?>");
        this.presenter = pinsPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void setSaveButtonText(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        fragmentPinsBinding.btnSave.setText(text);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment, com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView, com.disney.wdpro.eservices_ui.olci.mvp.view.EditMagicBandsView
    public void setTitleAndContentDescription(@NotNull String title, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        super.setTitleAndContentDescription(title, contentDescription);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void showError(@NotNull FloatLabelTextField textField, @Nullable final String message) {
        Intrinsics.checkNotNullParameter(textField, "textField");
        textField.showOneTimeError(message);
        textField.getEditText().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.PinsFragment.showError.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
                super.onPopulateAccessibilityEvent(host, event);
                host.setContentDescription(message);
            }
        });
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.PinsView
    public void updateAvatarUrl(@Nullable String url, int position) {
        FragmentPinsBinding fragmentPinsBinding = this.binding;
        if (fragmentPinsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinsBinding = null;
        }
        View childAt = fragmentPinsBinding.pinsContainer.getChildAt(position);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.views.PinBaseSection");
        ((PinBaseSection) childAt).updateAvatar(url);
    }
}
