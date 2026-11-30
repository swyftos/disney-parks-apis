package com.microblink.blinkcard.geometry;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class PointSet implements Parcelable {
    public static final Parcelable.Creator<PointSet> CREATOR = new a();
    private final ArrayList a;

    public PointSet(float[] fArr) {
        this.a = null;
        this.a = new ArrayList(fArr.length / 2);
        for (int i = 0; i < fArr.length - 1; i += 2) {
            this.a.add(new Point(fArr[i], fArr[i + 1]));
        }
    }

    public List<Point> a() {
        return this.a;
    }

    public float[] b() {
        float[] fArr = new float[this.a.size() * 2];
        for (int i = 0; i < this.a.size(); i++) {
            int i2 = i * 2;
            fArr[i2] = ((Point) this.a.get(i)).a();
            fArr[i2 + 1] = ((Point) this.a.get(i)).b();
        }
        return fArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.a);
    }

    protected PointSet(Parcel parcel) {
        this.a = null;
        this.a = parcel.createTypedArrayList(Point.CREATOR);
    }
}
