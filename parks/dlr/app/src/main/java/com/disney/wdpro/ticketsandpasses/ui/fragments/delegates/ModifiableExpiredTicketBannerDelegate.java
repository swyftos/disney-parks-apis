package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.util.o;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesDateUtils;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ModifiableExpiredTicketBannerDelegate implements TicketsAndPassesViewDelegate {
    private final k analyticsHelper;
    private final com.disney.wdpro.commons.utils.a appVersionUtils;
    private final DisneyThemePark disneyThemePark;
    private Entitlement entitlement;
    private final TicketsAndPassesDelegateCallbackListener listener;
    private final String modifiableExpiredTicketBannerButtonLabel;
    private final String modifiableExpiredTicketBannerButtonUrl;
    private final String modifiableExpiredTicketBannerDescriptionLabel;
    private final TextView modifiableExpiredTicketBannerDescriptionTv;
    private final String modifiableExpiredTicketBannerFooterLabel;
    private final String modifiableExpiredTicketBannerHeaderLabel;
    private final TextView modifiableExpiredTicketBannerHeaderTv;
    private final String modifiableExpiredTicketBannerIconLabel;
    private final TextView modifiableExpiredTicketBannerIconTv;
    private final View modifiableExpiredTicketBannerView;
    private final Button modifiableExpiredTicketButton;
    private final TextView modifiableExpiredTicketFooterTv;
    private final RemoteConfiguration remoteConfiguration;
    private final x time;

    public ModifiableExpiredTicketBannerDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, final TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, DisneyThemePark disneyThemePark, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, x xVar) {
        this.listener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.disneyThemePark = disneyThemePark;
        this.remoteConfiguration = remoteConfiguration;
        this.appVersionUtils = aVar;
        this.time = xVar;
        View viewInflate = layoutInflater.inflate(R.layout.include_generic_banner_view, viewGroup, false);
        this.modifiableExpiredTicketBannerView = viewInflate;
        this.modifiableExpiredTicketBannerIconTv = (TextView) viewInflate.findViewById(R.id.banner_icon);
        this.modifiableExpiredTicketBannerHeaderTv = (TextView) viewInflate.findViewById(R.id.banner_title);
        this.modifiableExpiredTicketBannerDescriptionTv = (TextView) viewInflate.findViewById(R.id.banner_description);
        Button button = (Button) viewInflate.findViewById(R.id.banner_button);
        this.modifiableExpiredTicketButton = button;
        this.modifiableExpiredTicketFooterTv = (TextView) viewInflate.findViewById(R.id.banner_footer);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.ModifiableExpiredTicketBannerDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ticketsAndPassesDelegateCallbackListener.onTicketCommerceListener(ModifiableExpiredTicketBannerDelegate.this.entitlement.getEntitlementId(), ModifiableExpiredTicketBannerDelegate.this.modifiableExpiredTicketBannerButtonUrl);
            }
        });
        viewGroup.addView(viewInflate);
        this.modifiableExpiredTicketBannerIconLabel = couchbaseResourceManager.getModifiableExpiredTicketBannerString("icon");
        this.modifiableExpiredTicketBannerHeaderLabel = couchbaseResourceManager.getModifiableExpiredTicketBannerString("header");
        this.modifiableExpiredTicketBannerDescriptionLabel = couchbaseResourceManager.getModifiableExpiredTicketBannerString("description");
        this.modifiableExpiredTicketBannerButtonLabel = couchbaseResourceManager.getModifiableExpiredTicketBannerString("buttonLabel");
        this.modifiableExpiredTicketBannerButtonUrl = couchbaseResourceManager.getModifiableExpiredTicketBannerString("buttonUrl");
        this.modifiableExpiredTicketBannerFooterLabel = couchbaseResourceManager.getModifiableExpiredTicketBannerString("footer");
    }

    private boolean isVisible() {
        boolean zEquals = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableTicketMods", Boolean.class));
        boolean zB = this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketModsAndroid", String.class), false);
        if (this.disneyThemePark == DisneyThemePark.WDW && this.entitlement.isModifiable()) {
            Entitlement entitlement = this.entitlement;
            if ((entitlement instanceof TicketEntitlement) && TicketsAndPassesDateUtils.isEntitlementExpired(entitlement, this.time) && (zEquals || zB)) {
                return true;
            }
        }
        return false;
    }

    private void setModifiableExpiredTicketBannerView() {
        boolean zIsVisible = isVisible();
        this.modifiableExpiredTicketBannerView.setVisibility(zIsVisible ? 0 : 8);
        if (zIsVisible) {
            if (y.b(this.modifiableExpiredTicketBannerIconLabel)) {
                this.modifiableExpiredTicketBannerIconTv.setVisibility(8);
            } else {
                this.modifiableExpiredTicketBannerIconTv.setVisibility(0);
                this.modifiableExpiredTicketBannerIconTv.setText(o.a(this.modifiableExpiredTicketBannerIconLabel));
            }
            if (y.b(this.modifiableExpiredTicketBannerHeaderLabel)) {
                this.modifiableExpiredTicketBannerHeaderTv.setVisibility(8);
            } else {
                this.modifiableExpiredTicketBannerHeaderTv.setVisibility(0);
                this.modifiableExpiredTicketBannerHeaderTv.setText(this.modifiableExpiredTicketBannerHeaderLabel);
            }
            if (y.b(this.modifiableExpiredTicketBannerDescriptionLabel)) {
                this.modifiableExpiredTicketBannerDescriptionTv.setVisibility(8);
            } else {
                this.modifiableExpiredTicketBannerDescriptionTv.setVisibility(0);
                this.modifiableExpiredTicketBannerDescriptionTv.setText(this.modifiableExpiredTicketBannerDescriptionLabel);
            }
            if (y.b(this.modifiableExpiredTicketBannerButtonLabel)) {
                this.modifiableExpiredTicketButton.setVisibility(8);
            } else {
                this.modifiableExpiredTicketButton.setVisibility(0);
                this.modifiableExpiredTicketButton.setText(this.modifiableExpiredTicketBannerButtonLabel);
            }
            if (y.b(this.modifiableExpiredTicketBannerFooterLabel)) {
                this.modifiableExpiredTicketFooterTv.setVisibility(8);
            } else {
                this.modifiableExpiredTicketFooterTv.setVisibility(0);
                this.modifiableExpiredTicketFooterTv.setText(this.modifiableExpiredTicketBannerFooterLabel);
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.TICKET_MODIFICATION_BANNER;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.entitlement = entitlement;
        setModifiableExpiredTicketBannerView();
    }
}
