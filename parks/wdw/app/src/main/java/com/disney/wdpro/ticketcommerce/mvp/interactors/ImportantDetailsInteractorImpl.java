package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketSalesDataManagerImpl;
import com.disney.wdpro.ticketcommerce.util.CalendarUtils;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.google.common.base.s;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ImportantDetailsInteractorImpl extends TicketSalesDataManagerImpl implements ImportantDetailsInteractor {
    private static final String END_DATE = "validityEndDate";
    private static final String LINK = "link";
    private static final String NUM_DAYS = "numDays";
    private static final String START_DATE = "validityStartDate";
    private final SimpleDateFormat dateFormatter;

    @Inject
    public ImportantDetailsInteractorImpl(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, o oVar) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, oVar);
        this.dateFormatter = new SimpleDateFormat(CalendarUtils.DATE_MONTH_PATTERN);
    }

    private GeneralDynamicDescription.DescriptionLinkContent buildDynamicDescription(StringBuilder sb, MobilePolicy.Description description) {
        return new GeneralDynamicDescription.DescriptionLinkContent(sb.length() - description.getDescription().length(), sb.length(), description.getLink(), description.getType());
    }

    private ImportantDetails buildImportantDetails(String str, ImportantDetailsData importantDetailsData) {
        Date startDate = importantDetailsData.getStartDate();
        Date endDate = importantDetailsData.getEndDate();
        return buildDescription(str, importantDetailsData.getMobilePolicyMap().get(str), startDate != null ? this.dateFormatter.format(startDate) : "", endDate != null ? this.dateFormatter.format(importantDetailsData.getEndDate()) : "", String.valueOf(importantDetailsData.getNumberOfDays()));
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor
    public ImportantDetails buildDescription(MobilePolicy mobilePolicy, String str) {
        return buildDescription("", mobilePolicy, "", "", str);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ImportantDetailsInteractor
    public List<ImportantDetails> getImportantDetails(List<String> list, ImportantDetailsData importantDetailsData) {
        s.t(importantDetailsData.getMobilePolicyMap(), "mobilePolicesMap is null");
        ArrayList arrayListI = q1.i();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ImportantDetails importantDetailsBuildImportantDetails = buildImportantDetails(it.next(), importantDetailsData);
            if (importantDetailsBuildImportantDetails != null) {
                arrayListI.add(importantDetailsBuildImportantDetails);
            }
        }
        return arrayListI;
    }

    private ImportantDetails buildDescription(String str, MobilePolicy mobilePolicy, String str2, String str3, String str4) {
        ArrayList arrayListI = q1.i();
        if (mobilePolicy == null || com.disney.wdpro.commons.utils.d.a(mobilePolicy.getDescriptionList())) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (MobilePolicy.Description description : mobilePolicy.getDescriptionList()) {
            if (!y.b(description.getSubtype())) {
                String subtype = description.getSubtype();
                subtype.getClass();
                switch (subtype) {
                    case "numDays":
                        sb.append(str4);
                        break;
                    case "validityStartDate":
                        sb.append(str2);
                        break;
                    case "validityEndDate":
                        sb.append(str3);
                        break;
                }
            } else {
                sb.append(description.getDescription());
            }
            if ("link".equals(description.getType())) {
                arrayListI.add(buildDynamicDescription(sb, description));
            }
        }
        ImportantDetails importantDetails = new ImportantDetails(mobilePolicy.getTitle(), sb.toString(), str);
        importantDetails.setDescriptionLinkContentList(arrayListI);
        return importantDetails;
    }
}
