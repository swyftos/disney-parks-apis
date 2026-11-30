package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.google.android.gms.maps.model.LatLng;
import gp.x;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class GoogleFinderClusterItem implements FinderClusterItem, ld0.b, Serializable {
    public static final Parcelable.Creator<GoogleFinderClusterItem> CREATOR = new a();
    private ArrayList<x> facilities;

    class a implements Parcelable.Creator<GoogleFinderClusterItem> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GoogleFinderClusterItem createFromParcel(Parcel parcel) {
            return new GoogleFinderClusterItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GoogleFinderClusterItem[] newArray(int i) {
            return new GoogleFinderClusterItem[i];
        }
    }

    @Override // ep.c
    public boolean a() {
        ArrayList<x> arrayList = this.facilities;
        return arrayList != null && arrayList.size() > 1;
    }

    public String b() {
        return null;
    }

    @Override // ep.c
    public p c() {
        LatLng position = getPosition();
        return new p(position.latitude, position.longitude);
    }

    @Override // ep.c
    public boolean d(Context context) {
        if (this.facilities != null) {
            for (int i = 1; i < this.facilities.size(); i++) {
                if (!this.facilities.get(0).getFinderIcon(context).equals(this.facilities.get(i).getFinderIcon(context))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Float e() {
        return null;
    }

    @Override // ep.c
    @Nullable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public x getItem() {
        return getFacility();
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public x getFacility() {
        ArrayList<x> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return this.facilities.get(0);
    }

    @Override // ep.c
    @Nullable
    public List<x> getItems() {
        return m1();
    }

    public LatLng getPosition() {
        ArrayList<x> arrayList = this.facilities;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return new LatLng(this.facilities.get(0).getLatitude(), this.facilities.get(0).getLongitude());
    }

    public String getTitle() {
        return null;
    }

    @Override // com.disney.wdpro.facilityui.maps.pins.FinderClusterItem
    public List<x> m1() {
        return this.facilities;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.facilities);
    }

    public GoogleFinderClusterItem(List<x> list) {
        this.facilities = new ArrayList<>(list);
    }

    private GoogleFinderClusterItem(Parcel parcel) {
        this.facilities = (ArrayList) parcel.readSerializable();
    }
}
