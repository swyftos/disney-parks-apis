package com.disney.wdpro.ticketsandpasses.linking.ui.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.n0;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.v1;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.EntitlementLinkingConstants;
import com.disney.wdpro.ticketsandpasses.linking.LinkingResourceConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import com.disney.wdpro.ticketsandpasses.linking.data.GuestData;
import com.disney.wdpro.ticketsandpasses.linking.data.HardMedia;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkEntitlementDataEvent;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingEntitlement;
import com.disney.wdpro.ticketsandpasses.linking.data.LinkingHardMedia;
import com.disney.wdpro.ticketsandpasses.linking.databinding.FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding;
import com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity;
import com.disney.wdpro.ticketsandpasses.linking.ui.listeners.OnTicketsAndPassesLinkingListener;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.LinkResourceManager;
import com.disney.wdpro.ticketsandpasses.linking.ui.viewmodels.EntitlementLinkingConfirmFriendsAndFamilyViewModel;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAccessibilityUtil;
import com.disney.wdpro.ticketsandpasses.linking.utils.EntitlementLinkingAnalyticsUtils;
import com.disney.wdpro.ticketsandpasses.service.FailureReason;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R*\u00102\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u000100j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`18\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010<\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFriendsAndFamilyFragment;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingBaseFragment;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment$AssignTicketFragmentConfirmListener;", "<init>", "()V", "", "observableLinkingLiveData", "configureNonEmptyHardMediaTitleAndIcon", "", "confirmTitle", CouchbaseResourceConstants.ICON, "configureEmptyHardMediaTitleAndIcon", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;", "selectedFriend", "onConfirmClick", "(Lcom/disney/wdpro/family_and_friends_ui/model/UIFriend;)V", "", "totalFriends", "onFriendsLoaded", "(I)V", "Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding;", "_binding", "Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/viewmodels/EntitlementLinkingConfirmFriendsAndFamilyViewModel;", "entitlementLinkingConfirmFriendsAndFamilyViewModel", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/viewmodels/EntitlementLinkingConfirmFriendsAndFamilyViewModel;", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "guestIds", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "assignTicketFragment", "Lcom/disney/wdpro/family_and_friends_ui/ui/fragment/AssignTicketFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "onErrorBannerListener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getBinding", "()Lcom/disney/wdpro/ticketsandpasses/linking/databinding/FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding;", "binding", "Companion", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
@SourceDebugExtension({"SMAP\nKEntitlementLinkingConfirmFriendsAndFamilyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KEntitlementLinkingConfirmFriendsAndFamilyFragment.kt\ncom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFriendsAndFamilyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
public final class KEntitlementLinkingConfirmFriendsAndFamilyFragment extends KEntitlementLinkingBaseFragment implements AssignTicketFragment.AssignTicketFragmentConfirmListener {

    @NotNull
    private static final String CHARACTER_ID = "characterId";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DISPLAY_NAME = "displayName";

    @NotNull
    private static final String GUEST_IDS = "guestIds";

    @NotNull
    private static final String KEY_ENTITLEMENT = "Entitlement";

    @NotNull
    private static final String KEY_SCANNER_FLOW = "isFromScannerFlow";

    @Nullable
    private FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding _binding;
    private AssignTicketFragment assignTicketFragment;

    @Nullable
    private LinkingEntitlement entitlement;
    private EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel;

    @Nullable
    private ArrayList<String> guestIds;

    @NotNull
    private final ErrorBannerFragment.d onErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingConfirmFriendsAndFamilyFragment$onErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }

        public void onErrorBannerRetry(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
    };

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFriendsAndFamilyFragment$Companion;", "", "<init>", "()V", "KEY_ENTITLEMENT", "", "KEY_SCANNER_FLOW", "GUEST_IDS", "CHARACTER_ID", "DISPLAY_NAME", "newInstance", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/fragments/KEntitlementLinkingConfirmFriendsAndFamilyFragment;", "entitlement", "Lcom/disney/wdpro/ticketsandpasses/linking/data/LinkingEntitlement;", "isFromScannerFlow", "", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final KEntitlementLinkingConfirmFriendsAndFamilyFragment newInstance(@Nullable LinkingEntitlement entitlement, boolean isFromScannerFlow) {
            KEntitlementLinkingConfirmFriendsAndFamilyFragment kEntitlementLinkingConfirmFriendsAndFamilyFragment = new KEntitlementLinkingConfirmFriendsAndFamilyFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(KEntitlementLinkingConfirmFriendsAndFamilyFragment.KEY_ENTITLEMENT, entitlement);
            bundle.putBoolean("isFromScannerFlow", isFromScannerFlow);
            kEntitlementLinkingConfirmFriendsAndFamilyFragment.setArguments(bundle);
            return kEntitlementLinkingConfirmFriendsAndFamilyFragment;
        }

        private Companion() {
        }
    }

    private final void configureEmptyHardMediaTitleAndIcon(String confirmTitle, String icon) {
        KEntitlementLinkingActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
        activity.getStackComponent().c(getLinkResourceManager().getAssignmentText(LinkingResourceConstants.KEY_ASSIGNMENT_NAV_TITLE_MAGIC_BAND_OR_CARD));
        getBinding().txtConfirmFriendsAndFamilyTitle.setText(confirmTitle);
        getBinding().entitlementIcon.setText(icon);
    }

    private final void configureNonEmptyHardMediaTitleAndIcon() {
        TextView textView = getBinding().txtConfirmFriendsAndFamilyTitle;
        LinkingEntitlement linkingEntitlement = this.entitlement;
        Intrinsics.checkNotNull(linkingEntitlement);
        textView.setText(linkingEntitlement.getEntitlementName());
        TextView textView2 = getBinding().entitlementIcon;
        LinkingEntitlement linkingEntitlement2 = this.entitlement;
        Intrinsics.checkNotNull(linkingEntitlement2);
        textView2.setText(Intrinsics.areEqual(EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS, linkingEntitlement2.getCategoryId()) ? getString(R.string.icon_wdw_annual_passes) : getString(R.string.icon_tickets));
        KEntitlementLinkingActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
        activity.getStackComponent().c(getLinkResourceManager().getAssignmentText("navigationTitle"));
    }

    private final FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding getBinding() {
        FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding fragmentTicketsAndPassesConfirmFriendsAndFamilyBinding = this._binding;
        Intrinsics.checkNotNull(fragmentTicketsAndPassesConfirmFriendsAndFamilyBinding);
        return fragmentTicketsAndPassesConfirmFriendsAndFamilyBinding;
    }

    @JvmStatic
    @NotNull
    public static final KEntitlementLinkingConfirmFriendsAndFamilyFragment newInstance(@Nullable LinkingEntitlement linkingEntitlement, boolean z) {
        return INSTANCE.newInstance(linkingEntitlement, z);
    }

    private final void observableLinkingLiveData() {
        EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel = this.entitlementLinkingConfirmFriendsAndFamilyViewModel;
        EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel2 = null;
        if (entitlementLinkingConfirmFriendsAndFamilyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmFriendsAndFamilyViewModel");
            entitlementLinkingConfirmFriendsAndFamilyViewModel = null;
        }
        com.disney.wdpro.commons.livedata.b<LinkEntitlementDataEvent> successLiveData = entitlementLinkingConfirmFriendsAndFamilyViewModel.getSuccessLiveData();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        successLiveData.observe(viewLifecycleOwner, new KEntitlementLinkingConfirmFriendsAndFamilyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.e
            public final Object invoke(Object obj) {
                return KEntitlementLinkingConfirmFriendsAndFamilyFragment.observableLinkingLiveData$lambda$0(this.a, (LinkEntitlementDataEvent) obj);
            }
        }));
        EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel3 = this.entitlementLinkingConfirmFriendsAndFamilyViewModel;
        if (entitlementLinkingConfirmFriendsAndFamilyViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmFriendsAndFamilyViewModel");
        } else {
            entitlementLinkingConfirmFriendsAndFamilyViewModel2 = entitlementLinkingConfirmFriendsAndFamilyViewModel3;
        }
        com.disney.wdpro.commons.livedata.b<FailureReason> errorLiveData = entitlementLinkingConfirmFriendsAndFamilyViewModel2.getErrorLiveData();
        e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        errorLiveData.observe(viewLifecycleOwner2, new KEntitlementLinkingConfirmFriendsAndFamilyFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ticketsandpasses.linking.ui.fragments.f
            public final Object invoke(Object obj) {
                return KEntitlementLinkingConfirmFriendsAndFamilyFragment.observableLinkingLiveData$lambda$1(this.a, (FailureReason) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLinkingLiveData$lambda$0(KEntitlementLinkingConfirmFriendsAndFamilyFragment kEntitlementLinkingConfirmFriendsAndFamilyFragment, LinkEntitlementDataEvent linkEntitlementDataEvent) {
        Intrinsics.checkNotNullParameter(linkEntitlementDataEvent, "linkEntitlementDataEvent");
        kEntitlementLinkingConfirmFriendsAndFamilyFragment.hideProgress();
        Map<String, String> analyticsContextData = EntitlementLinkingAnalyticsUtils.getAnalyticsContextData(((com.disney.wdpro.commons.f) kEntitlementLinkingConfirmFriendsAndFamilyFragment).analyticsHelper, kEntitlementLinkingConfirmFriendsAndFamilyFragment.requireArguments().getBoolean("isFromScannerFlow"));
        Intrinsics.checkNotNull(analyticsContextData);
        analyticsContextData.put("&&products", EntitlementLinkingAnalyticsUtils.getAnalyticsProductString(kEntitlementLinkingConfirmFriendsAndFamilyFragment.entitlement, kEntitlementLinkingConfirmFriendsAndFamilyFragment.getParkAppConfiguration()));
        ((com.disney.wdpro.commons.f) kEntitlementLinkingConfirmFriendsAndFamilyFragment).analyticsHelper.d("tools/tktsandpasses/claim/confirmation", KEntitlementLinkingConfirmFriendsAndFamilyFragment.class.getSimpleName(), analyticsContextData);
        OnTicketsAndPassesLinkingListener listener = kEntitlementLinkingConfirmFriendsAndFamilyFragment.getListener();
        if (listener != null) {
            listener.onLinkComplete(linkEntitlementDataEvent.getEntitlementResponse(), linkEntitlementDataEvent.isSuccess());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observableLinkingLiveData$lambda$1(KEntitlementLinkingConfirmFriendsAndFamilyFragment kEntitlementLinkingConfirmFriendsAndFamilyFragment, FailureReason failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "error");
        kEntitlementLinkingConfirmFriendsAndFamilyFragment.hideProgress();
        AssignTicketFragment assignTicketFragment = null;
        kEntitlementLinkingConfirmFriendsAndFamilyFragment.showErrorBanner(kEntitlementLinkingConfirmFriendsAndFamilyFragment.getLinkResourceManager().getErrorMessage(failureReason), kEntitlementLinkingConfirmFriendsAndFamilyFragment.onErrorBannerListener, null);
        AssignTicketFragment assignTicketFragment2 = kEntitlementLinkingConfirmFriendsAndFamilyFragment.assignTicketFragment;
        if (assignTicketFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragment");
        } else {
            assignTicketFragment = assignTicketFragment2;
        }
        assignTicketFragment.updateConfirmLoader(false);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LinkingEntitlement linkingEntitlement = this.entitlement;
        if (linkingEntitlement != null) {
            if (!(linkingEntitlement instanceof LinkingHardMedia)) {
                getBinding().txtConfirmFriendsAndFamilyTitle.setText(linkingEntitlement.getEntitlementName());
                getBinding().entitlementIcon.setText(Intrinsics.areEqual(EntitlementLinkingConstants.CATEGORY_ANNUAL_PASS, linkingEntitlement.getCategoryId()) ? getString(R.string.icon_wdw_annual_passes) : getString(R.string.icon_tickets));
                KEntitlementLinkingActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
                activity.getStackComponent().c(getLinkResourceManager().getAssignmentText("navigationTitle"));
                return;
            }
            if (((HardMedia) linkingEntitlement).isMagicCard()) {
                String entitlementName = ((LinkingHardMedia) linkingEntitlement).getEntitlementName();
                Intrinsics.checkNotNullExpressionValue(entitlementName, "getEntitlementName(...)");
                if (entitlementName.length() != 0) {
                    configureNonEmptyHardMediaTitleAndIcon();
                    return;
                }
                LinkResourceManager linkResourceManager = getLinkResourceManager();
                LinkingEntitlement linkingEntitlement2 = this.entitlement;
                String formattedCode = linkResourceManager.getFormattedCode(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_CARD_LABEL, linkingEntitlement2 != null ? linkingEntitlement2.getEntitlementId() : null);
                String string = getString(R.string.icon_magic_cards);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                configureEmptyHardMediaTitleAndIcon(formattedCode, string);
                return;
            }
            LinkingEntitlement linkingEntitlement3 = this.entitlement;
            Intrinsics.checkNotNull(linkingEntitlement3, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.data.HardMedia");
            if (((HardMedia) linkingEntitlement3).isMagicBand()) {
                String entitlementName2 = ((LinkingHardMedia) linkingEntitlement).getEntitlementName();
                Intrinsics.checkNotNullExpressionValue(entitlementName2, "getEntitlementName(...)");
                if (entitlementName2.length() != 0) {
                    configureNonEmptyHardMediaTitleAndIcon();
                    return;
                }
                LinkResourceManager linkResourceManager2 = getLinkResourceManager();
                LinkingEntitlement linkingEntitlement4 = this.entitlement;
                String formattedCode2 = linkResourceManager2.getFormattedCode(LinkingResourceConstants.KEY_ASSIGNMENT_MAGIC_BAND_LABEL, linkingEntitlement4 != null ? linkingEntitlement4.getEntitlementId() : null);
                String string2 = getString(R.string.icon_magicbands);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                configureEmptyHardMediaTitleAndIcon(formattedCode2, string2);
            }
        }
    }

    public void onConfirmClick(@NotNull UIFriend selectedFriend) {
        Intrinsics.checkNotNullParameter(selectedFriend, "selectedFriend");
        if (getUserSwid() == null || selectedFriend.getXid() == null) {
            return;
        }
        showProgress(getLinkResourceManager().getAssignmentText("loadingMessage"));
        GuestData guestDataBuilder = GuestData.builder().setGuestXid(selectedFriend.getXid()).setSwid(getUserSwid()).builder();
        EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel = this.entitlementLinkingConfirmFriendsAndFamilyViewModel;
        if (entitlementLinkingConfirmFriendsAndFamilyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmFriendsAndFamilyViewModel");
            entitlementLinkingConfirmFriendsAndFamilyViewModel = null;
        }
        LinkingEntitlement linkingEntitlement = this.entitlement;
        Intrinsics.checkNotNull(linkingEntitlement);
        Intrinsics.checkNotNull(guestDataBuilder);
        entitlementLinkingConfirmFriendsAndFamilyViewModel.onConfirmClick(linkingEntitlement, guestDataBuilder);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onFriendsLoaded(int totalFriends) {
        EntitlementLinkingConfirmFriendsAndFamilyViewModel entitlementLinkingConfirmFriendsAndFamilyViewModel = this.entitlementLinkingConfirmFriendsAndFamilyViewModel;
        if (entitlementLinkingConfirmFriendsAndFamilyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("entitlementLinkingConfirmFriendsAndFamilyViewModel");
            entitlementLinkingConfirmFriendsAndFamilyViewModel = null;
        }
        LinkingEntitlement linkingEntitlement = this.entitlement;
        Intrinsics.checkNotNull(linkingEntitlement);
        entitlementLinkingConfirmFriendsAndFamilyViewModel.onFriendsLoaded(totalFriends, linkingEntitlement);
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onResume() {
        super.onResume();
        KEntitlementLinkingActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.ticketsandpasses.linking.ui.activities.KEntitlementLinkingActivity");
        EntitlementLinkingAccessibilityUtil.setHeadingFocusAndDescription(getActivity(), activity.getStackComponent().getToolbar(), getLinkResourceManager().getAssignmentText("navigationTitle"));
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.fragments.KEntitlementLinkingBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.entitlement = (LinkingEntitlement) arguments.getParcelable(KEY_ENTITLEMENT);
        }
        r activity = getActivity();
        Fragment fragment = null;
        this.guestIds = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringArrayListExtra("guestIds");
        Fragment fragmentNewInstance = AssignTicketFragment.Companion.newInstance();
        this.assignTicketFragment = fragmentNewInstance;
        if (fragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragment");
            fragmentNewInstance = null;
        }
        fragmentNewInstance.setArguments(new Bundle());
        Fragment fragment2 = this.assignTicketFragment;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragment");
            fragment2 = null;
        }
        Bundle arguments2 = fragment2.getArguments();
        if (arguments2 != null) {
            arguments2.putStringArrayList("guestIds", this.guestIds);
        }
        n0 n0VarR = getChildFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        int i = R.id.assign_ticket_fragment;
        Fragment fragment3 = this.assignTicketFragment;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("assignTicketFragment");
        } else {
            fragment = fragment3;
        }
        n0VarR.b(i, fragment);
        n0VarR.i("AssignTicketFragment");
        n0VarR.k();
        this.entitlementLinkingConfirmFriendsAndFamilyViewModel = (EntitlementLinkingConfirmFriendsAndFamilyViewModel) v1.d(this, getViewModelFactory()).a(EntitlementLinkingConfirmFriendsAndFamilyViewModel.class);
        observableLinkingLiveData();
    }
}
