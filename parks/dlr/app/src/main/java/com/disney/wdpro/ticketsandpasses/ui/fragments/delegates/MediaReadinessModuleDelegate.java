package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.model.UIFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.mmdp.mediareadiness.MediaReadinessFragment;
import com.disney.wdpro.mmdp.mediareadiness.MediaReadinessModuleState;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Transfer;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class MediaReadinessModuleDelegate implements TicketsAndPassesViewDelegate {
    private static final String FRAGMENT_TAG_PREFIX = "media_readiness_fragment_";
    private static final String GUEST_ID_TYPE = "swid";
    private static final String SECONDARY_GUEST_ID_TYPE = "guid";
    private final DisneyThemePark disneyThemePark;
    private final FragmentManager fragmentManager;
    private List<UIFriend> friendsList;
    private final ViewGroup headerView;
    private final int headerViewIndex;
    private final boolean isCertWalletCtaOrModuleEnabled;
    private final boolean isHideMrmForSharedEntitlementsEnabled;
    private boolean isPagerInteracting;
    private String lastRenderedEntitlementId;
    private int magicMobileBannerDaysFromStart;
    private List<String> magicMobileBannerExcludeList;
    private final View mediaReadinessModuleView;
    private String pendingEntitlementId;
    private Runnable pendingRenderRunnable;
    private ViewGroup postPolicyContainer;
    private View postPolicyTopSeparator;
    private String scheduledEntitlementId;
    private String secondaryGuestId;
    private final Set<String> staleEntitlementIds = new HashSet();
    private final x time;
    private final String userSwid;

    public MediaReadinessModuleDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, FragmentManager fragmentManager, x xVar, DisneyThemePark disneyThemePark, CouchbaseResourceManager couchbaseResourceManager, String str) {
        this.magicMobileBannerDaysFromStart = -1;
        this.time = xVar;
        this.headerView = viewGroup;
        this.fragmentManager = fragmentManager;
        this.disneyThemePark = disneyThemePark;
        this.userSwid = str;
        this.isCertWalletCtaOrModuleEnabled = couchbaseResourceManager.isCertWalletCtaOrModuleEnabled();
        this.isHideMrmForSharedEntitlementsEnabled = couchbaseResourceManager.isHideMrmForSharedEntitlementsEnabled();
        View viewInflate = layoutInflater.inflate(R.layout.include_media_readiness_module_view, viewGroup, false);
        this.mediaReadinessModuleView = viewInflate;
        viewGroup.addView(viewInflate);
        this.headerViewIndex = viewGroup.indexOfChild(viewInflate);
        viewInflate.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.d
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.lambda$new$0(view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        if (disneyThemePark == DisneyThemePark.WDW) {
            String config = couchbaseResourceManager.getConfig("magicMobileBannerDaysFromStart");
            try {
                this.magicMobileBannerDaysFromStart = y.b(config) ? -1 : Integer.parseInt(config);
            } catch (Exception unused) {
                this.magicMobileBannerDaysFromStart = -1;
            }
            String config2 = couchbaseResourceManager.getConfig("magicMobileBannerExcludeList");
            this.magicMobileBannerExcludeList = config2.isEmpty() ? n1.i() : config2.contains(VirtualQueueConstants.COMMA) ? Arrays.asList(config2.split(VirtualQueueConstants.COMMA)) : n1.l(new String[]{config2});
        }
    }

    private void cancelPendingRender() {
        Runnable runnable = this.pendingRenderRunnable;
        if (runnable == null) {
            return;
        }
        this.mediaReadinessModuleView.removeCallbacks(runnable);
        this.pendingRenderRunnable = null;
        this.scheduledEntitlementId = null;
    }

    private Fragment createMediaReadinessFragment(String str) {
        String str2 = this.userSwid;
        MediaReadinessModuleState mediaReadinessModuleState = MediaReadinessModuleState.TICKETS_AND_PASSES;
        List listAsList = Arrays.asList(str);
        String str3 = this.secondaryGuestId;
        return MediaReadinessFragment.newInstance(str2, "swid", mediaReadinessModuleState, (String) null, listAsList, str3, str3 == null ? null : SECONDARY_GUEST_ID_TYPE);
    }

    private void detachModuleFromCurrentParent() {
        ViewParent parent = this.mediaReadinessModuleView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.mediaReadinessModuleView);
        }
    }

    private Set<String> getCachedEntitlementIds() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Fragment fragment : this.fragmentManager.E0()) {
            String tag = fragment == null ? null : fragment.getTag();
            if (!y.b(tag) && tag.startsWith(FRAGMENT_TAG_PREFIX)) {
                linkedHashSet.add(tag.substring(25));
            }
        }
        return linkedHashSet;
    }

    private String getFragmentTagForEntitlement(String str) {
        return FRAGMENT_TAG_PREFIX + str;
    }

    private Date getValidEndDate(Entitlement entitlement) {
        if (entitlement instanceof TicketEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((TicketEntitlement) entitlement).getValidEndDate());
        }
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((MainEntrancePassEntitlement) entitlement).getFormattedDate());
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((AnnualPassEntitlement) entitlement).getFormattedDate());
        }
        return null;
    }

    private Date getValidStartDate(Entitlement entitlement) {
        if (entitlement instanceof TicketEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((TicketEntitlement) entitlement).getValidStartDate());
        }
        if (entitlement instanceof MainEntrancePassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((MainEntrancePassEntitlement) entitlement).getFormattedStartDate());
        }
        if (entitlement instanceof AnnualPassEntitlement) {
            return TicketsAndPassesDateUtils.getDate(this.time, ((AnnualPassEntitlement) entitlement).getFormattedStartDate());
        }
        return null;
    }

    private void hideAllCachedFragments() {
        if (this.fragmentManager.Z0()) {
            this.lastRenderedEntitlementId = null;
            return;
        }
        n0 n0VarR = this.fragmentManager.r();
        boolean z = false;
        for (Fragment fragment : this.fragmentManager.E0()) {
            String tag = fragment == null ? null : fragment.getTag();
            if (!y.b(tag) && tag.startsWith(FRAGMENT_TAG_PREFIX)) {
                n0VarR.s(fragment);
                z = true;
            }
        }
        if (z) {
            n0VarR.l();
        }
        this.lastRenderedEntitlementId = null;
    }

    private boolean isSectionActuallyVisible() {
        if (this.mediaReadinessModuleView.getVisibility() == 0 && this.mediaReadinessModuleView.isShown()) {
            Rect rect = new Rect();
            if (this.mediaReadinessModuleView.getGlobalVisibleRect(rect) && !rect.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private boolean isVisible(Entitlement entitlement) {
        return (TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time) || entitlement.isAddToDeviceHidden() || "BLOCKED".equals(entitlement.getStatus())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        maybeScheduleMediaReadinessRender();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleMediaReadinessRender$1(String str) {
        if (!str.equals(this.pendingEntitlementId) || !isSectionActuallyVisible() || this.isPagerInteracting) {
            this.pendingRenderRunnable = null;
            this.scheduledEntitlementId = null;
        } else {
            renderMediaReadinessFragment(str);
            this.pendingRenderRunnable = null;
            this.scheduledEntitlementId = null;
        }
    }

    private void maybeScheduleMediaReadinessRender() {
        if (y.b(this.pendingEntitlementId) || !isSectionActuallyVisible() || this.isPagerInteracting) {
            return;
        }
        if (!this.pendingEntitlementId.equals(this.lastRenderedEntitlementId) || this.fragmentManager.o0(getFragmentTagForEntitlement(this.pendingEntitlementId)) == null || this.staleEntitlementIds.contains(this.pendingEntitlementId)) {
            if (this.pendingRenderRunnable == null || !this.pendingEntitlementId.equals(this.scheduledEntitlementId)) {
                scheduleMediaReadinessRender(this.pendingEntitlementId);
            }
        }
    }

    private void moveModuleToHeader() {
        if (this.mediaReadinessModuleView.getParent() == this.headerView) {
            return;
        }
        detachModuleFromCurrentParent();
        this.headerView.addView(this.mediaReadinessModuleView, this.headerViewIndex);
    }

    private void moveModuleToPostPolicyArea() {
        if (this.mediaReadinessModuleView.getParent() == this.postPolicyContainer) {
            return;
        }
        detachModuleFromCurrentParent();
        this.postPolicyContainer.addView(this.mediaReadinessModuleView);
    }

    private void removeAllMediaReadinessFragments() {
        if (this.fragmentManager.Z0()) {
            this.pendingEntitlementId = null;
            this.scheduledEntitlementId = null;
            this.lastRenderedEntitlementId = null;
            this.staleEntitlementIds.clear();
            return;
        }
        n0 n0VarR = this.fragmentManager.r();
        boolean z = false;
        for (Fragment fragment : this.fragmentManager.E0()) {
            String tag = fragment == null ? null : fragment.getTag();
            if (!y.b(tag) && tag.startsWith(FRAGMENT_TAG_PREFIX)) {
                n0VarR.u(fragment);
                z = true;
            }
        }
        if (z) {
            n0VarR.l();
        }
        this.lastRenderedEntitlementId = null;
        this.pendingEntitlementId = null;
        this.scheduledEntitlementId = null;
        this.staleEntitlementIds.clear();
    }

    private void renderMediaReadinessFragment(String str) {
        if (isSectionActuallyVisible() && !str.equals(this.lastRenderedEntitlementId)) {
            if (this.fragmentManager.Z0()) {
                scheduleMediaReadinessRender(str);
                return;
            }
            String fragmentTagForEntitlement = getFragmentTagForEntitlement(str);
            Fragment fragmentO0 = this.fragmentManager.o0(fragmentTagForEntitlement);
            boolean zContains = this.staleEntitlementIds.contains(str);
            n0 n0VarR = this.fragmentManager.r();
            for (Fragment fragment : this.fragmentManager.E0()) {
                String tag = fragment == null ? null : fragment.getTag();
                if (!y.b(tag) && tag.startsWith(FRAGMENT_TAG_PREFIX) && !fragmentTagForEntitlement.equals(tag)) {
                    n0VarR.s(fragment);
                }
            }
            if (fragmentO0 == null) {
                n0VarR.c(R.id.media_readiness_container, createMediaReadinessFragment(str), fragmentTagForEntitlement);
            } else if (zContains) {
                n0VarR.u(fragmentO0);
                n0VarR.c(R.id.media_readiness_container, createMediaReadinessFragment(str), fragmentTagForEntitlement);
            } else {
                n0VarR.C(fragmentO0);
            }
            n0VarR.l();
            this.staleEntitlementIds.remove(str);
            this.lastRenderedEntitlementId = str;
        }
    }

    private String resolveSecondaryGuestId(Entitlement entitlement) {
        List<UIFriend> list;
        String assignedGuestXid = ((Transfer) entitlement).getAssignedGuestXid();
        if (!y.b(assignedGuestXid) && (list = this.friendsList) != null) {
            Iterator<UIFriend> it = list.iterator();
            while (it.hasNext()) {
                UIManagedFriend uIManagedFriend = (UIFriend) it.next();
                if ((uIManagedFriend instanceof UIManagedFriend) && assignedGuestXid.equals(uIManagedFriend.getXid())) {
                    return uIManagedFriend.getGuid();
                }
            }
        }
        return null;
    }

    private void scheduleMediaReadinessRender(final String str) {
        cancelPendingRender();
        this.scheduledEntitlementId = str;
        this.pendingRenderRunnable = new Runnable() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$scheduleMediaReadinessRender$1(str);
            }
        };
        if (!this.mediaReadinessModuleView.isLaidOut() || this.mediaReadinessModuleView.isLayoutRequested()) {
            this.mediaReadinessModuleView.post(this.pendingRenderRunnable);
        } else {
            this.pendingRenderRunnable.run();
        }
    }

    private boolean shouldHideForSharedEntitlement(Entitlement entitlement) {
        return this.isHideMrmForSharedEntitlementsEnabled && entitlement.isShared() && !y.e(this.userSwid).equals(entitlement.getGuestId());
    }

    private boolean shouldShowModule(Entitlement entitlement, Date date, Date date2) {
        if (this.disneyThemePark == DisneyThemePark.WDW) {
            if (entitlement.isCertificate() && !this.isCertWalletCtaOrModuleEnabled) {
                return false;
            }
            Date time = this.time.x().getTime();
            if (!TicketsAndPassesDateUtils.isSameDate(date2, time) && !date2.after(time)) {
                return false;
            }
            if (entitlement.getUseCount() == 0) {
                if (this.magicMobileBannerDaysFromStart <= -1) {
                    return false;
                }
                String entitlementDaysClassification = entitlement.getEntitlementDaysClassification();
                if (!entitlement.isCertificate() && this.magicMobileBannerExcludeList.contains(entitlementDaysClassification)) {
                    return false;
                }
                Date dateA = this.time.a(time, 5, this.magicMobileBannerDaysFromStart);
                if (!TicketsAndPassesDateUtils.isSameDate(dateA, date) && !dateA.after(date)) {
                    return false;
                }
            }
        }
        return isVisible(entitlement);
    }

    private void swapToCachedOrHidePrevious(String str) {
        if (this.fragmentManager.Z0()) {
            return;
        }
        String fragmentTagForEntitlement = getFragmentTagForEntitlement(str);
        boolean z = false;
        boolean z2 = (this.fragmentManager.o0(fragmentTagForEntitlement) == null || this.staleEntitlementIds.contains(str)) ? false : true;
        n0 n0VarR = this.fragmentManager.r();
        Iterator it = this.fragmentManager.E0().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Fragment fragment = (Fragment) it.next();
            String tag = fragment != null ? fragment.getTag() : null;
            if (!y.b(tag) && tag.startsWith(FRAGMENT_TAG_PREFIX)) {
                if (z2 && fragmentTagForEntitlement.equals(tag)) {
                    n0VarR.C(fragment);
                } else {
                    n0VarR.s(fragment);
                }
                z = true;
            }
        }
        if (z) {
            n0VarR.l();
        }
        if (!z2) {
            str = null;
        }
        this.lastRenderedEntitlementId = str;
    }

    private void updateModulePlacement(Entitlement entitlement) {
        if (entitlement.getUseCount() <= 0 || this.postPolicyContainer == null) {
            moveModuleToHeader();
        } else {
            moveModuleToPostPolicyArea();
        }
    }

    private void updatePostPolicyTopSeparatorVisibility(Entitlement entitlement, boolean z) {
        if (this.postPolicyTopSeparator == null) {
            return;
        }
        this.postPolicyTopSeparator.setVisibility(this.disneyThemePark == DisneyThemePark.WDW && z && entitlement.getUseCount() > 0 ? 0 : 8);
    }

    public void clearEntitlementModuleCache() {
        cancelPendingRender();
        this.staleEntitlementIds.addAll(getCachedEntitlementIds());
        this.lastRenderedEntitlementId = null;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.MEDIA_READINESS_MODULE;
    }

    public void onContainerScrolled() {
        maybeScheduleMediaReadinessRender();
    }

    public void onDestroyView() {
        this.pendingEntitlementId = null;
        this.isPagerInteracting = false;
        cancelPendingRender();
        removeAllMediaReadinessFragments();
    }

    public void onPagerInteractionChanged(boolean z) {
        if (this.isPagerInteracting == z) {
            return;
        }
        this.isPagerInteracting = z;
        if (!z) {
            maybeScheduleMediaReadinessRender();
        } else {
            cancelPendingRender();
            hideAllCachedFragments();
        }
    }

    public void setFriendsList(List<UIFriend> list) {
        this.friendsList = list;
    }

    public void setPostPolicyContainer(ViewGroup viewGroup) {
        this.postPolicyContainer = viewGroup;
    }

    public void setPostPolicyTopSeparator(View view) {
        this.postPolicyTopSeparator = view;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        boolean z = false;
        if (!shouldShowModule(entitlement)) {
            this.pendingEntitlementId = null;
            cancelPendingRender();
            if (this.mediaReadinessModuleView.getVisibility() != 8) {
                this.mediaReadinessModuleView.setVisibility(8);
            }
            updatePostPolicyTopSeparatorVisibility(entitlement, false);
            return;
        }
        updateModulePlacement(entitlement);
        updatePostPolicyTopSeparatorVisibility(entitlement, true);
        if (this.mediaReadinessModuleView.getVisibility() != 0) {
            this.mediaReadinessModuleView.setVisibility(0);
        }
        String strE = y.e(entitlement.getEntitlementId());
        boolean zEquals = strE.equals(this.pendingEntitlementId);
        this.pendingEntitlementId = strE;
        this.secondaryGuestId = resolveSecondaryGuestId(entitlement);
        Fragment fragmentO0 = this.fragmentManager.o0(getFragmentTagForEntitlement(strE));
        if (strE.equals(this.lastRenderedEntitlementId) && fragmentO0 != null && !this.staleEntitlementIds.contains(strE)) {
            z = true;
        }
        if (zEquals && this.pendingRenderRunnable == null && z) {
            return;
        }
        if (!zEquals) {
            swapToCachedOrHidePrevious(strE);
        }
        maybeScheduleMediaReadinessRender();
    }

    private boolean shouldShowModule(Entitlement entitlement) {
        if (shouldHideForSharedEntitlement(entitlement)) {
            return false;
        }
        if (this.disneyThemePark != DisneyThemePark.WDW) {
            return isVisible(entitlement);
        }
        Date validStartDate = getValidStartDate(entitlement);
        Date validEndDate = getValidEndDate(entitlement);
        return (validStartDate == null || validEndDate == null || !shouldShowModule(entitlement, validStartDate, validEndDate)) ? false : true;
    }
}
