package com.microblink.blinkcard.results.date;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class Date implements Parcelable {
    public static final Parcelable.Creator<Date> CREATOR = new a();
    private final vg0.a a;
    private final String b;
    private final boolean c;

    public class a implements Parcelable.Creator<Date> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Date createFromParcel(Parcel parcel) {
            return new Date(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Date[] newArray(int i) {
            return new Date[i];
        }
    }

    private Date(vg0.a aVar, String str, boolean z) {
        this.a = aVar;
        this.b = str;
        this.c = z;
    }

    @Keep
    public static Date createFromDMY(int i, int i2, int i3, String str, boolean z) {
        return new Date(new vg0.a(i, i2, i3), str, z);
    }

    @Keep
    public static Date createUnparsed(String str, boolean z) {
        return new Date(null, str, z);
    }

    public vg0.a a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Date: ");
        vg0.a aVar = this.a;
        sb.append(aVar == null ? "null" : aVar.toString());
        sb.append(", original string: ");
        sb.append(this.b);
        sb.append(", isFilledByDomainKnowledge: ");
        sb.append(this.c);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.a != null) {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.a.a());
            parcel.writeInt(this.a.b());
            parcel.writeInt(this.a.c());
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeString(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
    }

    Date(Parcel parcel) {
        if (parcel.readByte() == 1) {
            this.a = new vg0.a(parcel.readInt(), parcel.readInt(), parcel.readInt());
        } else {
            this.a = null;
        }
        this.b = parcel.readString();
        this.c = parcel.readByte() != 0;
    }
}
