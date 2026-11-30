package com.disney.wdpro.opp.dine.common;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class Promotions implements Parcelable {
    public static final Parcelable.Creator<Promotions> CREATOR = new a();
    private Map<String, UserPromoSelection> appliedPromotions;
    private String applyingPromoCode;
    private List<String> discountIdsList;
    private String selectedPromoCode;

    class a implements Parcelable.Creator<Promotions> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Promotions createFromParcel(Parcel parcel) {
            return new Promotions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Promotions[] newArray(int i) {
            return new Promotions[i];
        }
    }

    public Promotions() {
        this.appliedPromotions = new LinkedHashMap();
    }

    public Map<String, UserPromoSelection> a() {
        return this.appliedPromotions;
    }

    public List<String> b() {
        return this.discountIdsList;
    }

    public String c() {
        String str = this.selectedPromoCode;
        this.selectedPromoCode = null;
        return str;
    }

    public void d(String str) {
        this.applyingPromoCode = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.selectedPromoCode);
        parcel.writeInt(this.appliedPromotions.size());
        for (Map.Entry<String, UserPromoSelection> entry : this.appliedPromotions.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeParcelable(entry.getValue(), 0);
        }
    }

    protected Promotions(Parcel parcel) {
        this.selectedPromoCode = parcel.readString();
        int i = parcel.readInt();
        this.appliedPromotions = new HashMap(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.appliedPromotions.put(parcel.readString(), (UserPromoSelection) parcel.readParcelable(UserPromoSelection.class.getClassLoader()));
        }
    }
}
