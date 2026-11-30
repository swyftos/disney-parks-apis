package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.views.DLRProgressBar;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileBaseFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\"\u0010\u0011\u001a\u00020\u00108\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u001f\u001a\u00020\u001e8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8UX\u0094\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "accessibilityListener", "Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "getAccessibilityListener", "()Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "setAccessibilityListener", "(Lcom/disney/wdpro/support/accessibility/AccessibilityListener;)V", "Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "snowballHeaderActionsListener", "Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "getSnowballHeaderActionsListener", "()Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "setSnowballHeaderActionsListener", "(Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;)V", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "progressBar", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "", "headerTitle", "I", "getHeaderTitle", "()I", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ProfileBaseFragment extends BaseFragment implements StickyEventListener {
    protected AccessibilityListener accessibilityListener;
    private final int headerTitle = R$string.empty_string;
    protected ProfileManager profileManager;
    private DLRProgressBar progressBar;
    protected SnowballHeaderActionsListener snowballHeaderActionsListener;

    protected final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    protected final void setProfileManager(ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    protected final AccessibilityListener getAccessibilityListener() {
        AccessibilityListener accessibilityListener = this.accessibilityListener;
        if (accessibilityListener != null) {
            return accessibilityListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityListener");
        return null;
    }

    protected final void setAccessibilityListener(AccessibilityListener accessibilityListener) {
        Intrinsics.checkNotNullParameter(accessibilityListener, "<set-?>");
        this.accessibilityListener = accessibilityListener;
    }

    protected final SnowballHeaderActionsListener getSnowballHeaderActionsListener() {
        SnowballHeaderActionsListener snowballHeaderActionsListener = this.snowballHeaderActionsListener;
        if (snowballHeaderActionsListener != null) {
            return snowballHeaderActionsListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderActionsListener");
        return null;
    }

    protected final void setSnowballHeaderActionsListener(SnowballHeaderActionsListener snowballHeaderActionsListener) {
        Intrinsics.checkNotNullParameter(snowballHeaderActionsListener, "<set-?>");
        this.snowballHeaderActionsListener = snowballHeaderActionsListener;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfileManager(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfileManager());
        if (getActivity() instanceof SnowballHeaderActionsListener) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.widget.SnowballHeaderActionsListener");
            setSnowballHeaderActionsListener((SnowballHeaderActionsListener) activity);
            if (getActivity() instanceof AccessibilityListener) {
                KeyEventDispatcher.Component activity2 = getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.support.accessibility.AccessibilityListener");
                setAccessibilityListener((AccessibilityListener) activity2);
                return;
            }
            throw new ClassCastException("Activity must implement AccessibilityListener interface");
        }
        throw new ClassCastException("Activity must implement SnowballHeaderActionsListener interface");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getHeaderTitle() != R$string.empty_string) {
            getSnowballHeaderActionsListener().setScreenTitle(getString(getHeaderTitle()));
            getAccessibilityListener().setScreenTitleContentDescription(getString(getHeaderTitle()));
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        DLRProgressBar dLRProgressBar = new DLRProgressBar(fragmentActivityRequireActivity);
        this.progressBar = dLRProgressBar;
        dLRProgressBar.setCancelable(false);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        DLRProgressBar dLRProgressBar = this.progressBar;
        if (dLRProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dLRProgressBar = null;
        }
        dLRProgressBar.dismiss();
    }

    protected int getHeaderTitle() {
        return this.headerTitle;
    }
}
