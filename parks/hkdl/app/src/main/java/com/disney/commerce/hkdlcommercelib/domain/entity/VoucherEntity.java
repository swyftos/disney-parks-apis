package com.disney.commerce.hkdlcommercelib.domain.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "Landroid/os/Parcelable;", "code", C4Constants.LogDomain.DEFAULT, "eligibilityList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/EligibilityEntity;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCode", "()Ljava/lang/String;", "getEligibilityList", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VoucherEntity implements Parcelable {
    private final String code;
    private final List<EligibilityEntity> eligibilityList;
    public static final Parcelable.Creator<VoucherEntity> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<VoucherEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VoucherEntity createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(EligibilityEntity.CREATOR.createFromParcel(parcel));
            }
            return new VoucherEntity(string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VoucherEntity[] newArray(int i) {
            return new VoucherEntity[i];
        }
    }

    public VoucherEntity(String str, List<EligibilityEntity> list) {
        Intrinsics.checkNotNullParameter(str, "code");
        Intrinsics.checkNotNullParameter(list, "eligibilityList");
        this.code = str;
        this.eligibilityList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoucherEntity copy$default(VoucherEntity voucherEntity, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = voucherEntity.code;
        }
        if ((i & 2) != 0) {
            list = voucherEntity.eligibilityList;
        }
        return voucherEntity.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<EligibilityEntity> component2() {
        return this.eligibilityList;
    }

    public final VoucherEntity copy(String code, List<EligibilityEntity> eligibilityList) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(eligibilityList, "eligibilityList");
        return new VoucherEntity(code, eligibilityList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherEntity)) {
            return false;
        }
        VoucherEntity voucherEntity = (VoucherEntity) other;
        return Intrinsics.areEqual(this.code, voucherEntity.code) && Intrinsics.areEqual(this.eligibilityList, voucherEntity.eligibilityList);
    }

    public final String getCode() {
        return this.code;
    }

    public final List<EligibilityEntity> getEligibilityList() {
        return this.eligibilityList;
    }

    public int hashCode() {
        return (this.code.hashCode() * 31) + this.eligibilityList.hashCode();
    }

    public String toString() {
        return "VoucherEntity(code=" + this.code + ", eligibilityList=" + this.eligibilityList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.code);
        List<EligibilityEntity> list = this.eligibilityList;
        dest.writeInt(list.size());
        Iterator<EligibilityEntity> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
