package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.text.method.LinkMovementMethod;
import android.text.util.Linkify;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.activities.TicketsAndPassesViewActivity;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesStringUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class BlockedEntitlementDelegate implements TicketsAndPassesViewDelegate {
    private TextView blockedEntitlementHeader;
    private TextView blockedEntitlementMessage;
    private View blockedEntitlementView;
    private String labelBlockedStatusHeader;
    private String labelBlockedStatusMessaging;

    public BlockedEntitlementDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, CouchbaseResourceManager couchbaseResourceManager, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_blocked_entitlement_message, viewGroup, false);
        this.blockedEntitlementView = viewInflate;
        this.blockedEntitlementHeader = (TextView) viewInflate.findViewById(R.id.blocked_header);
        this.blockedEntitlementMessage = (TextView) this.blockedEntitlementView.findViewById(R.id.blocked_message);
        if (z) {
            this.labelBlockedStatusHeader = couchbaseResourceManager.getBlockedPassString("title");
            this.labelBlockedStatusMessaging = couchbaseResourceManager.getBlockedPassString("description");
        } else {
            this.labelBlockedStatusHeader = couchbaseResourceManager.getReservationsString("blockedStatusHeader");
            this.labelBlockedStatusMessaging = couchbaseResourceManager.getReservationsString("blockedStatusMessaging");
        }
        viewGroup.addView(this.blockedEntitlementView);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.BLOCKED;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        if (!(entitlement instanceof AnnualPassEntitlement)) {
            this.blockedEntitlementView.setVisibility(8);
            return;
        }
        if (!"BLOCKED".equals(((AnnualPassEntitlement) entitlement).getStatus())) {
            this.blockedEntitlementView.setVisibility(8);
            return;
        }
        this.blockedEntitlementView.setVisibility(0);
        this.blockedEntitlementHeader.setText(this.labelBlockedStatusHeader);
        if (y.b(this.labelBlockedStatusMessaging)) {
            return;
        }
        this.blockedEntitlementMessage.setText(TicketsAndPassesStringUtils.getTextforHtml(this.labelBlockedStatusMessaging.replace(TicketsAndPassesStringUtils.VALID_NEW_LINE, "<br>")));
        Linkify.addLinks(this.blockedEntitlementMessage, Patterns.PHONE, TicketsAndPassesViewActivity.PREFIX_PHONE_NUMBER, Linkify.sPhoneNumberMatchFilter, Linkify.sPhoneNumberTransformFilter);
        this.blockedEntitlementMessage.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
