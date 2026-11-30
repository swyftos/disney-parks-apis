package com.disney.commerce.hkdlcommercelib.models.responses;

import android.os.Parcel;
import android.os.Parcelable;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest;", "Landroid/os/Parcelable;", "vid", C4Constants.LogDomain.DEFAULT, "availablePoi", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductPOI;", "usedPoi", "base64QrCode", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getVid", "()Ljava/lang/String;", "getAvailablePoi", "()Ljava/util/List;", "getUsedPoi", "getBase64QrCode", "toPoiFullList", "describeContents", C4Constants.LogDomain.DEFAULT, "writeToParcel", C4Constants.LogDomain.DEFAULT, "dest", "Landroid/os/Parcel;", "flags", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nMyPurchaseResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPurchaseResponse.kt\ncom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1878#2,3:125\n*S KotlinDebug\n*F\n+ 1 MyPurchaseResponse.kt\ncom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseProductGuest\n*L\n89#1:125,3\n*E\n"})
public final class MyPurchaseProductGuest implements Parcelable {
    private final List<MyPurchaseProductPOI> availablePoi;
    private final String base64QrCode;
    private final List<MyPurchaseProductPOI> usedPoi;
    private final String vid;
    public static final Parcelable.Creator<MyPurchaseProductGuest> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Creator implements Parcelable.Creator<MyPurchaseProductGuest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPurchaseProductGuest createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(MyPurchaseProductPOI.CREATOR.createFromParcel(parcel));
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList3.add(MyPurchaseProductPOI.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList3;
            }
            return new MyPurchaseProductGuest(string, arrayList2, arrayList, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MyPurchaseProductGuest[] newArray(int i) {
            return new MyPurchaseProductGuest[i];
        }
    }

    public MyPurchaseProductGuest(String str, List<MyPurchaseProductPOI> list, List<MyPurchaseProductPOI> list2, String str2) {
        Intrinsics.checkNotNullParameter(str, "vid");
        Intrinsics.checkNotNullParameter(list, "availablePoi");
        Intrinsics.checkNotNullParameter(str2, "base64QrCode");
        this.vid = str;
        this.availablePoi = list;
        this.usedPoi = list2;
        this.base64QrCode = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final List<MyPurchaseProductPOI> getAvailablePoi() {
        return this.availablePoi;
    }

    public final String getBase64QrCode() {
        return this.base64QrCode;
    }

    public final List<MyPurchaseProductPOI> getUsedPoi() {
        return this.usedPoi;
    }

    public final String getVid() {
        return this.vid;
    }

    public final List<MyPurchaseProductPOI> toPoiFullList() {
        ArrayList arrayList = new ArrayList();
        LogInstrumentation.v("availablePoi", String.valueOf(this.availablePoi.size()));
        int i = 0;
        for (Object obj : this.availablePoi) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((MyPurchaseProductPOI) obj).setPosition(Integer.valueOf(i));
            i = i2;
        }
        arrayList.addAll(this.availablePoi);
        List<MyPurchaseProductPOI> list = this.usedPoi;
        LogInstrumentation.v("usedPoi", String.valueOf(list != null ? Integer.valueOf(list.size()) : null));
        List<MyPurchaseProductPOI> list2 = this.usedPoi;
        if (list2 != null) {
            for (MyPurchaseProductPOI myPurchaseProductPOI : list2) {
                myPurchaseProductPOI.setUsed(true);
                arrayList.add(myPurchaseProductPOI);
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.vid);
        List<MyPurchaseProductPOI> list = this.availablePoi;
        dest.writeInt(list.size());
        Iterator<MyPurchaseProductPOI> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<MyPurchaseProductPOI> list2 = this.usedPoi;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<MyPurchaseProductPOI> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.base64QrCode);
    }

    public /* synthetic */ MyPurchaseProductGuest(String str, List list, List list2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, str2);
    }
}
