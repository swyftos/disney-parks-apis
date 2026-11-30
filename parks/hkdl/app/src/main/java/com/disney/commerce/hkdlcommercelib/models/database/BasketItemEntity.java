package com.disney.commerce.hkdlcommercelib.models.database;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b7\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0001CB\u0085\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0006\u00101\u001a\u00020\rJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\rHÆ\u0003J\t\u0010<\u001a\u00020\rHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0087\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010?\u001a\u00020\r2\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\u0003HÖ\u0001J\t\u0010B\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR\u001e\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010(\"\u0004\b-\u0010*R\u001e\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010(\"\u0004\b.\u0010*R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001b¨\u0006D"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/database/BasketItemEntity;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "productId", C4Constants.LogDomain.DEFAULT, "quantity", CommerceConstants.DEEPLINK_PARAM_POI, "eventID", "showtime", "Ljava/util/Date;", "showtimeTo", "isAvailable", C4Constants.LogDomain.DEFAULT, "listingsId", "isMarkAsDeleted", "isReady", "referenceId", "<init>", "(ILjava/lang/String;ILjava/lang/String;ILjava/util/Date;Ljava/util/Date;ZLjava/lang/String;ZZLjava/lang/String;)V", "getId", "()I", "setId", "(I)V", "getProductId", "()Ljava/lang/String;", "setProductId", "(Ljava/lang/String;)V", "getQuantity", "setQuantity", "getPoi", "setPoi", "getEventID", "setEventID", "getShowtime", "()Ljava/util/Date;", "setShowtime", "(Ljava/util/Date;)V", "getShowtimeTo", "setShowtimeTo", "()Z", "setAvailable", "(Z)V", "getListingsId", "setListingsId", "setMarkAsDeleted", "setReady", "getReferenceId", "setReferenceId", "hasSelectedTimeSlot", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class BasketItemEntity {
    public static final int NOT_SELECTED_EVENT_ID = -1;
    private int eventID;
    private int id;
    private boolean isAvailable;
    private boolean isMarkAsDeleted;
    private boolean isReady;
    private String listingsId;
    private String poi;
    private String productId;
    private int quantity;
    private String referenceId;
    private Date showtime;
    private Date showtimeTo;
    public static final int $stable = 8;

    public BasketItemEntity() {
        this(0, null, 0, null, 0, null, null, false, null, false, false, null, 4095, null);
    }

    public static /* synthetic */ BasketItemEntity copy$default(BasketItemEntity basketItemEntity, int i, String str, int i2, String str2, int i3, Date date, Date date2, boolean z, String str3, boolean z2, boolean z3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = basketItemEntity.id;
        }
        if ((i4 & 2) != 0) {
            str = basketItemEntity.productId;
        }
        if ((i4 & 4) != 0) {
            i2 = basketItemEntity.quantity;
        }
        if ((i4 & 8) != 0) {
            str2 = basketItemEntity.poi;
        }
        if ((i4 & 16) != 0) {
            i3 = basketItemEntity.eventID;
        }
        if ((i4 & 32) != 0) {
            date = basketItemEntity.showtime;
        }
        if ((i4 & 64) != 0) {
            date2 = basketItemEntity.showtimeTo;
        }
        if ((i4 & 128) != 0) {
            z = basketItemEntity.isAvailable;
        }
        if ((i4 & 256) != 0) {
            str3 = basketItemEntity.listingsId;
        }
        if ((i4 & 512) != 0) {
            z2 = basketItemEntity.isMarkAsDeleted;
        }
        if ((i4 & 1024) != 0) {
            z3 = basketItemEntity.isReady;
        }
        if ((i4 & 2048) != 0) {
            str4 = basketItemEntity.referenceId;
        }
        boolean z4 = z3;
        String str5 = str4;
        String str6 = str3;
        boolean z5 = z2;
        Date date3 = date2;
        boolean z6 = z;
        int i5 = i3;
        Date date4 = date;
        return basketItemEntity.copy(i, str, i2, str2, i5, date4, date3, z6, str6, z5, z4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsMarkAsDeleted() {
        return this.isMarkAsDeleted;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsReady() {
        return this.isReady;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPoi() {
        return this.poi;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEventID() {
        return this.eventID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getShowtime() {
        return this.showtime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getShowtimeTo() {
        return this.showtimeTo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getListingsId() {
        return this.listingsId;
    }

    public final BasketItemEntity copy(int id, String productId, int quantity, String poi, int eventID, Date showtime, Date showtimeTo, boolean isAvailable, String listingsId, boolean isMarkAsDeleted, boolean isReady, String referenceId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(poi, CommerceConstants.DEEPLINK_PARAM_POI);
        Intrinsics.checkNotNullParameter(listingsId, "listingsId");
        return new BasketItemEntity(id, productId, quantity, poi, eventID, showtime, showtimeTo, isAvailable, listingsId, isMarkAsDeleted, isReady, referenceId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasketItemEntity)) {
            return false;
        }
        BasketItemEntity basketItemEntity = (BasketItemEntity) other;
        return this.id == basketItemEntity.id && Intrinsics.areEqual(this.productId, basketItemEntity.productId) && this.quantity == basketItemEntity.quantity && Intrinsics.areEqual(this.poi, basketItemEntity.poi) && this.eventID == basketItemEntity.eventID && Intrinsics.areEqual(this.showtime, basketItemEntity.showtime) && Intrinsics.areEqual(this.showtimeTo, basketItemEntity.showtimeTo) && this.isAvailable == basketItemEntity.isAvailable && Intrinsics.areEqual(this.listingsId, basketItemEntity.listingsId) && this.isMarkAsDeleted == basketItemEntity.isMarkAsDeleted && this.isReady == basketItemEntity.isReady && Intrinsics.areEqual(this.referenceId, basketItemEntity.referenceId);
    }

    public final int getEventID() {
        return this.eventID;
    }

    public final int getId() {
        return this.id;
    }

    public final String getListingsId() {
        return this.listingsId;
    }

    public final String getPoi() {
        return this.poi;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public final Date getShowtime() {
        return this.showtime;
    }

    public final Date getShowtimeTo() {
        return this.showtimeTo;
    }

    public final boolean hasSelectedTimeSlot() {
        return this.eventID != -1;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.id) * 31) + this.productId.hashCode()) * 31) + Integer.hashCode(this.quantity)) * 31) + this.poi.hashCode()) * 31) + Integer.hashCode(this.eventID)) * 31;
        Date date = this.showtime;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.showtimeTo;
        int iHashCode3 = (((((((((iHashCode2 + (date2 == null ? 0 : date2.hashCode())) * 31) + Boolean.hashCode(this.isAvailable)) * 31) + this.listingsId.hashCode()) * 31) + Boolean.hashCode(this.isMarkAsDeleted)) * 31) + Boolean.hashCode(this.isReady)) * 31;
        String str = this.referenceId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isMarkAsDeleted() {
        return this.isMarkAsDeleted;
    }

    public final boolean isReady() {
        return this.isReady;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final void setEventID(int i) {
        this.eventID = i;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setListingsId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.listingsId = str;
    }

    public final void setMarkAsDeleted(boolean z) {
        this.isMarkAsDeleted = z;
    }

    public final void setPoi(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poi = str;
    }

    public final void setProductId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.productId = str;
    }

    public final void setQuantity(int i) {
        this.quantity = i;
    }

    public final void setReady(boolean z) {
        this.isReady = z;
    }

    public final void setReferenceId(String str) {
        this.referenceId = str;
    }

    public final void setShowtime(Date date) {
        this.showtime = date;
    }

    public final void setShowtimeTo(Date date) {
        this.showtimeTo = date;
    }

    public String toString() {
        return "BasketItemEntity(id=" + this.id + ", productId=" + this.productId + ", quantity=" + this.quantity + ", poi=" + this.poi + ", eventID=" + this.eventID + ", showtime=" + this.showtime + ", showtimeTo=" + this.showtimeTo + ", isAvailable=" + this.isAvailable + ", listingsId=" + this.listingsId + ", isMarkAsDeleted=" + this.isMarkAsDeleted + ", isReady=" + this.isReady + ", referenceId=" + this.referenceId + ")";
    }

    public BasketItemEntity(int i, String str, int i2, String str2, int i3, Date date, Date date2, boolean z, String str3, boolean z2, boolean z3, String str4) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, CommerceConstants.DEEPLINK_PARAM_POI);
        Intrinsics.checkNotNullParameter(str3, "listingsId");
        this.id = i;
        this.productId = str;
        this.quantity = i2;
        this.poi = str2;
        this.eventID = i3;
        this.showtime = date;
        this.showtimeTo = date2;
        this.isAvailable = z;
        this.listingsId = str3;
        this.isMarkAsDeleted = z2;
        this.isReady = z3;
        this.referenceId = str4;
    }

    public /* synthetic */ BasketItemEntity(int i, String str, int i2, String str2, int i3, Date date, Date date2, boolean z, String str3, boolean z2, boolean z3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i4 & 4) != 0 ? 1 : i2, (i4 & 8) != 0 ? C4Constants.LogDomain.DEFAULT : str2, (i4 & 16) != 0 ? -1 : i3, (i4 & 32) != 0 ? null : date, (i4 & 64) != 0 ? null : date2, (i4 & 128) == 0 ? z : true, (i4 & 256) == 0 ? str3 : C4Constants.LogDomain.DEFAULT, (i4 & 512) != 0 ? false : z2, (i4 & 1024) == 0 ? z3 : false, (i4 & 2048) != 0 ? null : str4);
    }
}
