package com.disney.wdpro.ticketcommerce.util;

import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.mvp.interactors.DescriptionInteractorImpl;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.LinkContent;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.Policies;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public final class MobilePolicyUtil {
    private MobilePolicyUtil() {
    }

    public static List<PolicyItem.Link> buildLinks(List<GeneralDynamicDescription.DescriptionLinkContent> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            for (GeneralDynamicDescription.DescriptionLinkContent descriptionLinkContent : list) {
                PolicyItem.Link link = new PolicyItem.Link();
                link.setStartPosition(descriptionLinkContent.getStartPosition());
                link.setEndPosition(descriptionLinkContent.getEndPosition());
                link.setLink(descriptionLinkContent.getLink());
                link.setType(descriptionLinkContent.getType());
                arrayListI.add(link);
            }
        }
        return arrayListI;
    }

    public static Map<String, MobilePolicy> buildMobilePolicies(Map<String, Policies> map) {
        HashMap mapT = t1.t();
        for (Map.Entry<String, Policies> entry : map.entrySet()) {
            mapT.put(entry.getKey(), new MobilePolicy(entry.getValue().getTitle(), createDescriptionList(entry.getValue().getDescriptionsList())));
        }
        return mapT;
    }

    public static MobilePolicy buildMobilePolicy(List<Policies.Description> list) {
        return new MobilePolicy("", createDescriptionList(list));
    }

    private static List<MobilePolicy.Description> createDescriptionList(List<Policies.Description> list) {
        ArrayList arrayListI = q1.i();
        for (Policies.Description description : list) {
            MobilePolicy.Description description2 = new MobilePolicy.Description();
            if (description.getDescription().d()) {
                description2.setDescription(DescriptionUtil.removeMultipleSpaces((String) description.getDescription().c()));
            }
            if (description.getType().d()) {
                description2.setType((String) description.getType().c());
            }
            if (description.getSubtype().d()) {
                description2.setSubtype((String) description.getSubtype().c());
            }
            if (description.getLinkContent().d() && description.getType().d() && ((String) description.getType().c()).equals(DescriptionInteractorImpl.TYPE_LINK) && ((LinkContent) description.getLinkContent().c()).getType().d() && ((String) ((LinkContent) description.getLinkContent().c()).getType().c()).equals(DescriptionInteractorImpl.TYPE_LINK) && ((LinkContent) description.getLinkContent().c()).getDescription().d()) {
                description2.setLink((String) ((LinkContent) description.getLinkContent().c()).getDescription().c());
            }
            arrayListI.add(description2);
        }
        return arrayListI;
    }
}
