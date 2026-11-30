package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.data.NonEligibleReason;
import com.disney.wdpro.ticketsandpasses.data.ReservationData;
import com.disney.wdpro.ticketsandpasses.data.ReservationItem;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.ui.views.ReservationItemView;
import com.disney.wdpro.ticketsandpasses.ui.views.ReservationPenaltyMessage;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public class ReservationDelegate implements TicketsAndPassesViewDelegate {
    private k analyticsHelper;
    private AnnualPassEntitlement annualPassEntitlement;
    private TicketsAndPassesDelegateCallbackListener delegateCallbackListener;
    private View horizontalLineHeader;
    private boolean isViewEnabled = true;
    private String labelNoReservationMessage;
    private String labelParkTypeAll;
    private String labelParkTypeDCA;
    private String labelParkTypeDLR;
    private String labelReservationHeader;
    private String labelReservationInPenaltyStatusContent;
    private String labelReservationSubHeader;
    private String labelReservationViewCancelCTA;
    private ViewGroup parentView;
    private RemoteConfiguration remoteConfiguration;
    private LinearLayout reservationContainer;
    private TextView reservationHeader;
    private TextView reservationNoReservationMessage;
    private ReservationPenaltyMessage reservationPenaltyMessageView;
    private LinearLayout reservationSection;
    private TextView reservationSubHeader;
    private View reservationView;

    public ReservationDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, x xVar, TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, RemoteConfiguration remoteConfiguration, CouchbaseResourceManager couchbaseResourceManager) {
        this.parentView = viewGroup;
        this.analyticsHelper = kVar;
        this.delegateCallbackListener = ticketsAndPassesDelegateCallbackListener;
        this.remoteConfiguration = remoteConfiguration;
        View viewInflate = layoutInflater.inflate(R.layout.include_reservation_view, viewGroup, false);
        this.reservationView = viewInflate;
        this.horizontalLineHeader = viewInflate.findViewById(R.id.horizontal_line_header);
        this.reservationSection = (LinearLayout) this.reservationView.findViewById(R.id.layout_reservation_section);
        this.reservationContainer = (LinearLayout) this.reservationView.findViewById(R.id.reservation_container);
        this.reservationHeader = (TextView) this.reservationView.findViewById(R.id.txt_reservation_header);
        this.reservationSubHeader = (TextView) this.reservationView.findViewById(R.id.txt_reservation_sub_header);
        this.reservationNoReservationMessage = (TextView) this.reservationView.findViewById(R.id.txt_reservation_validation_message);
        viewGroup.addView(this.reservationView);
        this.labelReservationHeader = couchbaseResourceManager.getReservationsString("reservationsTitle");
        this.labelNoReservationMessage = couchbaseResourceManager.getReservationsString("reservationsEmptyMessage");
        this.labelReservationSubHeader = couchbaseResourceManager.getReservationsString("reservationsDetails");
        this.labelReservationInPenaltyStatusContent = couchbaseResourceManager.getReservationsString("reservationIneligibleMessage");
        this.labelReservationViewCancelCTA = couchbaseResourceManager.getReservationsString("reservationViewOrCancelButton");
        this.labelParkTypeDCA = couchbaseResourceManager.getReservationsString("reservationsParkNameDCA");
        this.labelParkTypeDLR = couchbaseResourceManager.getReservationsString("reservationsParkNameDLR");
        this.labelParkTypeAll = couchbaseResourceManager.getReservationsString("reservationsParkNameALL");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createReservationItems$0(ReservationItem reservationItem, ReservationItem reservationItem2) {
        if (this.delegateCallbackListener == null || !this.isViewEnabled) {
            return;
        }
        k kVar = this.analyticsHelper;
        kVar.b("VieworCancel", TicketsAndPassesAnalyticsUtils.getViewOrCancelReservationAnalyticsContextData(kVar, reservationItem));
        this.delegateCallbackListener.onViewOrCancelReservationClicked(this.annualPassEntitlement.getEntitlementId(), reservationItem.getReservationId());
    }

    public void createPenaltyMessageView() {
        ReservationPenaltyMessage reservationPenaltyMessage = new ReservationPenaltyMessage(this.parentView.getContext());
        this.reservationPenaltyMessageView = reservationPenaltyMessage;
        reservationPenaltyMessage.setPenaltyMessage(this.labelReservationInPenaltyStatusContent);
        this.reservationPenaltyMessageView.setReservationPenaltyMessageListener((ReservationPenaltyMessage.ReservationPenaltyMessageListener) this.parentView.getContext());
        if (this.reservationNoReservationMessage.getVisibility() == 0) {
            this.horizontalLineHeader.setVisibility(8);
            this.reservationNoReservationMessage.setVisibility(8);
        }
        this.reservationContainer.addView(this.reservationPenaltyMessageView);
    }

    public void createReservationItems(ReservationData reservationData) {
        for (final ReservationItem reservationItem : reservationData.getReservationItems()) {
            if (!isReservationExpired(reservationItem.getArrivalDate())) {
                ReservationItemView reservationItemView = new ReservationItemView(this.parentView.getContext());
                reservationItem.setParkTypeDescription(this.labelParkTypeAll, this.labelParkTypeDCA, this.labelParkTypeDLR);
                reservationItemView.setData(reservationItem);
                reservationItemView.setReservationViewOrCancelLabel(this.labelReservationViewCancelCTA);
                reservationItemView.setListener(new ReservationItemView.ReservationItemViewListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.f
                    @Override // com.disney.wdpro.ticketsandpasses.ui.views.ReservationItemView.ReservationItemViewListener
                    public final void onViewOrCancelReservationClicked(ReservationItem reservationItem2) {
                        this.a.lambda$createReservationItems$0(reservationItem, reservationItem2);
                    }
                });
                this.reservationContainer.addView(reservationItemView);
            }
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.RESERVATION;
    }

    public boolean isRequireReservation(Entitlement entitlement) {
        AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
        if (annualPassEntitlement.getReservationData().isReservationDataPresent()) {
            return annualPassEntitlement.getReservationData().isReservationAllowed();
        }
        return false;
    }

    public boolean isReservationExpired(Date date) {
        return new Date().after(date) && !DateUtils.isToday(date.getTime());
    }

    public void setReservationRelatedViewVisibility(int i) {
        this.reservationView.setVisibility(0);
        this.reservationSection.setVisibility(i);
    }

    public void setViewState(boolean z) {
        this.reservationView.setAlpha(z ? 1.0f : 0.5f);
        this.isViewEnabled = z;
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.reservationContainer.removeAllViews();
        this.reservationView.setVisibility(8);
        if (entitlement instanceof AnnualPassEntitlement) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
            this.annualPassEntitlement = annualPassEntitlement;
            this.reservationHeader.setText(this.labelReservationHeader);
            this.reservationNoReservationMessage.setText(this.labelNoReservationMessage);
            this.reservationSubHeader.setText(this.labelReservationSubHeader);
            boolean zEquals = Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableFlexPassReservationsAndroid", Boolean.class));
            if (!isRequireReservation(entitlement) || !zEquals) {
                setReservationRelatedViewVisibility(8);
                return;
            }
            setReservationRelatedViewVisibility(0);
            ReservationData reservationData = annualPassEntitlement.getReservationData();
            if (reservationData != null) {
                this.reservationSubHeader.setText(this.labelReservationSubHeader.replace("{{maxAllowed}}", Integer.toString(reservationData.getMaxAllowed())));
            }
            if (com.disney.wdpro.commons.utils.d.a(reservationData.getReservationItems())) {
                this.reservationNoReservationMessage.setVisibility(0);
            } else {
                this.reservationNoReservationMessage.setVisibility(8);
                createReservationItems(reservationData);
            }
            if (reservationData.getNonEligibleReason().equals(NonEligibleReason.PENALTY)) {
                createPenaltyMessageView();
            }
        }
    }
}
