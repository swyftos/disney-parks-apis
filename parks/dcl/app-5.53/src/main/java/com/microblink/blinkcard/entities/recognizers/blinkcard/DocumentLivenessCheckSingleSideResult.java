package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class DocumentLivenessCheckSingleSideResult implements Parcelable {
    public static final Parcelable.Creator<DocumentLivenessCheckSingleSideResult> CREATOR = new Parcelable.Creator<DocumentLivenessCheckSingleSideResult>() { // from class: com.microblink.blinkcard.entities.recognizers.blinkcard.DocumentLivenessCheckSingleSideResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DocumentLivenessCheckSingleSideResult createFromParcel(Parcel parcel) {
            return new DocumentLivenessCheckSingleSideResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DocumentLivenessCheckSingleSideResult[] newArray(int i) {
            return new DocumentLivenessCheckSingleSideResult[i];
        }
    };
    private final TieredCheck IlIllIlIIl;
    private final CheckResult IllIIIllII;
    private final TieredCheck llIIlIlIIl;

    private DocumentLivenessCheckSingleSideResult(TieredCheck tieredCheck, TieredCheck tieredCheck2, CheckResult checkResult) {
        this.llIIlIlIIl = tieredCheck;
        this.IlIllIlIIl = tieredCheck2;
        this.IllIIIllII = checkResult;
    }

    @Keep
    public static DocumentLivenessCheckSingleSideResult createFromNative(TieredCheck tieredCheck, TieredCheck tieredCheck2, int i) {
        return new DocumentLivenessCheckSingleSideResult(tieredCheck, tieredCheck2, CheckResult.values()[i]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CheckResult getHandPresenceCheck() {
        return this.IllIIIllII;
    }

    public TieredCheck getPhotocopyCheck() {
        return this.IlIllIlIIl;
    }

    public TieredCheck getScreenCheck() {
        return this.llIIlIlIIl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.llIIlIlIIl, i);
        parcel.writeParcelable(this.IlIllIlIIl, i);
        parcel.writeSerializable(this.IllIIIllII);
    }

    DocumentLivenessCheckSingleSideResult(Parcel parcel) {
        this.llIIlIlIIl = (TieredCheck) parcel.readParcelable(TieredCheck.class.getClassLoader());
        this.IlIllIlIIl = (TieredCheck) parcel.readParcelable(TieredCheck.class.getClassLoader());
        this.IllIIIllII = (CheckResult) parcel.readSerializable();
    }
}
