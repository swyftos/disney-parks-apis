package com.disney.commerce.hkdlcommercelib.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/EligibilityEntity;", "Landroid/os/Parcelable;", "eligibilityId", C4Constants.LogDomain.DEFAULT, "expiryDate", "eligibilityTypeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEligibilityId", "()Ljava/lang/String;", "getExpiryDate", "getEligibilityTypeId", "component1", "component2", "component3", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class EligibilityEntity implements Parcelable {
    private final String eligibilityId;
    private final String eligibilityTypeId;
    private final String expiryDate;
    public static final Parcelable.Creator<EligibilityEntity> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<EligibilityEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EligibilityEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EligibilityEntity(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EligibilityEntity[] newArray(int i) {
            return new EligibilityEntity[i];
        }
    }

    public EligibilityEntity(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "eligibilityId");
        Intrinsics.checkNotNullParameter(str2, "expiryDate");
        Intrinsics.checkNotNullParameter(str3, "eligibilityTypeId");
        this.eligibilityId = str;
        this.expiryDate = str2;
        this.eligibilityTypeId = str3;
    }

    public static /* synthetic */ EligibilityEntity copy$default(EligibilityEntity eligibilityEntity, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eligibilityEntity.eligibilityId;
        }
        if ((i & 2) != 0) {
            str2 = eligibilityEntity.expiryDate;
        }
        if ((i & 4) != 0) {
            str3 = eligibilityEntity.eligibilityTypeId;
        }
        return eligibilityEntity.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExpiryDate() {
        return this.expiryDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    public final EligibilityEntity copy(String eligibilityId, String expiryDate, String eligibilityTypeId) {
        Intrinsics.checkNotNullParameter(eligibilityId, "eligibilityId");
        Intrinsics.checkNotNullParameter(expiryDate, "expiryDate");
        Intrinsics.checkNotNullParameter(eligibilityTypeId, "eligibilityTypeId");
        return new EligibilityEntity(eligibilityId, expiryDate, eligibilityTypeId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EligibilityEntity)) {
            return false;
        }
        EligibilityEntity eligibilityEntity = (EligibilityEntity) other;
        return Intrinsics.areEqual(this.eligibilityId, eligibilityEntity.eligibilityId) && Intrinsics.areEqual(this.expiryDate, eligibilityEntity.expiryDate) && Intrinsics.areEqual(this.eligibilityTypeId, eligibilityEntity.eligibilityTypeId);
    }

    public final String getEligibilityId() {
        return this.eligibilityId;
    }

    public final String getEligibilityTypeId() {
        return this.eligibilityTypeId;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public int hashCode() {
        return (((this.eligibilityId.hashCode() * 31) + this.expiryDate.hashCode()) * 31) + this.eligibilityTypeId.hashCode();
    }

    public String toString() {
        return "EligibilityEntity(eligibilityId=" + this.eligibilityId + ", expiryDate=" + this.expiryDate + ", eligibilityTypeId=" + this.eligibilityTypeId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.eligibilityId);
        dest.writeString(this.expiryDate);
        dest.writeString(this.eligibilityTypeId);
    }
}
