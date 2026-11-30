package com.disney.wdpro.fastpassui.model;

import com.google.common.base.Predicate;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BaseModel implements Serializable {
    private static final long serialVersionUID = 1;
    private final Date endDateTime;
    private final Date startDateTime;
    public EntitlementStatus status;

    public BaseModel(Date date, Date date2) {
        this.startDateTime = date != null ? new Date(date.getTime()) : null;
        this.endDateTime = date2 != null ? new Date(date2.getTime()) : null;
        this.status = EntitlementStatus.EXPIRED;
    }

    public BaseModel(Date date, Date date2, EntitlementStatus entitlementStatus) {
        this.startDateTime = date != null ? new Date(date.getTime()) : null;
        this.endDateTime = date2 != null ? new Date(date2.getTime()) : null;
        this.status = entitlementStatus == null ? EntitlementStatus.EXPIRED : entitlementStatus;
    }

    public static Predicate<? super BaseModel> getCanUsePredicate() {
        return new Predicate<BaseModel>() { // from class: com.disney.wdpro.fastpassui.model.BaseModel.1
            @Override // com.google.common.base.Predicate
            public boolean apply(BaseModel baseModel) {
                return (baseModel != null && baseModel.getStatus() == EntitlementStatus.BOOKED) || baseModel.getStatus() == EntitlementStatus.IN_QUEUE;
            }
        };
    }

    public Date getEndDateTime() {
        if (this.endDateTime != null) {
            return new Date(this.endDateTime.getTime());
        }
        return null;
    }

    public Date getStartDateTime() {
        if (this.startDateTime != null) {
            return new Date(this.startDateTime.getTime());
        }
        return null;
    }

    public EntitlementStatus getStatus() {
        EntitlementStatus entitlementStatus = this.status;
        return entitlementStatus != null ? entitlementStatus : EntitlementStatus.EXPIRED;
    }
}
