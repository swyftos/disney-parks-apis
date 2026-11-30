package com.disney.hkdlfulfillment.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jl.o;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001a\u0010)R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010&¨\u00062"}, d2 = {"Lcom/disney/hkdlfulfillment/data/model/ItemDetail;", "Landroid/os/Parcelable;", "Ljl/o;", "packageType", C4Constants.LogDomain.DEFAULT, "maxSelection", "validDays", C4Constants.LogDomain.DEFAULT, "productInclude", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/POIInfo;", "poiList", "importantDetails", "recommendedProductId", "notice", "tagline", "<init>", "(Ljl/o;IILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", C4Constants.LogDomain.DEFAULT, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljl/o;", "getPackageType", "()Ljl/o;", "b", "I", "getMaxSelection", "c", "getValidDays", "d", "Ljava/lang/String;", "getProductInclude", "()Ljava/lang/String;", "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "getImportantDetails", "g", "getRecommendedProductId", "h", "getNotice", "i", "getTagline", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ItemDetail implements Parcelable {
    public static final Parcelable.Creator<ItemDetail> CREATOR = new a();
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final o packageType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int maxSelection;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int validDays;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String productInclude;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List<POIInfo> poiList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List<String> importantDetails;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List<String> recommendedProductId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String notice;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final String tagline;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements Parcelable.Creator<ItemDetail> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ItemDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            o oVarValueOf = parcel.readInt() == 0 ? null : o.valueOf(parcel.readString());
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(POIInfo.CREATOR.createFromParcel(parcel));
            }
            return new ItemDetail(oVarValueOf, i, i2, string, arrayList, parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ItemDetail[] newArray(int i) {
            return new ItemDetail[i];
        }
    }

    public ItemDetail() {
        this(null, 0, 0, null, null, null, null, null, null, 511, null);
    }

    public final List<POIInfo> a() {
        return this.poiList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        o oVar = this.packageType;
        if (oVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(oVar.name());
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

    public ItemDetail(o oVar, int i, int i2, String str, List<POIInfo> list, List<String> list2, List<String> list3, String str2, String str3) {
        Intrinsics.checkNotNullParameter(list, "poiList");
        Intrinsics.checkNotNullParameter(list2, "importantDetails");
        Intrinsics.checkNotNullParameter(list3, "recommendedProductId");
        this.packageType = oVar;
        this.maxSelection = i;
        this.validDays = i2;
        this.productInclude = str;
        this.poiList = list;
        this.importantDetails = list2;
        this.recommendedProductId = list3;
        this.notice = str2;
        this.tagline = str3;
    }

    public /* synthetic */ ItemDetail(o oVar, int i, int i2, String str, List list, List list2, List list3, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : oVar, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? CollectionsKt.emptyList() : list, (i3 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 64) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 128) != 0 ? null : str2, (i3 & 256) != 0 ? null : str3);
    }
}
