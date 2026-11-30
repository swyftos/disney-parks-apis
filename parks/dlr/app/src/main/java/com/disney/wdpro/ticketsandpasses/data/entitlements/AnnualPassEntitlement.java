package com.disney.wdpro.ticketsandpasses.data.entitlements;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.data.NextPassData;
import com.disney.wdpro.ticketsandpasses.data.PolicyItem;
import com.disney.wdpro.ticketsandpasses.data.ReservationData;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AgeGroup;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Avatar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.DaysRemaining;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedDate;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedStartDate;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Transfer;
import com.google.common.base.l;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AnnualPassEntitlement extends BaseEntitlement implements AnnualPass, Avatar, GuestName, FormattedDate, FormattedStartDate, BlockoutCalendar, Transfer, AgeGroup, DaysRemaining {
    public static final Parcelable.Creator<AnnualPassEntitlement> CREATOR = new Parcelable.Creator<AnnualPassEntitlement>() { // from class: com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnualPassEntitlement createFromParcel(Parcel parcel) {
            return new AnnualPassEntitlement(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnnualPassEntitlement[] newArray(int i) {
            return new AnnualPassEntitlement[i];
        }
    };
    private final String affiliationType;
    private final String ageGroup;
    private final String assignedGuestXid;
    private final String avatarImageUrl;
    private final int daysRemaining;
    private final String firstName;
    private final boolean isApNonUpgradeable;
    private final boolean isCaregiverPass;
    private final boolean isPrimaryGuest;
    private final boolean isRenewable;
    private final boolean isSkipRenewal;
    private final boolean isWDWAPRenewal;
    private final String lastName;
    private final NextPassData nextPassData;
    private final String nickName;
    private final int ogaDaysRemaining;
    private final String ownerName;
    private final String passType;
    private final List<PolicyItem> policyContent;
    private final int remainingUse;
    private final String renewedDate;
    private final ReservationData reservationData;
    private final String validEndDate;
    private final String validStartDate;
    private final int waterParkDaysRemaining;

    public static class Builder extends BaseEntitlement.Builder {
        private String affiliationType;
        private String ageGroup;
        private String assignedGuestXid;
        private String avatarImageUrl;
        private int daysRemaining;
        private String firstName;
        private boolean isApNonUpgradeable;
        private boolean isCaregiverPass;
        private boolean isPrimaryGuest;
        private boolean isRenewable;
        private boolean isSkipRenewal;
        private boolean isWDWAPRenewal;
        private String lastName;
        private NextPassData nextPassData;
        private String nickName;
        private int ogaDaysRemaining;
        private String passType;
        private List<PolicyItem> policyContent;
        private int remainingUse;
        private String renewedDate;
        private ReservationData reservationData;
        private String validEndDate;
        private String validStartDate;
        private int waterParkDaysRemaining;

        public Builder setAffiliationType(String str) {
            this.affiliationType = str;
            return this;
        }

        public Builder setAgeGroup(String str) {
            this.ageGroup = str;
            return this;
        }

        public Builder setAssignedGuestXid(String str) {
            this.assignedGuestXid = str;
            return this;
        }

        public Builder setAvatarImageUrl(String str) {
            this.avatarImageUrl = str;
            return this;
        }

        public Builder setDaysRemaining(int i) {
            this.daysRemaining = i;
            return this;
        }

        public Builder setFirstName(String str) {
            this.firstName = str;
            return this;
        }

        public Builder setIsApNonUpgradeable(boolean z) {
            this.isApNonUpgradeable = z;
            return this;
        }

        public Builder setIsCaregiverPass(boolean z) {
            this.isCaregiverPass = z;
            return this;
        }

        public Builder setIsPrimaryGuest(boolean z) {
            this.isPrimaryGuest = z;
            return this;
        }

        public Builder setIsRenewable(boolean z) {
            this.isRenewable = z;
            return this;
        }

        public Builder setIsSkipRenewal(boolean z) {
            this.isSkipRenewal = z;
            return this;
        }

        public Builder setIsWDWAPRenewal(boolean z) {
            this.isWDWAPRenewal = z;
            return this;
        }

        public Builder setLastName(String str) {
            this.lastName = str;
            return this;
        }

        public Builder setNextPassData(NextPassData nextPassData) {
            this.nextPassData = nextPassData;
            return this;
        }

        public Builder setNickName(String str) {
            this.nickName = str;
            return this;
        }

        public Builder setOgaDaysRemaining(int i) {
            this.ogaDaysRemaining = i;
            return this;
        }

        public Builder setPassType(String str) {
            this.passType = str;
            return this;
        }

        public Builder setPolicyContent(List<PolicyItem> list) {
            this.policyContent = list;
            return this;
        }

        public Builder setRemainingUse(int i) {
            this.remainingUse = i;
            return this;
        }

        public Builder setRenewedDate(String str) {
            this.renewedDate = str;
            return this;
        }

        public Builder setReservationData(ReservationData reservationData) {
            this.reservationData = reservationData;
            return this;
        }

        public Builder setValidEndDate(String str) {
            this.validEndDate = str;
            return this;
        }

        public Builder setValidStartDate(String str) {
            this.validStartDate = str;
            return this;
        }

        public Builder setWaterParkDaysRemaining(int i) {
            this.waterParkDaysRemaining = i;
            return this;
        }

        @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.BaseEntitlement.Builder
        public AnnualPassEntitlement build() {
            return new AnnualPassEntitlement(this);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass
    public String getAffiliationType() {
        return this.affiliationType;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AgeGroup
    public String getAgeGroup() {
        return this.ageGroup;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Transfer
    public String getAssignedGuestXid() {
        return this.assignedGuestXid;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Avatar
    public String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar
    public String getCalendarId() {
        return this.passType;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.DaysRemaining
    public int getDaysRemaining() {
        return this.daysRemaining;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.BlockoutCalendar
    public BlockoutCalendar.FetchType getFetchType() {
        return BlockoutCalendar.FetchType.SCHEDULE_DAO;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedDate
    public String getFormattedDate() {
        return this.validEndDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedStartDate
    public String getFormattedStartDate() {
        return this.validStartDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestFirstName() {
        return this.firstName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestFullName() {
        return this.ownerName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestLastName() {
        return this.lastName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestNickName() {
        return this.nickName;
    }

    public NextPassData getNextPassData() {
        return this.nextPassData;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.DaysRemaining
    public int getOgaDaysRemaining() {
        return this.ogaDaysRemaining;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass
    public String getPassType() {
        return this.passType;
    }

    public List<PolicyItem> getPolicyContent() {
        return this.policyContent;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.DaysRemaining
    public int getRemainingUse() {
        return this.remainingUse;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass
    public String getRenewedDate() {
        return this.renewedDate;
    }

    public ReservationData getReservationData() {
        return this.reservationData;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public Entitlement.Type getType() {
        return Entitlement.Type.ANNUAL_PASS;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.DaysRemaining
    public int getWaterParkDaysRemaining() {
        return this.waterParkDaysRemaining;
    }

    public boolean isApNonUpgradeable() {
        return this.isApNonUpgradeable;
    }

    public boolean isCaregiverPass() {
        return this.isCaregiverPass;
    }

    public boolean isPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass
    public boolean isRenewable() {
        return this.isRenewable;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AnnualPass
    public boolean isSkipRenewal() {
        return this.isSkipRenewal;
    }

    public boolean isWDWAPRenewal() {
        return this.isWDWAPRenewal;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.BaseEntitlement, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.assignedGuestXid);
        parcel.writeString(this.ownerName);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.nickName);
        parcel.writeString(this.validEndDate);
        parcel.writeString(this.validStartDate);
        parcel.writeString(this.avatarImageUrl);
        parcel.writeString(this.passType);
        parcel.writeString(this.affiliationType);
        parcel.writeString(this.ageGroup);
        parcel.writeString(this.renewedDate);
        parcel.writeInt(this.isRenewable ? 1 : 0);
        parcel.writeInt(this.isSkipRenewal ? 1 : 0);
        parcel.writeInt(this.isPrimaryGuest ? 1 : 0);
        parcel.writeInt(this.isApNonUpgradeable ? 1 : 0);
        parcel.writeInt(this.isCaregiverPass ? 1 : 0);
        parcel.writeSerializable(this.reservationData);
        parcel.writeSerializable(this.nextPassData);
        parcel.writeInt(this.daysRemaining);
        parcel.writeInt(this.remainingUse);
        parcel.writeList(this.policyContent);
        parcel.writeInt(this.isWDWAPRenewal ? 1 : 0);
        parcel.writeInt(this.waterParkDaysRemaining);
        parcel.writeInt(this.ogaDaysRemaining);
    }

    public AnnualPassEntitlement(Builder builder) {
        super(builder);
        String str = builder.firstName;
        this.firstName = str;
        String str2 = builder.lastName;
        this.lastName = str2;
        this.nickName = builder.nickName;
        this.ownerName = l.k(TicketsAndPassesConstants.SINGLE_SPACE).l().g(str, str2, new Object[0]);
        this.validEndDate = builder.validEndDate;
        this.validStartDate = builder.validStartDate;
        this.avatarImageUrl = builder.avatarImageUrl;
        this.passType = builder.passType;
        this.affiliationType = builder.affiliationType;
        this.ageGroup = builder.ageGroup;
        this.renewedDate = builder.renewedDate;
        this.isRenewable = builder.isRenewable;
        this.isSkipRenewal = builder.isSkipRenewal;
        this.isPrimaryGuest = builder.isPrimaryGuest;
        this.isApNonUpgradeable = builder.isApNonUpgradeable;
        this.isCaregiverPass = builder.isCaregiverPass;
        this.assignedGuestXid = builder.assignedGuestXid;
        this.daysRemaining = builder.daysRemaining;
        this.remainingUse = builder.remainingUse;
        this.reservationData = builder.reservationData;
        this.nextPassData = builder.nextPassData;
        this.policyContent = builder.policyContent;
        this.isWDWAPRenewal = builder.isWDWAPRenewal;
        this.waterParkDaysRemaining = builder.waterParkDaysRemaining;
        this.ogaDaysRemaining = builder.ogaDaysRemaining;
    }

    private AnnualPassEntitlement(Parcel parcel) {
        super(parcel);
        this.assignedGuestXid = parcel.readString();
        this.ownerName = parcel.readString();
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.nickName = parcel.readString();
        this.validEndDate = parcel.readString();
        this.validStartDate = parcel.readString();
        this.avatarImageUrl = parcel.readString();
        this.passType = parcel.readString();
        this.affiliationType = parcel.readString();
        this.ageGroup = parcel.readString();
        this.renewedDate = parcel.readString();
        this.isRenewable = parcel.readInt() != 0;
        this.isSkipRenewal = parcel.readInt() != 0;
        this.isPrimaryGuest = parcel.readInt() != 0;
        this.isApNonUpgradeable = parcel.readInt() != 0;
        this.isCaregiverPass = parcel.readInt() != 0;
        this.reservationData = (ReservationData) parcel.readSerializable();
        this.nextPassData = (NextPassData) parcel.readSerializable();
        this.daysRemaining = parcel.readInt();
        this.remainingUse = parcel.readInt();
        this.policyContent = parcel.readArrayList(PolicyItem.class.getClassLoader());
        this.isWDWAPRenewal = parcel.readInt() != 0;
        this.waterParkDaysRemaining = parcel.readInt();
        this.ogaDaysRemaining = parcel.readInt();
    }
}
