package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.adapters.ProfileAvatarRowDelegateAdapter;
import com.disney.wdpro.profile_ui.adapters.ProfileLandingMainAdapter;
import com.disney.wdpro.profile_ui.adapters.TitleAndIconDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.disney.wdpro.profile_ui.notification.presentation.analytics.Constants;
import com.disney.wdpro.profile_ui.ui.viewmodels.ProfileViewModel;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.utils.ProfileUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.i;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0002@C\u0018\u0000 H2\u00020\u0001:\u0002IHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u00198TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u001b¨\u0006J"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "", "observeProfileViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "Lkotlinx/coroutines/l0;", "getCoroutineDispatcher", "()Lkotlinx/coroutines/l0;", "setCoroutineDispatcher", "(Lkotlinx/coroutines/l0;)V", "Landroidx/lifecycle/u1$c;", "viewModelProviderFactory", "Landroidx/lifecycle/u1$c;", "getViewModelProviderFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelProviderFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/profile_ui/ui/viewmodels/ProfileViewModel;", "profileViewModel", "Lcom/disney/wdpro/profile_ui/ui/viewmodels/ProfileViewModel;", "", "isAnyRowClicked", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "profileLandingRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "profileLandingAdapter", "Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "profileLandingListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "com/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onAvatarRowClickListener$1", "onAvatarRowClickListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onAvatarRowClickListener$1;", "com/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onTextRowClickListener$1", "onTextRowClickListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onTextRowClickListener$1;", "getHeaderTitle", "headerTitle", "Companion", "OnProfileViewListener", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileViewFragment extends ProfileBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public l0 coroutineDispatcher;
    private boolean isAnyRowClicked;

    @NotNull
    private final ProfileViewFragment$onAvatarRowClickListener$1 onAvatarRowClickListener = new ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$onAvatarRowClickListener$1
        @Override // com.disney.wdpro.profile_ui.adapters.ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener
        public void onRowClicked() {
            if (this.this$0.isAnyRowClicked) {
                return;
            }
            this.this$0.isAnyRowClicked = true;
            ((f) this.this$0).analyticsHelper.e(AnalyticsConstants.ACTION_CHANGE_AVATAR, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
            ProfileViewFragment.OnProfileViewListener onProfileViewListener = this.this$0.profileLandingListener;
            if (onProfileViewListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                onProfileViewListener = null;
            }
            onProfileViewListener.showAvatarSelectorEditView();
        }
    };

    @NotNull
    private final ProfileViewFragment$onTextRowClickListener$1 onTextRowClickListener = new TitleAndIconDelegateAdapter.OnProfileLandingTextRowClickListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$onTextRowClickListener$1
        @Override // com.disney.wdpro.profile_ui.adapters.TitleAndIconDelegateAdapter.OnProfileLandingTextRowClickListener
        public void onRowClicked(ProfileLandingRowItem profileLandingRow) {
            if (this.this$0.isAnyRowClicked) {
                return;
            }
            this.this$0.isAnyRowClicked = true;
            Intrinsics.checkNotNull(profileLandingRow);
            int actionType = profileLandingRow.getActionType();
            ProfileViewFragment.OnProfileViewListener onProfileViewListener = null;
            if (actionType == 0) {
                ((f) this.this$0).analyticsHelper.e(AnalyticsConstants.ACTION_EDIT_ACCOUNT_SETTINGS, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                ProfileViewFragment.OnProfileViewListener onProfileViewListener2 = this.this$0.profileLandingListener;
                if (onProfileViewListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                } else {
                    onProfileViewListener = onProfileViewListener2;
                }
                onProfileViewListener.showAccountSettingsView();
                return;
            }
            if (actionType == 1) {
                ((f) this.this$0).analyticsHelper.e(AnalyticsConstants.ACTION_MAGICBANDS_AND_CARDS, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                ProfileViewFragment.OnProfileViewListener onProfileViewListener3 = this.this$0.profileLandingListener;
                if (onProfileViewListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                } else {
                    onProfileViewListener = onProfileViewListener3;
                }
                onProfileViewListener.showMagicBandsAndCards();
                return;
            }
            if (actionType == 2) {
                ((f) this.this$0).analyticsHelper.e(AnalyticsConstants.ACTION_EDIT_PAYMENT_METHOD, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                ProfileViewFragment.OnProfileViewListener onProfileViewListener4 = this.this$0.profileLandingListener;
                if (onProfileViewListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                } else {
                    onProfileViewListener = onProfileViewListener4;
                }
                onProfileViewListener.showPaymentMethodsInformationView();
                return;
            }
            if (actionType == 3) {
                ((f) this.this$0).analyticsHelper.e(AnalyticsConstants.ACTION_EDIT_MEMBERSHIPS_AND_PASSES, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                ProfileViewFragment.OnProfileViewListener onProfileViewListener5 = this.this$0.profileLandingListener;
                if (onProfileViewListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                } else {
                    onProfileViewListener = onProfileViewListener5;
                }
                onProfileViewListener.showMembershipsAndPasses();
                return;
            }
            if (actionType == 4) {
                ((f) this.this$0).analyticsHelper.e(Constants.Action.EDIT_PUSH_NOTIFICATION_PREFERENCES, new Map.Entry[]{AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY});
                ProfileViewFragment.OnProfileViewListener onProfileViewListener6 = this.this$0.profileLandingListener;
                if (onProfileViewListener6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                } else {
                    onProfileViewListener = onProfileViewListener6;
                }
                onProfileViewListener.showPushNotificationPreferences();
                return;
            }
            if (actionType != 5) {
                return;
            }
            ProfileViewFragment.OnProfileViewListener onProfileViewListener7 = this.this$0.profileLandingListener;
            if (onProfileViewListener7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
            } else {
                onProfileViewListener = onProfileViewListener7;
            }
            onProfileViewListener.showQrCode();
        }
    };

    @Inject
    public ProfileConfiguration profileConfiguration;
    private ProfileLandingMainAdapter profileLandingAdapter;
    private OnProfileViewListener profileLandingListener;
    private RecyclerView profileLandingRecyclerView;
    private ProfileViewModel profileViewModel;

    @Inject
    public u1.c viewModelProviderFactory;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ProfileViewFragment newInstance() {
            return new ProfileViewFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "", "showAccountSettingsView", "", "showAvatarSelectorEditView", "showMembershipsAndPasses", "showPushNotificationPreferences", "showPaymentMethodsInformationView", "showMagicBandsAndCards", "showQrCode", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnProfileViewListener {
        void showAccountSettingsView();

        void showAvatarSelectorEditView();

        void showMagicBandsAndCards();

        void showMembershipsAndPasses();

        void showPaymentMethodsInformationView();

        void showPushNotificationPreferences();

        void showQrCode();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$onResume$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$onResume$1", f = "ProfileViewFragment.kt", i = {}, l = {153}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0$0(ProfileViewFragment profileViewFragment, Profile profile) {
            ProfileLandingMainAdapter profileLandingMainAdapter = new ProfileLandingMainAdapter(profileViewFragment.getProfileConfiguration().getProfileLandingRows().getItems(profile.isAdult()), profileViewFragment.onAvatarRowClickListener, profileViewFragment.onTextRowClickListener);
            Context contextRequireContext = profileViewFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String userFullName = ProfileUtils.getUserFullName(profile, contextRequireContext);
            Avatar avatar = profile.getAvatar();
            RecyclerView.h hVar = null;
            profileLandingMainAdapter.setAvatarRow(userFullName, avatar != null ? avatar.getImageAvatar() : null);
            Context contextRequireContext2 = profileViewFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            String userFullNameAccessibility = ProfileUtils.getUserFullNameAccessibility(profile, contextRequireContext2);
            Avatar avatar2 = profile.getAvatar();
            String imageAvatar = avatar2 != null ? avatar2.getImageAvatar() : null;
            Avatar avatar3 = profile.getAvatar();
            profileLandingMainAdapter.updateAvatarRow(userFullName, userFullNameAccessibility, imageAvatar, avatar3 != null ? avatar3.getName() : null);
            profileViewFragment.profileLandingAdapter = profileLandingMainAdapter;
            RecyclerView recyclerView = profileViewFragment.profileLandingRecyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingRecyclerView");
                recyclerView = null;
            }
            RecyclerView.h hVar2 = profileViewFragment.profileLandingAdapter;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingAdapter");
            } else {
                hVar = hVar2;
            }
            recyclerView.setAdapter(hVar);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileViewFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProfileManager profileManager = ProfileViewFragment.this.getProfileManager();
                    this.label = 1;
                    obj = profileManager.getAggregatedProfileAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                final ProfileViewFragment profileViewFragment = ProfileViewFragment.this;
                final Profile profile = (Profile) obj;
                profileViewFragment.requireActivity().runOnUiThread(new Runnable() { // from class: com.disney.wdpro.profile_ui.ui.fragments.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProfileViewFragment.AnonymousClass1.invokeSuspend$lambda$0$0(profileViewFragment, profile);
                    }
                });
            } catch (Exception unused) {
                com.disney.wdpro.support.dialog.c.b bVarG = com.disney.wdpro.support.dialog.c.g(ProfileViewFragment.this.getString(R.string.loading_screen_default_error_message), ProfileViewFragment.this.getActivity()).A().g();
                final ProfileViewFragment profileViewFragment2 = ProfileViewFragment.this;
                bVarG.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.onResume.1.2
                    public void onErrorBannerDismiss(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        r activity = profileViewFragment2.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    }

                    public void onErrorBannerRetry(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                    }
                }).y();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void observeProfileViewModel() {
        ProfileViewModel profileViewModel = this.profileViewModel;
        if (profileViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileViewModel");
            profileViewModel = null;
        }
        profileViewModel.getUserMinimumProfile().observe(getViewLifecycleOwner(), new ProfileViewFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.profile_ui.ui.fragments.d
            public final Object invoke(Object obj) {
                return ProfileViewFragment.observeProfileViewModel$lambda$0(this.a, (UserMinimumProfile) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeProfileViewModel$lambda$0(ProfileViewFragment profileViewFragment, UserMinimumProfile userMinimumProfile) {
        ProfileLandingMainAdapter profileLandingMainAdapter = profileViewFragment.profileLandingAdapter;
        if (profileLandingMainAdapter != null && userMinimumProfile != null) {
            if (profileLandingMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingAdapter");
                profileLandingMainAdapter = null;
            }
            Context contextRequireContext = profileViewFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            String userFullName = ProfileUtils.getUserFullName(userMinimumProfile, contextRequireContext);
            Context contextRequireContext2 = profileViewFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            String userFullNameAccessibility = ProfileUtils.getUserFullNameAccessibility(userMinimumProfile, contextRequireContext2);
            Avatar avatar = userMinimumProfile.getAvatar();
            String imageAvatar = avatar != null ? avatar.getImageAvatar() : null;
            Avatar avatar2 = userMinimumProfile.getAvatar();
            profileLandingMainAdapter.updateAvatarRow(userFullName, userFullNameAccessibility, imageAvatar, avatar2 != null ? avatar2.getName() : null);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_PROFILE;
    }

    @NotNull
    public final l0 getCoroutineDispatcher() {
        l0 l0Var = this.coroutineDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coroutineDispatcher");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.profile_tab_row_my_profile, new String[0]);
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final u1.c getViewModelProviderFactory() {
        u1.c cVar = this.viewModelProviderFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelProviderFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.profileViewModel = (ProfileViewModel) new u1(this, getViewModelProviderFactory()).a(ProfileViewModel.class);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        if (getContext() instanceof OnProfileViewListener) {
            OnProfileViewListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener");
            this.profileLandingListener = activity;
        } else {
            throw new ClassCastException(getContext() + " must implement OnProfileViewListener");
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_profile_view, container, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.rv_profile_ui_landing);
        RecyclerView recyclerView = recyclerViewFindViewById;
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new i(recyclerView.getContext(), 16, 16));
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "apply(...)");
        this.profileLandingRecyclerView = recyclerView;
        return viewInflate;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onResume() {
        super.onResume();
        this.isAnyRowClicked = false;
        com.disney.wdpro.support.dialog.c.e();
        kotlinx.coroutines.i.d(f0.a(this), getCoroutineDispatcher(), (r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeProfileViewModel();
    }

    public final void setCoroutineDispatcher(@NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(l0Var, "<set-?>");
        this.coroutineDispatcher = l0Var;
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setViewModelProviderFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelProviderFactory = cVar;
    }
}
