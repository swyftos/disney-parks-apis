package com.disney.commerce.hkdlcommercelib.models.ui;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.facility.model.Facility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0005J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018¨\u0006+"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail;", "Landroid/os/Parcelable;", "packageType", "Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductPackageType;", "maxSelection", C4Constants.LogDomain.DEFAULT, "validDays", "productInclude", C4Constants.LogDomain.DEFAULT, "poiList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/POIInfo;", "importantDetails", "recommendedProductId", "notice", "tagline", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductPackageType;IILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPackageType", "()Lcom/disney/commerce/hkdlcommercelib/models/ui/ProductPackageType;", "getMaxSelection", "()I", "getValidDays", "getProductInclude", "()Ljava/lang/String;", "getPoiList", "()Ljava/util/List;", "getImportantDetails", "getRecommendedProductId", "getNotice", "getTagline", "getFirstPOIFacility", "Lcom/disney/wdpro/facility/model/Facility;", "isSinglePOIOrNull", C4Constants.LogDomain.DEFAULT, "context", "Landroid/content/Context;", "describeContents", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLProductCatalog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,500:1\n295#2,2:501\n295#2,2:503\n*S KotlinDebug\n*F\n+ 1 HKDLProductCatalog.kt\ncom/disney/commerce/hkdlcommercelib/models/ui/ItemDetail\n*L\n275#1:501,2\n280#1:503,2\n*E\n"})
public final class ItemDetail implements Parcelable {
    private final List<String> importantDetails;
    private final int maxSelection;
    private final String notice;
    private final ProductPackageType packageType;
    private final List<POIInfo> poiList;
    private final String productInclude;
    private final List<String> recommendedProductId;
    private final String tagline;
    private final int validDays;
    public static final Parcelable.Creator<ItemDetail> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<ItemDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ProductPackageType productPackageTypeValueOf = parcel.readInt() == 0 ? null : ProductPackageType.valueOf(parcel.readString());
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(POIInfo.CREATOR.createFromParcel(parcel));
            }
            return new ItemDetail(productPackageTypeValueOf, i, i2, string, arrayList, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ItemDetail[] newArray(int i) {
            return new ItemDetail[i];
        }
    }

    public ItemDetail() {
        this(null, 0, 0, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ Facility getFirstPOIFacility$default(ItemDetail itemDetail, boolean z, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return itemDetail.getFirstPOIFacility(z, context);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Facility getFirstPOIFacility(boolean isSinglePOIOrNull, Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Facility facilityFacilityInfo = null;
        if (isSinglePOIOrNull) {
            Iterator<T> it = this.poiList.iterator();
            while (it.hasNext() && (facilityFacilityInfo = ((POIInfo) it.next()).facilityInfo(context)) == null) {
            }
            return facilityFacilityInfo;
        }
        Iterator<T> it2 = this.poiList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((POIInfo) next).getType() != POIType.ATTRACTION);
        POIInfo pOIInfo = (POIInfo) next;
        if (pOIInfo != null) {
            return pOIInfo.facilityInfo(context);
        }
        return null;
    }

    public final List<String> getImportantDetails() {
        return this.importantDetails;
    }

    public final int getMaxSelection() {
        return this.maxSelection;
    }

    public final String getNotice() {
        return this.notice;
    }

    public final ProductPackageType getPackageType() {
        return this.packageType;
    }

    public final List<POIInfo> getPoiList() {
        return this.poiList;
    }

    public final String getProductInclude() {
        return this.productInclude;
    }

    public final List<String> getRecommendedProductId() {
        return this.recommendedProductId;
    }

    public final String getTagline() {
        return this.tagline;
    }

    public final int getValidDays() {
        return this.validDays;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ProductPackageType productPackageType = this.packageType;
        if (productPackageType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(productPackageType.name());
        }
        dest.writeInt(this.maxSelection);
        dest.writeInt(this.validDays);
        dest.writeString(this.productInclude);
        List<POIInfo> list = this.poiList;
        dest.writeInt(list.size());
        Iterator<POIInfo> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeStringList(this.importantDetails);
        dest.writeStringList(this.recommendedProductId);
        dest.writeString(this.notice);
        dest.writeString(this.tagline);
    }

    public ItemDetail(ProductPackageType productPackageType, int i, int i2, String str, List<POIInfo> list, List<String> list2, List<String> list3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(list, "poiList");
        Intrinsics.checkNotNullParameter(list2, "importantDetails");
        Intrinsics.checkNotNullParameter(list3, "recommendedProductId");
        this.packageType = productPackageType;
        this.maxSelection = i;
        this.validDays = i2;
        this.productInclude = str;
        this.poiList = list;
        this.importantDetails = list2;
        this.recommendedProductId = list3;
        this.notice = str2;
        this.tagline = str3;
    }

    public /* synthetic */ ItemDetail(ProductPackageType productPackageType, int i, int i2, String str, List list, List list2, List list3, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : productPackageType, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? CollectionsKt.emptyList() : list, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 128) != 0 ? null : str2, (i3 & 256) != 0 ? null : str3);
    }
}
