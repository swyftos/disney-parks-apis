package com.disney.wdpro.ticketsandpasses.service.model.tms;

import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.google.common.base.p;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class EntitlementData implements Serializable {
    private static final long serialVersionUID = 1;
    private Category category;
    private String productInstanceId;
    private String productTypeId;
    private boolean renewable;
    private Status status;
    private String visualId;
    private p<String> primaryGuest = p.a();
    private p<AssignedGuest> assignedGuest = p.a();
    private p<Nickname> nickname = p.a();
    private p<String> validEndDate = p.a();
    private p<List<Supplement>> supplements = p.a();

    public class Nickname {
        String nickName;

        public Nickname() {
        }

        public String getNickname() {
            return this.nickName;
        }
    }

    public enum Status {
        ACTIVE,
        REDEEMED,
        PENDING_PAYMENT,
        PENDING_TICKET,
        EXPIRED,
        FILTERED,
        BLOCKED
    }

    public p<AssignedGuest> getAssignedGuest() {
        return this.assignedGuest;
    }

    public Category getCategory() {
        return this.category;
    }

    public p<Nickname> getNickname() {
        return this.nickname;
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

    public Status getStatus() {
        return this.status;
    }

    public p<List<Supplement>> getSupplements() {
        return this.supplements;
    }

    public String getValidEndDate() {
        return (String) this.validEndDate.g("");
    }

    public String getVisualId() {
        return this.visualId;
    }

    public boolean isRenewable() {
        return this.renewable;
    }
}
