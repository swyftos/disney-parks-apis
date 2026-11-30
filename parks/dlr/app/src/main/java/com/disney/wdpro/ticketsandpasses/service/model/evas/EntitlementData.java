package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.google.common.base.p;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementData implements Serializable {
    private static final long serialVersionUID = 1;
    private Category category;
    private boolean modifiable;
    private int numDays;
    private Owner owner;
    private boolean parkHopper;
    private String productInstanceId;
    private String productTypeId;
    private boolean renewable;
    private boolean reservationPending;
    private boolean sellable;
    private boolean shared;
    private boolean skipRenewal;
    private String sku;
    private Status status;
    private boolean transferable;
    private boolean upgradeable;
    private int useCount;
    private String visualId;
    private p<AssignedGuest> assignedGuest = p.a();
    private p<ReservationData> reservationData = p.a();
    private p<String> primaryGuest = p.a();
    private p<String> defaultRenewableProductId = p.a();
    private p<UpgradeStatus> entitlementUpgradeStatus = p.a();
    private p<String> validEndDate = p.a();
    private p<String> validStartDate = p.a();
    private p<String> fuseWindowEndDate = p.a();
    private p<List<String>> renewalProductIds = p.a();
    private p<Map<String, RelatedProductInstancesMap>> renewalProductIdsRelationships = p.a();
    private p<List<String>> renewalProductIdsBase = p.a();
    private p<Map<String, List<UpgradeProduct>>> upgradeProducts = p.a();
    private p<String> currentTicketValue = p.a();
    private p<String> daysRemaining = p.a();
    private p<String> waterParkDaysRemaining = p.a();
    private p<String> ogaDaysRemaining = p.a();
    private p<String> remainingUse = p.a();
    private p<String> renewedDate = p.a();
    private p<Boolean> reservationNotRequired = p.a();
    private p<Boolean> isBundle = p.a();
    private p<Boolean> reservationAllowed = p.a();
    private p<NextAnnualPass> nextPass = p.a();
    private p<Boolean> mainEntrancePass = p.a();
    private p<List<Supplement>> supplements = p.a();
    private p<String> parkId = p.a();
    private p<MepDetails> mepDetails = p.a();
    private p<String> entitlementDaysClassification = p.a();
    private p<List<ParkAccessInformation>> parkAccessInformation = p.a();
    private p<List<ParkReservation>> parkReservations = p.a();
    private p<List<Component>> components = p.a();

    public enum MepPassType {
        B("Board of Directors Pass"),
        E("Tier 3 OP Pass"),
        G("Gold Pass"),
        M("Blue Pass"),
        R("Red (VIP) Pass"),
        S("Silver Pass"),
        V("Silver (VIP) Pass"),
        X("Executive Pass"),
        DCL("DCL Debarkation Pass"),
        HD("Hospitality Days Pass"),
        J("Seasonal Cast 1 Pass"),
        K("Seasonal Cast 2 Pass"),
        L("Seasonal Cast 3 Pass"),
        D("Tier 4 OP Pass"),
        Y("VIP Yellow Pass"),
        SS("SHDR Silver Pass"),
        SM("SHDR Blue Pass"),
        HBP("HKDL Blue Pass"),
        HBG("HKDL Blue Grand Pass"),
        HSP("HKDL Silver Pass"),
        HSG("HKDL Silver Grand Pass"),
        HGP("HKDL Green Pass");

        private String mepPassTypeName;

        MepPassType(String str) {
            this.mepPassTypeName = str;
        }

        public static MepPassType getEnum(String str) {
            for (MepPassType mepPassType : values()) {
                if (mepPassType.getMepPassTypeName().equals(str)) {
                    return mepPassType;
                }
            }
            throw new IllegalArgumentException();
        }

        public String getMepPassTypeName() {
            return this.mepPassTypeName;
        }
    }

    public enum Status {
        ACTIVE,
        REDEEMED,
        PENDING_PAYMENT,
        PENDING_TICKET,
        EXPIRED,
        FILTERED,
        BLOCKED,
        VOIDED
    }

    public enum UpgradeStatus {
        ELIGIBLE,
        INELIGIBLE,
        ELIGIBLE_RESTRICTED
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public p<AssignedGuest> getAssignedGuest() {
        return this.assignedGuest;
    }

    public String getAssignedGuestXid() {
        if (getAssignedGuest().d() && ((AssignedGuest) getAssignedGuest().c()).getProfileId().d() && ((AssignedGuest) getAssignedGuest().c()).getProfileIdentifierType().d() && ((AssignedGuest) getAssignedGuest().c()).isIdentifierTypeXid()) {
            return (String) ((AssignedGuest) getAssignedGuest().c()).getProfileId().c();
        }
        return null;
    }

    public Category getCategory() {
        return this.category;
    }

    public p<List<Component>> getComponents() {
        return this.components;
    }

    public p<String> getCurrentTicketValue() {
        return this.currentTicketValue;
    }

    public String getDaysRemaining() {
        p<String> pVar = this.daysRemaining;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public p<String> getDefaultRenewableProductId() {
        return this.defaultRenewableProductId;
    }

    public p<String> getEntitlementDaysClassification() {
        return this.entitlementDaysClassification;
    }

    public p<String> getFuseWindowEndDate() {
        return this.fuseWindowEndDate;
    }

    public p<MepDetails> getMepDetails() {
        return this.mepDetails;
    }

    public p<NextAnnualPass> getNextPass() {
        return this.nextPass;
    }

    public int getNumDays() {
        return this.numDays;
    }

    public String getOgaDaysRemaining() {
        p<String> pVar = this.ogaDaysRemaining;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public Owner getOwner() {
        return this.owner;
    }

    public p<List<ParkAccessInformation>> getParkAccessInformation() {
        return this.parkAccessInformation;
    }

    public p<String> getParkId() {
        return this.parkId;
    }

    public p<List<ParkReservation>> getParkReservations() {
        return this.parkReservations;
    }

    public p<String> getPrimaryGuest() {
        return this.primaryGuest;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getProductTypeId() {
        return this.productTypeId;
    }

    public String getRemainingUse() {
        p<String> pVar = this.remainingUse;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public p<List<String>> getRenewalProductIds() {
        return this.renewalProductIds;
    }

    public p<List<String>> getRenewalProductIdsBase() {
        return this.renewalProductIdsBase;
    }

    public p<Map<String, Map<String, String>>> getRenewalRelatedAddonMap() {
        if (!this.renewalProductIdsRelationships.d()) {
            return p.a();
        }
        HashMap mapT = q1.t();
        for (Map.Entry entry : ((Map) this.renewalProductIdsRelationships.c()).entrySet()) {
            String str = (String) entry.getKey();
            if (((RelatedProductInstancesMap) entry.getValue()).isEmpty()) {
                mapT.put(str, null);
            } else {
                HashMap mapT2 = q1.t();
                for (Map.Entry entry2 : ((Map) ((RelatedProductInstancesMap) entry.getValue()).getRelatedProductInstances().c()).entrySet()) {
                    mapT2.put((String) entry2.getKey(), (String) entry2.getValue());
                }
                mapT.put(str, mapT2);
            }
        }
        return p.e(mapT);
    }

    public String getRenewedDate() {
        p<String> pVar = this.renewedDate;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public boolean getReservationAllowed() {
        if (this.reservationAllowed.d()) {
            return ((Boolean) this.reservationAllowed.c()).booleanValue();
        }
        return false;
    }

    public p<ReservationData> getReservationData() {
        return this.reservationData;
    }

    public String getSku() {
        return this.sku;
    }

    public Status getStatus() {
        return this.status;
    }

    public p<List<Supplement>> getSupplements() {
        return this.supplements;
    }

    public Map<String, List<UpgradeProduct>> getUpgradeProducts() {
        return (Map) this.upgradeProducts.g(q1.t());
    }

    public p<UpgradeStatus> getUpgradeStatus() {
        return this.entitlementUpgradeStatus;
    }

    public int getUseCount() {
        return this.useCount;
    }

    public p<String> getValidEndDate() {
        return this.validEndDate;
    }

    public p<String> getValidStartDate() {
        return this.validStartDate;
    }

    public String getVisualId() {
        return this.visualId;
    }

    public String getWaterParkDaysRemaining() {
        p<String> pVar = this.waterParkDaysRemaining;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public boolean isBundle() {
        if (this.isBundle.d()) {
            return ((Boolean) this.isBundle.c()).booleanValue();
        }
        return false;
    }

    public boolean isMainEntrancePass() {
        if (this.mainEntrancePass.d()) {
            return ((Boolean) this.mainEntrancePass.c()).booleanValue();
        }
        return false;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public boolean isParkHopper() {
        return this.parkHopper;
    }

    public boolean isRenewable() {
        return this.renewable;
    }

    public boolean isReservationPending() {
        return this.reservationPending;
    }

    public boolean isSellable() {
        return this.sellable;
    }

    public boolean isShared() {
        return this.shared;
    }

    public boolean isSkipRenewal() {
        return this.skipRenewal;
    }

    public boolean isTicketUpgradeable() {
        return this.upgradeable;
    }

    public boolean isTransferable() {
        return this.transferable;
    }

    public boolean isUpgradable() {
        return this.entitlementUpgradeStatus.d() && this.entitlementUpgradeStatus.c() == UpgradeStatus.ELIGIBLE;
    }

    public boolean reservationNotRequired() {
        if (this.reservationNotRequired.d()) {
            return ((Boolean) this.reservationNotRequired.c()).booleanValue();
        }
        return true;
    }
}
