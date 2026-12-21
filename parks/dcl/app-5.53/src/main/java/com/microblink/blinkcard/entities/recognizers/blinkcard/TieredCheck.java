package com.microblink.blinkcard.entities.recognizers.blinkcard;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class TieredCheck implements Parcelable {
    public static final Parcelable.Creator<TieredCheck> CREATOR = new Parcelable.Creator<TieredCheck>() { // from class: com.microblink.blinkcard.entities.recognizers.blinkcard.TieredCheck.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TieredCheck createFromParcel(Parcel parcel) {
            return new TieredCheck(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TieredCheck[] newArray(int i) {
            return new TieredCheck[i];
        }
    };
    private final MatchLevel IlIllIlIIl;
    private final CheckResult llIIlIlIIl;

    private TieredCheck(CheckResult checkResult, MatchLevel matchLevel) {
        this.llIIlIlIIl = checkResult;
        this.IlIllIlIIl = matchLevel;
    }

    @Keep
    public static TieredCheck createFromNative(int i, int i2) {
        return new TieredCheck(CheckResult.values()[i], MatchLevel.values()[i2]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CheckResult getCheckResult() {
        return this.llIIlIlIIl;
    }

    public MatchLevel getMatchLevel() {
        return this.IlIllIlIIl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.llIIlIlIIl);
        parcel.writeSerializable(this.IlIllIlIIl);
    }

    TieredCheck(Parcel parcel) {
        this.llIIlIlIIl = (CheckResult) parcel.readSerializable();
        this.IlIllIlIIl = (MatchLevel) parcel.readSerializable();
    }
}
