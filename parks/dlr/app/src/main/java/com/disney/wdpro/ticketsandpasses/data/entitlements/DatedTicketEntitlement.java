package com.disney.wdpro.ticketsandpasses.data.entitlements;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.AgeGroup;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedDate;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class DatedTicketEntitlement extends BaseEntitlement implements GuestName, FormattedDate, Policy, AgeGroup, CalendarDates {
    public static final Parcelable.Creator<DatedTicketEntitlement> CREATOR = new Parcelable.Creator<DatedTicketEntitlement>() { // from class: com.disney.wdpro.ticketsandpasses.data.entitlements.DatedTicketEntitlement.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DatedTicketEntitlement createFromParcel(Parcel parcel) {
            return new DatedTicketEntitlement(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DatedTicketEntitlement[] newArray(int i) {
            return new DatedTicketEntitlement[i];
        }
    };
    private final String ageGroup;
    private final String date;
    private final Calendar endDate;
    private final String finePrint;
    private final String firstName;
    private final String fullName;
    private final String lastName;
    private final int numOfDays;
    private final String policyContent;
    private final String policyTitle;
    private final Calendar startDate;

    public static class Builder extends BaseEntitlement.Builder {
        private String ageGroup;
        private String date;
        private Calendar endDate;
        private String finePrint;
        private String firstName;
        private String fullName;
        private String lastName;
        private int numOfDays;
        private String policyContent;
        private String policyTitle;
        private Calendar startDate;

        public Builder setAgeGroup(String str) {
            this.ageGroup = str;
            return this;
        }

        public Builder setDate(String str) {
            this.date = str;
            return this;
        }

        public Builder setEndDate(Calendar calendar) {
            this.endDate = calendar;
            return this;
        }

        public Builder setFinePrint(String str) {
            this.finePrint = str;
            return this;
        }

        public Builder setFirstName(String str) {
            this.firstName = str;
            return this;
        }

        public Builder setFullName(String str) {
            this.fullName = str;
            return this;
        }

        public Builder setLastName(String str) {
            this.lastName = str;
            return this;
        }

        public Builder setNumOfDays(int i) {
            this.numOfDays = i;
            return this;
        }

        public Builder setPolicyContent(String str) {
            this.policyContent = str;
            return this;
        }

        public Builder setPolicyTitle(String str) {
            this.policyTitle = str;
            return this;
        }

        public Builder setStartDate(Calendar calendar) {
            this.startDate = calendar;
            return this;
        }

        @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.BaseEntitlement.Builder
        public DatedTicketEntitlement build() {
            return new DatedTicketEntitlement(this);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.AgeGroup
    public String getAgeGroup() {
        return this.ageGroup;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates
    public Calendar getCalendarEndDate() {
        return this.endDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates
    public Calendar getCalendarStartDate() {
        return this.startDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy
    public String getFinePrint() {
        return this.finePrint;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedDate
    public String getFormattedDate() {
        return this.date;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestFirstName() {
        return this.firstName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestFullName() {
        return this.fullName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestLastName() {
        return this.lastName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName
    public String getGuestNickName() {
        return null;
    }

    public int getNumOfDays() {
        return this.numOfDays;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy
    public String getPolicyContent() {
        return this.policyContent;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy
    public String getPolicyTitle() {
        return this.policyTitle;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public Entitlement.Type getType() {
        return Entitlement.Type.DATED_THEME_TICKET;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.BaseEntitlement, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.fullName);
        parcel.writeSerializable(this.startDate);
        parcel.writeSerializable(this.endDate);
        parcel.writeString(this.date);
        parcel.writeInt(this.numOfDays);
        parcel.writeString(this.ageGroup);
        parcel.writeString(this.policyTitle);
        parcel.writeString(this.policyContent);
        parcel.writeString(this.finePrint);
    }

    public DatedTicketEntitlement(Builder builder) {
        super(builder);
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.fullName = builder.fullName;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.numOfDays = builder.numOfDays;
        this.date = builder.date;
        this.ageGroup = builder.ageGroup;
        this.policyTitle = builder.policyTitle;
        this.policyContent = builder.policyContent;
        this.finePrint = builder.finePrint;
    }

    private DatedTicketEntitlement(Parcel parcel) {
        super(parcel);
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.fullName = parcel.readString();
        this.startDate = (Calendar) parcel.readSerializable();
        this.endDate = (Calendar) parcel.readSerializable();
        this.date = parcel.readString();
        this.numOfDays = parcel.readInt();
        this.ageGroup = parcel.readString();
        this.policyTitle = parcel.readString();
        this.policyContent = parcel.readString();
        this.finePrint = parcel.readString();
    }
}
