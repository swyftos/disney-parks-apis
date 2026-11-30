package com.disney.wdpro.ticketsandpasses.ui.activities;

import android.os.Bundle;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.ui.activity.AddGuestActivity;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.AssignTicketFragment;
import com.disney.wdpro.profile_ui.utils.SharedTransitionHelper;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.linking.ui.managers.KLinkManager;
import com.disney.wdpro.ticketsandpasses.linking.utils.AdjustFontScaleUtils;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesReassignEntitlementFragment;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class TicketsAndPassesReassignActivity extends f implements TicketsAndPassesReassignEntitlementFragment.OnReassignCompleteListener, AssignTicketFragment.AssignTicketFragmentAddGuestListener {
    private static final String KEY_ENTITLEMENT = "entitlement";

    @Inject
    protected CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement entitlement;

    @Inject
    protected KLinkManager linkManager;
    protected SharedTransitionHelper sharedTransitionHelper;

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    public int getLayoutResourceId() {
        return R.layout.activity_tickets_and_passes_reassign;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAddGuestItemClick(AssignTicketFragment assignTicketFragment, List<? extends UIPerson> list) {
        ((d) this).navigator.w(AddGuestActivity.createIntent(this, ((d) this).navigator.v(AddGuestFragment.newInstance(list)).m().k())).withAnimations(new com.disney.wdpro.support.anim.d()).v(10000).navigate();
        Map mapR = ((d) this).analyticsHelper.r();
        mapR.put("TktsandPass", "TktsandPass");
        ((d) this).analyticsHelper.b("ReassignAddGuest", mapR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        SharedTransitionHelper sharedTransitionHelper = new SharedTransitionHelper(this);
        this.sharedTransitionHelper = sharedTransitionHelper;
        sharedTransitionHelper.initSecondLevelActivityTransition();
        super.onCreate(bundle);
        AdjustFontScaleUtils.adjustFontScale(this, getResources().getConfiguration());
        if (getSupportActionBar() != null) {
            getSupportActionBar().k();
        }
        getApplication().getTicketsAndPassesComponent().inject(this);
        String actionCtaTrayString = this.couchbaseResourceManager.getActionCtaTrayString("reassignTicketLabel");
        getStackComponent().setTitleAndContentDescription(actionCtaTrayString, actionCtaTrayString);
        Entitlement parcelable = getIntent().getExtras().getParcelable(KEY_ENTITLEMENT);
        this.entitlement = parcelable;
        ((d) this).navigator.v(TicketsAndPassesReassignEntitlementFragment.newInstance(parcelable)).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesReassignEntitlementFragment.OnReassignCompleteListener
    public void onReassignComplete() {
        setResult(-1);
        finish();
    }

    public CouchbaseResourceManager provideCouchbaseResourceManager() {
        return this.couchbaseResourceManager;
    }

    public KLinkManager provideLinkManager() {
        return this.linkManager;
    }
}
