package com.disney.commerce.hkdlcommercelib.models.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\u000eHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0006\u0010$\u001a\u00020%J\u0013\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020%HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00060"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSection;", "Landroid/os/Parcelable;", "title", C4Constants.LogDomain.DEFAULT, "content", "remarks", "shouldShowInSectionDetail", C4Constants.LogDomain.DEFAULT, "isAlwaysExpanded", "isTNC", "items", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionItem;", "type", "Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionType;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getRemarks", "getShouldShowInSectionDetail", "()Z", "getItems", "()Ljava/util/List;", "getType", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", C4Constants.LogDomain.DEFAULT, "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DPADetailSection implements Parcelable {
    private final String content;
    private final boolean isAlwaysExpanded;
    private final boolean isTNC;
    private final List<DPADetailSectionItem> items;
    private final String remarks;
    private final boolean shouldShowInSectionDetail;
    private final String title;
    private final DPADetailSectionType type;
    public static final Parcelable.Creator<DPADetailSection> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<DPADetailSection> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DPADetailSection createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0 ? z : false;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(DPADetailSection.class.getClassLoader()));
            }
            return new DPADetailSection(string, string2, string3, z, z2, z3, arrayList, DPADetailSectionType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DPADetailSection[] newArray(int i) {
            return new DPADetailSection[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DPADetailSection(String str, String str2, String str3, boolean z, boolean z2, boolean z3, List<? extends DPADetailSectionItem> list, DPADetailSectionType dPADetailSectionType) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(dPADetailSectionType, "type");
        this.title = str;
        this.content = str2;
        this.remarks = str3;
        this.shouldShowInSectionDetail = z;
        this.isAlwaysExpanded = z2;
        this.isTNC = z3;
        this.items = list;
        this.type = dPADetailSectionType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DPADetailSection copy$default(DPADetailSection dPADetailSection, String str, String str2, String str3, boolean z, boolean z2, boolean z3, List list, DPADetailSectionType dPADetailSectionType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dPADetailSection.title;
        }
        if ((i & 2) != 0) {
            str2 = dPADetailSection.content;
        }
        if ((i & 4) != 0) {
            str3 = dPADetailSection.remarks;
        }
        if ((i & 8) != 0) {
            z = dPADetailSection.shouldShowInSectionDetail;
        }
        if ((i & 16) != 0) {
            z2 = dPADetailSection.isAlwaysExpanded;
        }
        if ((i & 32) != 0) {
            z3 = dPADetailSection.isTNC;
        }
        if ((i & 64) != 0) {
            list = dPADetailSection.items;
        }
        if ((i & 128) != 0) {
            dPADetailSectionType = dPADetailSection.type;
        }
        List list2 = list;
        DPADetailSectionType dPADetailSectionType2 = dPADetailSectionType;
        boolean z4 = z2;
        boolean z5 = z3;
        return dPADetailSection.copy(str, str2, str3, z, z4, z5, list2, dPADetailSectionType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemarks() {
        return this.remarks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldShowInSectionDetail() {
        return this.shouldShowInSectionDetail;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAlwaysExpanded() {
        return this.isAlwaysExpanded;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsTNC() {
        return this.isTNC;
    }

    public final List<DPADetailSectionItem> component7() {
        return this.items;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DPADetailSectionType getType() {
        return this.type;
    }

    public final DPADetailSection copy(String title, String content, String remarks, boolean shouldShowInSectionDetail, boolean isAlwaysExpanded, boolean isTNC, List<? extends DPADetailSectionItem> items, DPADetailSectionType type) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(type, "type");
        return new DPADetailSection(title, content, remarks, shouldShowInSectionDetail, isAlwaysExpanded, isTNC, items, type);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DPADetailSection)) {
            return false;
        }
        DPADetailSection dPADetailSection = (DPADetailSection) other;
        return Intrinsics.areEqual(this.title, dPADetailSection.title) && Intrinsics.areEqual(this.content, dPADetailSection.content) && Intrinsics.areEqual(this.remarks, dPADetailSection.remarks) && this.shouldShowInSectionDetail == dPADetailSection.shouldShowInSectionDetail && this.isAlwaysExpanded == dPADetailSection.isAlwaysExpanded && this.isTNC == dPADetailSection.isTNC && Intrinsics.areEqual(this.items, dPADetailSection.items) && this.type == dPADetailSection.type;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<DPADetailSectionItem> getItems() {
        return this.items;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public final boolean getShouldShowInSectionDetail() {
        return this.shouldShowInSectionDetail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final DPADetailSectionType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.content.hashCode()) * 31;
        String str = this.remarks;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.shouldShowInSectionDetail)) * 31) + Boolean.hashCode(this.isAlwaysExpanded)) * 31) + Boolean.hashCode(this.isTNC)) * 31) + this.items.hashCode()) * 31) + this.type.hashCode();
    }

    public final boolean isAlwaysExpanded() {
        return this.isAlwaysExpanded;
    }

    public final boolean isTNC() {
        return this.isTNC;
    }

    public String toString() {
        return "DPADetailSection(title=" + this.title + ", content=" + this.content + ", remarks=" + this.remarks + ", shouldShowInSectionDetail=" + this.shouldShowInSectionDetail + ", isAlwaysExpanded=" + this.isAlwaysExpanded + ", isTNC=" + this.isTNC + ", items=" + this.items + ", type=" + this.type + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.remarks);
        dest.writeInt(this.shouldShowInSectionDetail ? 1 : 0);
        dest.writeInt(this.isAlwaysExpanded ? 1 : 0);
        dest.writeInt(this.isTNC ? 1 : 0);
        List<DPADetailSectionItem> list = this.items;
        dest.writeInt(list.size());
        Iterator<DPADetailSectionItem> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
        dest.writeString(this.type.name());
    }

    public /* synthetic */ DPADetailSection(String str, String str2, String str3, boolean z, boolean z2, boolean z3, List list, DPADetailSectionType dPADetailSectionType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? CollectionsKt.emptyList() : list, dPADetailSectionType);
    }
}
