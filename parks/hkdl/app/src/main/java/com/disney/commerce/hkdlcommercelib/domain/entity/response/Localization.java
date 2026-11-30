package com.disney.commerce.hkdlcommercelib.domain.entity.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\"\u001a\u00020#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020#HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020#R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006/"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Localization;", "Landroid/os/Parcelable;", "internalPrintingText", C4Constants.LogDomain.DEFAULT, "nameEn", "nameTc", "nameSc", "nameJa", "nameKo", "nameTh", "nameMs", "nameId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInternalPrintingText", "()Ljava/lang/String;", "getNameEn", "getNameTc", "getNameSc", "getNameJa", "getNameKo", "getNameTh", "getNameMs", "getNameId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Localization implements Parcelable {
    private final String internalPrintingText;
    private final String nameEn;
    private final String nameId;
    private final String nameJa;
    private final String nameKo;
    private final String nameMs;
    private final String nameSc;
    private final String nameTc;
    private final String nameTh;
    public static final Parcelable.Creator<Localization> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<Localization> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Localization createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Localization(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Localization[] newArray(int i) {
            return new Localization[i];
        }
    }

    public Localization(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.internalPrintingText = str;
        this.nameEn = str2;
        this.nameTc = str3;
        this.nameSc = str4;
        this.nameJa = str5;
        this.nameKo = str6;
        this.nameTh = str7;
        this.nameMs = str8;
        this.nameId = str9;
    }

    public static /* synthetic */ Localization copy$default(Localization localization, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 1) != 0) {
            str = localization.internalPrintingText;
        }
        if ((i & 2) != 0) {
            str2 = localization.nameEn;
        }
        if ((i & 4) != 0) {
            str3 = localization.nameTc;
        }
        if ((i & 8) != 0) {
            str4 = localization.nameSc;
        }
        if ((i & 16) != 0) {
            str5 = localization.nameJa;
        }
        if ((i & 32) != 0) {
            str6 = localization.nameKo;
        }
        if ((i & 64) != 0) {
            str7 = localization.nameTh;
        }
        if ((i & 128) != 0) {
            str8 = localization.nameMs;
        }
        if ((i & 256) != 0) {
            str9 = localization.nameId;
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return localization.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInternalPrintingText() {
        return this.internalPrintingText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNameEn() {
        return this.nameEn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNameTc() {
        return this.nameTc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNameSc() {
        return this.nameSc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNameJa() {
        return this.nameJa;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNameKo() {
        return this.nameKo;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getNameTh() {
        return this.nameTh;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getNameMs() {
        return this.nameMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNameId() {
        return this.nameId;
    }

    public final Localization copy(String internalPrintingText, String nameEn, String nameTc, String nameSc, String nameJa, String nameKo, String nameTh, String nameMs, String nameId) {
        return new Localization(internalPrintingText, nameEn, nameTc, nameSc, nameJa, nameKo, nameTh, nameMs, nameId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Localization)) {
            return false;
        }
        Localization localization = (Localization) other;
        return Intrinsics.areEqual(this.internalPrintingText, localization.internalPrintingText) && Intrinsics.areEqual(this.nameEn, localization.nameEn) && Intrinsics.areEqual(this.nameTc, localization.nameTc) && Intrinsics.areEqual(this.nameSc, localization.nameSc) && Intrinsics.areEqual(this.nameJa, localization.nameJa) && Intrinsics.areEqual(this.nameKo, localization.nameKo) && Intrinsics.areEqual(this.nameTh, localization.nameTh) && Intrinsics.areEqual(this.nameMs, localization.nameMs) && Intrinsics.areEqual(this.nameId, localization.nameId);
    }

    public final String getInternalPrintingText() {
        return this.internalPrintingText;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final String getNameId() {
        return this.nameId;
    }

    public final String getNameJa() {
        return this.nameJa;
    }

    public final String getNameKo() {
        return this.nameKo;
    }

    public final String getNameMs() {
        return this.nameMs;
    }

    public final String getNameSc() {
        return this.nameSc;
    }

    public final String getNameTc() {
        return this.nameTc;
    }

    public final String getNameTh() {
        return this.nameTh;
    }

    public int hashCode() {
        String str = this.internalPrintingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nameEn;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nameTc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nameSc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nameJa;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nameKo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.nameTh;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.nameMs;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.nameId;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public String toString() {
        return "Localization(internalPrintingText=" + this.internalPrintingText + ", nameEn=" + this.nameEn + ", nameTc=" + this.nameTc + ", nameSc=" + this.nameSc + ", nameJa=" + this.nameJa + ", nameKo=" + this.nameKo + ", nameTh=" + this.nameTh + ", nameMs=" + this.nameMs + ", nameId=" + this.nameId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.internalPrintingText);
        dest.writeString(this.nameEn);
        dest.writeString(this.nameTc);
        dest.writeString(this.nameSc);
        dest.writeString(this.nameJa);
        dest.writeString(this.nameKo);
        dest.writeString(this.nameTh);
        dest.writeString(this.nameMs);
        dest.writeString(this.nameId);
    }
}
