package com.disney.commerce.hkdlcommercelib.features.collectable.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001J\u0006\u0010\"\u001a\u00020\u0006J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0014\"\u0004\b\u0017\u0010\u0018¨\u0006-"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableItem;", "Landroid/os/Parcelable;", "collectableId", C4Constants.LogDomain.DEFAULT, "imageUrl", "displayOrder", C4Constants.LogDomain.DEFAULT, "isVisible", C4Constants.LogDomain.DEFAULT, "isAvailable", "scope", "createdDateTime", "isAchieved", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;Ljava/lang/String;Z)V", "getCollectableId", "()Ljava/lang/String;", "getImageUrl", "getDisplayOrder", "()I", "()Z", "getScope", "getCreatedDateTime", "setAchieved", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class CollectableItem implements Parcelable {
    private final String collectableId;
    private final String createdDateTime;
    private final int displayOrder;
    private final String imageUrl;
    private boolean isAchieved;
    private final boolean isAvailable;
    private final boolean isVisible;
    private final String scope;
    public static final Parcelable.Creator<CollectableItem> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<CollectableItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CollectableItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i = parcel.readInt();
            boolean z = false;
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            }
            if (parcel.readInt() == 0) {
                z2 = z;
            }
            String string3 = parcel.readString();
            boolean z3 = true;
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                z3 = false;
            }
            return new CollectableItem(string, string2, i, z, z2, string3, string4, z3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CollectableItem[] newArray(int i) {
            return new CollectableItem[i];
        }
    }

    public CollectableItem(String str, String str2, int i, boolean z, boolean z2, String str3, String str4, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "collectableId");
        Intrinsics.checkNotNullParameter(str2, "imageUrl");
        Intrinsics.checkNotNullParameter(str3, "scope");
        this.collectableId = str;
        this.imageUrl = str2;
        this.displayOrder = i;
        this.isVisible = z;
        this.isAvailable = z2;
        this.scope = str3;
        this.createdDateTime = str4;
        this.isAchieved = z3;
    }

    public static /* synthetic */ CollectableItem copy$default(CollectableItem collectableItem, String str, String str2, int i, boolean z, boolean z2, String str3, String str4, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = collectableItem.collectableId;
        }
        if ((i2 & 2) != 0) {
            str2 = collectableItem.imageUrl;
        }
        if ((i2 & 4) != 0) {
            i = collectableItem.displayOrder;
        }
        if ((i2 & 8) != 0) {
            z = collectableItem.isVisible;
        }
        if ((i2 & 16) != 0) {
            z2 = collectableItem.isAvailable;
        }
        if ((i2 & 32) != 0) {
            str3 = collectableItem.scope;
        }
        if ((i2 & 64) != 0) {
            str4 = collectableItem.createdDateTime;
        }
        if ((i2 & 128) != 0) {
            z3 = collectableItem.isAchieved;
        }
        String str5 = str4;
        boolean z4 = z3;
        boolean z5 = z2;
        String str6 = str3;
        return collectableItem.copy(str, str2, i, z, z5, str6, str5, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCollectableId() {
        return this.collectableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsAchieved() {
        return this.isAchieved;
    }

    public final CollectableItem copy(String collectableId, String imageUrl, int displayOrder, boolean isVisible, boolean isAvailable, String scope, String createdDateTime, boolean isAchieved) {
        Intrinsics.checkNotNullParameter(collectableId, "collectableId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new CollectableItem(collectableId, imageUrl, displayOrder, isVisible, isAvailable, scope, createdDateTime, isAchieved);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectableItem)) {
            return false;
        }
        CollectableItem collectableItem = (CollectableItem) other;
        return Intrinsics.areEqual(this.collectableId, collectableItem.collectableId) && Intrinsics.areEqual(this.imageUrl, collectableItem.imageUrl) && this.displayOrder == collectableItem.displayOrder && this.isVisible == collectableItem.isVisible && this.isAvailable == collectableItem.isAvailable && Intrinsics.areEqual(this.scope, collectableItem.scope) && Intrinsics.areEqual(this.createdDateTime, collectableItem.createdDateTime) && this.isAchieved == collectableItem.isAchieved;
    }

    public final String getCollectableId() {
        return this.collectableId;
    }

    public final String getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getScope() {
        return this.scope;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.collectableId.hashCode() * 31) + this.imageUrl.hashCode()) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.scope.hashCode()) * 31;
        String str = this.createdDateTime;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isAchieved);
    }

    public final boolean isAchieved() {
        return this.isAchieved;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setAchieved(boolean z) {
        this.isAchieved = z;
    }

    public String toString() {
        return "CollectableItem(collectableId=" + this.collectableId + ", imageUrl=" + this.imageUrl + ", displayOrder=" + this.displayOrder + ", isVisible=" + this.isVisible + ", isAvailable=" + this.isAvailable + ", scope=" + this.scope + ", createdDateTime=" + this.createdDateTime + ", isAchieved=" + this.isAchieved + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.collectableId);
        dest.writeString(this.imageUrl);
        dest.writeInt(this.displayOrder);
        dest.writeInt(this.isVisible ? 1 : 0);
        dest.writeInt(this.isAvailable ? 1 : 0);
        dest.writeString(this.scope);
        dest.writeString(this.createdDateTime);
        dest.writeInt(this.isAchieved ? 1 : 0);
    }

    public /* synthetic */ CollectableItem(String str, String str2, int i, boolean z, boolean z2, String str3, String str4, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, z, z2, str3, str4, (i2 & 128) != 0 ? false : z3);
    }
}
