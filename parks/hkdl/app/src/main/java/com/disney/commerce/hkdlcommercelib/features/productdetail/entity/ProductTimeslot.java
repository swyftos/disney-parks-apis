package com.disney.commerce.hkdlcommercelib.features.productdetail.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/entity/ProductTimeslot;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "from", "Ljava/util/Date;", "to", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getFrom", "()Ljava/util/Date;", "getTo", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProductTimeslot {
    public static final int $stable = 8;
    private final Date from;
    private final String id;
    private final Date to;

    public ProductTimeslot(String str, Date date, Date date2) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        this.id = str;
        this.from = date;
        this.to = date2;
    }

    public static /* synthetic */ ProductTimeslot copy$default(ProductTimeslot productTimeslot, String str, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = productTimeslot.id;
        }
        if ((i & 2) != 0) {
            date = productTimeslot.from;
        }
        if ((i & 4) != 0) {
            date2 = productTimeslot.to;
        }
        return productTimeslot.copy(str, date, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getTo() {
        return this.to;
    }

    public final ProductTimeslot copy(String id, Date from, Date to) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        return new ProductTimeslot(id, from, to);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductTimeslot)) {
            return false;
        }
        ProductTimeslot productTimeslot = (ProductTimeslot) other;
        return Intrinsics.areEqual(this.id, productTimeslot.id) && Intrinsics.areEqual(this.from, productTimeslot.from) && Intrinsics.areEqual(this.to, productTimeslot.to);
    }

    public final Date getFrom() {
        return this.from;
    }

    public final String getId() {
        return this.id;
    }

    public final Date getTo() {
        return this.to;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Date date = this.from;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.to;
        return iHashCode2 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "ProductTimeslot(id=" + this.id + ", from=" + this.from + ", to=" + this.to + ")";
    }

    public /* synthetic */ ProductTimeslot(String str, Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : date, (i & 4) != 0 ? null : date2);
    }
}
