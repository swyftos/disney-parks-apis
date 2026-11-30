package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class DocumentLivenessCheckSingleSideResult implements Parcelable {
    public static final Parcelable.Creator<DocumentLivenessCheckSingleSideResult> CREATOR = new a();
    private final TieredCheck a;
    private final TieredCheck b;
    private final b c;

    public class a implements Parcelable.Creator<DocumentLivenessCheckSingleSideResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DocumentLivenessCheckSingleSideResult createFromParcel(Parcel parcel) {
            return new DocumentLivenessCheckSingleSideResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DocumentLivenessCheckSingleSideResult[] newArray(int i) {
            return new DocumentLivenessCheckSingleSideResult[i];
        }
    }

    private DocumentLivenessCheckSingleSideResult(TieredCheck tieredCheck, TieredCheck tieredCheck2, b bVar) {
        this.a = tieredCheck;
        this.b = tieredCheck2;
        this.c = bVar;
    }

    @Keep
    public static DocumentLivenessCheckSingleSideResult createFromNative(TieredCheck tieredCheck, TieredCheck tieredCheck2, int i) {
        return new DocumentLivenessCheckSingleSideResult(tieredCheck, tieredCheck2, b.values()[i]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeSerializable(this.c);
    }

    DocumentLivenessCheckSingleSideResult(Parcel parcel) {
        this.a = (TieredCheck) parcel.readParcelable(TieredCheck.class.getClassLoader());
        this.b = (TieredCheck) parcel.readParcelable(TieredCheck.class.getClassLoader());
        this.c = (b) parcel.readSerializable();
    }
}
