package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.analytics.manager.BlockoutCalendarAnalyticsManager;
import com.disney.wdpro.ticketcommerce.mvp.views.BlockoutCalendarView;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.squareup.otto.Bus;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutCalendarPresenter extends TicketCommercePresenter<BlockoutCalendarView> {
    private static final String TAG = InformationPresenter.class.getSimpleName();
    private BlockoutCalendarAnalyticsManager blockoutCalendarAnalyticsManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ticketcommerce.mvp.presenters.BlockoutCalendarPresenter$1, reason: invalid class name */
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
    protected BlockoutCalendarPresenter(Bus bus, com.disney.wdpro.analytics.k kVar) {
        super(bus);
        this.blockoutCalendarAnalyticsManager = new BlockoutCalendarAnalyticsManager(kVar, TrackStates.BLOCKOUT_DATES_STEM, TAG);
    }

    private void trackStateForBlockoutFragment(DisneyThemePark disneyThemePark) {
        if (AnonymousClass1.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[disneyThemePark.ordinal()] != 2) {
            return;
        }
        this.blockoutCalendarAnalyticsManager.trackBlockoutDatesState();
    }

    public void init(DisneyThemePark disneyThemePark) {
        trackStateForBlockoutFragment(disneyThemePark);
    }

    public void setTitleAndDescription(GeneralDynamicDescription generalDynamicDescription) {
        if (generalDynamicDescription.getLinkTitle() != null) {
            ((BlockoutCalendarView) this.view).setScreenTitle(generalDynamicDescription.getLinkTitle());
        }
        if (generalDynamicDescription.getLinkDescription() != null) {
            ((BlockoutCalendarView) this.view).setInformation(generalDynamicDescription.getLinkDescription(), generalDynamicDescription.getDescriptionLinkContentList());
        }
    }
}
