package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class LegLinked implements Parcelable {
    public static final Parcelable.Creator<LegLinked> CREATOR = new a();
    private int a;
    private int b;

    static class a implements Parcelable.Creator<LegLinked> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LegLinked[] newArray(int i) {
            return new LegLinked[i];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LegLinked createFromParcel(Parcel parcel) {
            return new LegLinked(parcel);
        }
    }

    public LegLinked() {
        this.a = -1;
        this.b = -1;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.b = i;
    }

    protected LegLinked(Parcel parcel) {
        this.a = -1;
        this.b = -1;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
    }
}
