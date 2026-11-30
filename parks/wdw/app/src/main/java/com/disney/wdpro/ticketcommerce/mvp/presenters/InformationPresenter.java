package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.analytics.manager.InformationAnalyticsManager;
import com.disney.wdpro.ticketcommerce.mvp.views.InformationView;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.squareup.otto.Bus;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class InformationPresenter extends TicketCommercePresenter<InformationView> {
    private static final String TAG = "InformationPresenter";
    private static final String TYPE_LINK = "link";
    private static final String TYPE_PHONE = "phone";
    private InformationAnalyticsManager informationAnalyticsManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.mvp.presenters.InformationPresenter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Inject
    protected InformationPresenter(Bus bus, com.disney.wdpro.analytics.k kVar) {
        super(bus);
        this.informationAnalyticsManager = new InformationAnalyticsManager(kVar, TrackStates.PRICING_DETAILS_STEM, TAG);
    }

    private void trackStateForInformationFragment(DisneyThemePark disneyThemePark) {
        if (AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[disneyThemePark.ordinal()] != 1) {
            this.informationAnalyticsManager.trackTicketSalesPricingDetailsState();
        } else {
            this.informationAnalyticsManager.trackMagicMorningState();
        }
    }

    public void init(GeneralDynamicDescription generalDynamicDescription, DisneyThemePark disneyThemePark) {
        if (generalDynamicDescription.getLinkDescription() != null) {
            ((InformationView) this.view).setInformation(generalDynamicDescription.getLinkDescription(), generalDynamicDescription.getDescriptionLinkContentList());
        }
        trackStateForInformationFragment(disneyThemePark);
    }

    public void onLinkClicked(GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContent) {
        if (TYPE_PHONE.equals(descriptionLinkContent.getType())) {
            ((InformationView) this.view).doPhoneCall(descriptionLinkContent.getLink());
        } else if ("link".equals(descriptionLinkContent.getType())) {
            ((InformationView) this.view).navigateToUrl(descriptionLinkContent.getLink());
        }
    }
}
