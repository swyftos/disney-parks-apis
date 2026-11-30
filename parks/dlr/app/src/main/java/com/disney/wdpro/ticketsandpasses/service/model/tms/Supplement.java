package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.disney.wdpro.ticketsandpasses.service.model.evas.Option;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Owner;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class Supplement implements Serializable {
    private static final long serialVersionUID = 1;
    private boolean geniePlus;
    private boolean governmentIdLinked;
    private boolean mainEntrancePass;
    private boolean modifiable;
    private String name;
    private boolean packageEntitlement;
    private boolean parkHopper;
    private boolean primaryGuestLinked;
    private int remainingUse;
    private boolean renewable;
    private boolean shared;
    private boolean skipRenewal;
    private boolean sourceLexvas;
    private boolean unmanagedGuest;
    private boolean upgradeable;
    private int useCount;
    private boolean voidable;
    private p<String> visualId = p.a();
    private p<String> parentVisualId = p.a();
    private p<String> sku = p.a();
    private p<String> productInstanceId = p.a();
    private p<Owner> owner = p.a();
    private p<String> productTypeId = p.a();
    private p<Category> category = p.a();
    private p<String> startDateTime = p.a();
    private p<String> endDateTime = p.a();
    private p<String> sourceSystemId = p.a();
    private p<com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance.DiscountGroup> discountGroup = p.a();
    private p<List<Option>> options = p.a();

    public p<Category> getCategory() {
        return this.category;
    }

    public p<com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance.DiscountGroup> getDiscountGroup() {
        return this.discountGroup;
    }

    public p<String> getEndDateTime() {
        return this.endDateTime;
    }

    public String getName() {
        return this.name;
    }

    public p<List<Option>> getOptions() {
        return this.options;
    }

    public p<Owner> getOwner() {
        return this.owner;
    }

    public p<String> getParentVisualId() {
        return this.parentVisualId;
    }

    public p<String> getProductInstanceId() {
        return this.productInstanceId;
    }

    public p<String> getProductTypeId() {
        return this.productTypeId;
    }

    public int getRemainingUse() {
        return this.remainingUse;
    }

    public p<String> getSku() {
        return this.sku;
    }

    public p<String> getSourceSystemId() {
        return this.sourceSystemId;
    }

    public p<String> getStartDateTime() {
        return this.startDateTime;
    }

    public int getUseCount() {
        return this.useCount;
    }

    public p<String> getVisualId() {
        return this.visualId;
    }

    public boolean isGeniePlus() {
        return this.geniePlus;
    }

    public boolean isGovernmentIdLinked() {
        return this.governmentIdLinked;
    }

    public boolean isMainEntrancePass() {
        return this.mainEntrancePass;
    }

    public boolean isModifiable() {
        return this.modifiable;
    }

    public boolean isPackageEntitlement() {
        return this.packageEntitlement;
    }

    public boolean isParkHopper() {
        return this.parkHopper;
    }

    public boolean isPrimaryGuestLinked() {
        return this.primaryGuestLinked;
    }

    public boolean isRenewable() {
        return this.renewable;
    }

    public boolean isShared() {
        return this.shared;
    }

    public boolean isSkipRenewal() {
        return this.skipRenewal;
    }

    public boolean isSourceLexvas() {
        return this.sourceLexvas;
    }

    public boolean isUnmanagedGuest() {
        return this.unmanagedGuest;
    }

    public boolean isUpgradeable() {
        return this.upgradeable;
    }

    public boolean isVoidable() {
        return this.voidable;
    }
}
