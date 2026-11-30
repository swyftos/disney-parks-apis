package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.Spinner;
import androidx.fragment.app.r;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.ui.views.DLRProgressBar;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 ?2\u00020\u00012\u00020\u0002:\u0001?B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0004¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010 \u001a\u00020\u00072\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\"\u0010\u0004R\"\u0010$\u001a\u00020#8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00109\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020\u00118\u0014X\u0094D¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "showProgress", "", "loaderMessage", "showProgressWithLoaderMessage", "(Ljava/lang/String;)V", "viewToHide", "Lcom/disney/wdpro/support/widget/Loader;", "loader", "showProgressLoader", "(Landroid/view/View;Lcom/disney/wdpro/support/widget/Loader;)V", "viewToShow", "hideProgressLoader", "hideProgress", "enableInputFields", "", "showProgressOnRetry", "showProfileErrorLoadingBanner", "(Z)V", "disableInputFields", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "Lcom/disney/wdpro/support/accessibility/a;", "accessibilityListener", "Lcom/disney/wdpro/support/accessibility/a;", "getAccessibilityListener", "()Lcom/disney/wdpro/support/accessibility/a;", "setAccessibilityListener", "(Lcom/disney/wdpro/support/accessibility/a;)V", "Lcom/disney/wdpro/support/widget/q;", "snowballHeaderActionsListener", "Lcom/disney/wdpro/support/widget/q;", "getSnowballHeaderActionsListener", "()Lcom/disney/wdpro/support/widget/q;", "setSnowballHeaderActionsListener", "(Lcom/disney/wdpro/support/widget/q;)V", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "progressBar", "Lcom/disney/wdpro/profile_ui/ui/views/DLRProgressBar;", "headerTitle", "Ljava/lang/String;", "getHeaderTitle", "()Ljava/lang/String;", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ProfileBaseFragment extends f implements StickyEventListener {

    @NotNull
    public static final String AVATAR_ARG = "profile_avatar";

    @NotNull
    public static final String PROFILE_ARG = "profile";
    protected com.disney.wdpro.support.accessibility.a accessibilityListener;

    @NotNull
    private final String headerTitle = "";
    protected ProfileManager profileManager;
    private DLRProgressBar progressBar;
    protected q snowballHeaderActionsListener;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideProgressLoader$lambda$0(Loader loader, View view, ProfileBaseFragment profileBaseFragment) {
        loader.setVisibility(8);
        loader.clearAnimation();
        view.startAnimation(AnimationUtils.loadAnimation(profileBaseFragment.getActivity(), R.anim.pull_up_from_bottom));
        view.setVisibility(0);
    }

    public static /* synthetic */ void showProfileErrorLoadingBanner$default(ProfileBaseFragment profileBaseFragment, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showProfileErrorLoadingBanner");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        profileBaseFragment.showProfileErrorLoadingBanner(z);
    }

    protected final void disableInputFields() {
        disableViews(new Class[]{AbstractFloatLabelTextField.class, Spinner.class, CheckBox.class});
    }

    protected final void enableInputFields() {
        enableViews(new Class[]{AbstractFloatLabelTextField.class, Spinner.class, CheckBox.class});
    }

    @NotNull
    protected final com.disney.wdpro.support.accessibility.a getAccessibilityListener() {
        com.disney.wdpro.support.accessibility.a aVar = this.accessibilityListener;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityListener");
        return null;
    }

    @NotNull
    protected String getHeaderTitle() {
        return this.headerTitle;
    }

    @NotNull
    protected final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    @NotNull
    protected final q getSnowballHeaderActionsListener() {
        q qVar = this.snowballHeaderActionsListener;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeaderActionsListener");
        return null;
    }

    protected final void hideProgress() {
        DLRProgressBar dLRProgressBar = this.progressBar;
        if (dLRProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dLRProgressBar = null;
        }
        dLRProgressBar.dismiss();
    }

    protected final void hideProgressLoader(@NotNull final View viewToShow, @NotNull final Loader loader) {
        Intrinsics.checkNotNullParameter(viewToShow, "viewToShow");
        Intrinsics.checkNotNullParameter(loader, "loader");
        loader.startAnimation(AnimationUtils.loadAnimation(getActivity(), R.anim.pull_down_to_bottom));
        loader.postDelayed(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.c
            @Override // java.lang.Runnable
            public final void run() {
                ProfileBaseFragment.hideProgressLoader$lambda$0(loader, viewToShow, this);
            }
        }, getResources().getInteger(android.R.integer.config_longAnimTime));
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        setProfileManager(((ProfileUIComponentProvider) application).getProfileUiComponent().getProfileManager());
        if (!(getActivity() instanceof q)) {
            throw new ClassCastException("Activity must implement SnowballHeaderActionsListener interface");
        }
        r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.support.widget.SnowballHeaderActionsListener");
        setSnowballHeaderActionsListener((q) activity);
        if (!(getActivity() instanceof com.disney.wdpro.support.accessibility.a)) {
            throw new ClassCastException("Activity must implement AccessibilityListener interface");
        }
        r activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.disney.wdpro.support.accessibility.AccessibilityListener");
        setAccessibilityListener((com.disney.wdpro.support.accessibility.a) activity2);
    }

    public void onPause() {
        super.onPause();
        DLRProgressBar dLRProgressBar = this.progressBar;
        if (dLRProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dLRProgressBar = null;
        }
        dLRProgressBar.dismiss();
    }

    public void onResume() {
        super.onResume();
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        DLRProgressBar dLRProgressBar = new DLRProgressBar(rVarRequireActivity);
        this.progressBar = dLRProgressBar;
        dLRProgressBar.setCancelable(false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        if (getHeaderTitle().length() > 0) {
            getSnowballHeaderActionsListener().setScreenTitle(getHeaderTitle());
            getAccessibilityListener().setScreenTitleContentDescription(getHeaderTitle());
        }
    }

    protected final void setAccessibilityListener(@NotNull com.disney.wdpro.support.accessibility.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.accessibilityListener = aVar;
    }

    protected final void setProfileManager(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    protected final void setSnowballHeaderActionsListener(@NotNull q qVar) {
        Intrinsics.checkNotNullParameter(qVar, "<set-?>");
        this.snowballHeaderActionsListener = qVar;
    }

    protected final void showProfileErrorLoadingBanner(final boolean showProgressOnRetry) {
        final String userSwid = ((f) this).authenticationManager.getUserSwid();
        if (userSwid != null) {
            Banner.from(ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.profile_error_loading)), ProfileGlueTextUtilsKt.asProfileGlueText(getString(R.string.profile_error_tag)), getActivity()).B().c(new p.d() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment$showProfileErrorLoadingBanner$1$1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    r activity = this.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    if (showProgressOnRetry) {
                        this.showProgress();
                    }
                    this.getProfileManager().fetchProfile(userSwid);
                }
            }).y();
        } else {
            requireActivity().finish();
        }
    }

    protected final void showProgress() {
        DLRProgressBar dLRProgressBar = this.progressBar;
        DLRProgressBar dLRProgressBar2 = null;
        if (dLRProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dLRProgressBar = null;
        }
        dLRProgressBar.setIndeterminate(true);
        DLRProgressBar dLRProgressBar3 = this.progressBar;
        if (dLRProgressBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            dLRProgressBar2 = dLRProgressBar3;
        }
        dLRProgressBar2.show();
    }

    protected void showProgressLoader(@NotNull final View viewToHide, @NotNull final Loader loader) {
        Intrinsics.checkNotNullParameter(viewToHide, "viewToHide");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), R.anim.pull_down_to_bottom);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment$showProgressLoader$1$1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                viewToHide.setVisibility(8);
                viewToHide.clearAnimation();
                loader.startAnimation(AnimationUtils.loadAnimation(this.getActivity(), R.anim.pull_up_from_bottom));
                loader.setVisibility(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        viewToHide.startAnimation(animationLoadAnimation);
    }

    protected final void showProgressWithLoaderMessage(@Nullable String loaderMessage) {
        DLRProgressBar dLRProgressBar = this.progressBar;
        if (dLRProgressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            dLRProgressBar = null;
        }
        dLRProgressBar.setLoaderMessage(loaderMessage);
        showProgress();
    }
}
