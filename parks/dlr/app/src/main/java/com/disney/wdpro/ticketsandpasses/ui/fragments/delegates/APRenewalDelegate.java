package com.disney.wdpro.ticketsandpasses.ui.fragments.delegates;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.listeners.TicketsAndPassesDelegateCallbackListener;
import com.disney.wdpro.ticketsandpasses.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.google.common.base.y;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Instrumented
public class APRenewalDelegate implements TicketsAndPassesViewDelegate {
    private k analyticsHelper;
    private String cmsAPRenewButtonDescription;
    private String cmsAPRenewButtonTitle;
    private String cmsAPRenewButtonUrl;
    private String cmsAPRenewCTATitle;
    private String cmsAPRenewCTATitleMulti;
    private String cmsAPRenewCongratulationDescription;
    private String cmsAPRenewCongratulationTitle;
    private CouchbaseResourceManager couchbaseResourceManager;
    private Entitlement currentEntitlement;
    private DisneyThemePark disneyThemePark;
    private List<Entitlement> entitlements;
    private SimpleDateFormat formatToDate;
    private SimpleDateFormat formatToString;
    private TicketsAndPassesDelegateCallbackListener listener;
    private int numberOfRenewableEntitlements;
    private View passRenewalView;
    private View passRenewedCongratsView;
    private View.OnClickListener renewClickListener;
    private Button renewalPassButton;
    private TextView renewalPassDetail;
    private TextView renewalPassStarText;
    private TextView renewalPassTitle;
    private TextView renewedCongratsDetail;
    private TextView renewedCongratsDetailBalloonIcon;
    private TextView renewedCongratsTitle;
    private Resources res;

    public APRenewalDelegate(LayoutInflater layoutInflater, ViewGroup viewGroup, TicketsAndPassesDelegateCallbackListener ticketsAndPassesDelegateCallbackListener, k kVar, List<Entitlement> list, DisneyThemePark disneyThemePark, CouchbaseResourceManager couchbaseResourceManager) {
        Locale locale = Locale.US;
        this.formatToDate = new SimpleDateFormat("MM/dd/yyyy", locale);
        this.formatToString = new SimpleDateFormat("MMMM dd, yyyy", locale);
        this.renewClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.APRenewalDelegate.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                APRenewalDelegate.this.listener.onPassRenewalListener(APRenewalDelegate.this.cmsAPRenewButtonUrl);
                APRenewalDelegate.this.analyticsHelper.b("RenewAP", TicketsAndPassesAnalyticsUtils.getPassRenewalAnalyticsContextData(APRenewalDelegate.this.analyticsHelper, APRenewalDelegate.this.currentEntitlement, APRenewalDelegate.this.numberOfRenewableEntitlements));
            }
        };
        this.passRenewedCongratsView = layoutInflater.inflate(R.layout.include_pass_renewed_congrats_view, viewGroup, false);
        View viewInflate = layoutInflater.inflate(R.layout.include_pass_renewal_view, viewGroup, false);
        this.passRenewalView = viewInflate;
        this.listener = ticketsAndPassesDelegateCallbackListener;
        this.analyticsHelper = kVar;
        this.entitlements = list;
        this.disneyThemePark = disneyThemePark;
        this.couchbaseResourceManager = couchbaseResourceManager;
        viewInflate.setVisibility(0);
        this.res = viewGroup.getResources();
        this.renewalPassTitle = (TextView) this.passRenewalView.findViewById(R.id.tickets_and_passes_pass_renewal_title);
        this.renewalPassDetail = (TextView) this.passRenewalView.findViewById(R.id.tickets_and_passes_pass_renewal_detail);
        Button button = (Button) this.passRenewalView.findViewById(R.id.tickets_and_passes_pass_renewal_button);
        this.renewalPassButton = button;
        button.setOnClickListener(this.renewClickListener);
        this.renewedCongratsDetail = (TextView) this.passRenewedCongratsView.findViewById(R.id.txt_pass_renewed_congrats_detail);
        this.renewedCongratsDetailBalloonIcon = (TextView) this.passRenewedCongratsView.findViewById(R.id.tickets_and_passes_pass_renewal_icon);
        this.renewedCongratsTitle = (TextView) this.passRenewedCongratsView.findViewById(R.id.txt_pass_renewed_congrats_title);
        this.renewalPassStarText = (TextView) this.passRenewalView.findViewById(R.id.tickets_and_passes_star_text);
        viewGroup.addView(this.passRenewedCongratsView);
        viewGroup.addView(this.passRenewalView);
        this.cmsAPRenewCongratulationTitle = couchbaseResourceManager.getApRenewCTAString("apRenewCongratsTitle");
        this.cmsAPRenewCongratulationDescription = couchbaseResourceManager.getApRenewCTAString("apRenewCongratsDescription").replace("{{expirationDate}}", "%s");
        this.cmsAPRenewButtonTitle = couchbaseResourceManager.getApRenewCTAString("apRenewCTAButtonLabel");
        this.cmsAPRenewButtonUrl = couchbaseResourceManager.getApRenewCTAString("apRenewCTAButtonUrl");
        this.cmsAPRenewButtonDescription = couchbaseResourceManager.getApRenewCTAString("apRenewCTADescription").replace("{{expirationDate}}", "%s");
        this.cmsAPRenewCTATitle = couchbaseResourceManager.getApRenewCTAString("apRenewCTATitle");
        this.cmsAPRenewCTATitleMulti = couchbaseResourceManager.getApRenewCTAString("apRenewCTATitleMulti").replace("{{renewableAPCount}}", "%s");
    }

    private List<Entitlement> getRenewableEntitlements() {
        ArrayList arrayList = new ArrayList();
        Iterator<Entitlement> it = this.entitlements.iterator();
        while (it.hasNext()) {
            AnnualPassEntitlement annualPassEntitlement = (Entitlement) it.next();
            if (annualPassEntitlement.getType() == Entitlement.Type.ANNUAL_PASS) {
                AnnualPass annualPass = (AnnualPass) annualPassEntitlement;
                if (annualPass.isRenewable() && !annualPassEntitlement.isShared() && !annualPass.isSkipRenewal() && !annualPassEntitlement.isCaregiverPass() && !"BLOCKED".equals(annualPassEntitlement.getStatus()) && y.b(annualPass.getRenewedDate())) {
                    arrayList.add(annualPassEntitlement);
                }
            }
        }
        return arrayList;
    }

    private String getSoonerExpirationDate(List<Entitlement> list) {
        Date date = null;
        if (list != null) {
            try {
                if (list.get(0).getFormattedDate() != null && list.get(0).getFormattedDate() != "") {
                    date = this.formatToDate.parse(list.get(0).getFormattedDate());
                    Iterator<Entitlement> it = list.iterator();
                    while (it.hasNext()) {
                        AnnualPassEntitlement annualPassEntitlement = (Entitlement) it.next();
                        if (annualPassEntitlement.getFormattedDate() != null && annualPassEntitlement.getFormattedDate() != "") {
                            Date date2 = this.formatToDate.parse(annualPassEntitlement.getFormattedDate());
                            if (date2.before(date)) {
                                date = date2;
                            }
                        }
                    }
                }
            } catch (ParseException unused) {
                LogInstrumentation.e("DateFormat", "DateFormat error");
            }
        }
        return date == null ? "" : this.formatToString.format(date);
    }

    public void displayRenewedCongratsDetails(Entitlement entitlement) {
        this.renewedCongratsTitle.setText(this.cmsAPRenewCongratulationTitle);
        this.renewedCongratsDetail.setText(String.format(this.cmsAPRenewCongratulationDescription, ((AnnualPassEntitlement) entitlement).getFormattedDate()));
        this.renewedCongratsDetailBalloonIcon.setVisibility(0);
        this.passRenewedCongratsView.setVisibility(0);
        this.passRenewalView.setVisibility(8);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public TicketsAndPassesViewDelegate.DelegateType getType() {
        return TicketsAndPassesViewDelegate.DelegateType.PASS_RENEWAL;
    }

    public void setViewEnable(boolean z) {
        this.passRenewedCongratsView.setAlpha(z ? 1.0f : 0.5f);
        this.passRenewalView.setAlpha(z ? 1.0f : 0.5f);
        this.passRenewedCongratsView.setEnabled(z);
        this.passRenewalView.setEnabled(z);
    }

    @Override // com.disney.wdpro.ticketsandpasses.ui.fragments.delegates.TicketsAndPassesViewDelegate
    public void update(Entitlement entitlement) {
        this.currentEntitlement = entitlement;
        if (entitlement instanceof AnnualPassEntitlement) {
            AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) entitlement;
            if (!annualPassEntitlement.isSkipRenewal() && !annualPassEntitlement.isCaregiverPass() && !"BLOCKED".equals(this.currentEntitlement.getStatus()) && (annualPassEntitlement.isPrimaryGuest() || this.couchbaseResourceManager.isApRenewalsConnectedGuestsEnabled())) {
                if (!annualPassEntitlement.isRenewable() && !y.b(annualPassEntitlement.getRenewedDate())) {
                    displayRenewedCongratsDetails(entitlement);
                    return;
                }
                if (annualPassEntitlement.isRenewable() && y.b(annualPassEntitlement.getRenewedDate())) {
                    this.passRenewedCongratsView.setVisibility(8);
                    this.passRenewalView.setVisibility(0);
                    return;
                } else {
                    this.passRenewalView.setVisibility(8);
                    this.passRenewedCongratsView.setVisibility(8);
                    return;
                }
            }
        }
        this.passRenewalView.setVisibility(8);
        this.passRenewedCongratsView.setVisibility(8);
    }

    public void updateEntitlements() {
        List<Entitlement> renewableEntitlements = getRenewableEntitlements();
        this.numberOfRenewableEntitlements = renewableEntitlements.size();
        if (renewableEntitlements.size() <= 0) {
            this.passRenewedCongratsView.setVisibility(8);
            this.passRenewalView.setVisibility(8);
            return;
        }
        String str = String.format(this.cmsAPRenewButtonDescription, getSoonerExpirationDate(renewableEntitlements));
        int i = this.numberOfRenewableEntitlements;
        if (i == 1) {
            this.renewalPassTitle.setText(this.cmsAPRenewCTATitle);
        } else {
            this.renewalPassTitle.setText(String.format(this.cmsAPRenewCTATitleMulti, Integer.valueOf(i)));
        }
        this.renewalPassButton.setText(this.cmsAPRenewButtonTitle);
        this.renewalPassDetail.setText(str);
        this.passRenewedCongratsView.setVisibility(0);
        this.passRenewalView.setVisibility(0);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.passRenewalView.getContext());
        dVar.f(this.renewalPassTitle.getText().toString());
        dVar.m(this.renewalPassDetail.getText().toString());
        this.passRenewalView.setContentDescription(dVar.toString());
    }
}
