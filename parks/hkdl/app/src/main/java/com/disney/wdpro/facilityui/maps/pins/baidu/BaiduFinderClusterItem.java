package com.disney.wdpro.facilityui.maps.pins.baidu;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import au.x;
import bp.p;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class BaiduFinderClusterItem implements FinderClusterItem, ClusterItem {
    public static final Parcelable.Creator<BaiduFinderClusterItem> CREATOR = new a();
    private final Bitmap bitmap;
    private final ArrayList<x> facilities;

    class a implements Parcelable.Creator<BaiduFinderClusterItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaiduFinderClusterItem createFromParcel(Parcel parcel) {
            return new BaiduFinderClusterItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BaiduFinderClusterItem[] newArray(int i) {
            return new BaiduFinderClusterItem[i];
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public x X() {
        ArrayList<x> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.facilities.get(0);
    }

    @Override // ut.c
    public boolean a() {
        ArrayList<x> arrayList = this.facilities;
        return arrayList != null && arrayList.size() > 1;
    }

    @Override // ut.c
    public p b() {
        LatLng position = getPosition();
        return new p(position.latitude, position.longitude);
    }

    @Override // ut.c
    public boolean c(Context context) {
        if (this.facilities != null) {
            for (int i = 1; i < this.facilities.size(); i++) {
                if (!this.facilities.get(0).M1(context).equals(this.facilities.get(i).M1(context))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ut.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public x getItem() {
        return X();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public BitmapDescriptor getBitmapDescriptor() {
        return BitmapDescriptorFactory.fromBitmap(this.bitmap);
    }

    @Override // ut.c
    public List<x> getItems() {
        return o1();
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public LatLng getPosition() {
        ArrayList<x> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return new LatLng(this.facilities.get(0).getLatitude(), this.facilities.get(0).getLongitude());
    }

    @Override // com.disney.wdpro.baidu.clusterutil.clustering.ClusterItem
    public String getTitle() {
        return a() ? "" : X().getName();
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public List<x> o1() {
        return this.facilities;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.bitmap, 0);
        parcel.writeSerializable(this.facilities);
    }

    public BaiduFinderClusterItem(List<x> list, Bitmap bitmap) {
        this.facilities = new ArrayList<>(list);
        this.bitmap = bitmap;
    }

    private BaiduFinderClusterItem(Parcel parcel) {
        this.facilities = (ArrayList) parcel.readSerializable();
        this.bitmap = (Bitmap) parcel.readParcelable(BaiduFinderClusterItem.class.getClassLoader());
    }
}
