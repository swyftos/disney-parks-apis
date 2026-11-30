package com.disney.commerce.hkdlcommercelib.models.responses;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J]\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010¨\u0006%"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/Collectable;", C4Constants.LogDomain.DEFAULT, "collectableId", C4Constants.LogDomain.DEFAULT, "title", "imageUrl", "howToCollect", "displayOrder", C4Constants.LogDomain.DEFAULT, "isVisible", C4Constants.LogDomain.DEFAULT, "isAvailable", "scope", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZLjava/lang/String;)V", "getCollectableId", "()Ljava/lang/String;", "getTitle", "getImageUrl", "getHowToCollect", "getDisplayOrder", "()I", "()Z", "getScope", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Collectable {
    public static final int $stable = 0;
    private final String collectableId;
    private final int displayOrder;
    private final String howToCollect;
    private final String imageUrl;
    private final boolean isAvailable;
    private final boolean isVisible;
    private final String scope;
    private final String title;

    public Collectable(String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5) {
        Intrinsics.checkNotNullParameter(str, "collectableId");
        Intrinsics.checkNotNullParameter(str3, "imageUrl");
        Intrinsics.checkNotNullParameter(str5, "scope");
        this.collectableId = str;
        this.title = str2;
        this.imageUrl = str3;
        this.howToCollect = str4;
        this.displayOrder = i;
        this.isVisible = z;
        this.isAvailable = z2;
        this.scope = str5;
    }

    public static /* synthetic */ Collectable copy$default(Collectable collectable, String str, String str2, String str3, String str4, int i, boolean z, boolean z2, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = collectable.collectableId;
        }
        if ((i2 & 2) != 0) {
            str2 = collectable.title;
        }
        if ((i2 & 4) != 0) {
            str3 = collectable.imageUrl;
        }
        if ((i2 & 8) != 0) {
            str4 = collectable.howToCollect;
        }
        if ((i2 & 16) != 0) {
            i = collectable.displayOrder;
        }
        if ((i2 & 32) != 0) {
            z = collectable.isVisible;
        }
        if ((i2 & 64) != 0) {
            z2 = collectable.isAvailable;
        }
        if ((i2 & 128) != 0) {
            str5 = collectable.scope;
        }
        boolean z3 = z2;
        String str6 = str5;
        int i3 = i;
        boolean z4 = z;
        return collectable.copy(str, str2, str3, str4, i3, z4, z3, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCollectableId() {
        return this.collectableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHowToCollect() {
        return this.howToCollect;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    public final Collectable copy(String collectableId, String title, String imageUrl, String howToCollect, int displayOrder, boolean isVisible, boolean isAvailable, String scope) {
        Intrinsics.checkNotNullParameter(collectableId, "collectableId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new Collectable(collectableId, title, imageUrl, howToCollect, displayOrder, isVisible, isAvailable, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Collectable)) {
            return false;
        }
        Collectable collectable = (Collectable) other;
        return Intrinsics.areEqual(this.collectableId, collectable.collectableId) && Intrinsics.areEqual(this.title, collectable.title) && Intrinsics.areEqual(this.imageUrl, collectable.imageUrl) && Intrinsics.areEqual(this.howToCollect, collectable.howToCollect) && this.displayOrder == collectable.displayOrder && this.isVisible == collectable.isVisible && this.isAvailable == collectable.isAvailable && Intrinsics.areEqual(this.scope, collectable.scope);
    }

    public final String getCollectableId() {
        return this.collectableId;
    }

    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    public final String getHowToCollect() {
        return this.howToCollect;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getScope() {
        return this.scope;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.collectableId.hashCode() * 31;
        String str = this.title;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.imageUrl.hashCode()) * 31;
        String str2 = this.howToCollect;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.displayOrder)) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.scope.hashCode();
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public String toString() {
        return "Collectable(collectableId=" + this.collectableId + ", title=" + this.title + ", imageUrl=" + this.imageUrl + ", howToCollect=" + this.howToCollect + ", displayOrder=" + this.displayOrder + ", isVisible=" + this.isVisible + ", isAvailable=" + this.isAvailable + ", scope=" + this.scope + ")";
    }
}
