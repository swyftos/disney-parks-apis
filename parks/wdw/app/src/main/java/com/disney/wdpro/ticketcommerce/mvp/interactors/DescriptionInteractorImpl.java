package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketListingCMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketSalesDataManagerImpl;
import com.disney.wdpro.ticketsandpasses.service.api.lexvas.LexvasApiClient;
import com.disney.wdpro.ticketsandpasses.service.api.scriptlet.TicketSalesScriptletApiClient;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.LinkContent;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.MobileDescription;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.relatedproducts.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class DescriptionInteractorImpl extends TicketSalesDataManagerImpl implements DescriptionInteractor {
    public static final String BLANK_SPACE = " ";
    public static final String BULLET = "•";
    public static final String EMPTY_STRING = "";
    public static final String LINE_SEPARATOR = "\n";
    public static final String NUM_DAYS_DESCRIPTION = "numDaysDescription";
    public static final String STRONG_TAG_END = "</strong>";
    public static final String STRONG_TAG_START = "<strong>";
    public static final String TYPE_BULLET = "bullet";
    public static final String TYPE_LINK = "link";
    public static final String TYPE_PARAGRAPH = "paragraph";
    public static final String VERSION_TWO = "-v2";

    @Inject
    public DescriptionInteractorImpl(LexvasApiClient lexvasApiClient, TicketSalesScriptletApiClient ticketSalesScriptletApiClient, TicketCommerceConfiguration ticketCommerceConfiguration, AuthenticationManager authenticationManager, ProfileManager profileManager, x xVar, o oVar) {
        super(ticketCommerceConfiguration, authenticationManager, profileManager, xVar, lexvasApiClient, ticketSalesScriptletApiClient, oVar);
    }

    private void buildDescription(GroupingResponse.Descriptions descriptions, StringBuilder sb, List<GeneralDynamicDescription.DescriptionLinkContent> list) {
        if (descriptions.getDescription() != null) {
            Iterator it = descriptions.getDescription().iterator();
            while (it.hasNext()) {
                buildSingleDescription((GroupingResponse.Description) it.next(), sb, list);
            }
        }
        if (TYPE_PARAGRAPH.equals(descriptions.getType())) {
            sb.append(LINE_SEPARATOR);
            sb.append(LINE_SEPARATOR);
        }
    }

    private GeneralDynamicDescription.DescriptionLinkContent buildDescriptionLinkContent(StringBuilder sb, LinkContent linkContent, String str) {
        if (linkContent.getType().d() && linkContent.getDescription().d()) {
            return new GeneralDynamicDescription.DescriptionLinkContent(sb.length(), sb.length() + str.length(), (String) linkContent.getDescription().c(), (String) linkContent.getType().c());
        }
        return null;
    }

    private void buildDynamicDescriptionFromMobileDescriptionList(GeneralDynamicDescription generalDynamicDescription, List<MobileDescription> list) {
        for (MobileDescription mobileDescription : list) {
            if (mobileDescription != null) {
                if (TYPE_LINK.equals(mobileDescription.getType()) && mobileDescription.getLinkContent().d()) {
                    generalDynamicDescription.setLinkTitle(((LinkContent) mobileDescription.getLinkContent().c()).getTitle());
                    buildLinkDescription(generalDynamicDescription, (LinkContent) mobileDescription.getLinkContent().c());
                }
                mobileDescription.getDescription();
            }
        }
    }

    private void buildLinkDescription(GeneralDynamicDescription generalDynamicDescription, LinkContent linkContent) {
        GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContentBuildDescriptionLinkContent;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayListI = q1.i();
        if (linkContent.getDescriptions() != null) {
            for (LinkContent.Description description : linkContent.getDescriptions()) {
                if (description.getDescription() != null) {
                    for (MobileDescription mobileDescription : description.getDescription()) {
                        if (mobileDescription.getTitle().d()) {
                            sb.append(STRONG_TAG_START);
                            sb.append((String) mobileDescription.getTitle().c());
                            sb.append("</strong>");
                            sb.append(LINE_SEPARATOR);
                        }
                        if (TYPE_LINK.equals(mobileDescription.getType()) && mobileDescription.getLinkContent().d() && (descriptionLinkContentBuildDescriptionLinkContent = buildDescriptionLinkContent(sb, (LinkContent) mobileDescription.getLinkContent().c(), mobileDescription.getDescription())) != null) {
                            arrayListI.add(descriptionLinkContentBuildDescriptionLinkContent);
                        }
                        if (TYPE_BULLET.equals(mobileDescription.getType())) {
                            sb.append(BULLET);
                            sb.append(" ");
                            sb.append(mobileDescription.getDescription());
                        } else {
                            sb.append(mobileDescription.getDescription());
                        }
                    }
                }
                if (TYPE_PARAGRAPH.equals(description.getType())) {
                    sb.append(LINE_SEPARATOR);
                    sb.append(LINE_SEPARATOR);
                }
            }
        }
        generalDynamicDescription.setLinkDescription(sb.toString());
        generalDynamicDescription.setDescriptionLinkContentList(arrayListI);
    }

    private void buildSingleDescription(GroupingResponse.Description description, StringBuilder sb, List<GeneralDynamicDescription.DescriptionLinkContent> list) {
        GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContentBuildDescriptionLinkContent;
        if (TYPE_BULLET.equals(description.getType())) {
            sb.append(BULLET);
            sb.append(" ");
        }
        if (description.getTitle().d()) {
            sb.append((String) description.getTitle().c());
            sb.append(LINE_SEPARATOR);
        }
        if (TYPE_LINK.equals(description.getType()) && description.getLinkContent().d() && (descriptionLinkContentBuildDescriptionLinkContent = buildDescriptionLinkContent(sb, (GroupingResponse.LinkContent) description.getLinkContent().c(), description.getDescription())) != null) {
            list.add(descriptionLinkContentBuildDescriptionLinkContent);
        }
        sb.append(description.getDescription());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildDynamicDescriptionFromDescriptionList(List<MobileDescription> list) {
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        StringBuilder sb = new StringBuilder();
        for (MobileDescription mobileDescription : list) {
            if (mobileDescription != null) {
                if (TYPE_LINK.equals(mobileDescription.getType())) {
                    generalDynamicDescription.setStartLinkPosition(sb.length());
                    generalDynamicDescription.setEndLinkPosition(generalDynamicDescription.getStartLinkPosition() + mobileDescription.getDescription().length());
                    if (mobileDescription.getLinkContent().d()) {
                        generalDynamicDescription.setLinkTitle(((LinkContent) mobileDescription.getLinkContent().c()).getTitle());
                        buildLinkDescription(generalDynamicDescription, (LinkContent) mobileDescription.getLinkContent().c());
                    }
                }
                sb.append(mobileDescription.getDescription());
            }
        }
        generalDynamicDescription.setDescription(sb.toString());
        return generalDynamicDescription;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildGeneralDynamicDescription(String str, Map<String, ProductInstance> map, TicketSalesContentData ticketSalesContentData, String str2) {
        ProductInstance productInstance = map.get(str);
        if (!productInstance.getAddOns().d()) {
            return null;
        }
        Iterator it = ((List) productInstance.getAddOns().c()).iterator();
        while (it.hasNext()) {
            Map<String, List<MobileDescription>> map2 = ticketSalesContentData.getMobileDescriptions().get(((String) it.next()).replace(VERSION_TWO, ""));
            if (map2 != null && map2.containsKey(str2)) {
                return buildDynamicDescriptionFromDescriptionList(map2.get(str2));
            }
        }
        return null;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildLearnMoreDescription(List<MobileDescription> list, String str, String str2, String str3) {
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        if (list != null && str2 != null) {
            String strReplace = str3.replace(str, str2);
            int iIndexOf = strReplace.indexOf(str2);
            int length = str2.length() + iIndexOf;
            generalDynamicDescription.setDescription(strReplace + " ");
            generalDynamicDescription.setStartLinkPosition(iIndexOf);
            generalDynamicDescription.setEndLinkPosition(length);
            generalDynamicDescription.setLinkTitle(str2);
            buildDynamicDescriptionFromMobileDescriptionList(generalDynamicDescription, list);
        }
        return generalDynamicDescription;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public List<TicketListingCMSContent.Description> buildListingDescription(List<LinkContent.Description> list) {
        ArrayList arrayListI = q1.i();
        for (LinkContent.Description description : list) {
            ArrayList arrayListI2 = q1.i();
            TicketListingCMSContent.Description description2 = new TicketListingCMSContent.Description();
            for (MobileDescription mobileDescription : description.getDescription()) {
                TicketListingCMSContent.Description description3 = new TicketListingCMSContent.Description();
                description3.setDescription(mobileDescription.getDescription());
                description3.setType(mobileDescription.getType());
                arrayListI2.add(description3);
            }
            description2.setType(description.getType());
            description2.setDescriptionList(arrayListI2);
            arrayListI.add(description2);
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildNumberOfDaysDescription(TicketSalesContentData ticketSalesContentData, SellableProduct sellableProduct) {
        List<MobileDescription> list;
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        if (ticketSalesContentData != null && sellableProduct != null && ticketSalesContentData.getMobileDescriptions() != null && ticketSalesContentData.getMobileDescriptions().containsKey(NUM_DAYS_DESCRIPTION) && (list = ticketSalesContentData.getMobileDescriptions().get(NUM_DAYS_DESCRIPTION).get(sellableProduct.getAffiliationKey())) != null) {
            StringBuilder sb = new StringBuilder();
            for (MobileDescription mobileDescription : list) {
                if (mobileDescription != null) {
                    if (TYPE_LINK.equals(mobileDescription.getType())) {
                        generalDynamicDescription.setStartLinkPosition(sb.length());
                        generalDynamicDescription.setEndLinkPosition(generalDynamicDescription.getStartLinkPosition() + mobileDescription.getDescription().length());
                        if (mobileDescription.getLinkContent().d()) {
                            generalDynamicDescription.setLinkTitle(((LinkContent) mobileDescription.getLinkContent().c()).getTitle());
                            buildLinkDescription(generalDynamicDescription, (LinkContent) mobileDescription.getLinkContent().c());
                        }
                    }
                    sb.append(mobileDescription.getDescription());
                }
            }
            generalDynamicDescription.setDescription(sb.toString());
        }
        return generalDynamicDescription;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildViewDetailsDescription(GroupingResponse.ViewDetailsModel viewDetailsModel, String str, String str2) {
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        if (viewDetailsModel != null && str != null) {
            int length = str2.length();
            generalDynamicDescription.setDescription(str2 + " " + str);
            generalDynamicDescription.setStartLinkPosition(length + 1);
            generalDynamicDescription.setEndLinkPosition(length + str.length() + 1);
            generalDynamicDescription.setLinkTitle(viewDetailsModel.getTitle());
            buildDynamicDescriptionFromDescriptionList(generalDynamicDescription, viewDetailsModel.getDescriptions());
        }
        return generalDynamicDescription;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public String getListingDescriptionCmsContent(List<TicketListingCMSContent.Description> list) {
        StringBuilder sb = new StringBuilder();
        for (TicketListingCMSContent.Description description : list) {
            for (TicketListingCMSContent.Description description2 : description.getDescriptionList()) {
                sb.append(description2.getDescription());
                if (TYPE_PARAGRAPH.equals(description2.getType())) {
                    sb.append(LINE_SEPARATOR);
                    sb.append(LINE_SEPARATOR);
                }
            }
            if (TYPE_PARAGRAPH.equals(description.getType())) {
                sb.append(LINE_SEPARATOR);
                sb.append(LINE_SEPARATOR);
            }
        }
        String string = sb.toString();
        return (string.isEmpty() || !LINE_SEPARATOR.equals(String.valueOf(string.charAt(string.length() + (-1))))) ? string : string.substring(0, string.length() - 2);
    }

    private GeneralDynamicDescription.DescriptionLinkContent buildDescriptionLinkContent(StringBuilder sb, GroupingResponse.LinkContent linkContent, String str) {
        return new GeneralDynamicDescription.DescriptionLinkContent(sb.length(), sb.length() + str.length(), linkContent.getDescription(), linkContent.getType());
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractor
    public GeneralDynamicDescription buildViewDetailsDescription(String str, String str2, String str3, String str4) {
        GeneralDynamicDescription generalDynamicDescription = new GeneralDynamicDescription();
        if (!y.b(str)) {
            int length = str4.length();
            generalDynamicDescription.setDescription(str4 + " " + str);
            generalDynamicDescription.setStartLinkPosition(length + 1);
            generalDynamicDescription.setEndLinkPosition(length + str.length() + 1);
            generalDynamicDescription.setLinkTitle(str2);
            generalDynamicDescription.setLinkDescription(str3);
        }
        return generalDynamicDescription;
    }

    private void buildDynamicDescriptionFromDescriptionList(GeneralDynamicDescription generalDynamicDescription, List<GroupingResponse.Descriptions> list) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayListI = q1.i();
        if (list != null) {
            Iterator<GroupingResponse.Descriptions> it = list.iterator();
            while (it.hasNext()) {
                buildDescription(it.next(), sb, arrayListI);
            }
            generalDynamicDescription.setLinkDescription(sb.toString());
            generalDynamicDescription.setDescriptionLinkContentList(arrayListI);
        }
    }
}
