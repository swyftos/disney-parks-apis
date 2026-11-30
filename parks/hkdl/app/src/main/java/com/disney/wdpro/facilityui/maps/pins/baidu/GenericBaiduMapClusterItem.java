package com.disney.wdpro.facilityui.maps.pins.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import bp.p;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.model.LatLng;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.google.common.collect.j0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ts.MapPinModel;
import ut.c;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 ?2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001\u0013B!\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0012\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020$H\u0016¢\u0006\u0004\b-\u0010.R*\u00101\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010/j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`08\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u00103R$\u00104\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0017\"\u0004\b7\u00108R$\u00109\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00105\u001a\u0004\b:\u0010\u0017\"\u0004\b;\u00108R$\u0010<\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00105\u001a\u0004\b=\u0010\u0017\"\u0004\b>\u00108¨\u0006@"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/baidu/clusterutil/clustering/ClusterItem;", "Ljava/io/Serializable;", "Lut/c;", "Lts/o;", "Lcom/google/common/collect/j0;", "items", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Lcom/google/common/collect/j0;Landroid/graphics/Bitmap;)V", "Landroid/os/Parcel;", "in", "(Landroid/os/Parcel;)V", "Lcom/baidu/mapapi/model/LatLng;", "getPosition", "()Lcom/baidu/mapapi/model/LatLng;", "Lbp/p;", "b", "()Lbp/p;", "", "getTitle", "()Ljava/lang/String;", "", "getItems", "()Ljava/util/List;", "d", "()Lts/o;", "", "a", "()Z", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "c", "(Landroid/content/Context;)Z", "", "describeContents", "()I", "Lcom/baidu/mapapi/map/BitmapDescriptor;", "getBitmapDescriptor", "()Lcom/baidu/mapapi/map/BitmapDescriptor;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pinItems", "Ljava/util/ArrayList;", "Landroid/graphics/Bitmap;", "pinIconColor", "Ljava/lang/String;", "h", "setPinIconColor", "(Ljava/lang/String;)V", "pinGradientColorStart", "g", "setPinGradientColorStart", "pinGradientColorEnd", "e", "setPinGradientColorEnd", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GenericBaiduMapClusterItem implements Parcelable, ClusterItem, Serializable, c<MapPinModel> {
    private Bitmap bitmap;
    private String pinGradientColorEnd;
    private String pinGradientColorStart;
    private String pinIconColor;
    private ArrayList<MapPinModel> pinItems;

    @JvmField
    public static final Parcelable.Creator<GenericBaiduMapClusterItem> CREATOR = new a();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem$a", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;", "Landroid/os/Parcel;", "in", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/facilityui/maps/pins/baidu/GenericBaiduMapClusterItem;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<GenericBaiduMapClusterItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GenericBaiduMapClusterItem createFromParcel(Parcel in2) {
            Intrinsics.checkNotNullParameter(in2, "in");
            return new GenericBaiduMapClusterItem(in2, (DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GenericBaiduMapClusterItem[] newArray(int size) {
            return new GenericBaiduMapClusterItem[size];
        }
    }

    public /* synthetic */ GenericBaiduMapClusterItem(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    @Override // ut.c
    public boolean a() {
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList == null) {
            return false;
        }
        Intrinsics.checkNotNull(arrayList);
        return arrayList.size() > 1;
    }

    @Override // ut.c
    public p b() {
        LatLng position = getPosition();
        return new p(position.latitude, position.longitude);
    }

    @Override // ut.c
    public boolean c(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            if (!Intrinsics.areEqual(((MapPinModel) CollectionsKt.first(arrayList)).getIconId(), arrayList.get(i).getIconId())) {
                return true;
            }
        }
        return false;
    }

    @Override // ut.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public MapPinModel getItem() {
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList != null) {
            return (MapPinModel) CollectionsKt.first(arrayList);
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPinGradientColorEnd() {
        return this.pinGradientColorEnd;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPinGradientColorStart() {
        return this.pinGradientColorStart;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public BitmapDescriptor getBitmapDescriptor() {
        return BitmapDescriptorFactory.fromBitmap(this.bitmap);
    }

    @Override // ut.c
    public List<MapPinModel> getItems() {
        return this.pinItems;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0032  */
    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public LatLng getPosition() {
        LatLng latLng;
        ArrayList<MapPinModel> arrayList = this.pinItems;
        if (arrayList != null) {
            Intrinsics.checkNotNull(arrayList);
            if (arrayList.size() > 0) {
                ArrayList<MapPinModel> arrayList2 = this.pinItems;
                Intrinsics.checkNotNull(arrayList2);
                double latitude = arrayList2.get(0).getLatitude();
                ArrayList<MapPinModel> arrayList3 = this.pinItems;
                Intrinsics.checkNotNull(arrayList3);
                latLng = new LatLng(latitude, arrayList3.get(0).getLongitude());
            } else {
                latLng = null;
            }
        } else {
            latLng = null;
        }
        Intrinsics.checkNotNull(latLng);
        return latLng;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public String getTitle() {
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPinIconColor() {
        return this.pinIconColor;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.pinItems);
    }

    public GenericBaiduMapClusterItem(j0<MapPinModel> j0Var, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ArrayList<MapPinModel> arrayList = new ArrayList<>(j0Var != null ? j0Var.size() : 0);
        this.pinItems = arrayList;
        if (j0Var != null) {
            Intrinsics.checkNotNull(arrayList);
            arrayList.addAll(j0Var);
            ArrayList<MapPinModel> arrayList2 = this.pinItems;
            Intrinsics.checkNotNull(arrayList2);
            MapPinModel mapPinModel = (MapPinModel) CollectionsKt.firstOrNull(arrayList2);
            if (mapPinModel != null) {
                this.pinIconColor = mapPinModel.getIconColor();
                this.pinGradientColorStart = mapPinModel.getPinBackgroundGradientStart();
                this.pinGradientColorEnd = mapPinModel.getPinBackgroundGradientEnd();
            }
        }
        this.bitmap = bitmap;
    }

    private GenericBaiduMapClusterItem(Parcel parcel) {
        this.pinItems = (ArrayList) parcel.readSerializable();
        this.bitmap = (Bitmap) parcel.readParcelable(GenericBaiduMapClusterItem.class.getClassLoader());
    }
}
