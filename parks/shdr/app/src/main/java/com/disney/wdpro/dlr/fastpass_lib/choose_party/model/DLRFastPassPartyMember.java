package com.disney.wdpro.dlr.fastpass_lib.choose_party.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dlr.fastpass_lib.common.model.CategoryNextSelectionTime;
import com.disney.wdpro.support.models.FastPassParks;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassPartyMember implements Serializable, Parcelable {
    public static final Parcelable.Creator<DLRFastPassPartyMember> CREATOR = new Parcelable.Creator<DLRFastPassPartyMember>() { // from class: com.disney.wdpro.dlr.fastpass_lib.choose_party.model.DLRFastPassPartyMember.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLRFastPassPartyMember createFromParcel(Parcel parcel) {
            return new DLRFastPassPartyMember(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DLRFastPassPartyMember[] newArray(int i) {
            return new DLRFastPassPartyMember[i];
        }
    };
    private static final long serialVersionUID = 1;
    private boolean canRedeem;
    private List<CategoryNextSelectionTime> categoryNextSelectionTimes;
    private Date endDateTime;
    private boolean gxpEligible;
    private String id;
    private boolean isManagedPass;
    private FastPassParks lastParkEntered;
    private String name;
    private String passImageUrl;
    private Date startDateTime;
    private String ticketAgeGroupName;
    private DLRFastPassTicketTypes ticketType;
    private String ticketTypeName;

    protected DLRFastPassPartyMember(Parcel parcel) {
        this.categoryNextSelectionTimes = new ArrayList();
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.gxpEligible = parcel.readByte() != 0;
        DLRFastPassTicketTypes dLRFastPassTicketTypes = DLRFastPassTicketTypes.TICKET;
        this.ticketType = dLRFastPassTicketTypes.getTicketType().equals(parcel.readString()) ? dLRFastPassTicketTypes : DLRFastPassTicketTypes.PASS;
        int i = parcel.readInt();
        FastPassParks fastPassParks = this.lastParkEntered;
        if (fastPassParks != null) {
            this.lastParkEntered = i == fastPassParks.getOrdinal() ? this.lastParkEntered : this.lastParkEntered.getDefaultPark();
        }
        parcel.readTypedList(this.categoryNextSelectionTimes, CategoryNextSelectionTime.CREATOR);
        this.isManagedPass = parcel.readByte() != 0;
        this.canRedeem = parcel.readByte() != 0;
        this.ticketTypeName = parcel.readString();
        this.ticketAgeGroupName = parcel.readString();
        this.passImageUrl = parcel.readString();
        long j = parcel.readLong();
        if (j != 0) {
            this.startDateTime = new Date(j);
        }
        long j2 = parcel.readLong();
        if (j2 != 0) {
            this.endDateTime = new Date(j2);
        }
    }

    public DLRFastPassPartyMember(String str, String str2, boolean z, DLRFastPassTicketTypes dLRFastPassTicketTypes, FastPassParks fastPassParks, List<CategoryNextSelectionTime> list, boolean z2, boolean z3, String str3, String str4, String str5) {
        new ArrayList();
        this.id = str;
        this.name = str2;
        this.gxpEligible = z;
        this.ticketType = dLRFastPassTicketTypes;
        this.lastParkEntered = fastPassParks;
        this.categoryNextSelectionTimes = list;
        this.isManagedPass = z2;
        this.canRedeem = z3;
        this.ticketTypeName = str3;
        this.ticketAgeGroupName = str4;
        this.passImageUrl = str5;
    }

    public boolean canRedeem() {
        return this.canRedeem;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Date getCategoryEndTimeTime() {
        if (this.categoryNextSelectionTimes == null) {
            return null;
        }
        for (CategoryNextSelectionTime categoryNextSelectionTime : getCategoryNextSelectionTimes()) {
            if (categoryNextSelectionTime.getCategoryEndTime() != null) {
                return categoryNextSelectionTime.getCategoryEndTime();
            }
        }
        return null;
    }

    public List<CategoryNextSelectionTime> getCategoryNextSelectionTimes() {
        return this.categoryNextSelectionTimes;
    }

    public Date getEndDateTime() {
        return this.endDateTime;
    }

    public String getId() {
        return this.id;
    }

    public FastPassParks getLastParkEntered() {
        return this.lastParkEntered;
    }

    public String getName() {
        return this.name;
    }

    public Date getNextSelectionTime() {
        if (this.categoryNextSelectionTimes == null) {
            return null;
        }
        for (CategoryNextSelectionTime categoryNextSelectionTime : getCategoryNextSelectionTimes()) {
            if (categoryNextSelectionTime.getNextSelectionTime() != null) {
                return categoryNextSelectionTime.getNextSelectionTime();
            }
        }
        return null;
    }

    public String getPassImageUrl() {
        return this.passImageUrl;
    }

    public Date getStartDateTime() {
        return this.startDateTime;
    }

    public String getTicketAgeGroupName() {
        return this.ticketAgeGroupName;
    }

    public DLRFastPassTicketTypes getTicketType() {
        return this.ticketType;
    }

    public String getTicketTypeName() {
        return this.ticketTypeName;
    }

    public boolean isGxpEligible() {
        return this.gxpEligible;
    }

    public boolean isNextSelectionLimit() {
        if (this.categoryNextSelectionTimes == null) {
            return false;
        }
        for (CategoryNextSelectionTime categoryNextSelectionTime : getCategoryNextSelectionTimes()) {
            if (categoryNextSelectionTime.getNextSelectionTime() != null && categoryNextSelectionTime.getCategoryEndTime() != null) {
                return categoryNextSelectionTime.getNextSelectionTime().after(categoryNextSelectionTime.getCategoryEndTime()) || categoryNextSelectionTime.getNextSelectionTime().equals(categoryNextSelectionTime.getCategoryEndTime());
            }
        }
        return false;
    }

    public boolean managedPass() {
        return this.isManagedPass;
    }

    public void setCanRedeem(boolean z) {
        this.canRedeem = z;
    }

    public void setCategoryNextSelectionTimes(List<CategoryNextSelectionTime> list) {
        this.categoryNextSelectionTimes = list;
    }

    public void setGxpEligible(boolean z) {
        this.gxpEligible = z;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setLastParkEntered(FastPassParks fastPassParks) {
        this.lastParkEntered = fastPassParks;
    }

    public void setManagedPass(boolean z) {
        this.isManagedPass = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPassImageUrl(String str) {
        this.passImageUrl = str;
    }

    public void setTicketAgeGroupName(String str) {
        this.ticketAgeGroupName = str;
    }

    public void setTicketType(DLRFastPassTicketTypes dLRFastPassTicketTypes) {
        this.ticketType = dLRFastPassTicketTypes;
    }

    public void setTicketTypeName(String str) {
        this.ticketTypeName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeByte(this.gxpEligible ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ticketType.getTicketType());
        FastPassParks fastPassParks = this.lastParkEntered;
        if (fastPassParks != null) {
            parcel.writeInt(fastPassParks.getOrdinal());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeTypedList(this.categoryNextSelectionTimes);
        parcel.writeByte(this.isManagedPass ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canRedeem ? (byte) 1 : (byte) 0);
        parcel.writeString(this.ticketTypeName);
        parcel.writeString(this.ticketAgeGroupName);
        parcel.writeString(this.passImageUrl);
        Date date = this.startDateTime;
        if (date != null) {
            parcel.writeLong(date.getTime());
        } else {
            parcel.writeLong(0L);
        }
        Date date2 = this.endDateTime;
        if (date2 != null) {
            parcel.writeLong(date2.getTime());
        } else {
            parcel.writeLong(0L);
        }
    }
}
