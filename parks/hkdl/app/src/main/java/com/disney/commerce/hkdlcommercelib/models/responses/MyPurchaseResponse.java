package com.disney.commerce.hkdlcommercelib.models.responses;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.wdpro.facility.model.Facility;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010\rJ\u001a\u0010 \u001a\u0004\u0018\u00010!2\b\b\u0002\u0010\"\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001eJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003JO\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0006\u0010*\u001a\u00020\bJ\u0013\u0010+\u001a\u00020\u00062\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020\bHÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u00065"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "Landroid/os/Parcelable;", "productId", C4Constants.LogDomain.DEFAULT, "productType", "active", C4Constants.LogDomain.DEFAULT, "guestCount", C4Constants.LogDomain.DEFAULT, "guests", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest;", "validDate", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/util/List;Ljava/util/Date;)V", "getProductId", "()Ljava/lang/String;", "getProductType", "getActive", "()Z", "getGuestCount", "()I", "getGuests", "()Ljava/util/List;", "getValidDate", "()Ljava/util/Date;", "getProductInfo", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "context", "Landroid/content/Context;", "getShowtime", "getFirstFacility", "Lcom/disney/wdpro/facility/model/Facility;", "isSinglePOIOrNull", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", C4Constants.LogDomain.DEFAULT, "hashCode", "toString", "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyPurchaseResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPurchaseResponse.kt\ncom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n295#2:125\n295#2,2:126\n295#2,2:128\n296#2:130\n295#2,2:131\n295#2:133\n295#2,2:134\n295#2,2:136\n296#2:138\n*S KotlinDebug\n*F\n+ 1 MyPurchaseResponse.kt\ncom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse\n*L\n38#1:125\n39#1:126,2\n43#1:128,2\n38#1:130\n55#1:131,2\n63#1:133\n64#1:134,2\n68#1:136,2\n63#1:138\n*E\n"})
public final /* data */ class MyPurchaseResponse implements Parcelable {
    private final boolean active;
    private final int guestCount;
    private final List<MyPurchaseProductGuest> guests;
    private final String productId;
    private final String productType;
    private final Date validDate;
    public static final Parcelable.Creator<MyPurchaseResponse> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<MyPurchaseResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPurchaseResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(MyPurchaseProductGuest.CREATOR.createFromParcel(parcel));
            }
            return new MyPurchaseResponse(string, string2, z, i, arrayList, (Date) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPurchaseResponse[] newArray(int i) {
            return new MyPurchaseResponse[i];
        }
    }

    public MyPurchaseResponse(String str, String str2, boolean z, int i, List<MyPurchaseProductGuest> list, Date date) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(list, "guests");
        this.productId = str;
        this.productType = str2;
        this.active = z;
        this.guestCount = i;
        this.guests = list;
        this.validDate = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MyPurchaseResponse copy$default(MyPurchaseResponse myPurchaseResponse, String str, String str2, boolean z, int i, List list, Date date, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = myPurchaseResponse.productId;
        }
        if ((i2 & 2) != 0) {
            str2 = myPurchaseResponse.productType;
        }
        if ((i2 & 4) != 0) {
            z = myPurchaseResponse.active;
        }
        if ((i2 & 8) != 0) {
            i = myPurchaseResponse.guestCount;
        }
        if ((i2 & 16) != 0) {
            list = myPurchaseResponse.guests;
        }
        if ((i2 & 32) != 0) {
            date = myPurchaseResponse.validDate;
        }
        List list2 = list;
        Date date2 = date;
        return myPurchaseResponse.copy(str, str2, z, i, list2, date2);
    }

    public static /* synthetic */ Facility getFirstFacility$default(MyPurchaseResponse myPurchaseResponse, boolean z, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return myPurchaseResponse.getFirstFacility(z, context);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getGuestCount() {
        return this.guestCount;
    }

    public final List<MyPurchaseProductGuest> component5() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getValidDate() {
        return this.validDate;
    }

    public final MyPurchaseResponse copy(String productId, String productType, boolean active, int guestCount, List<MyPurchaseProductGuest> guests, Date validDate) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new MyPurchaseResponse(productId, productType, active, guestCount, guests, validDate);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyPurchaseResponse)) {
            return false;
        }
        MyPurchaseResponse myPurchaseResponse = (MyPurchaseResponse) other;
        return Intrinsics.areEqual(this.productId, myPurchaseResponse.productId) && Intrinsics.areEqual(this.productType, myPurchaseResponse.productType) && this.active == myPurchaseResponse.active && this.guestCount == myPurchaseResponse.guestCount && Intrinsics.areEqual(this.guests, myPurchaseResponse.guests) && Intrinsics.areEqual(this.validDate, myPurchaseResponse.validDate);
    }

    public final boolean getActive() {
        return this.active;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    public final Facility getFirstFacility(boolean isSinglePOIOrNull, Context context) {
        Object next;
        Facility facilityInfo;
        Object next2;
        MyPurchaseProductPOI myPurchaseProductPOI;
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object obj = null;
        if (isSinglePOIOrNull) {
            for (Object obj2 : this.guests) {
                MyPurchaseProductGuest myPurchaseProductGuest = (MyPurchaseProductGuest) obj2;
                MyPurchaseProductPOI myPurchaseProductPOI2 = (MyPurchaseProductPOI) CollectionsKt.firstOrNull(myPurchaseProductGuest.getAvailablePoi());
                Facility facilityInfo2 = myPurchaseProductPOI2 != null ? myPurchaseProductPOI2.getFacilityInfo(context) : null;
                objectRef.element = facilityInfo2;
                if (facilityInfo2 == null) {
                    List<MyPurchaseProductPOI> usedPoi = myPurchaseProductGuest.getUsedPoi();
                    objectRef.element = (usedPoi == null || (myPurchaseProductPOI = (MyPurchaseProductPOI) CollectionsKt.firstOrNull(usedPoi)) == null) ? null : myPurchaseProductPOI.getFacilityInfo(context);
                }
                if (objectRef.element != null) {
                    obj = obj2;
                    break;
                }
            }
        } else {
            for (Object obj3 : this.guests) {
                MyPurchaseProductGuest myPurchaseProductGuest2 = (MyPurchaseProductGuest) obj3;
                Iterator<T> it = myPurchaseProductGuest2.getAvailablePoi().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((MyPurchaseProductPOI) next).getTimeslot() == null);
                MyPurchaseProductPOI myPurchaseProductPOI3 = (MyPurchaseProductPOI) next;
                Facility facilityInfo3 = myPurchaseProductPOI3 != null ? myPurchaseProductPOI3.getFacilityInfo(context) : null;
                objectRef.element = facilityInfo3;
                if (facilityInfo3 == null) {
                    List<MyPurchaseProductPOI> usedPoi2 = myPurchaseProductGuest2.getUsedPoi();
                    if (usedPoi2 != null) {
                        Iterator<T> it2 = usedPoi2.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it2.next();
                        } while (((MyPurchaseProductPOI) next2).getTimeslot() == null);
                        MyPurchaseProductPOI myPurchaseProductPOI4 = (MyPurchaseProductPOI) next2;
                        if (myPurchaseProductPOI4 != null) {
                            facilityInfo = myPurchaseProductPOI4.getFacilityInfo(context);
                        } else {
                            facilityInfo = null;
                        }
                    } else {
                        facilityInfo = null;
                    }
                    objectRef.element = facilityInfo;
                }
                if (objectRef.element != null) {
                    obj = obj3;
                    break;
                }
            }
        }
        return (Facility) objectRef.element;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final List<MyPurchaseProductGuest> getGuests() {
        return this.guests;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final HKDLProductCatalog getProductInfo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return (HKDLProductCatalog) CollectionsKt.firstOrNull(CommerceXKt.getProductWithId(CommerceXKt.getProductListFromJson(CommerceXKt.asCommerceComponent(context).getCommerceResourceManager()), this.productId));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String getProductType() {
        return this.productType;
    }

    public final Date getShowtime() {
        Date timeslot;
        Object next;
        Object next2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        for (MyPurchaseProductGuest myPurchaseProductGuest : this.guests) {
            Iterator<T> it = myPurchaseProductGuest.getAvailablePoi().iterator();
            do {
                timeslot = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((MyPurchaseProductPOI) next).getTimeslot() == null);
            MyPurchaseProductPOI myPurchaseProductPOI = (MyPurchaseProductPOI) next;
            Date timeslot2 = myPurchaseProductPOI != null ? myPurchaseProductPOI.getTimeslot() : null;
            objectRef.element = timeslot2;
            if (timeslot2 == null) {
                List<MyPurchaseProductPOI> usedPoi = myPurchaseProductGuest.getUsedPoi();
                if (usedPoi != null) {
                    Iterator<T> it2 = usedPoi.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((MyPurchaseProductPOI) next2).getTimeslot() == null);
                    MyPurchaseProductPOI myPurchaseProductPOI2 = (MyPurchaseProductPOI) next2;
                    if (myPurchaseProductPOI2 != null) {
                        timeslot = myPurchaseProductPOI2.getTimeslot();
                    }
                }
                objectRef.element = timeslot;
            }
            if (objectRef.element != null) {
                break;
            }
        }
        return (Date) objectRef.element;
    }

    public final Date getValidDate() {
        return this.validDate;
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        String str = this.productType;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.active)) * 31) + Integer.hashCode(this.guestCount)) * 31) + this.guests.hashCode()) * 31;
        Date date = this.validDate;
        return iHashCode2 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "MyPurchaseResponse(productId=" + this.productId + ", productType=" + this.productType + ", active=" + this.active + ", guestCount=" + this.guestCount + ", guests=" + this.guests + ", validDate=" + this.validDate + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.productType);
        dest.writeInt(this.active ? 1 : 0);
        dest.writeInt(this.guestCount);
        List<MyPurchaseProductGuest> list = this.guests;
        dest.writeInt(list.size());
        Iterator<MyPurchaseProductGuest> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeSerializable(this.validDate);
    }

    public /* synthetic */ MyPurchaseResponse(String str, String str2, boolean z, int i, List list, Date date, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? C4Constants.LogDomain.DEFAULT : str, (i2 & 2) != 0 ? null : str2, z, i, (i2 & 16) != 0 ? CollectionsKt.emptyList() : list, (i2 & 32) != 0 ? null : date);
    }
}
