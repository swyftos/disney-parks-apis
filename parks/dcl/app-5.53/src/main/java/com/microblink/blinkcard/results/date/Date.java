package com.microblink.blinkcard.results.date;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Date implements Parcelable, SimpleDateResult {
    public static final Parcelable.Creator<Date> CREATOR = new Parcelable.Creator<Date>() { // from class: com.microblink.blinkcard.results.date.Date.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Date createFromParcel(Parcel parcel) {
            return new Date(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Date[] newArray(int i) {
            return new Date[i];
        }
    };
    private final String IlIllIlIIl;
    private final boolean IllIIIllII;
    private final SimpleDate llIIlIlIIl;

    private Date(SimpleDate simpleDate, String str, boolean z) {
        this.llIIlIlIIl = simpleDate;
        this.IlIllIlIIl = str;
        this.IllIIIllII = z;
    }

    @Keep
    public static Date createFromDMY(int i, int i2, int i3, String str, boolean z) {
        return new Date(new SimpleDate(i, i2, i3), str, z);
    }

    @Keep
    public static Date createUnparsed(String str, boolean z) {
        return new Date(null, str, z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.microblink.blinkcard.results.date.SimpleDateResult
    public SimpleDate getDate() {
        return this.llIIlIlIIl;
    }

    public String getOriginalDateString() {
        return this.IlIllIlIIl;
    }

    public boolean isFilledByDomainKnowledge() {
        return this.IllIIIllII;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Date: ");
        SimpleDate simpleDate = this.llIIlIlIIl;
        sb.append(simpleDate == null ? SafeJsonPrimitive.NULL_STRING : simpleDate.toString());
        sb.append(", original string: ");
        sb.append(this.IlIllIlIIl);
        sb.append(", isFilledByDomainKnowledge: ");
        sb.append(this.IllIIIllII);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.llIIlIlIIl != null) {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.llIIlIlIIl.getDay());
            parcel.writeInt(this.llIIlIlIIl.getMonth());
            parcel.writeInt(this.llIIlIlIIl.getYear());
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeString(this.IlIllIlIIl);
        parcel.writeByte(this.IllIIIllII ? (byte) 1 : (byte) 0);
    }

    Date(Parcel parcel) {
        if (parcel.readByte() == 1) {
            this.llIIlIlIIl = new SimpleDate(parcel.readInt(), parcel.readInt(), parcel.readInt());
        } else {
            this.llIIlIlIIl = null;
        }
        this.IlIllIlIIl = parcel.readString();
        this.IllIIIllII = parcel.readByte() != 0;
    }
}
