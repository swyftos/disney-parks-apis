package com.disney.wdpro.ticketcommerce.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;

/* JADX INFO: loaded from: classes28.dex */
public class PartyMemberItem implements g, Parcelable {
    public static final Parcelable.Creator<PartyMemberItem> CREATOR = new Parcelable.Creator<PartyMemberItem>() { // from class: com.disney.wdpro.ticketcommerce.ui.model.PartyMemberItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartyMemberItem createFromParcel(Parcel parcel) {
            return new PartyMemberItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PartyMemberItem[] newArray(int i) {
            return new PartyMemberItem[i];
        }
    };
    private String avatarUrl;
    private String firstName;
    private String lastName;
    private boolean loggedInUser;
    private int viewType;

    public static class Builder {
        private String avatarUrl;
        private String firstName;
        private String lastName;
        private boolean loggedInUser;

        public Builder(String str, String str2) {
            this.firstName = str;
            this.lastName = str2;
        }

        public PartyMemberItem build() {
            return new PartyMemberItem(this);
        }

        public Builder isLoggedInUser() {
            this.loggedInUser = true;
            return this;
        }

        public Builder withAvatarUrl(String str) {
            this.avatarUrl = str;
            return this;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public int getViewType() {
        return this.viewType;
    }

    public boolean isLoggedInUser() {
        return this.loggedInUser;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.avatarUrl);
        parcel.writeInt(this.loggedInUser ? 1 : 0);
    }

    private PartyMemberItem(Builder builder) {
        this.viewType = RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.avatarUrl = builder.avatarUrl;
        this.loggedInUser = builder.loggedInUser;
    }

    protected PartyMemberItem(Parcel parcel) {
        this.viewType = RecyclerViewConstants.HUB_PARTY_MEMBER_ITEM;
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.avatarUrl = parcel.readString();
        this.loggedInUser = parcel.readInt() == 1;
    }
}
