package com.disney.wdpro.profile_ui.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileBannerConstant;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.adapters.MembershipLinksDelegateAdapter;
import com.disney.wdpro.profile_ui.adapters.MembershipsAndPassesAdapter;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import com.disney.wdpro.profile_ui.model.adapter_items.LinkMembershipItem;
import com.disney.wdpro.profile_ui.model.adapter_items.MembershipsAndPassesItem;
import com.disney.wdpro.profile_ui.utils.MembershipsAndPassesUtils;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.service.model.Affiliations;
import com.disney.wdpro.service.model.ManagedGuestAffiliation;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0007H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u001d¨\u0006K"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseFragment;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "Lcom/disney/wdpro/service/model/Affiliations;", "userAffiliations", "", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "guestAffiliations", "", "trackMembershipAndPassesScreenState", "(Lcom/disney/wdpro/service/model/Affiliations;Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;", "event", "onFetchUserAffiliationsData", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$AffiliationsEvent;)V", "", "getStickyListenerId", "()Ljava/lang/Void;", "Landroidx/recyclerview/widget/RecyclerView;", "getInsetTargetViews", "()Ljava/util/List;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "membershipsAndPassesAdapter", "Lcom/disney/wdpro/profile_ui/adapters/MembershipsAndPassesAdapter;", "membershipsAndPassesRecycler", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "onMembershipLinkClickedListener", "Lcom/disney/wdpro/profile_ui/adapters/MembershipLinksDelegateAdapter$OnMembershipLinkClickedListener;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "linkMembershipItem", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "profilePluginProvider", "Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "getProfilePluginProvider", "()Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;", "setProfilePluginProvider", "(Lcom/disney/wdpro/profile_ui/manager/ProfilePluginProvider;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "getHeaderTitle", "headerTitle", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MembershipsAndPassesFragment extends ProfileBaseFragment implements b0 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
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
    public x time;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/profile_ui/ui/fragments/MembershipsAndPassesFragment;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MembershipsAndPassesFragment newInstance() {
            return new MembershipsAndPassesFragment();
        }

        private Companion() {
        }
    }

    private final void trackMembershipAndPassesScreenState(Affiliations userAffiliations, List<ManagedGuestAffiliation> guestAffiliations) {
        MembershipsAndPassesUtils membershipsAndPassesUtils = MembershipsAndPassesUtils.INSTANCE;
        ((f) this).analyticsHelper.d(AnalyticsConstants.STATE_MEMBERSHIPS_AND_PASSES, MembershipsAndPassesFragment.class.getSimpleName(), MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsConstants.PRIMARY_AFFILIATIONS, membershipsAndPassesUtils.getUserAffiliationsTypes(userAffiliations)), TuplesKt.to(AnalyticsConstants.LINK_AFFILIATIONS, membershipsAndPassesUtils.getManagedGuestsAffiliationsTypes(guestAffiliations)), TuplesKt.to(AnalyticsConstants.PRIMARY_PASS_TYPE, membershipsAndPassesUtils.getUserAffiliationsPassTypeAndOrigin(userAffiliations)), TuplesKt.to(AnalyticsConstants.LINK_PASS_TYPE, membershipsAndPassesUtils.getManagedGuestsAffiliationsPassTypeAndOrigin(guestAffiliations))}));
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.STATE_MEMBERSHIPS_AND_PASSES;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.profile_row_memberships_and_passes_header, new String[0]);
    }

    @NotNull
    public /* bridge */ /* synthetic */ List getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<RecyclerView> getInsetTargetViews() {
        View view = getView();
        return CollectionsKt.listOfNotNull(view != null ? (RecyclerView) view.findViewById(R.id.rv_memberships_and_passes) : null);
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
    public final ProfilePluginProvider getProfilePluginProvider() {
        ProfilePluginProvider profilePluginProvider = this.profilePluginProvider;
        if (profilePluginProvider != null) {
            return profilePluginProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profilePluginProvider");
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: getStickyListenerId, reason: collision with other method in class */
    public Void m558getStickyListenerId() {
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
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

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RecyclerView recyclerViewInflate = inflater.inflate(R.layout.fragment_memberships_and_passes, container, false);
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

    @Subscribe
    public final void onFetchUserAffiliationsData(@NotNull ProfileManager.AffiliationsEvent event) {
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
                Profile aggregatedProfile = getProfileManager().getAggregatedProfile();
                if (aggregatedProfile != null) {
                    MembershipsAndPassesUtils membershipsAndPassesUtils = MembershipsAndPassesUtils.INSTANCE;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    List<MembershipsAndPassesItem> membershipsAndPassesList = membershipsAndPassesUtils.getMembershipsAndPassesList(contextRequireContext, event.getUserAffiliations(), event.getGuestAffiliations(), event.getAvatarList(), aggregatedProfile, getProfileConfiguration().getMepConfig(), getTime());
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
                    Affiliations userAffiliations = event.getUserAffiliations();
                    Intrinsics.checkNotNull(userAffiliations);
                    trackMembershipAndPassesScreenState(userAffiliations, event.getGuestAffiliations());
                    return;
                }
                return;
            } catch (RuntimeException unused) {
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
        com.disney.wdpro.support.dialog.c.i(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), getProfileConfiguration().getMepConfig().getMepErrorMessage(), new String[0]), ProfileBannerConstant.ERROR_MEMBERSHIPS_AND_PASSES_INFO, getActivity()).g().c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment.onFetchUserAffiliationsData.2
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                r activity = MembershipsAndPassesFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        }).w(com.disney.wdpro.support.dialog.c.a.ERROR).y();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.linkMembershipItem = getProfilePluginProvider().getLinkMembershipItem();
        String userSwid = ((f) this).authenticationManager.getUserSwid();
        MembershipsAndPassesAdapter membershipsAndPassesAdapter = null;
        if (userSwid != null) {
            getProfileManager().loadUserAffiliationsData(userSwid, null);
        }
        getAccessibilityListener().announceScreenName(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), getProfileConfiguration().getMepConfig().getAccessibilityHeaderText(), new String[0]));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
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
        RecyclerView.h hVar = this.membershipsAndPassesAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        MembershipsAndPassesAdapter membershipsAndPassesAdapter2 = this.membershipsAndPassesAdapter;
        if (membershipsAndPassesAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("membershipsAndPassesAdapter");
        } else {
            membershipsAndPassesAdapter = membershipsAndPassesAdapter2;
        }
        membershipsAndPassesAdapter.showLoadingScreen();
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setProfilePluginProvider(@NotNull ProfilePluginProvider profilePluginProvider) {
        Intrinsics.checkNotNullParameter(profilePluginProvider, "<set-?>");
        this.profilePluginProvider = profilePluginProvider;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public /* bridge */ /* synthetic */ String getStickyListenerId() {
        return (String) m558getStickyListenerId();
    }
}
