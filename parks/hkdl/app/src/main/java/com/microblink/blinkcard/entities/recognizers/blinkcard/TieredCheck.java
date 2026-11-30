package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class TieredCheck implements Parcelable {
    public static final Parcelable.Creator<TieredCheck> CREATOR = new a();
    private final b a;
    private final d b;

    public class a implements Parcelable.Creator<TieredCheck> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TieredCheck createFromParcel(Parcel parcel) {
            return new TieredCheck(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TieredCheck[] newArray(int i) {
            return new TieredCheck[i];
        }
    }

    private TieredCheck(b bVar, d dVar) {
        this.a = bVar;
        this.b = dVar;
    }

    @Keep
    public static TieredCheck createFromNative(int i, int i2) {
        return new TieredCheck(b.values()[i], d.values()[i2]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.a);
        parcel.writeSerializable(this.b);
    }

    TieredCheck(Parcel parcel) {
        this.a = (b) parcel.readSerializable();
        this.b = (d) parcel.readSerializable();
    }
}
