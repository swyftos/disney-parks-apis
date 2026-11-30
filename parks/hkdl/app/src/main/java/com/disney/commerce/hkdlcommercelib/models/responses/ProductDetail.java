package com.disney.commerce.hkdlcommercelib.models.responses;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\b\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\n\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/ProductDetail;", "Landroid/os/Parcelable;", "longDescription", C4Constants.LogDomain.DEFAULT, "additionalInformation", "importantDetails", C4Constants.LogDomain.DEFAULT, "highlightInformation", "isTimeslotDPA", C4Constants.LogDomain.DEFAULT, "isShowDPA", "externalLink", "Lcom/disney/commerce/hkdlcommercelib/models/responses/ExternalLink;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/disney/commerce/hkdlcommercelib/models/responses/ExternalLink;)V", "getLongDescription", "()Ljava/lang/String;", "getAdditionalInformation", "getImportantDetails", "()Ljava/util/List;", "getHighlightInformation", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExternalLink", "()Lcom/disney/commerce/hkdlcommercelib/models/responses/ExternalLink;", "describeContents", C4Constants.LogDomain.DEFAULT, "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProductDetail implements Parcelable {
    private final String additionalInformation;
    private final ExternalLink externalLink;
    private final String highlightInformation;
    private final List<String> importantDetails;
    private final Boolean isShowDPA;
    private final Boolean isTimeslotDPA;
    private final String longDescription;
    public static final Parcelable.Creator<ProductDetail> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ProductDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDetail createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new ProductDetail(string, string2, arrayListCreateStringArrayList, string3, boolValueOf, boolValueOf2, parcel.readInt() != 0 ? ExternalLink.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDetail[] newArray(int i) {
            return new ProductDetail[i];
        }
    }

    public ProductDetail(String str, String str2, List<String> list, String str3, Boolean bool, Boolean bool2, ExternalLink externalLink) {
        this.longDescription = str;
        this.additionalInformation = str2;
        this.importantDetails = list;
        this.highlightInformation = str3;
        this.isTimeslotDPA = bool;
        this.isShowDPA = bool2;
        this.externalLink = externalLink;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getAdditionalInformation() {
        return this.additionalInformation;
    }

    public final ExternalLink getExternalLink() {
        return this.externalLink;
    }

    public final String getHighlightInformation() {
        return this.highlightInformation;
    }

    public final List<String> getImportantDetails() {
        return this.importantDetails;
    }

    public final String getLongDescription() {
        return this.longDescription;
    }

    /* JADX INFO: renamed from: isShowDPA, reason: from getter */
    public final Boolean getIsShowDPA() {
        return this.isShowDPA;
    }

    /* JADX INFO: renamed from: isTimeslotDPA, reason: from getter */
    public final Boolean getIsTimeslotDPA() {
        return this.isTimeslotDPA;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.longDescription);
        dest.writeString(this.additionalInformation);
        dest.writeStringList(this.importantDetails);
        dest.writeString(this.highlightInformation);
        Boolean bool = this.isTimeslotDPA;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isShowDPA;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        ExternalLink externalLink = this.externalLink;
        if (externalLink == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            externalLink.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ ProductDetail(String str, String str2, List list, String str3, Boolean bool, Boolean bool2, ExternalLink externalLink, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str3, bool, bool2, (i & 64) != 0 ? null : externalLink);
    }
}
