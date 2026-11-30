package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.databinding.FragmentEditNotificationsBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.RoomNotificationFooterBinding;
import com.disney.wdpro.eservices_ui.olci.databinding.RoomNotificationsContentBinding;
import com.disney.wdpro.eservices_ui.olci.mvp.presenter.EditNotificationsPresenter;
import com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.ExpandedCollapsedAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.EditNotificationsViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.interfaces.OlciOpenWebLinkListener;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001IB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010\u001b\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010$\u001a\u00020\u0018H\u0016J\b\u0010%\u001a\u00020\u0018H\u0016J\u001a\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010(\u001a\u00020\u0018H\u0002J\b\u0010)\u001a\u00020\u0018H\u0002J\b\u0010*\u001a\u00020\u0018H\u0002J\b\u0010+\u001a\u00020\u0018H\u0016J\b\u0010,\u001a\u00020\u0018H\u0016J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u0018H\u0016J\u0010\u00100\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u00101\u001a\u00020\u0018H\u0016J\b\u00102\u001a\u00020\u0018H\u0002J\b\u00103\u001a\u00020\u0018H\u0016J\b\u00104\u001a\u00020\u0018H\u0016J\n\u00105\u001a\u0004\u0018\u00010.H\u0016J\n\u00106\u001a\u0004\u0018\u00010.H\u0016J\b\u00107\u001a\u00020\u0018H\u0016J\u0010\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020.H\u0016J\u0010\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020.H\u0016J\b\u0010?\u001a\u00020\u0018H\u0016J\u0010\u0010@\u001a\u00020\u00182\u0006\u0010>\u001a\u00020.H\u0016J\b\u0010A\u001a\u00020\u0018H\u0016J\b\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020CH\u0016J\u0006\u0010E\u001a\u00020\u0018J\u0006\u0010F\u001a\u00020\u0018J\u0013\u0010G\u001a\u00020C*\u0004\u0018\u00010CH\u0002¢\u0006\u0002\u0010HR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditNotificationsFragment;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/OlciBaseFragment;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/EditNotificationsView;", "<init>", "()V", "presenter", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditNotificationsPresenter;", "getPresenter", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditNotificationsPresenter;", "setPresenter", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/EditNotificationsPresenter;)V", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/EditNotificationsViewModel;", "contentView", "Lcom/disney/wdpro/eservices_ui/olci/ui/views/NorgieBodyTextView;", "olciOpenWebLinkListener", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/interfaces/OlciOpenWebLinkListener;", "expandedCollapsedAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/FragmentEditNotificationsBinding;", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "saveEmailOnViewModel", "saveMobileNumberOnViewModel", "onViewCreated", "view", "initListeners", "setUpEmailTextField", "setUpMobileTextField", "onResume", "onDestroyView", "getAnalyticsPageName", "", "goBack", "setViewModel", "populateFields", "setFragmentTitleAndContentDescription", "enableContinueButton", "disableContinueButton", "getEmailNotification", "getMobileNotification", "closeKeyboard", "openPrivacyPolicyWebPage", "privacyUrl", "Landroid/net/Uri;", "setEmail", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "showEmailError", CallDialogFragment.MESSAGE_ARGS, "removeEmailError", "showMobileError", "removeMobileError", "isEmailTextFieldChecked", "", "isMobileTextFieldChecked", "trackBackButton", "trackDismissButton", "nonNullBoolean", "(Ljava/lang/Boolean;)Z", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EditNotificationsFragment extends OlciBaseFragment implements EditNotificationsView {
    private static final long DELAY = 180;
    private FragmentEditNotificationsBinding binding;

    @Nullable
    private NorgieBodyTextView contentView;

    @Nullable
    private ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate;

    @Nullable
    private OlciOpenWebLinkListener olciOpenWebLinkListener;

    @Inject
    public EditNotificationsPresenter presenter;

    @Nullable
    private ResortCommunicationSection resortCommunicationSection;

    @Nullable
    private EditNotificationsViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditNotificationsFragment$Companion;", "", "<init>", "()V", "DELAY", "", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/EditNotificationsFragment;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final EditNotificationsFragment newInstance() {
            return new EditNotificationsFragment();
        }

        private Companion() {
        }
    }

    private final void initListeners() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding2 = null;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        RoomNotificationFooterBinding roomNotificationFooterBinding = fragmentEditNotificationsBinding.enfNotificationContent.rncFooter;
        roomNotificationFooterBinding.rnfRoomNotificationExpandable.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.n
            public final void a(ExpandableView expandableView, boolean z) {
                EditNotificationsFragment.initListeners$lambda$0$0(this.a, expandableView, z);
            }
        });
        roomNotificationFooterBinding.rnfTxtPrivacyPolicy.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditNotificationsFragment.initListeners$lambda$0$1(this.a, view);
            }
        });
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding3 = this.binding;
        if (fragmentEditNotificationsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEditNotificationsBinding2 = fragmentEditNotificationsBinding3;
        }
        fragmentEditNotificationsBinding2.btnContinue.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EditNotificationsFragment.initListeners$lambda$1(this.a, view);
            }
        });
        setUpEmailTextField();
        setUpMobileTextField();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$0(EditNotificationsFragment editNotificationsFragment, ExpandableView expandableView, boolean z) {
        ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate = editNotificationsFragment.expandedCollapsedAccessibilityDelegate;
        if (expandedCollapsedAccessibilityDelegate != null) {
            expandedCollapsedAccessibilityDelegate.setExpanded(!z);
        }
        editNotificationsFragment.getPresenter().onViewNotificationsDetailsToggleChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0$1(EditNotificationsFragment editNotificationsFragment, View view) {
        editNotificationsFragment.getPresenter().onPrivacyPolicyTap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1(EditNotificationsFragment editNotificationsFragment, View view) {
        editNotificationsFragment.getPresenter().saveNotifications();
    }

    @JvmStatic
    @NotNull
    public static final EditNotificationsFragment newInstance() {
        return INSTANCE.newInstance();
    }

    private final boolean nonNullBoolean(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final void setFragmentTitleAndContentDescription() {
        try {
            com.disney.wdpro.support.accessibility.a aVarRequireActivity = requireActivity();
            Intrinsics.checkNotNull(aVarRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.support.accessibility.AccessibilityListener");
            com.disney.wdpro.support.accessibility.a aVar = aVarRequireActivity;
            this.accessibilityListener = aVar;
            aVar.setScreenTitleContentDescription("");
        } catch (ClassCastException unused) {
            throw new ClassCastException("Activity must implement AccessibilityListener interface");
        }
    }

    private final void setUpEmailTextField() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        final RoomNotificationsContentBinding roomNotificationsContentBinding = fragmentEditNotificationsBinding.enfNotificationContent;
        final LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = roomNotificationsContentBinding.rncTextFieldEmail;
        labelTextFieldWithCheckbox.addFocusChangeListener(new LabelTextFieldWithCheckbox.FocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.k
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.FocusChangeListener
            public final void onFocusChanged(boolean z) {
                EditNotificationsFragment.setUpEmailTextField$lambda$0$0$0(this.a, roomNotificationsContentBinding, labelTextFieldWithCheckbox, z);
            }
        });
        labelTextFieldWithCheckbox.addTextWatcher(new LabelTextFieldWithCheckbox.TextChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.l
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.TextChangeListener
            public final void onTextChanged(String str) {
                EditNotificationsFragment.setUpEmailTextField$lambda$0$0$1(this.a, str);
            }
        });
        labelTextFieldWithCheckbox.addCheckboxChangeListener(new LabelTextFieldWithCheckbox.CheckboxChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.m
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.CheckboxChangeListener
            public final void onCheckedChanged(boolean z) {
                EditNotificationsFragment.setUpEmailTextField$lambda$0$0$2(this.a, labelTextFieldWithCheckbox, roomNotificationsContentBinding, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpEmailTextField$lambda$0$0$0(EditNotificationsFragment editNotificationsFragment, RoomNotificationsContentBinding roomNotificationsContentBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, boolean z) {
        if (!z) {
            editNotificationsFragment.getPresenter().emailTextFieldLostFocus(labelTextFieldWithCheckbox.getText(), roomNotificationsContentBinding.rncTextFieldMobile.getText());
            return;
        }
        if (editNotificationsFragment.nonNullBoolean(Boolean.valueOf(roomNotificationsContentBinding.rncTextFieldMobile.isChecked())) && editNotificationsFragment.nonNullBoolean(Boolean.valueOf(roomNotificationsContentBinding.rncTextFieldMobile.isEmpty())) && editNotificationsFragment.nonNullBoolean(Boolean.valueOf(labelTextFieldWithCheckbox.isChecked()))) {
            roomNotificationsContentBinding.rncTextFieldMobile.setChecked(false);
        }
        editNotificationsFragment.getPresenter().onEmailTextChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpEmailTextField$lambda$0$0$1(EditNotificationsFragment editNotificationsFragment, String str) {
        editNotificationsFragment.getPresenter().onEmailTextChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpEmailTextField$lambda$0$0$2(EditNotificationsFragment editNotificationsFragment, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, RoomNotificationsContentBinding roomNotificationsContentBinding, boolean z) {
        if (z) {
            editNotificationsFragment.getPresenter().setNotificationEmail(labelTextFieldWithCheckbox.getText(), editNotificationsFragment.nonNullBoolean(Boolean.valueOf(labelTextFieldWithCheckbox.isChecked())));
        } else {
            UIUtils.clearFocusAndHideKeyboard(editNotificationsFragment.getActivity());
        }
        editNotificationsFragment.getPresenter().onEmailCheckboxChanged();
        editNotificationsFragment.getPresenter().validateNotificationEmailEntry(labelTextFieldWithCheckbox.getText(), editNotificationsFragment.nonNullBoolean(Boolean.valueOf(labelTextFieldWithCheckbox.isChecked())), roomNotificationsContentBinding.rncTextFieldMobile.getText());
    }

    private final void setUpMobileTextField() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        final RoomNotificationsContentBinding roomNotificationsContentBinding = fragmentEditNotificationsBinding.enfNotificationContent;
        final LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = roomNotificationsContentBinding.rncTextFieldMobile;
        labelTextFieldWithCheckbox.addFocusChangeListener(new LabelTextFieldWithCheckbox.FocusChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.g
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.FocusChangeListener
            public final void onFocusChanged(boolean z) {
                EditNotificationsFragment.setUpMobileTextField$lambda$0$0$0(this.a, roomNotificationsContentBinding, labelTextFieldWithCheckbox, z);
            }
        });
        labelTextFieldWithCheckbox.addCheckboxChangeListener(new LabelTextFieldWithCheckbox.CheckboxChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.h
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.CheckboxChangeListener
            public final void onCheckedChanged(boolean z) {
                EditNotificationsFragment.setUpMobileTextField$lambda$0$0$1(this.a, roomNotificationsContentBinding, labelTextFieldWithCheckbox, z);
            }
        });
        EditText editText = labelTextFieldWithCheckbox.getEditText();
        if (editText != null) {
            editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.i
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    return EditNotificationsFragment.setUpMobileTextField$lambda$0$0$2(this.a, textView, i, keyEvent);
                }
            });
        }
        labelTextFieldWithCheckbox.addTextWatcher(new LabelTextFieldWithCheckbox.TextChangeListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.j
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox.TextChangeListener
            public final void onTextChanged(String str) {
                EditNotificationsFragment.setUpMobileTextField$lambda$0$0$3(this.a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpMobileTextField$lambda$0$0$0(EditNotificationsFragment editNotificationsFragment, RoomNotificationsContentBinding roomNotificationsContentBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, boolean z) {
        if (!z) {
            editNotificationsFragment.getPresenter().mobileTextFieldLostFocus(roomNotificationsContentBinding.rncTextFieldEmail.getText(), labelTextFieldWithCheckbox.getText());
        } else if (editNotificationsFragment.nonNullBoolean(Boolean.valueOf(roomNotificationsContentBinding.rncTextFieldEmail.isChecked())) && editNotificationsFragment.nonNullBoolean(Boolean.valueOf(roomNotificationsContentBinding.rncTextFieldEmail.isEmpty())) && editNotificationsFragment.nonNullBoolean(Boolean.valueOf(labelTextFieldWithCheckbox.isChecked()))) {
            roomNotificationsContentBinding.rncTextFieldEmail.setChecked(false);
        } else {
            editNotificationsFragment.getPresenter().mobileTextFieldLostFocus(roomNotificationsContentBinding.rncTextFieldEmail.getText(), labelTextFieldWithCheckbox.getText());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpMobileTextField$lambda$0$0$1(EditNotificationsFragment editNotificationsFragment, RoomNotificationsContentBinding roomNotificationsContentBinding, LabelTextFieldWithCheckbox labelTextFieldWithCheckbox, boolean z) {
        if (z) {
            return;
        }
        editNotificationsFragment.getPresenter().onMobileCheckboxChanged();
        editNotificationsFragment.getPresenter().validateNotificationMobileEntry(roomNotificationsContentBinding.rncTextFieldEmail.getText(), labelTextFieldWithCheckbox.getText());
        UIUtils.clearFocusAndHideKeyboard(editNotificationsFragment.getActivity());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setUpMobileTextField$lambda$0$0$2(EditNotificationsFragment editNotificationsFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        UIUtils.clearFocusAndHideKeyboard(editNotificationsFragment.getActivity());
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpMobileTextField$lambda$0$0$3(EditNotificationsFragment editNotificationsFragment, String str) {
        editNotificationsFragment.getPresenter().onMobileTextChanged();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void closeKeyboard() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        com.disney.wdpro.support.util.v.c(fragmentEditNotificationsBinding.scroll);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void disableContinueButton() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.btnContinue.setEnabled(false);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void enableContinueButton() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.btnContinue.setEnabled(true);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    @Nullable
    public String getEmailNotification() {
        EditNotificationsViewModel editNotificationsViewModel = this.viewModel;
        if (editNotificationsViewModel != null) {
            return editNotificationsViewModel.getEmailNotification();
        }
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    @Nullable
    public String getMobileNotification() {
        EditNotificationsViewModel editNotificationsViewModel = this.viewModel;
        if (editNotificationsViewModel != null) {
            return editNotificationsViewModel.getMobileNotification();
        }
        return null;
    }

    @NotNull
    public final EditNotificationsPresenter getPresenter() {
        EditNotificationsPresenter editNotificationsPresenter = this.presenter;
        if (editNotificationsPresenter != null) {
            return editNotificationsPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void goBack() {
        ResortCheckInActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity");
        activity.goBack();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public boolean isEmailTextFieldChecked() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        return nonNullBoolean(Boolean.valueOf(fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldEmail.isChecked()));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public boolean isMobileTextFieldChecked() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        return nonNullBoolean(Boolean.valueOf(fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldMobile.isChecked()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.olciOpenWebLinkListener = (OlciOpenWebLinkListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException("Activity must implement OlciOpenWebLinkListener interface");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View, com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView] */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.OlciBaseFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentEditNotificationsBinding fragmentEditNotificationsBindingInflate = FragmentEditNotificationsBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentEditNotificationsBindingInflate, "inflate(...)");
        UIUtils.hideKeyboardOnViewsTap(getActivity(), fragmentEditNotificationsBindingInflate.getRoot());
        this.binding = fragmentEditNotificationsBindingInflate;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.expandedCollapsedAccessibilityDelegate = new ExpandedCollapsedAccessibilityDelegate(contextRequireContext);
        ?? norgieBodyTextView = new NorgieBodyTextView(getContext());
        this.contentView = norgieBodyTextView;
        norgieBodyTextView.setId(R.id.txt_notification_details);
        initListeners();
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        ConstraintLayout constraintLayoutM104getRoot = fragmentEditNotificationsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutM104getRoot, "getRoot(...)");
        return constraintLayoutM104getRoot;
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

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void openPrivacyPolicyWebPage(@NotNull Uri privacyUrl) {
        Intrinsics.checkNotNullParameter(privacyUrl, "privacyUrl");
        OlciOpenWebLinkListener olciOpenWebLinkListener = this.olciOpenWebLinkListener;
        if (olciOpenWebLinkListener != null) {
            olciOpenWebLinkListener.openWebPage(privacyUrl);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void populateFields() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding2 = null;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        TextView textView = fragmentEditNotificationsBinding.txtRoomNotificationsIntro;
        EditNotificationsViewModel editNotificationsViewModel = this.viewModel;
        textView.setText(editNotificationsViewModel != null ? editNotificationsViewModel.getNotificationsDescription() : null);
        EditNotificationsViewModel editNotificationsViewModel2 = this.viewModel;
        textView.setContentDescription(editNotificationsViewModel2 != null ? editNotificationsViewModel2.getNotificationsDescription() : null);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding3 = this.binding;
        if (fragmentEditNotificationsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding3 = null;
        }
        RoomNotificationsContentBinding roomNotificationsContentBinding = fragmentEditNotificationsBinding3.enfNotificationContent;
        EditNotificationsViewModel editNotificationsViewModel3 = this.viewModel;
        ResortCommunicationSection resortCommunicationSection = editNotificationsViewModel3 != null ? editNotificationsViewModel3.getResortCommunicationSection() : null;
        this.resortCommunicationSection = resortCommunicationSection;
        roomNotificationsContentBinding.rncTextFieldEmail.setFloatingLabel(resortCommunicationSection != null ? resortCommunicationSection.getEmailPlaceHolder() : null);
        LabelTextFieldWithCheckbox labelTextFieldWithCheckbox = roomNotificationsContentBinding.rncTextFieldEmail;
        EditNotificationsViewModel editNotificationsViewModel4 = this.viewModel;
        labelTextFieldWithCheckbox.setText(editNotificationsViewModel4 != null ? editNotificationsViewModel4.getEmailNotification() : null);
        LabelTextFieldWithCheckbox labelTextFieldWithCheckbox2 = roomNotificationsContentBinding.rncTextFieldMobile;
        ResortCommunicationSection resortCommunicationSection2 = this.resortCommunicationSection;
        labelTextFieldWithCheckbox2.setFloatingLabel(resortCommunicationSection2 != null ? resortCommunicationSection2.getPhonePlaceHolder() : null);
        LabelTextFieldWithCheckbox labelTextFieldWithCheckbox3 = roomNotificationsContentBinding.rncTextFieldMobile;
        EditNotificationsViewModel editNotificationsViewModel5 = this.viewModel;
        labelTextFieldWithCheckbox3.setText(editNotificationsViewModel5 != null ? editNotificationsViewModel5.getMobileNotification() : null);
        AppCompatTextView appCompatTextView = this.contentView;
        if (appCompatTextView != null) {
            EditNotificationsViewModel editNotificationsViewModel6 = this.viewModel;
            appCompatTextView.setText(editNotificationsViewModel6 != null ? editNotificationsViewModel6.getNotificationsTermsConditions() : null);
            appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        ResortCommunicationSection resortCommunicationSection3 = this.resortCommunicationSection;
        String title = resortCommunicationSection3 != null ? resortCommunicationSection3.getTitle() : null;
        if (title == null) {
            title = "";
        }
        ResortCommunicationSection resortCommunicationSection4 = this.resortCommunicationSection;
        String titleAccessibility = resortCommunicationSection4 != null ? resortCommunicationSection4.getTitleAccessibility() : null;
        if (titleAccessibility == null) {
            titleAccessibility = "";
        }
        setTitleAndContentDescription(title, titleAccessibility);
        setFragmentTitleAndContentDescription();
        ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate = this.expandedCollapsedAccessibilityDelegate;
        if (expandedCollapsedAccessibilityDelegate != null) {
            ResortCommunicationSection resortCommunicationSection5 = this.resortCommunicationSection;
            expandedCollapsedAccessibilityDelegate.setTitleTv(resortCommunicationSection5 != null ? resortCommunicationSection5.getAdditionalInformation() : null);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        ResortCommunicationSection resortCommunicationSection6 = this.resortCommunicationSection;
        String mobileInfoAvailability = resortCommunicationSection6 != null ? resortCommunicationSection6.getMobileInfoAvailability() : null;
        ResortCommunicationSection resortCommunicationSection7 = this.resortCommunicationSection;
        String str = String.format("", Arrays.copyOf(new Object[]{mobileInfoAvailability, resortCommunicationSection7 != null ? resortCommunicationSection7.getMobileInfoRates() : null}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        roomNotificationsContentBinding.rncTxtResortArrivalDetail.setText(str);
        roomNotificationsContentBinding.rncTxtResortArrivalDetail.setContentDescription(str);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding4 = this.binding;
        if (fragmentEditNotificationsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding4 = null;
        }
        RoomNotificationFooterBinding roomNotificationFooterBinding = fragmentEditNotificationsBinding4.enfNotificationContent.rncFooter;
        ExpandableView expandableView = roomNotificationFooterBinding.rnfRoomNotificationExpandable;
        ResortCommunicationSection resortCommunicationSection8 = this.resortCommunicationSection;
        expandableView.p(resortCommunicationSection8 != null ? resortCommunicationSection8.getAdditionalInformation() : null, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(requireContext(), R.color.disney_blue), this.contentView, this.expandedCollapsedAccessibilityDelegate);
        roomNotificationFooterBinding.rnfTxtPrivacyPolicy.setContentDescription("");
        TextView textView2 = roomNotificationFooterBinding.rnfTxtPrivacyPolicy;
        ResortCommunicationSection resortCommunicationSection9 = this.resortCommunicationSection;
        textView2.setText(resortCommunicationSection9 != null ? resortCommunicationSection9.getPrivacyPolicy() : null);
        roomNotificationFooterBinding.rnfRoomNotificationExpandable.g();
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding5 = this.binding;
        if (fragmentEditNotificationsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding5 = null;
        }
        Button button = fragmentEditNotificationsBinding5.btnContinue;
        EditNotificationsViewModel editNotificationsViewModel7 = this.viewModel;
        button.setText(editNotificationsViewModel7 != null ? editNotificationsViewModel7.getContinueButtonText() : null);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding6 = this.binding;
        if (fragmentEditNotificationsBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding6 = null;
        }
        fragmentEditNotificationsBinding6.scroll.setAccessibilityTraversalBefore(R.id.btn_continue);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding7 = this.binding;
        if (fragmentEditNotificationsBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentEditNotificationsBinding2 = fragmentEditNotificationsBinding7;
        }
        focusViewForAccessibility(fragmentEditNotificationsBinding2.txtRoomNotificationsIntro, DELAY);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void removeEmailError() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldEmail.displayValidationLabel();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void removeMobileError() {
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldMobile.displayValidationLabel();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void saveEmailOnViewModel() {
        EditNotificationsViewModel editNotificationsViewModel = this.viewModel;
        if (editNotificationsViewModel != null) {
            FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
            if (fragmentEditNotificationsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEditNotificationsBinding = null;
            }
            String text = fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldEmail.getText();
            if (text == null) {
                text = "";
            }
            editNotificationsViewModel.setEmailNotification(text);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void saveMobileNumberOnViewModel() {
        EditNotificationsViewModel editNotificationsViewModel = this.viewModel;
        if (editNotificationsViewModel != null) {
            FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
            if (fragmentEditNotificationsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentEditNotificationsBinding = null;
            }
            String text = fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldMobile.getText();
            if (text == null) {
                text = "";
            }
            editNotificationsViewModel.setMobileNotification(text);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void setEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldEmail.setText(email);
    }

    public final void setPresenter(@NotNull EditNotificationsPresenter editNotificationsPresenter) {
        Intrinsics.checkNotNullParameter(editNotificationsPresenter, "<set-?>");
        this.presenter = editNotificationsPresenter;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void setViewModel(@NotNull EditNotificationsViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void showEmailError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldEmail.showOneTimeError(message);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.view.EditNotificationsView
    public void showMobileError(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, CallDialogFragment.MESSAGE_ARGS);
        FragmentEditNotificationsBinding fragmentEditNotificationsBinding = this.binding;
        if (fragmentEditNotificationsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentEditNotificationsBinding = null;
        }
        fragmentEditNotificationsBinding.enfNotificationContent.rncTextFieldMobile.showOneTimeError(message);
    }

    public final void trackBackButton() {
        getPresenter().trackEditNotificationsBackButton();
    }

    public final void trackDismissButton() {
        getPresenter().trackEditNotificationsDismissButton();
    }
}
