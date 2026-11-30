package com.disney.wdpro.ticketsandpasses.data.entitlements;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.FormattedDate;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.GovId;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.GuestName;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Policy;
import com.google.common.base.l;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class TicketOrderEntitlement extends BaseEntitlement implements GuestName, GovId, FormattedDate, CalendarDates, Policy {
    public static final Parcelable.Creator<TicketOrderEntitlement> CREATOR = new Parcelable.Creator<TicketOrderEntitlement>() { // from class: com.disney.wdpro.ticketsandpasses.data.entitlements.TicketOrderEntitlement.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TicketOrderEntitlement createFromParcel(Parcel parcel) {
            return new TicketOrderEntitlement(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TicketOrderEntitlement[] newArray(int i) {
            return new TicketOrderEntitlement[i];
        }
    };
    private final int adult;
    private final int child;
    private final String date;
    private final Calendar endDate;
    private final String finePrint;
    private final String firstName;
    private final String fullName;
    private final String lastName;
    private final int numOfDays;
    private final String orderConfirmationNumber;
    private final String policyContent;
    private final String policyTitle;
    private final int senior;
    private final Calendar startDate;

    public static class Builder extends BaseEntitlement.Builder {
        private int adult;
        private int child;
        private String date;
        private Calendar endDate;
        private String finePrint;
        private String firstName;
        private String lastName;
        private int numOfDays;
        private String orderConfirmationNumber;
        private String policyContent;
        private String policyTitle;
        private int senior;
        private Calendar startDate;

        public Builder setAdult(int i) {
            this.adult = i;
            return this;
        }

        public Builder setChild(int i) {
            this.child = i;
            return this;
        }

        public Builder setConfirmationNumber(String str) {
            this.orderConfirmationNumber = str;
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

        public Builder setSenior(int i) {
            this.senior = i;
            return this;
        }

        public Builder setStartDate(Calendar calendar) {
            this.startDate = calendar;
            return this;
        }

        @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.BaseEntitlement.Builder
        public TicketOrderEntitlement build() {
            return new TicketOrderEntitlement(this);
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GovId
    public int getAdult() {
        return this.adult;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates
    public Calendar getCalendarEndDate() {
        return this.endDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.CalendarDates
    public Calendar getCalendarStartDate() {
        return this.startDate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GovId
    public int getChild() {
        return this.child;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GovId
    public String getConfirmationNumber() {
        return this.orderConfirmationNumber;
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

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.GovId
    public int getSenior() {
        return this.senior;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public Entitlement.Type getType() {
        return Entitlement.Type.TICKET_ORDER;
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
        parcel.writeString(this.orderConfirmationNumber);
        parcel.writeInt(this.child);
        parcel.writeInt(this.adult);
        parcel.writeInt(this.senior);
        parcel.writeString(this.policyTitle);
        parcel.writeString(this.policyContent);
        parcel.writeString(this.finePrint);
    }

    public TicketOrderEntitlement(Builder builder) {
        super(builder);
        String str = builder.firstName;
        this.firstName = str;
        String str2 = builder.lastName;
        this.lastName = str2;
        this.fullName = l.k(TicketsAndPassesConstants.SINGLE_SPACE).l().g(str, str2, new Object[0]);
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
        this.numOfDays = builder.numOfDays;
        this.date = builder.date;
        this.orderConfirmationNumber = builder.orderConfirmationNumber;
        this.child = builder.child;
        this.adult = builder.adult;
        this.senior = builder.senior;
        this.policyTitle = builder.policyTitle;
        this.policyContent = builder.policyContent;
        this.finePrint = builder.finePrint;
    }

    private TicketOrderEntitlement(Parcel parcel) {
        super(parcel);
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.fullName = parcel.readString();
        this.startDate = (Calendar) parcel.readSerializable();
        this.endDate = (Calendar) parcel.readSerializable();
        this.date = parcel.readString();
        this.numOfDays = parcel.readInt();
        this.orderConfirmationNumber = parcel.readString();
        this.child = parcel.readInt();
        this.adult = parcel.readInt();
        this.senior = parcel.readInt();
        this.policyTitle = parcel.readString();
        this.policyContent = parcel.readString();
        this.finePrint = parcel.readString();
    }
}
