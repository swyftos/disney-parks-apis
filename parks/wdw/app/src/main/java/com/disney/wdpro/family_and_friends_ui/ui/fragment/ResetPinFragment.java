package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.databinding.FragmentPinResetViewBinding;
import com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.family_and_friends_ui.ui.PaymentUtils;
import com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextAccessibilityStatefulBehavior;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.friendsservices.model.Friend;
import com.disney.wdpro.support.dialog.Banner;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.otto.Subscribe;
import com.squareup.picasso.Picasso;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0016J\u0012\u00104\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000106H\u0016J&\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u001a\u0010=\u001a\u0002012\u0006\u0010>\u001a\u0002082\b\u00105\u001a\u0004\u0018\u000106H\u0016J\u0012\u0010?\u001a\u0002012\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u0010@\u001a\u00020AH\u0016J\b\u0010B\u001a\u000201H\u0002J\b\u0010C\u001a\u000201H\u0002J\"\u0010D\u001a\u0002012\u0006\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020A2\b\u0010G\u001a\u0004\u0018\u00010AH\u0002J\b\u0010H\u001a\u000201H\u0002J\u0018\u0010I\u001a\u0002012\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KH\u0002J\u0010\u0010M\u001a\u0002012\u0006\u0010N\u001a\u00020OH\u0007J\u001c\u0010P\u001a\u0002012\b\b\u0001\u0010J\u001a\u00020K2\b\b\u0001\u0010L\u001a\u00020KH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0017\u001a\u0004\b\"\u0010#R\u001b\u0010%\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0017\u001a\u0004\b&\u0010\u0015R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0017\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0017\u001a\u0004\b.\u0010+¨\u0006R"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/base/FriendBaseFragment;", "<init>", "()V", "resetPinManager", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "getResetPinManager", "()Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;", "setResetPinManager", "(Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager;)V", "targetUser", "Lcom/disney/wdpro/friendsservices/model/Friend;", "buttonResetPin", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/GlueTextAccessibilityStatefulBehavior;", "resetPinListener", "Lcom/disney/wdpro/family_and_friends_ui/ui/ResetPinListener;", "binding", "Lcom/disney/wdpro/family_and_friends_ui/databinding/FragmentPinResetViewBinding;", "confirmPinWrapper", "Lcom/google/android/material/textfield/TextInputLayout;", "getConfirmPinWrapper", "()Lcom/google/android/material/textfield/TextInputLayout;", "confirmPinWrapper$delegate", "Lkotlin/Lazy;", "editNewPin", "Lcom/google/android/material/textfield/TextInputEditText;", "getEditNewPin", "()Lcom/google/android/material/textfield/TextInputEditText;", "editNewPin$delegate", "editNewPinConfirmation", "getEditNewPinConfirmation", "editNewPinConfirmation$delegate", "imgAvatar", "Landroid/widget/ImageView;", "getImgAvatar", "()Landroid/widget/ImageView;", "imgAvatar$delegate", "newPinWrapper", "getNewPinWrapper", "newPinWrapper$delegate", "txtFirstName", "Landroid/widget/TextView;", "getTxtFirstName", "()Landroid/widget/TextView;", "txtFirstName$delegate", "txtLastName", "getTxtLastName", "txtLastName$delegate", "onAttach", "", "context", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "getAnalyticsPageName", "", "addTextWatcher", "verifyResetPinButtonAvailability", "loadSelectedUserData", "firstName", "lastName", "avatarURL", "onClickResetPINButton", "showError", AlertDialogFragment.TITLE, "", "message", "onUpdatePinEvent", "event", "Lcom/disney/wdpro/family_and_friends_ui/manager/ResetPinManager$UpdatePinEvent;", "showPinResetErrorDialog", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResetPinFragment extends FriendBaseFragment {

    @NotNull
    public static final String CHARGE_ACCOUNT_ID = "charge_account_id";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String SELECTED_GUEST = "selected_guest";
    private FragmentPinResetViewBinding binding;
    private GlueTextAccessibilityStatefulBehavior buttonResetPin;
    private ResetPinListener resetPinListener;

    @Inject
    public ResetPinManager resetPinManager;
    private Friend targetUser;

    /* JADX INFO: renamed from: confirmPinWrapper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy confirmPinWrapper = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.u1
        public final Object invoke() {
            return ResetPinFragment.confirmPinWrapper_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: editNewPin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy editNewPin = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.v1
        public final Object invoke() {
            return ResetPinFragment.editNewPin_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: editNewPinConfirmation$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy editNewPinConfirmation = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.w1
        public final Object invoke() {
            return ResetPinFragment.editNewPinConfirmation_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: imgAvatar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy imgAvatar = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.x1
        public final Object invoke() {
            return ResetPinFragment.imgAvatar_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: newPinWrapper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy newPinWrapper = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.y1
        public final Object invoke() {
            return ResetPinFragment.newPinWrapper_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: txtFirstName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy txtFirstName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.z1
        public final Object invoke() {
            return ResetPinFragment.txtFirstName_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: txtLastName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy txtLastName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.a2
        public final Object invoke() {
            return ResetPinFragment.txtLastName_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment$Companion;", "", "<init>", "()V", "SELECTED_GUEST", "", "CHARGE_ACCOUNT_ID", "newInstance", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment;", "params", "Landroid/os/Bundle;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResetPinFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResetPinFragment.kt\ncom/disney/wdpro/family_and_friends_ui/ui/fragment/ResetPinFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ResetPinFragment newInstance(@NotNull Bundle params) {
            Intrinsics.checkNotNullParameter(params, "params");
            ResetPinFragment resetPinFragment = new ResetPinFragment();
            resetPinFragment.setArguments(params);
            return resetPinFragment;
        }

        private Companion() {
        }
    }

    private final void addTextWatcher() {
        TextWatcher textWatcher = new TextWatcher() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinFragment$addTextWatcher$watcher$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                Intrinsics.checkNotNullParameter(editable, "editable");
                this.this$0.verifyResetPinButtonAvailability();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
                if (text.length() == 0) {
                    this.this$0.getNewPinWrapper().setErrorEnabled(false);
                    this.this$0.getNewPinWrapper().setError("");
                    this.this$0.getConfirmPinWrapper().setErrorEnabled(false);
                    this.this$0.getConfirmPinWrapper().setError("");
                }
            }
        };
        getEditNewPin().addTextChangedListener(textWatcher);
        getEditNewPinConfirmation().addTextChangedListener(textWatcher);
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.buttonResetPin;
        if (glueTextAccessibilityStatefulBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
            glueTextAccessibilityStatefulBehavior = null;
        }
        glueTextAccessibilityStatefulBehavior.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInputLayout confirmPinWrapper_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.confirmPinWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInputEditText editNewPinConfirmation_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.editNewPinConfirmation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInputEditText editNewPin_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.editNewPin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextInputLayout getConfirmPinWrapper() {
        return (TextInputLayout) this.confirmPinWrapper.getValue();
    }

    private final TextInputEditText getEditNewPin() {
        return (TextInputEditText) this.editNewPin.getValue();
    }

    private final TextInputEditText getEditNewPinConfirmation() {
        return (TextInputEditText) this.editNewPinConfirmation.getValue();
    }

    private final ImageView getImgAvatar() {
        return (ImageView) this.imgAvatar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextInputLayout getNewPinWrapper() {
        return (TextInputLayout) this.newPinWrapper.getValue();
    }

    private final TextView getTxtFirstName() {
        return (TextView) this.txtFirstName.getValue();
    }

    private final TextView getTxtLastName() {
        return (TextView) this.txtLastName.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView imgAvatar_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.imgAvatar;
    }

    private final void loadSelectedUserData(String firstName, String lastName, String avatarURL) {
        getTxtFirstName().setText(firstName);
        getTxtLastName().setText(lastName);
        if (avatarURL == null || avatarURL.length() == 0) {
            getImgAvatar().setImageResource(R.drawable.default_avatar);
        } else {
            Picasso.get().load(avatarURL).placeholder(R.drawable.default_avatar).error(R.drawable.default_avatar).into(getImgAvatar());
        }
    }

    @JvmStatic
    @NotNull
    public static final ResetPinFragment newInstance(@NotNull Bundle bundle) {
        return INSTANCE.newInstance(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextInputLayout newPinWrapper_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.newPinWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickResetPINButton() {
        String strValueOf = String.valueOf(getEditNewPin().getText());
        if (!PaymentUtils.isValidConfirmationPIN(strValueOf, String.valueOf(getEditNewPinConfirmation().getText()))) {
            showError(R.array.pin_reset_title, R.array.error_pin_reset_confirmation_not_matching);
            return;
        }
        if (PaymentUtils.isRepeatedPIN(strValueOf) || PaymentUtils.isSequentialPIN(strValueOf)) {
            showError(R.array.error_pin_reset_generic_title, R.array.error_pin_reset_generic_message);
            return;
        }
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.buttonResetPin;
        Friend friend = null;
        if (glueTextAccessibilityStatefulBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
            glueTextAccessibilityStatefulBehavior = null;
        }
        glueTextAccessibilityStatefulBehavior.setEnabled(false);
        showProgress();
        ResetPinManager resetPinManager = getResetPinManager();
        Friend friend2 = this.targetUser;
        if (friend2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetUser");
        } else {
            friend = friend2;
        }
        resetPinManager.updatePin(friend, strValueOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUpdatePinEvent$lambda$0(ResetPinFragment resetPinFragment, DialogInterface dialogInterface, int i) {
        ResetPinListener resetPinListener = resetPinFragment.resetPinListener;
        if (resetPinListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resetPinListener");
            resetPinListener = null;
        }
        resetPinListener.finishResetPin();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$0(ResetPinFragment resetPinFragment, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        resetPinFragment.onClickResetPINButton();
        return true;
    }

    private final void showError(int title, int message) {
        getNewPinWrapper().setError("");
        getNewPinWrapper().setErrorEnabled(true);
        getConfirmPinWrapper().setError(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), message, new String[0]));
        getConfirmPinWrapper().setErrorEnabled(true);
        showPinResetErrorDialog(title, message);
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.buttonResetPin;
        if (glueTextAccessibilityStatefulBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
            glueTextAccessibilityStatefulBehavior = null;
        }
        glueTextAccessibilityStatefulBehavior.setEnabled(false);
    }

    private final void showPinResetErrorDialog(int title, int message) {
        com.disney.wdpro.support.dialog.g.a aVar = new com.disney.wdpro.support.dialog.g.a(getContext(), h80.m.PermissionDeniedDialogStyle);
        aVar.k(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), title, new String[0]));
        aVar.f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), message, new String[0]));
        aVar.j(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_common_ok, new String[0]), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.s1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ResetPinFragment.showPinResetErrorDialog$lambda$0$0(dialogInterface, i);
            }
        });
        aVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPinResetErrorDialog$lambda$0$0(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView txtFirstName_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.txtFirstName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView txtLastName_delegate$lambda$0(ResetPinFragment resetPinFragment) {
        FragmentPinResetViewBinding fragmentPinResetViewBinding = resetPinFragment.binding;
        if (fragmentPinResetViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBinding = null;
        }
        return fragmentPinResetViewBinding.txtLastName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyResetPinButtonAvailability() {
        boolean z = getEditNewPin().length() == 4 && getEditNewPinConfirmation().length() == 4;
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = null;
        if (!com.disney.wdpro.support.util.b.u(getContext()).w() || z) {
            GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior2 = this.buttonResetPin;
            if (glueTextAccessibilityStatefulBehavior2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
            } else {
                glueTextAccessibilityStatefulBehavior = glueTextAccessibilityStatefulBehavior2;
            }
            glueTextAccessibilityStatefulBehavior.setEnabled(z);
            return;
        }
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        if (getEditNewPin().length() < 4) {
            dVar.k(R.string.accessibility_alert_prefix).m(getString(R.string.new_pin_subtitle_accessible)).m(getString(R.string.error_pin_reset_generic_message));
        }
        if (getEditNewPinConfirmation().length() < 4) {
            dVar.k(R.string.accessibility_alert_prefix).m(getString(R.string.new_pin_confirmation_subtitle_accessible)).m(getString(R.string.error_pin_reset_generic_message));
        }
        if (!Intrinsics.areEqual(String.valueOf(getEditNewPin().getText()), String.valueOf(getEditNewPinConfirmation().getText()))) {
            dVar.k(R.string.accessibility_alert_prefix).m(getString(R.string.error_pin_reset_confirmation_not_matching));
        }
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior3 = this.buttonResetPin;
        if (glueTextAccessibilityStatefulBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
        } else {
            glueTextAccessibilityStatefulBehavior = glueTextAccessibilityStatefulBehavior3;
        }
        String string = dVar.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        glueTextAccessibilityStatefulBehavior.setEnabled(false, string);
    }

    @NotNull
    public String getAnalyticsPageName() {
        String simpleName = ResetPinFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final ResetPinManager getResetPinManager() {
        ResetPinManager resetPinManager = this.resetPinManager;
        if (resetPinManager != null) {
            return resetPinManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resetPinManager");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String avatarLink;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Friend friend = this.targetUser;
        Friend friend2 = null;
        if (friend == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetUser");
            friend = null;
        }
        Avatar avatar = friend.getAvatar();
        if (avatar == null || (avatarLink = avatar.getImageAvatar()) == null) {
            Friend friend3 = this.targetUser;
            if (friend3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("targetUser");
                friend3 = null;
            }
            avatarLink = friend3.getAvatarLink();
        }
        Friend friend4 = this.targetUser;
        if (friend4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetUser");
            friend4 = null;
        }
        String firstName = friend4.getFirstName();
        Friend friend5 = this.targetUser;
        if (friend5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetUser");
        } else {
            friend2 = friend5;
        }
        loadSelectedUserData(firstName, friend2.getLastName(), avatarLink);
        addTextWatcher();
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ResetPinListener activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.ui.ResetPinListener");
        this.resetPinListener = activity;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.di.FriendsUIComponentProvider");
        ((FriendsUIComponentProvider) application).getFriendsComponent().inject(this);
        requireActivity().getOnBackPressedDispatcher().g(this, new androidx.activity.o0() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.ResetPinFragment.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                androidx.fragment.app.r activity = ResetPinFragment.this.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        });
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPinResetViewBinding fragmentPinResetViewBindingInflate = FragmentPinResetViewBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentPinResetViewBindingInflate, "inflate(...)");
        this.binding = fragmentPinResetViewBindingInflate;
        if (fragmentPinResetViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPinResetViewBindingInflate = null;
        }
        return fragmentPinResetViewBindingInflate.getRoot();
    }

    @Subscribe
    public final void onUpdatePinEvent(@NotNull ResetPinManager.UpdatePinEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        hideProgress();
        verifyResetPinButtonAvailability();
        if (event.isSuccess()) {
            new com.disney.wdpro.support.dialog.g.a(getContext(), h80.m.PermissionDeniedDialogStyle).k(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_successfully_title, new String[0])).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_successfully_message, new String[0])).j(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.fnf_common_ok, new String[0]), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.b2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ResetPinFragment.onUpdatePinEvent$lambda$0(this.a, dialogInterface, i);
                }
            }).l();
        } else {
            Banner.from(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_common_error_message, new String[0]), getActivity()).C(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_common_error_title, new String[0])).g().y();
        }
    }

    @Override // com.disney.wdpro.family_and_friends_ui.ui.fragment.base.FriendBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Serializable serializable = requireArguments().getSerializable(SELECTED_GUEST);
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.friendsservices.model.Friend");
        this.targetUser = (Friend) serializable;
        View viewFindViewById = view.findViewById(R.id.button_reset_pin);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.buttonResetPin = new GlueTextAccessibilityStatefulBehavior((TextView) viewFindViewById, ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_button, new String[0]), ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.pin_reset_button_accessible, new String[0]), "");
        getNewPinWrapper().setHint(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.new_pin_subtitle, new String[0]));
        getConfirmPinWrapper().setHint(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.new_pin_confirmation_subtitle, new String[0]));
        getEditNewPin().setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).a(R.string.new_pin_subtitle_accessible).k(R.string.accessibility_required_for_asterisk).p());
        getEditNewPinConfirmation().setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).a(R.string.new_pin_confirmation_subtitle_accessible).k(R.string.accessibility_required_for_asterisk).p());
        getEditNewPinConfirmation().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.c2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return ResetPinFragment.onViewCreated$lambda$0(this.a, textView, i, keyEvent);
            }
        });
        GlueTextAccessibilityStatefulBehavior glueTextAccessibilityStatefulBehavior = this.buttonResetPin;
        if (glueTextAccessibilityStatefulBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buttonResetPin");
            glueTextAccessibilityStatefulBehavior = null;
        }
        glueTextAccessibilityStatefulBehavior.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.ui.fragment.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.onClickResetPINButton();
            }
        });
    }

    public final void setResetPinManager(@NotNull ResetPinManager resetPinManager) {
        Intrinsics.checkNotNullParameter(resetPinManager, "<set-?>");
        this.resetPinManager = resetPinManager;
    }
}
