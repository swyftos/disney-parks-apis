package com.microblink.blinkcard.activity.edit;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.library.R;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class BlinkCardEditStrings implements Parcelable {
    public static final Parcelable.Creator<BlinkCardEditStrings> CREATOR = new Parcelable.Creator<BlinkCardEditStrings>() { // from class: com.microblink.blinkcard.activity.edit.BlinkCardEditStrings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlinkCardEditStrings createFromParcel(Parcel parcel) {
            return new BlinkCardEditStrings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BlinkCardEditStrings[] newArray(int i) {
            return new BlinkCardEditStrings[i];
        }
    };
    final String IIlIIIllIl;
    final String IlIllIlIIl;
    final String IllIIIIllI;
    final String IllIIIllII;
    public final String errorCardExpired;
    public final String errorInvalidCardNumber;
    public final String errorInvalidDate;
    public final String errorInvalidIban;
    public final String errorInvalidSecurityCode;
    public final String errorRequiredFieldMissing;
    final String lIIIIIllll;
    final String lIlIIIIlIl;
    final String llIIIlllll;
    final String llIIlIIlll;
    final String llIIlIlIIl;
    final String lllIIIlIlI;

    /* JADX INFO: compiled from: line */
    public static class Builder {
        String IIlIIIllIl;
        String IlIllIlIIl;
        String IlIllIlllI;
        String IlIlllllII;
        String IllIIIIllI;
        String IllIIIllII;
        String IllIIlIIII;
        String lIIIIIlIlI;
        String lIIIIIllll;
        String lIlIIIIlIl;
        String llIIIlllll;
        String llIIlIIIll;
        String llIIlIIlll;
        String llIIlIlIIl;
        String lllIIIlIlI;
        String lllIlIlIIl;

        public Builder(Context context) {
            this.llIIlIlIIl = context.getString(R.string.mb_edit_results_title);
            this.IlIllIlIIl = context.getString(R.string.mb_edit_results_confirm);
            this.IllIIIllII = context.getString(R.string.mb_edit_default_hint);
            this.llIIIlllll = context.getString(R.string.mb_edit_results_card_number);
            this.IllIIIIllI = context.getString(R.string.mb_edit_results_expiry);
            this.lIlIIIIlIl = context.getString(R.string.mb_edit_results_iban);
            this.llIIlIIlll = context.getString(R.string.mb_edit_results_security_code);
            this.IIlIIIllIl = context.getString(R.string.mb_edit_results_owner);
            this.lIIIIIllll = context.getString(R.string.mb_edit_error_invalid_card_number);
            this.lllIIIlIlI = context.getString(R.string.mb_edit_error_expired);
            this.IlIllIlllI = context.getString(R.string.mb_edit_error_invalid_expiry_date);
            this.lllIlIlIIl = context.getString(R.string.mb_edit_error_invalid_iban);
            this.IllIIlIIII = context.getString(R.string.mb_edit_error_invalid_security_code);
            this.lIIIIIlIlI = context.getString(R.string.mb_edit_error_required_field);
            this.IlIlllllII = context.getString(R.string.mb_edit_error_dialog_msg);
            this.llIIlIIIll = context.getString(android.R.string.ok);
        }

        public BlinkCardEditStrings build() {
            return new BlinkCardEditStrings(this.llIIlIlIIl, this.IlIllIlIIl, this.IllIIIllII, this.llIIIlllll, this.IllIIIIllI, this.lIlIIIIlIl, this.llIIlIIlll, this.IIlIIIllIl, this.lIIIIIllll, this.lllIIIlIlI, this.IlIllIlllI, this.lllIlIlIIl, this.IllIIlIIII, this.lIIIIIlIlI, this.IlIlllllII, this.llIIlIIIll);
        }

        public Builder setButton(String str) {
            this.IlIllIlIIl = str;
            return this;
        }

        public Builder setErrorCardExpired(String str) {
            this.lllIIIlIlI = str;
            return this;
        }

        public Builder setErrorDialogButton(String str) {
            this.llIIlIIIll = str;
            return this;
        }

        public Builder setErrorDialogMessage(String str) {
            this.IlIlllllII = str;
            return this;
        }

        public Builder setErrorInvalidCardNumber(String str) {
            this.lIIIIIllll = str;
            return this;
        }

        public Builder setErrorInvalidDate(String str) {
            this.IlIllIlllI = str;
            return this;
        }

        public Builder setErrorInvalidIban(String str) {
            this.lllIlIlIIl = str;
            return this;
        }

        public Builder setErrorInvalidSecurityCode(String str) {
            this.IllIIlIIII = str;
            return this;
        }

        public Builder setErrorRequiredFieldMissing(String str) {
            this.lIIIIIlIlI = str;
            return this;
        }

        public Builder setLabelCardNumber(String str) {
            this.llIIIlllll = str;
            return this;
        }

        public Builder setLabelCardholderName(String str) {
            this.IIlIIIllIl = str;
            return this;
        }

        public Builder setLabelExpiryDate(String str) {
            this.IllIIIIllI = str;
            return this;
        }

        public Builder setLabelIban(String str) {
            this.lIlIIIIlIl = str;
            return this;
        }

        public Builder setLabelSecurityCode(String str) {
            this.llIIlIIlll = str;
            return this;
        }

        public Builder setRequiredFieldHint(String str) {
            this.IllIIIllII = str;
            return this;
        }

        public Builder setTitle(String str) {
            this.llIIlIlIIl = str;
            return this;
        }
    }

    BlinkCardEditStrings(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        this.llIIlIlIIl = str;
        this.IlIllIlIIl = str2;
        this.IllIIIllII = str3;
        this.llIIIlllll = str4;
        this.IllIIIIllI = str5;
        this.lIlIIIIlIl = str6;
        this.llIIlIIlll = str7;
        this.IIlIIIllIl = str8;
        this.errorInvalidCardNumber = str9;
        this.errorCardExpired = str10;
        this.errorInvalidDate = str11;
        this.errorInvalidIban = str12;
        this.errorInvalidSecurityCode = str13;
        this.errorRequiredFieldMissing = str14;
        this.lIIIIIllll = str15;
        this.lllIIIlIlI = str16;
    }

    public static BlinkCardEditStrings createDefault(Context context) {
        return new Builder(context).build();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.llIIlIlIIl);
        parcel.writeString(this.IlIllIlIIl);
        parcel.writeString(this.IllIIIllII);
        parcel.writeString(this.llIIIlllll);
        parcel.writeString(this.IllIIIIllI);
        parcel.writeString(this.lIlIIIIlIl);
        parcel.writeString(this.llIIlIIlll);
        parcel.writeString(this.IIlIIIllIl);
        parcel.writeString(this.errorInvalidCardNumber);
        parcel.writeString(this.errorCardExpired);
        parcel.writeString(this.errorInvalidDate);
        parcel.writeString(this.errorInvalidIban);
        parcel.writeString(this.errorInvalidSecurityCode);
        parcel.writeString(this.errorRequiredFieldMissing);
        parcel.writeString(this.lIIIIIllll);
        parcel.writeString(this.lllIIIlIlI);
    }

    BlinkCardEditStrings(Parcel parcel) {
        this.llIIlIlIIl = parcel.readString();
        this.IlIllIlIIl = parcel.readString();
        this.IllIIIllII = parcel.readString();
        this.llIIIlllll = parcel.readString();
        this.IllIIIIllI = parcel.readString();
        this.lIlIIIIlIl = parcel.readString();
        this.llIIlIIlll = parcel.readString();
        this.IIlIIIllIl = parcel.readString();
        this.errorInvalidCardNumber = parcel.readString();
        this.errorCardExpired = parcel.readString();
        this.errorInvalidDate = parcel.readString();
        this.errorInvalidIban = parcel.readString();
        this.errorInvalidSecurityCode = parcel.readString();
        this.errorRequiredFieldMissing = parcel.readString();
        this.lIIIIIllll = parcel.readString();
        this.lllIIIlIlI = parcel.readString();
    }
}
