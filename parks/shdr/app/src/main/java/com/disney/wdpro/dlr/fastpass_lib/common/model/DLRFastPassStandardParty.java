package com.disney.wdpro.dlr.fastpass_lib.common.model;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fastpassui.model.EntitlementStatus;
import com.disney.wdpro.fastpassui.model.Experience;
import com.disney.wdpro.fastpassui.model.StandardEntitlement;
import com.disney.wdpro.fastpassui.model.StandardParty;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Maps;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassStandardParty extends StandardParty {
    private Optional<Facility> facility;
    private boolean isRedeemable;

    public DLRFastPassStandardParty(List<StandardEntitlement> list, Experience experience, String str, String str2, Date date, Date date2, Date date3, Date date4, Date date5, boolean z, boolean z2) {
        super(experience, list, str, str2, date, date4, date5, z, date2, date3);
        this.isRedeemable = z2;
    }

    public DLRFastPassStandardParty(List<StandardEntitlement> list, Experience experience, String str, String str2, Date date, Date date2, Date date3, Date date4, Date date5, boolean z, boolean z2, Facility facility) {
        this(list, experience, str, str2, date, date2, date3, date4, date5, z, z2);
        this.facility = Optional.fromNullable(facility);
    }

    public static Predicate<StandardEntitlement> getPredicateToFilterBookedOrInQueueStandardEntitlements() {
        return new Predicate<StandardEntitlement>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassStandardParty.1
            @Override // com.google.common.base.Predicate
            public boolean apply(StandardEntitlement standardEntitlement) {
                return DLRFastPassStandardParty.isBookedStatus(standardEntitlement.getEntitlementStatus()) || DLRFastPassStandardParty.isInQueueStatus(standardEntitlement.getEntitlementStatus());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isBookedStatus(EntitlementStatus entitlementStatus) {
        return EntitlementStatus.BOOKED.equals(entitlementStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInQueueStatus(EntitlementStatus entitlementStatus) {
        return EntitlementStatus.IN_QUEUE.equals(entitlementStatus);
    }

    public Optional<Facility> getFacility() {
        return this.facility;
    }

    public HashMap<String, String> getMemberIdsToEntitlementIds(List<StandardEntitlement> list) {
        HashMap<String, String> mapNewHashMap = Maps.newHashMap();
        for (StandardEntitlement standardEntitlement : list) {
            mapNewHashMap.put(standardEntitlement.getPartyMember().getId(), standardEntitlement.getEntitlementId());
        }
        return mapNewHashMap;
    }

    @Override // com.disney.wdpro.fastpassui.model.StandardParty
    public List<StandardEntitlement> getStandardEntitlements() {
        return getStatus() == EntitlementStatus.BOOKED ? FluentIterable.from(super.getStandardEntitlements()).filter(getPredicateToFilterBookedOrInQueueStandardEntitlements()).toList() : super.getStandardEntitlements();
    }

    public boolean isRedeemable() {
        return this.isRedeemable;
    }
}
