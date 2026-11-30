package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.adapters.ProfileAvatarRowDelegateAdapter;
import com.disney.wdpro.profile_ui.adapters.ProfileLandingMainAdapter;
import com.disney.wdpro.profile_ui.adapters.TitleAndIconDelegateAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.ProfileLandingRowItem;
import com.disney.wdpro.profile_ui.utils.ProfileUtils;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.LineDividerItemDecoration;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileViewFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006*\u0002+.\u0018\u0000 52\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onDestroy", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "", "isAnyRowClicked", "Z", "Landroidx/recyclerview/widget/RecyclerView;", "profileLandingRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "profileLandingAdapter", "Lcom/disney/wdpro/profile_ui/adapters/ProfileLandingMainAdapter;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "profileLandingListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "com/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onAvatarRowClickListener$1", "onAvatarRowClickListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onAvatarRowClickListener$1;", "com/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onTextRowClickListener$1", "onTextRowClickListener", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$onTextRowClickListener$1;", "", "getHeaderTitle", "()I", "headerTitle", "Companion", "OnProfileViewListener", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProfileViewFragment extends ProfileBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isAnyRowClicked;

    @Inject
    public ProfileConfiguration profileConfiguration;
    private ProfileLandingMainAdapter profileLandingAdapter;
    private OnProfileViewListener profileLandingListener;
    private RecyclerView profileLandingRecyclerView;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();
    private final ProfileViewFragment$onAvatarRowClickListener$1 onAvatarRowClickListener = new ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$onAvatarRowClickListener$1
        @Override // com.disney.wdpro.profile_ui.adapters.ProfileAvatarRowDelegateAdapter.OnProfileAvatarRowClickListener
        public void onRowClicked() {
            if (this.this$0.isAnyRowClicked) {
                return;
            }
            this.this$0.isAnyRowClicked = true;
            this.this$0.analyticsHelper.trackAction("ChangeAvatar", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
            ProfileViewFragment.OnProfileViewListener onProfileViewListener = this.this$0.profileLandingListener;
            if (onProfileViewListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileLandingListener");
                onProfileViewListener = null;
            }
            onProfileViewListener.showAvatarSelectorEditView();
        }
    };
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
                this.this$0.analyticsHelper.trackAction("EditAccountSettings", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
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
                this.this$0.analyticsHelper.trackAction("MagicBandsandCards", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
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
                this.this$0.analyticsHelper.trackAction(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAYMENT_METHOD_ACTION, AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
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
                this.this$0.analyticsHelper.trackAction("MembershipsAndPasses", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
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
                this.this$0.analyticsHelper.trackAction("MobileDeviceNotifications", AnalyticsConstants.PROFILE_LINK_CATEGORY_CONTEXT_ENTRY);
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

    /* JADX INFO: compiled from: ProfileViewFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$OnProfileViewListener;", "", "showAccountSettingsView", "", "showAvatarSelectorEditView", "showMagicBandsAndCards", "showMembershipsAndPasses", "showPaymentMethodsInformationView", "showPushNotificationPreferences", "showQrCode", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface OnProfileViewListener {
        void showAccountSettingsView();

        void showAvatarSelectorEditView();

        void showMagicBandsAndCards();

        void showMembershipsAndPasses();

        void showPaymentMethodsInformationView();

        void showPushNotificationPreferences();

        void showQrCode();
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        if (getContext() instanceof OnProfileViewListener) {
            KeyEventDispatcher.Component activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.OnProfileViewListener");
            this.profileLandingListener = (OnProfileViewListener) activity;
        } else {
            throw new ClassCastException(getContext() + " must implement OnProfileViewListener");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_profile_view, container, false);
        View viewFindViewById = viewInflate.findViewById(R$id.rv_profile_ui_landing);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addItemDecoration(new LineDividerItemDecoration(recyclerView.getContext(), 16, 16));
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "profileView.findViewById…ntext, 16, 16))\n        }");
        this.profileLandingRecyclerView = recyclerView;
        return viewInflate;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.isAnyRowClicked = false;
        Banner.dismissCurrentBanner();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Profile> singleObserveOn = getProfileManager().getAggregatedProfileAsync().observeOn(AndroidSchedulers.mainThread());
        final Function1<Profile, Unit> function1 = new Function1<Profile, Unit>() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.onResume.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Profile profile) {
                invoke2(profile);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Profile it) {
                ProfileViewFragment profileViewFragment = ProfileViewFragment.this;
                ProfileLandingMainAdapter profileLandingMainAdapter = new ProfileLandingMainAdapter(ProfileViewFragment.this.getProfileConfiguration().getProfileLandingRows().getItems(it.isAdult()), ProfileViewFragment.this.onAvatarRowClickListener, ProfileViewFragment.this.onTextRowClickListener);
                ProfileViewFragment profileViewFragment2 = ProfileViewFragment.this;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                Context contextRequireContext = profileViewFragment2.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                String userFullName = ProfileUtils.getUserFullName(it, contextRequireContext);
                Avatar avatar = it.getAvatar();
                ProfileLandingMainAdapter profileLandingMainAdapter2 = null;
                profileLandingMainAdapter.setAvatarRow(userFullName, avatar != null ? avatar.getImageAvatar() : null);
                Context contextRequireContext2 = profileViewFragment2.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                String userFullNameAccessibility = ProfileUtils.getUserFullNameAccessibility(it, contextRequireContext2);
                Avatar avatar2 = it.getAvatar();
                String imageAvatar = avatar2 != null ? avatar2.getImageAvatar() : null;
                Avatar avatar3 = it.getAvatar();
                profileLandingMainAdapter.updateAvatarRow(userFullName, userFullNameAccessibility, imageAvatar, avatar3 != null ? avatar3.getName() : null);
                profileViewFragment.profileLandingAdapter = profileLandingMainAdapter;
                RecyclerView recyclerView = ProfileViewFragment.this.profileLandingRecyclerView;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingRecyclerView");
                    recyclerView = null;
                }
                ProfileLandingMainAdapter profileLandingMainAdapter3 = ProfileViewFragment.this.profileLandingAdapter;
                if (profileLandingMainAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileLandingAdapter");
                } else {
                    profileLandingMainAdapter2 = profileLandingMainAdapter3;
                }
                recyclerView.setAdapter(profileLandingMainAdapter2);
            }
        };
        Consumer<? super Profile> consumer = new Consumer() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ProfileViewFragment.onResume$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.onResume.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                Banner.Builder builderCancelable = Banner.from(ProfileViewFragment.this.getString(R$string.loading_screen_default_error_message), ProfileViewFragment.this.getActivity()).withNetworkError().cancelable();
                final ProfileViewFragment profileViewFragment = ProfileViewFragment.this;
                builderCancelable.addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment.onResume.2.1
                    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                    public void onErrorBannerRetry(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                    }

                    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
                    public void onErrorBannerDismiss(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        FragmentActivity activity = profileViewFragment.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                    }
                }).show();
                DLog.e(th, "Avatar updating fail", new Object[0]);
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ProfileViewFragment.onResume$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.dispose();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    protected int getHeaderTitle() {
        return R$string.profile_tab_row_my_profile;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "tools/account/profile";
    }

    /* JADX INFO: compiled from: ProfileViewFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileViewFragment;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProfileViewFragment newInstance() {
            return new ProfileViewFragment();
        }
    }
}
