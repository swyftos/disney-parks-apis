package com.disney.hkdlfulfillment.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b'\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b1\u0010\u0018¨\u00062"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/Localization;", "Landroid/os/Parcelable;", C4Constants.LogDomain.DEFAULT, "internalPrintingText", "nameEn", "nameTc", "nameSc", "nameJa", "nameKo", "nameTh", "nameMs", "nameId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", C4Constants.LogDomain.DEFAULT, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getInternalPrintingText", "b", "getNameEn", "c", "getNameTc", "d", "getNameSc", "e", "getNameJa", "f", "getNameKo", "g", "getNameTh", "h", "getNameMs", "i", "getNameId", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Localization implements Parcelable {
    public static final Parcelable.Creator<Localization> CREATOR = new a();
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String internalPrintingText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String nameEn;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String nameTc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String nameSc;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String nameJa;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String nameKo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String nameTh;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String nameMs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String nameId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<Localization> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Localization createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Localization(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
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
