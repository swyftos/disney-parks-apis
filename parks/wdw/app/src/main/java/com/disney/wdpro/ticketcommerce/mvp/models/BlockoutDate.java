package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes28.dex */
public class BlockoutDate implements Parcelable {
    public static final Parcelable.Creator<BlockoutDate> CREATOR = new Parcelable.Creator<BlockoutDate>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.BlockoutDate.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockoutDate createFromParcel(Parcel parcel) {
            return new BlockoutDate(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlockoutDate[] newArray(int i) {
            return new BlockoutDate[i];
        }
    };
    public static final String LINK_TEXT_TOKEN = "[linkText]";
    private String backOfBrickBody;
    private String backOfBrickDescription;
    private String backOfBrickTitle;
    private String description;
    private String link;
    private String linkText;

    public static final class Builder {
        private String backOfBrickBody;
        private String backOfBrickDescription;
        private String backOfBrickTitle;
        private String description;
        private String link;
        private String linkText;

        public BlockoutDate build() {
            return new BlockoutDate(this);
        }

        public Builder withBackOfBrickBody(String str) {
            this.backOfBrickBody = str;
            return this;
        }

        public Builder withBackOfBrickDescription(String str) {
            this.backOfBrickDescription = str;
            return this;
        }

        public Builder withBackOfBrickTitle(String str) {
            this.backOfBrickTitle = str;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withLink(String str) {
            this.link = str;
            return this;
        }

        public Builder withLinkText(String str) {
            this.linkText = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBackOfBrickBody() {
        return this.backOfBrickBody;
    }

    public String getBackOfBrickDescription() {
        return this.backOfBrickDescription;
    }

    public String getBackOfBrickTitle() {
        return this.backOfBrickTitle;
    }

    public String getDescription() {
        return this.description;
    }

    public String getLink() {
        return this.link;
    }

    public String getLinkText() {
        return this.linkText;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.description);
        parcel.writeString(this.backOfBrickDescription);
        parcel.writeString(this.backOfBrickTitle);
        parcel.writeString(this.backOfBrickBody);
        parcel.writeString(this.linkText);
        parcel.writeString(this.link);
    }

    private BlockoutDate(Builder builder) {
        this.description = builder.description;
        this.backOfBrickDescription = builder.backOfBrickDescription;
        this.backOfBrickTitle = builder.backOfBrickTitle;
        this.backOfBrickBody = builder.backOfBrickBody;
        this.linkText = builder.linkText;
        this.link = builder.link;
    }

    protected BlockoutDate(Parcel parcel) {
        this.description = parcel.readString();
        this.backOfBrickDescription = parcel.readString();
        this.backOfBrickTitle = parcel.readString();
        this.backOfBrickBody = parcel.readString();
        this.linkText = parcel.readString();
        this.link = parcel.readString();
    }
}
