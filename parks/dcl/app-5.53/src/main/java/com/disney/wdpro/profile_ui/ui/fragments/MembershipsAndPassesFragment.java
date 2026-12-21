package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.adapters.MembershipsAndPassesAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MembershipsAndPassesFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 I2\u00020\u0001:\u0001IB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00142\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010H\u001a\u00020E8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/service/model/Affiliations;", "userAffiliations", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "guestAffiliations", "", "trackMembershipAndPassesScreenState", "(Lcom/disney/wdpro/service/model/Affiliations;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "event", "onFetchUserAffiliationsData", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;)V", "", "getStickyListenerId", "()Ljava/lang/Void;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "membershipsAndPassesAdapter", "Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "Landroidx/recyclerview/widget/RecyclerView;", "membershipsAndPassesRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "onMembershipLinkClickedListener", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "linkMembershipItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Lcom/disney/wdpro/commons/Time;", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "", "getHeaderTitle", "()I", "headerTitle", "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MembershipsAndPassesFragment extends ProfileBaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private LinkMembershipItem linkMembershipItem;
    private MembershipsAndPassesAdapter membershipsAndPassesAdapter;
    private RecyclerView membershipsAndPassesRecycler;
    private MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener onMembershipLinkClickedListener;

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public ProfilePluginProvider profilePluginProvider;

    @Inject
    public Time time;

    /* JADX INFO: renamed from: getStickyListenerId, reason: collision with other method in class */
    public Void m1157getStickyListenerId() {
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, com.disney.wdpro.sticky.StickyEventListener
    public /* bridge */ /* synthetic */ String getStickyListenerId() {
        return (String) m1157getStickyListenerId();
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final ProfilePluginProvider getProfilePluginProvider() {
        ProfilePluginProvider profilePluginProvider = this.profilePluginProvider;
        if (profilePluginProvider != null) {
            return profilePluginProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profilePluginProvider");
        return null;
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        if (getActivity() instanceof MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener) {
            MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener");
            this.onMembershipLinkClickedListener = activity;
        } else {
            throw new ClassCastException(getActivity() + " must implement OnMembershipLinkClickedListener");
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RecyclerView recyclerViewInflate = inflater.inflate(R$layout.fragment_memberships_and_passes, container, false);
        Intrinsics.checkNotNull(recyclerViewInflate, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = recyclerViewInflate;
        this.membershipsAndPassesRecycler = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesRecycler");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        return recyclerViewInflate;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.linkMembershipItem = getProfilePluginProvider().getLinkMembershipItem();
        String userSwid = this.authenticationManager.getUserSwid();
        MembershipsAndPassesAdapter membershipsAndPassesAdapter = null;
        if (userSwid != null) {
            getProfileManager().loadUserAffiliationsData(userSwid, null);
        }
        getAccessibilityListener().announceScreenName(getString(getProfileConfiguration().getMepConfig().getAccessibilityHeaderText()));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        MembershipLinksDelegateAdapter.OnMembershipLinkClickedListener onMembershipLinkClickedListener = this.onMembershipLinkClickedListener;
        if (onMembershipLinkClickedListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onMembershipLinkClickedListener");
            onMembershipLinkClickedListener = null;
        }
        this.membershipsAndPassesAdapter = new MembershipsAndPassesAdapter(contextRequireContext, onMembershipLinkClickedListener, getProfileConfiguration().getMepConfig());
        RecyclerView recyclerView = this.membershipsAndPassesRecycler;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesRecycler");
            recyclerView = null;
        }
        MembershipsAndPassesAdapter membershipsAndPassesAdapter2 = this.membershipsAndPassesAdapter;
        if (membershipsAndPassesAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
            membershipsAndPassesAdapter2 = null;
        }
        recyclerView.setAdapter(membershipsAndPassesAdapter2);
        MembershipsAndPassesAdapter membershipsAndPassesAdapter3 = this.membershipsAndPassesAdapter;
        if (membershipsAndPassesAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
        } else {
            membershipsAndPassesAdapter = membershipsAndPassesAdapter3;
        }
        membershipsAndPassesAdapter.showLoadingScreen();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    protected int getHeaderTitle() {
        return getProfileConfiguration().getMepConfig().getMepHeaderText();
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "content/profile/membershipandpasses";
    }

    private final void trackMembershipAndPassesScreenState(Affiliations userAffiliations, List<ManagedGuestAffiliation> guestAffiliations) {
        MembershipsAndPassesUtils membershipsAndPassesUtils = MembershipsAndPassesUtils.INSTANCE;
        this.analyticsHelper.trackStateWithSTEM("content/profile/membershipandpasses", MembershipsAndPassesFragment.class.getSimpleName(), MapsKt.mapOf(new Pair[]{TuplesKt.to("primary.affiliations", membershipsAndPassesUtils.getUserAffiliationsTypes(userAffiliations)), TuplesKt.to("link.affiliations", membershipsAndPassesUtils.getManagedGuestsAffiliationsTypes(guestAffiliations)), TuplesKt.to("primary.passtype", membershipsAndPassesUtils.getUserAffiliationsPassTypeAndOrigin(userAffiliations)), TuplesKt.to("link.passtype", membershipsAndPassesUtils.getManagedGuestsAffiliationsPassTypeAndOrigin(guestAffiliations))}));
    }

    @Subscribe
    public final void onFetchUserAffiliationsData(ProfileManager.AffiliationsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LinkMembershipItem linkMembershipItem = this.linkMembershipItem;
        LinkMembershipItem linkMembershipItem2 = null;
        if (linkMembershipItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkMembershipItem");
            linkMembershipItem = null;
        }
        linkMembershipItem.onAffiliationResult(event.getUserAffiliations());
        if (event.isSuccess()) {
            try {
                Profile profileBlockingGet = getProfileManager().getAggregatedProfileAsync().blockingGet();
                MembershipsAndPassesUtils membershipsAndPassesUtils = MembershipsAndPassesUtils.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
                Affiliations userAffiliations = event.getUserAffiliations();
                List<ManagedGuestAffiliation> guestAffiliations = event.getGuestAffiliations();
                List<Avatar> avatarList = event.getAvatarList();
                Intrinsics.checkNotNullExpressionValue(profileBlockingGet, Guest.PROFILE);
                List<MembershipsAndPassesItem> membershipsAndPassesList = membershipsAndPassesUtils.getMembershipsAndPassesList(contextRequireContext, userAffiliations, guestAffiliations, avatarList, profileBlockingGet, getProfileConfiguration().getMepConfig(), getTime());
                MembershipsAndPassesAdapter membershipsAndPassesAdapter = this.membershipsAndPassesAdapter;
                if (membershipsAndPassesAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
                    membershipsAndPassesAdapter = null;
                }
                LinkMembershipItem linkMembershipItem3 = this.linkMembershipItem;
                if (linkMembershipItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkMembershipItem");
                    linkMembershipItem3 = null;
                }
                membershipsAndPassesAdapter.setUserAffiliations(membershipsAndPassesList, linkMembershipItem3);
                Affiliations userAffiliations2 = event.getUserAffiliations();
                Intrinsics.checkNotNull(userAffiliations2);
                trackMembershipAndPassesScreenState(userAffiliations2, event.getGuestAffiliations());
                return;
            } catch (RuntimeException e) {
                DLog.e(e, "Affiliation fetch unsuccessful", new Object[0]);
            }
        }
        MembershipsAndPassesAdapter membershipsAndPassesAdapter2 = this.membershipsAndPassesAdapter;
        if (membershipsAndPassesAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
            membershipsAndPassesAdapter2 = null;
        }
        LinkMembershipItem linkMembershipItem4 = this.linkMembershipItem;
        if (linkMembershipItem4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkMembershipItem");
        } else {
            linkMembershipItem2 = linkMembershipItem4;
        }
        membershipsAndPassesAdapter2.showEmptyScreen(linkMembershipItem2);
        String string = getResources().getString(getProfileConfiguration().getMepConfig().getMepErrorMessage());
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(prof…epConfig.mepErrorMessage)");
        Banner.from(string, "ERROR_MEMBERSHIPS_AND_PASSES_INFO", getActivity()).cancelable().addListener(new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment.onFetchUserAffiliationsData.1
            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                FragmentActivity activity = MembershipsAndPassesFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }).setBannerType(Banner.BannerType.ERROR).show();
    }

    /* JADX INFO: compiled from: MembershipsAndPassesFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment$Companion;", "", "()V", "newInstance", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MembershipsAndPassesFragment newInstance() {
            return new MembershipsAndPassesFragment();
        }
    }
}
