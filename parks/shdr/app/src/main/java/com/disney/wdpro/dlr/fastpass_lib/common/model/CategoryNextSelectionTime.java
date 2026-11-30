package com.disney.wdpro.dlr.fastpass_lib.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class CategoryNextSelectionTime implements Serializable, Parcelable {
    public static final Parcelable.Creator<CategoryNextSelectionTime> CREATOR = new Parcelable.Creator<CategoryNextSelectionTime>() { // from class: com.disney.wdpro.dlr.fastpass_lib.common.model.CategoryNextSelectionTime.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CategoryNextSelectionTime createFromParcel(Parcel parcel) {
            return new CategoryNextSelectionTime(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CategoryNextSelectionTime[] newArray(int i) {
            return new CategoryNextSelectionTime[i];
        }
    };
    String categoryCode;
    Date categoryEndTime;
    Date nextSelectionTime;

    protected CategoryNextSelectionTime(Parcel parcel) {
        this.categoryCode = parcel.readString();
        long j = parcel.readLong();
        if (j != 0) {
            this.nextSelectionTime = new Date(j);
            this.categoryEndTime = new Date(j);
        }
    }

    public CategoryNextSelectionTime(String str, Date date, Date date2) {
        this.categoryCode = str;
        this.nextSelectionTime = date;
        this.categoryEndTime = date2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCategoryCode() {
        return this.categoryCode;
    }

    public Date getCategoryEndTime() {
        return this.categoryEndTime;
    }

    public Date getNextSelectionTime() {
        return this.nextSelectionTime;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.categoryCode);
        Date date = this.nextSelectionTime;
        if (date != null) {
            parcel.writeLong(date.getTime());
        } else {
            parcel.writeLong(0L);
        }
        Date date2 = this.categoryEndTime;
        if (date2 != null) {
            parcel.writeLong(date2.getTime());
        } else {
            parcel.writeLong(0L);
        }
    }
}
