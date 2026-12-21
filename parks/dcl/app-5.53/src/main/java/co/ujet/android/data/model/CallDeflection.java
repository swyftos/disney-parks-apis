package co.ujet.android.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Keep;
import co.ujet.android.commons.libs.uson.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CallDeflection implements Parcelable {
    public static final Parcelable.Creator<CallDeflection> CREATOR = new Parcelable.Creator<CallDeflection>() { // from class: co.ujet.android.data.model.CallDeflection.1
        @Override // android.os.Parcelable.Creator
        public final CallDeflection createFromParcel(Parcel parcel) {
            return new CallDeflection(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final CallDeflection[] newArray(int i) {
            return new CallDeflection[i];
        }
    };

    @SerializedName("email")
    private boolean emailEnabled;

    @SerializedName("phone")
    private boolean phoneEnabled;

    @SerializedName("phone_number")
    private String phoneNumber;

    @SerializedName("scheduled_call")
    private boolean scheduledCallEnabled;

    @SerializedName("voicemail")
    private boolean voicemailEnabled;

    @Keep
    public CallDeflection() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public boolean hasEnabledChannel() {
        return isEmailEnabled() || isScheduledCallEnabled() || isVoicemailEnabled() || isPhoneEnabled();
    }

    public boolean isEmailEnabled() {
        return this.emailEnabled;
    }

    public boolean isPhoneEnabled() {
        return this.phoneEnabled && !TextUtils.isEmpty(this.phoneNumber);
    }

    public boolean isScheduledCallEnabled() {
        return this.scheduledCallEnabled;
    }

    public boolean isVoicemailEnabled() {
        return this.voicemailEnabled;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.scheduledCallEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.emailEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.voicemailEnabled ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.phoneEnabled ? (byte) 1 : (byte) 0);
        parcel.writeString(this.phoneNumber);
    }

    private CallDeflection(Parcel parcel) {
        this.scheduledCallEnabled = parcel.readByte() != 0;
        this.emailEnabled = parcel.readByte() != 0;
        this.voicemailEnabled = parcel.readByte() != 0;
        this.phoneEnabled = parcel.readByte() != 0;
        this.phoneNumber = parcel.readString();
    }
}
